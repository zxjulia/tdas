package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.newland.modules.authorizationapi.api.OrganizationApiService;
import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDao;
import com.newland.modules.tdas.domain.datacenter.model.DeviceOnlineHourDetail;
import com.newland.modules.tdas.domain.datacenter.dto.SimSignalDto;
import com.newland.modules.tdas.domain.datacenter.model.StatisticDev;
import com.newland.modules.tdas.domain.datacenter.service.DeviceOnlineHourDetailService;
import com.newland.modules.tdas.domain.datacenter.service.StatisticDevService;
import com.newland.modules.tdas.domain.datacollection.dao.StatusDeviceDao;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdas.domain.datacollection.vo.DeviceSummaryResult;
import com.newland.modules.tdas.exception.ResultStatus;
import com.newland.modules.tdas.feign.terminal.RemoteEstateDeviceApi;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdas.utils.IMSICodeUtils;
import com.newland.modules.tdasapi.dto.DeviceInfoDto;
import com.newland.modules.tdasapi.dto.SimSignalStrengthDto;
import com.newland.modules.tdasapi.dto.StatusDeviceQuery;
import com.newland.modules.tdasapi.entity.OperatorModemVo;
import com.newland.modules.tdasapi.entity.SimSignalStrengthVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.javassist.bytecode.stackmap.BasicBlock;
import org.checkerframework.checker.units.qual.A;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.distributed.DistributedLockHandler;
import org.fty.web.base.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;


/**
 * @author ：zengxx
 * @date ：Created in 2021/11/16 18:21
 * @description：设备日统计数据
 * @modified By：
 * @version: $
 */
@Service
@Slf4j
public class StatisticDevServiceImpl implements StatisticDevService {

    @Autowired
    private StatisticDevDao statisticDevDao;

    @Autowired
    private StatusDeviceDao statusDeviceDao;

    @Autowired
    private RemoteEstateDeviceApi remoteEstateDeviceApi;
    @Autowired
    private OrganizationApiService organizationApiService;
    @Autowired
    private DeviceOnlineHourDetailService deviceOnlineHourDetailService;

    @Autowired
    private DistributedLockHandler distributedLockHandler;


    @Override
    public void syncDeviceInfo(String oid, DeviceInfoDto deviceInfoDto) {
        if(oid == null || deviceInfoDto == null|| StringUtils.isBlank(deviceInfoDto.getDevSn())){
            log.error("Operator[{}] device[{}] param error.",oid,deviceInfoDto!=null?deviceInfoDto.getDevSn():null);
            return;
        }
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        String collectDate = DateUtils.zeroZoneDate();
        Boolean lock = distributedLockHandler.tryLock(Const.DISTRIBUTED_LOCK_HEAD + oid+deviceInfoDto.getDevSn(), Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME);
        if(!lock){
            log.debug("Operator[{}] device[{}] has sync data.",oid,deviceInfoDto.getDevSn());
            return;
        }
        try {
            List<String> dayList = DateUtils.dayslist(collectDate, 2);
            StatisticDev lastRecord = statisticDevDao.findStatisticDevByDevSn(tableHash, oid, deviceInfoDto.getDevSn(),dayList);
            if (lastRecord == null || !collectDate.equals(lastRecord.getCollectionDate())) {
                DeviceBindEntity deviceBindInfo = null;
                try {
                    deviceBindInfo = remoteEstateDeviceApi.getDeviceBindInfo(deviceInfoDto.getDevSn(), oid);
                } catch (Exception e) {
                    log.error(NestedExceptionUtils.buildMessage("Does NOT find binding of device", e));
                }
                //若没有资产，则设置机构和商户为-1当作空值
                if (deviceBindInfo == null || deviceBindInfo.getOrgId() == null) {
                    log.error("Does NOT find ORGID binding of device");
                    return;
                }
                StatisticDev statisticDev = new StatisticDev();
                statisticDev.setOid(oid);
                statisticDev.setDevSn(deviceInfoDto.getDevSn());
                statisticDev.setOrgId(deviceBindInfo.getOrgId() != null ? deviceBindInfo.getOrgId() : -1);
                statisticDev.setMerchantId(deviceBindInfo.getMerchantId() != null ? deviceBindInfo.getMerchantId() : -1L);
                statisticDev.setOs(deviceBindInfo.getOs());
                statisticDev.setModelCode(deviceBindInfo.getModelCode());
                statisticDev.setResellerId(-1L);
                statisticDev.setCollectionDate(collectDate);
                if(lastRecord == null) {
                    setInitialStatistics(statisticDev);

                }else{
                    // 因为此同步功能中终端没有送大数信息，往统计表中插入数据时所有的统计项值的 first 字段都会是 0 ，导致计算错误
                    // 这里取上一条记录的统计项的 last 值,作为本次需要插入的记录的 first 值和 last 值。
                    setStatisticsFromLastRecord(statisticDev,lastRecord);
                }

                statisticDevDao.saveStatisticDev(tableHash, statisticDev);
                StatusDevice statusDevice = statusDeviceDao.findDeviceStatus(deviceInfoDto.getDevSn(), oid);
                //上一次上送时间
                Long lastUploadTime = null;
                //存储终端状态
                if(statusDevice != null) {
                    lastUploadTime = statusDevice.getUpdEpochsecond();
                }
                // 存储终端上送所在的小时信息
                deviceOnlineHourDetailService.saveOnlineHourDetail(deviceBindInfo, oid, lastUploadTime);
                if (statusDevice == null) {
                    statusDevice = new StatusDevice();
                    statusDevice.setDevSn(deviceInfoDto.getDevSn());
                    statusDevice.setOid(oid);
                    statusDevice.setOrgId(deviceBindInfo.getOrgId());
                    statusDevice.setDeviceModel(deviceBindInfo.getModelCode());
                    statusDevice.setUpdEpochsecond(Instant.now().getEpochSecond());
                    statusDevice.setContactCount(0);
                    statusDevice.setContactlessCount(0);
                    statusDevice.setSwipeCount(0);

                    statusDeviceDao.insert(statusDevice);
                } else {
                    statusDeviceDao.updateUpdEpochsecond(Instant.now().getEpochSecond(),deviceInfoDto.getDevSn(),oid);
                }
            }

        }finally {
            distributedLockHandler.freeLock(Const.DISTRIBUTED_LOCK_HEAD + oid+deviceInfoDto.getDevSn());
        }
    }

    /**
     * 设置初始统计值
     */
    private void setInitialStatistics(StatisticDev statisticDev) {
        statisticDev.setContactCountFirst(Const.DEFAULT_NULL_NUMBER);
        statisticDev.setContactCountLast(Const.DEFAULT_NULL_NUMBER);

        statisticDev.setContactlessCountFirst(Const.DEFAULT_NULL_NUMBER);
        statisticDev.setContactlessCountLast(Const.DEFAULT_NULL_NUMBER);

        statisticDev.setPrintCountFirst(Const.DEFAULT_NULL_NUMBER);
        statisticDev.setPrintCountLast(Const.DEFAULT_NULL_NUMBER);

        statisticDev.setPrintMetersCountFirst(Const.DEFAULT_NULL_NUMBER);
        statisticDev.setPrintMetersCountLast(Const.DEFAULT_NULL_NUMBER);

        statisticDev.setSwipCountFirst(Const.DEFAULT_NULL_NUMBER);
        statisticDev.setSwipCountLast(Const.DEFAULT_NULL_NUMBER);

        statisticDev.setDeviceUpTimeToday(Const.DEFAULT_NULL_NUMBER);
        statisticDev.setDeviceUpTimeHistory(Const.DEFAULT_NULL_NUMBER);
    }

    /**
     * 从上一记录设置统计值
     */
    private void setStatisticsFromLastRecord(StatisticDev statisticDev, StatisticDev lastRecord) {
        statisticDev.setContactCountFirst(lastRecord.getContactCountLast());
        statisticDev.setContactCountLast(lastRecord.getContactCountLast());

        statisticDev.setContactlessCountFirst(lastRecord.getContactlessCountLast());
        statisticDev.setContactlessCountLast(lastRecord.getContactlessCountLast());

        statisticDev.setPrintCountFirst(lastRecord.getPrintCountLast());
        statisticDev.setPrintCountLast(lastRecord.getPrintCountLast());

        statisticDev.setPrintMetersCountFirst(lastRecord.getPrintMetersCountLast());
        statisticDev.setPrintMetersCountLast(lastRecord.getPrintMetersCountLast());

        statisticDev.setSwipCountFirst(lastRecord.getSwipCountLast());
        statisticDev.setSwipCountLast(lastRecord.getSwipCountLast());

        statisticDev.setDeviceUpTimeToday(lastRecord.getDeviceUpTimeHistory());
        statisticDev.setDeviceUpTimeHistory(lastRecord.getDeviceUpTimeHistory());
    }

    @Override
    public List<DeviceSummaryResult> summaryDeviceAvgSimSignalBySn(String oid, StatusDeviceQuery statusDeviceQuery){
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        String startDate = DateUtils.formatDateByZone(statusDeviceQuery.getAvgSimSignalStartTime(),
                DateUtils.DEFAULT_FMT_DAY, "Asia/Shanghai");
        String endDate = DateUtils.formatDateByZone(statusDeviceQuery.getAvgSimSignalEndTime(),
                DateUtils.DEFAULT_FMT_DAY, "Asia/Shanghai");
        return statisticDevDao.getAvgSimSignalBySn(tableHash, oid, statusDeviceQuery.getDevSnList(),startDate, endDate);
    }

    @Override
    public List<SimSignalStrengthVo> summaryDeviceAvgSimSignal(String oid, SimSignalStrengthDto dto){
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(dto.getOrdId(), CharacterEnum.OPERATOR.getCode(),dto.getOperatorId(),true);
        LocalDate endDateTime = DateUtils.converToLocalDate(dto.getEndDate());
        LocalDate beginDateTime = DateUtils.daysDelta(endDateTime,1-dto.getDateRange());
        String startDate = DateUtils.format(beginDateTime);
        String endDate = DateUtils.format(endDateTime);
        List<String> dateList = DateUtils.dayslist(startDate, endDate);
        List<SimSignalDto> dtos = statisticDevDao.getAvgSimSignal(tableHash, oid, orgIds, dto.getDevSn(),dto.getGroupBySimOperator(),
                dateList);
        // key: {simOperatorName}-{date}
        Map<String, SimSignalDto> simSignalMap = new HashMap<>();
        // 将 simOperatorId 转成 simOperatorName
        // 根据 simOperatorName 汇总，相同的记录将他们的信号强度和信号强度上送次数分别相加
        for(SimSignalDto item : dtos) {
            String simOperatorName = IMSICodeUtils.getImOperator(item.getSimOperatorId());
            String key = simOperatorName + "-" + item.getDate();
            SimSignalDto vo = simSignalMap.get(key);
            if(vo == null) {
                vo = new SimSignalDto();
                vo.setDate(item.getDate());
                vo.setSimOperatorId(simOperatorName);
                vo.setSimSignalStrength(item.getSimSignalStrength());
                vo.setSimSignalUpTime(item.getSimSignalUpTime());
            } else {
                vo.setSimSignalUpTime(vo.getSimSignalUpTime() + item.getSimSignalUpTime());
                vo.setSimSignalStrength(vo.getSimSignalStrength() + item.getSimSignalStrength());
            }
            simSignalMap.put(key, vo);
        }
        List<SimSignalStrengthVo> result = new ArrayList<>();
        for(Map.Entry<String, SimSignalDto> entry : simSignalMap.entrySet()) {
            String[] keyGroup  = entry.getKey().split("-");
            SimSignalDto dataSummary = entry.getValue();
            SimSignalStrengthVo resultItem = new SimSignalStrengthVo();
            resultItem.setSimSignal(dataSummary.getSimSignalStrength() / (double)dataSummary.getSimSignalUpTime());
            resultItem.setSimOperatorId(keyGroup[0]);
            resultItem.setDate(keyGroup[1]);
            result.add(resultItem);
        }
        return result;
    }
}
