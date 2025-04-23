package com.newland.modules.tdas.domain.datacollection.service;

import com.github.pagehelper.PageInfo;
import com.newland.modules.tdasapi.dto.BatteryInfoDto;
import com.newland.modules.tdasapi.dto.BatterySyncDto;
import com.newland.modules.tdasapi.entity.BatteryExceptionVo;
import com.newland.modules.tdasapi.entity.BatteryInfoVo;
import com.newland.modules.tdasapi.entity.PieDataVo;
import com.newland.modules.tdasapi.entity.TypicalDataVo;
import org.fty.web.base.dao.Pageable;

import java.util.List;

public interface BatteryInfoService {
	/**
	 * query Battery information
	 * 查询设备电池信息
	 * @param devSn
	 * @return
	 */
	BatteryInfoVo findBatteryInfo(String oid, String devSn);

	/**
	 * query devices battery information
	 * 查询设备电池列表信息
	 * @return
	 */
	PageInfo<BatteryInfoVo> findBatteryInfoList(Pageable pageable, BatteryInfoDto batteryInfoDto);

	/**
	 * 汇总健康，黄色预警，红色预警的终端数量
	 * @param batteryInfoDto
	 * @return
	 */
	List<PieDataVo> summaryBatteryInfoByWarned(BatteryInfoDto batteryInfoDto);

	/**
	 * 按型号汇总健康和异常终端数量
	 * @param batteryInfoDto
	 * @return
	 */
	TypicalDataVo summaryBatteryInfoByHealthStatus(BatteryInfoDto batteryInfoDto);

	/**
	 * 汇总各个异常原因的终端数量
	 * @param batteryInfoDto
	 * @return
	 */
	List<PieDataVo> summaryBatteryInfoByReason(BatteryInfoDto batteryInfoDto);

	void initHealth(String oid,String devSn);

	void syncInfo(String oid, String devSn, BatterySyncDto batterySyncDto);

	List<BatteryExceptionVo> findBatteryGeo(BatteryInfoDto batteryInfoDto);

}
