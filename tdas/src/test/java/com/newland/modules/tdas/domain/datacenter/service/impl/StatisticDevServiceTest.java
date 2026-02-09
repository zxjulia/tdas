package com.newland.modules.tdas.domain.datacenter.service.impl;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDao;
import com.newland.modules.tdas.domain.datacenter.model.StatisticDev;
import com.newland.modules.tdas.domain.datacenter.service.DeviceOnlineHourDetailService;
import com.newland.modules.tdas.domain.datacollection.dao.StatusDeviceDao;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdas.feign.terminal.RemoteEstateDeviceApi;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.dto.DeviceInfoDto;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.distributed.DistributedLockHandler;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class StatisticDevServiceTest {

    @Mock
    private DistributedLockHandler distributedLockHandler;

    @Mock
    private StatisticDevDao statisticDevDao;

    @Mock
    private RemoteEstateDeviceApi remoteEstateDeviceApi;

    @Mock
    private StatusDeviceDao statusDeviceDao;

    @Mock
    private DeviceOnlineHourDetailService deviceOnlineHourDetailService;

    @InjectMocks
    private StatisticDevServiceImpl statisticDevService;  // 改为 StatisticDevService

    private String oid;
    private DeviceInfoDto deviceInfoDto;
    private String devSn;

    @Before
    public void setUp() {
        oid = "testOid123";
        devSn = "DEV1234567890";
        deviceInfoDto = new DeviceInfoDto();
        deviceInfoDto.setDevSn(devSn);
    }

    @Test
    public void testSyncDeviceInfo_ShouldReturnEarly_WhenLockAcquisitionFails() {
        try (MockedStatic<DatabaseTableSplit> mockedTableSplit = mockStatic(DatabaseTableSplit.class);
             MockedStatic<DateUtils> mockedDateUtils = mockStatic(DateUtils.class)) {

            // Given
            mockedTableSplit.when(() -> DatabaseTableSplit.getTableIndex(oid)).thenReturn(1);
            mockedDateUtils.when(() -> DateUtils.zeroZoneDate()).thenReturn("2023-10-01");

            String lockKey = Const.DISTRIBUTED_LOCK_HEAD + oid + devSn;

            when(distributedLockHandler.tryLock(lockKey, Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME))
                .thenReturn(false);

            // When
            statisticDevService.syncDeviceInfo(oid, deviceInfoDto);

            // Then
            verify(distributedLockHandler).tryLock(lockKey, Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME);
            verifyNoMoreInteractions(
                statisticDevDao, remoteEstateDeviceApi, statusDeviceDao, deviceOnlineHourDetailService
            );
            verify(distributedLockHandler, never()).freeLock(anyString());
        }
    }

    @Test
    public void testSyncDeviceInfo_ShouldCreateNewRecord_WhenNoHistoryRecord() {
        try (MockedStatic<DatabaseTableSplit> mockedTableSplit = mockStatic(DatabaseTableSplit.class);
             MockedStatic<DateUtils> mockedDateUtils = mockStatic(DateUtils.class)) {

            // Given
            String collectDate = "20260130";
            int tableHash = 1;
            List<String> dayList = DateUtils.dayslist(collectDate, 2);

            mockedTableSplit.when(() -> DatabaseTableSplit.getTableIndex(oid)).thenReturn(tableHash);
            mockedDateUtils.when(() -> DateUtils.zeroZoneDate()).thenReturn(collectDate);
//            mockedDateUtils.when(() -> DateUtils.dayslist(collectDate, 2)).thenReturn(dayList);

            String lockKey = Const.DISTRIBUTED_LOCK_HEAD + oid + devSn;

            when(distributedLockHandler.tryLock(lockKey, Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME))
                .thenReturn(true);

            when(statisticDevDao.findStatisticDevByDevSn(tableHash, oid, devSn, dayList)).thenReturn(null);

            DeviceBindEntity bindInfo = new DeviceBindEntity();
            bindInfo.setOrgId(1001L);
            bindInfo.setMerchantId(2001L);
            bindInfo.setOs("Android");
            bindInfo.setModelCode("MODEL-001");

            when(remoteEstateDeviceApi.getDeviceBindInfo(devSn, oid)).thenReturn(bindInfo);

            when(statusDeviceDao.findDeviceStatus(devSn, oid)).thenReturn(null);

            // When
            statisticDevService.syncDeviceInfo(oid, deviceInfoDto);

            // Then
            verify(distributedLockHandler).freeLock(lockKey);
            verify(statisticDevDao).saveStatisticDev(eq(tableHash), any(StatisticDev.class));
            verify(statusDeviceDao).insert(any(StatusDevice.class));
            verify(deviceOnlineHourDetailService).saveOnlineHourDetail(eq(bindInfo), eq(oid), isNull());
        }
    }

    @Test
    public void testSyncDeviceInfo_ShouldInheritFromLastRecord_WhenHistoryRecordExists() {
        try (MockedStatic<DatabaseTableSplit> mockedTableSplit = mockStatic(DatabaseTableSplit.class);
             MockedStatic<DateUtils> mockedDateUtils = mockStatic(DateUtils.class)) {

            // Given
            String collectDate = "20231002";
            int tableHash = 1;
            List<String> dayList = DateUtils.dayslist(collectDate, 2);

            mockedTableSplit.when(() -> DatabaseTableSplit.getTableIndex(oid)).thenReturn(tableHash);
            mockedDateUtils.when(() -> DateUtils.zeroZoneDate()).thenReturn(collectDate);
            mockedDateUtils.when(() -> DateUtils.dayslist(collectDate, 2)).thenReturn(dayList);

            String lockKey = Const.DISTRIBUTED_LOCK_HEAD + oid + devSn;

            when(distributedLockHandler.tryLock(lockKey, Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME))
                .thenReturn(true);

            StatisticDev lastRecord = new StatisticDev();
            lastRecord.setCollectionDate("20231001");
            lastRecord.setContactCountLast(100L);
            lastRecord.setContactlessCountLast(50L);
            lastRecord.setPrintCountLast(30L);
            lastRecord.setPrintMetersCountLast(20L);
            lastRecord.setSwipCountLast(10L);
            lastRecord.setDeviceUpTimeHistory(3600L);

            when(statisticDevDao.findStatisticDevByDevSn(tableHash, oid, devSn, dayList)).thenReturn(lastRecord);

            DeviceBindEntity bindInfo = new DeviceBindEntity();
            bindInfo.setOrgId(1001L);
            bindInfo.setMerchantId(2001L);
            bindInfo.setOs("Android");
            bindInfo.setModelCode("MODEL-001");

            when(remoteEstateDeviceApi.getDeviceBindInfo(devSn, oid)).thenReturn(bindInfo);

            StatusDevice existingStatus = new StatusDevice();
            existingStatus.setUpdEpochsecond(1696204800L);

            when(statusDeviceDao.findDeviceStatus(devSn, oid)).thenReturn(existingStatus);

            // When
            statisticDevService.syncDeviceInfo(oid, deviceInfoDto);

            // Then
            verify(statisticDevDao).saveStatisticDev(eq(tableHash), argThat(statisticDev ->
                statisticDev.getContactCountFirst() == 100 &&
                    statisticDev.getContactCountLast() == 100
            ));
            verify(statusDeviceDao).updateUpdEpochsecond(anyLong(), eq(devSn), eq(oid));
            verify(deviceOnlineHourDetailService).saveOnlineHourDetail(eq(bindInfo), eq(oid), eq(1696204800L));
        }
    }

    @Test
    public void testSyncDeviceInfo_ShouldLogError_WhenDeviceBindInfoIsNull() {
        try (MockedStatic<DatabaseTableSplit> mockedTableSplit = mockStatic(DatabaseTableSplit.class);
             MockedStatic<DateUtils> mockedDateUtils = mockStatic(DateUtils.class)) {

            // Given
            String collectDate = "20231001";
            int tableHash = 1;
            List<String> dayList = DateUtils.dayslist(collectDate, 2);

            mockedTableSplit.when(() -> DatabaseTableSplit.getTableIndex(oid)).thenReturn(tableHash);
            mockedDateUtils.when(() -> DateUtils.zeroZoneDate()).thenReturn(collectDate);
            mockedDateUtils.when(() -> DateUtils.dayslist(collectDate, 2)).thenReturn(dayList);

            when(distributedLockHandler.tryLock(anyString(), anyLong(), anyLong())).thenReturn(true);
            when(statisticDevDao.findStatisticDevByDevSn(tableHash, oid, devSn, dayList)).thenReturn(null);
            when(remoteEstateDeviceApi.getDeviceBindInfo(devSn, oid)).thenReturn(null);

            // When
            statisticDevService.syncDeviceInfo(oid, deviceInfoDto);

            // Then
            verify(statisticDevDao, never()).saveStatisticDev(anyInt(), any());
            verify(distributedLockHandler).freeLock(anyString());
        }
    }

    @Test
    public void testSyncDeviceInfo_ShouldHandleException_WhenRemoteApiFails() {
        try (MockedStatic<DatabaseTableSplit> mockedTableSplit = mockStatic(DatabaseTableSplit.class);
             MockedStatic<DateUtils> mockedDateUtils = mockStatic(DateUtils.class)) {

            // Given
            String collectDate = "20231001";
            int tableHash = 1;
            List<String> dayList = DateUtils.dayslist(collectDate, 2);

            mockedTableSplit.when(() -> DatabaseTableSplit.getTableIndex(oid)).thenReturn(tableHash);
            mockedDateUtils.when(() -> DateUtils.zeroZoneDate()).thenReturn(collectDate);
            mockedDateUtils.when(() -> DateUtils.dayslist(collectDate, 2)).thenReturn(dayList);

            when(distributedLockHandler.tryLock(anyString(), anyLong(), anyLong())).thenReturn(true);
            when(statisticDevDao.findStatisticDevByDevSn(tableHash, oid, devSn, dayList)).thenReturn(null);
            when(remoteEstateDeviceApi.getDeviceBindInfo(devSn, oid))
                .thenThrow(new RuntimeException("Network error"));

            // When
            statisticDevService.syncDeviceInfo(oid, deviceInfoDto);

            // Then
            verify(statisticDevDao, never()).saveStatisticDev(anyInt(), any());
            verify(distributedLockHandler).freeLock(anyString());
        }
    }

    @Test
    public void testSyncDeviceInfo_ShouldUseDefaultValues_WhenFieldsAreNull() {
        try (MockedStatic<DatabaseTableSplit> mockedTableSplit = mockStatic(DatabaseTableSplit.class);
             MockedStatic<DateUtils> mockedDateUtils = mockStatic(DateUtils.class)) {

            // Given
            String collectDate = "20231001";
            int tableHash = 1;
            List<String> dayList = DateUtils.dayslist(collectDate, 2);

            mockedTableSplit.when(() -> DatabaseTableSplit.getTableIndex(oid)).thenReturn(tableHash);
            mockedDateUtils.when(() -> DateUtils.zeroZoneDate()).thenReturn(collectDate);
            mockedDateUtils.when(() -> DateUtils.dayslist(collectDate, 2)).thenReturn(dayList);

            when(distributedLockHandler.tryLock(anyString(), anyLong(), anyLong())).thenReturn(true);
            when(statisticDevDao.findStatisticDevByDevSn(tableHash, oid, devSn, dayList)).thenReturn(null);

            DeviceBindEntity bindInfo = new DeviceBindEntity();
            bindInfo.setOrgId(1001L);
            bindInfo.setMerchantId(null);
            bindInfo.setOs(null);
            bindInfo.setModelCode(null);

            when(remoteEstateDeviceApi.getDeviceBindInfo(devSn, oid)).thenReturn(bindInfo);
            when(statusDeviceDao.findDeviceStatus(devSn, oid)).thenReturn(null);

            // When
            statisticDevService.syncDeviceInfo(oid, deviceInfoDto);

            // Then
            verify(statisticDevDao).saveStatisticDev(eq(tableHash), argThat(statisticDev ->
                statisticDev.getMerchantId() == -1L &&
                    statisticDev.getOs() == null &&
                    statisticDev.getModelCode() == null
            ));
        }
    }

    @Test
    public void testSyncDeviceInfo_ShouldSkip_WhenTodayRecordAlreadyExists() {
        try (MockedStatic<DatabaseTableSplit> mockedTableSplit = mockStatic(DatabaseTableSplit.class);
             MockedStatic<DateUtils> mockedDateUtils = mockStatic(DateUtils.class)) {

            // Given
            String collectDate = "20231001";
            int tableHash = 1;
            List<String> dayList = DateUtils.dayslist(collectDate, 2);

            mockedTableSplit.when(() -> DatabaseTableSplit.getTableIndex(oid)).thenReturn(tableHash);
            mockedDateUtils.when(() -> DateUtils.zeroZoneDate()).thenReturn(collectDate);
            mockedDateUtils.when(() -> DateUtils.dayslist(collectDate, 2)).thenReturn(dayList);

            when(distributedLockHandler.tryLock(anyString(), anyLong(), anyLong())).thenReturn(true);

            StatisticDev todayRecord = new StatisticDev();
            todayRecord.setCollectionDate(collectDate);

            when(statisticDevDao.findStatisticDevByDevSn(tableHash, oid, devSn, dayList)).thenReturn(todayRecord);

            // When
            statisticDevService.syncDeviceInfo(oid, deviceInfoDto);

            // Then
            verify(statisticDevDao, never()).saveStatisticDev(anyInt(), any());
            verify(remoteEstateDeviceApi, never()).getDeviceBindInfo(anyString(), anyString());
            verify(distributedLockHandler).freeLock(anyString());
        }
    }

    @Test
    public void testSyncDeviceInfo_ShouldUpdateExistingStatusDevice() {
        try (MockedStatic<DatabaseTableSplit> mockedTableSplit = mockStatic(DatabaseTableSplit.class);
             MockedStatic<DateUtils> mockedDateUtils = mockStatic(DateUtils.class)) {

            // Given
            String collectDate = "20231001";
            int tableHash = 1;
            List<String> dayList = DateUtils.dayslist(collectDate, 2);

            mockedTableSplit.when(() -> DatabaseTableSplit.getTableIndex(oid)).thenReturn(tableHash);
            mockedDateUtils.when(() -> DateUtils.zeroZoneDate()).thenReturn(collectDate);
            mockedDateUtils.when(() -> DateUtils.dayslist(collectDate, 2)).thenReturn(dayList);

            when(distributedLockHandler.tryLock(anyString(), anyLong(), anyLong())).thenReturn(true);
            when(statisticDevDao.findStatisticDevByDevSn(tableHash, oid, devSn, dayList)).thenReturn(null);

            DeviceBindEntity bindInfo = new DeviceBindEntity();
            bindInfo.setOrgId(1001L);
            bindInfo.setMerchantId(2001L);
            bindInfo.setOs("Android");
            bindInfo.setModelCode("MODEL-001");

            when(remoteEstateDeviceApi.getDeviceBindInfo(devSn, oid)).thenReturn(bindInfo);

            StatusDevice existingStatus = new StatusDevice();
            existingStatus.setUpdEpochsecond(1696204800L);

            when(statusDeviceDao.findDeviceStatus(devSn, oid)).thenReturn(existingStatus);

            // When
            statisticDevService.syncDeviceInfo(oid, deviceInfoDto);

            // Then
            verify(statusDeviceDao).updateUpdEpochsecond(anyLong(), eq(devSn), eq(oid));
            verify(statusDeviceDao, never()).insert(any(StatusDevice.class));
        }
    }
}