package com.newland.modules.tdas.domain.datacollection.service;

import com.github.pagehelper.PageInfo;
import com.newland.modules.tdas.domain.datacollection.entity.StatusDeviceVo;
import com.newland.modules.tdasapi.dto.*;
import com.newland.modules.tdasapi.entity.ModuleDataVo;
import com.newland.modules.tdasapi.entity.PieDataVo;
import com.newland.modules.tdasapi.entity.TypicalDataVo;
import org.fty.web.base.dao.Pageable;
import org.fty.web.base.exception.AppBizException;

import java.util.List;

public interface StatusDeviceService {
	/**
	 * query device status information
	 * 查询设备状态信息
	 * @param devSn
	 * @return
	 */
	StatusDeviceVo findStatusDevice(String oid,String devSn);

	List<ModuleDataVo> findModuleByDevice(Long operatorId,String oid, Long orgId, String devSn);

	/**
	 * query devices status information
	 * 查询设备列表状态信息
	 * @param oid
	 * @return
	 */
	List<StatusDeviceVo> findStatusDeviceList(String oid, StatusDeviceQuery statusDeviceQuery);


	/**
	 * 汇总在线设备数量
	 * @param oid
	 * @param beginTime
	 * @param endTime
	 * @return
	 */
	Long summaryDeviceOnlineCount(String oid,Long beginTime,Long endTime);

	void modifyDevLocation(DeviceLocationModifyDto deviceLocationModifyDto) throws AppBizException;

	void syncRuntimeInfo(DeviceRuntimeDto deviceRuntimeDto) throws AppBizException;

	List<PieDataVo> summaryDeviceApn(String oid);

	PageInfo<StatusDeviceVo> findStatusDeviceList(Pageable pageable, String oid, StatusDeviceDto statusDeviceDto);

	/**
	 * Geo同步正确的经纬度信息
	 * @param flushGeoLocationDto
	 */
	void flushDeviceStatus(FlushGeoLocationDto flushGeoLocationDto);
}
