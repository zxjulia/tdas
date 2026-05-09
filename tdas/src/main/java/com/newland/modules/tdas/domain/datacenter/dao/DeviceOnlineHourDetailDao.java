package com.newland.modules.tdas.domain.datacenter.dao;


import com.newland.modules.tdas.domain.datacenter.model.DeviceOnlineHourDetail;
import com.newland.modules.tdas.domain.datacenter.model.StatisticAppDaily;
import com.newland.modules.tdas.domain.datacenter.model.StatisticOrganizationHour;
import com.newland.modules.tdas.properties.QueryProperties;
import com.newland.modules.tdasapi.entity.DeviceOnlineHourDetailEntity;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface DeviceOnlineHourDetailDao extends DefaultMapper<DeviceOnlineHourDetail> {
    DeviceOnlineHourDetail getByOnlineHourAndSn(@Param("tableHash")int tableHash,
                                                @Param("devSn") String devSn,
                                                @Param("onlineHour") String onlineHour);

    void addRecord(@Param("tableHash") int tableHash,
                   @Param("record") DeviceOnlineHourDetail deviceOnlineHourDetail);

    List<StatisticOrganizationHour> countOnlineDevByHour(@Param("tableHash")int tableHash,
                                                         @Param("onlineHour") String onlineHour);


    StatisticOrganizationHour countDevByHourOperator(@Param("tableHash") int tableHash,
                                                     @Param("onlineHour") String onlineHour,
                                                     @Param("operatorId") Long operatorId,
                                                     @Param("orgIds") List<Long> orgIds);

    void deleteDataBeforeOnlineHour(@Param("tableHash") int tableHash,
                                    @Param("onlineHour") String onlineHour);

    void deleteDataBeforeId(@Param("tableHash") int tableHash,
                                    @Param("detailId") Long detailId);

    Long getMaxIdByTime(@Param("tableHash") int tableHash,@Param("timestamp") Long timestamp);

    List<DeviceOnlineHourDetailEntity> getDetailByOnlineHour(@Param("tableHash") int tableHash,
                                                             @Param("onlineHour") String onlineHour,
                                                             @Param("operatorId") Long operatorId,
                                                             @Param("orgIds") List<Long> orgIds,
                                                             @Param("queryProperties") QueryProperties queryProperties);


    void createPartition(@Param("tableHash")int tableHash,@Param("partitionName") String partitionName, @Param("values") String values);


    void deletePartition(@Param("tableHash")int tableHash,@Param("partitionName") String partitionName);

    List<String> getAllPartition(@Param("tableHash")int tableHash,String dbName);
}
