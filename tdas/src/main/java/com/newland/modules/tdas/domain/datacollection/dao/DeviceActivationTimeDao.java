package com.newland.modules.tdas.domain.datacollection.dao;

import com.newland.modules.tdas.domain.datacollection.entity.DeviceActivationEntity;
import com.newland.modules.tdas.domain.datacollection.model.DeviceActivationTime;
import com.newland.modules.tdasapi.dto.BatteryInfoDto;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * DeviceActivationTimeDao 类描述
 *
 * @author linbin
 * @date 2026/3/11 11:15
 * @since 1.0
 */
@Repository
public interface DeviceActivationTimeDao extends DefaultMapper<DeviceActivationTime> {

    /**
     * 判断指定SN的设备记录是否存在
     *
     * @param devSn 设备SN
     * @return 如果存在则返回 true，否则返回 false
     */
    boolean existsByDevSn(@Param("devSn") String devSn);

    /**
     * 插入一条新的设备激活时间记录
     *
     * @param devSn           设备SN
     * @param activationTime 激活时间戳
     */
    void insertDeviceActivationTime(@Param("devSn") String devSn, @Param("activationTime") Long activationTime);

    /**
     * 定时任务同步设备启动时间
     */
    void syncDeviceActivationTime(@Param("activationTime") Long activationTime,@Param("tableIndexes") List<Integer> tableIndexes);

    /**
     * 查找昨天启用的设备
     */
    List<DeviceActivationEntity> selectByActivationData(@Param("activationTime") Long activationTime);

    void batchInsertActivationData(@Param("activationDatas") List<DeviceActivationEntity> activationDatas);


    /**
     * 根据激活时间和最小ID查询设备激活数据，用于游标分页
     * @param activationTime 目标激活时间
     * @param minId 查询的起始ID（不包含该ID）
     * @param limit 每次查询的数量
     * @return 设备激活实体列表
     */
    List<DeviceActivationEntity> selectDataByIdOffset(@Param("activationTime") Long activationTime,
                                                  @Param("minId") Long minId,
                                                  @Param("limit") int limit);
}
