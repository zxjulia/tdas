package com.newland.modules.tdas;

import com.fasterxml.jackson.core.type.TypeReference;
import com.google.gson.Gson;
import com.newland.modules.managementapi.domain.device.model.DeviceUpdateEntity;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDailyDao;
import com.newland.modules.tdas.domain.datacollection.dto.BatteryInfoTerminalDto;
import com.newland.modules.tdas.domain.datacollection.entity.SimCardEntity;
import com.newland.modules.tdas.domain.datacollection.model.BatteryInfo;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.entity.ConvensionsVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.checkerframework.checker.units.qual.A;
import org.fty.web.base.encryption.rsa.RSAUtils;
import org.fty.web.base.util.BeanUtils;
import org.fty.web.base.util.ISOUtils;
import org.fty.web.base.util.JacksonUtil;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.time.LocalDate;
import java.util.List;

@Slf4j
public class TestGson {
    @Autowired
    private StatisticDevDailyDao statisticDevDailyDao;
    public static void main(String[] args) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {

//        List<SimCardEntity> latLngEntity = JacksonUtil.str2Obj("[{\"slotStatus\":\"1\",\"sn\":\"864445040614739\",\"operatorId\":\"46000\",\"imei\":\"89860321245913444513\",\"signalStrength\":\"-98\"},{\"slotStatus\":\"0\",\"sn\":null,\"operatorId\":null,\"imei\":\"89860321245943234424\",\"signalStrength\":null}]", new TypeReference<List<SimCardEntity>>() {});
//        SimCardEntity simCardEntity = latLngEntity.get(0);
//        StringBuffer aa = new StringBuffer("0|1|");
//       System.out.println(aa.substring(0,aa.length()-1));
//        StatusDevice oldObj = new Gson().fromJson("{\"id\":75101,\"oid\":\"938233DFD008C0A6B3E4716F37A15F6625484EC59F9EB3670E262A52D2F3F4AC\",\"devSn\":\"J58700198080\",\"updEpochsecond\":1672985577,\"storageAvailable\":28286976,\"imei\":\"359368091373090\",\"ssid\":\"ssid\",\"deviceManufacturer\":\"C1C3\",\"deviceLockStatus\":\"OFF\",\"batteryAvailable\":\"85\",\"networkType\":0,\"deviceModel\":\"ME51\",\"contactCount\":0,\"swipeCount\":0,\"contactlessCount\":0}",StatusDevice.class);
//        StatusDevice newObj = new Gson().fromJson("{\"id\":75101,\"oid\":\"938233DFD008C0A6B3E4716F37A15F6625484EC59F9EB3670E262A52D2F3F4AC\",\"devSn\":\"J58700198080\",\"updEpochsecond\":1672985577,\"storageAvailable\":28286976,\"imei\":\"359368091373090\",\"ssid\":\"ssid\",\"deviceManufacturer\":\"C1C3\",\"deviceLockStatus\":\"OFF\",\"batteryAvailable\":\"85\",\"networkType\":0,\"deviceModel\":\"ME51\",\"contactCount\":0,\"swipeCount\":0,\"contactlessCount\":0}",StatusDevice.class);
//        log.info("sendManagement,{},{}", new Gson().toJson(oldObj),new Gson().toJson(newObj));
//        if(oldObj ==null||(StringUtils.isNotBlank(oldObj.getHardwareConfig())&&!oldObj.getHardwareConfig().equals(newObj.getHardwareConfig()))){
//          log.info("test");
//        }
//        String text = "";
//        String authCode = "";
//        PublicKey publicKey = RSAUtils.loadPublicKey("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAya08/ymuy6JJl6qrwWsIu6QncfSt7LBavQM1nuDAPg5YO1hQ0EYoLv1JQO5a5NbUbhY8v5to6/QrkTElIqE5O27pgHzI0BJ3fmTgbqBlKLJKBZ8SU78QegXjdHW0cjGtKRs2WQoV3zY4vZKGlOX6fccadONHLKXuCnkV0V2hXh1mlSEHMMqfrzPZdCiV/Mo+5psOD9myg+gb+Ho6SO4yebPsDPMcWZaIgbKlHT5JIdneMkHfySkI+qFRtO93QaH4rna1URiVIhItm6QU8x/XajB96NmUzGYD0bA3nLvztredu2t0ymvYb7G9YLTasqENe8H3NYt9hQD+g7KlL10xIwIDAQAB");
//        boolean pass = RSAUtils.verify(publicKey, RSAUtils.SIGNATURE_ALGORITHM_SHA1WITHRSA, text.getBytes(),
//                ISOUtils.hex2byte(authCode.toUpperCase()));
//        System.out.println(pass);
//        LocalDate endDateTime = DateUtils.converToLocalDate("20231212");
//        LocalDate beginDateTime = DateUtils.daysDelta(endDateTime,1-7);
//        for(int i =0 ;i < 7; i++){
//            LocalDate summary = DateUtils.daysDelta(beginDateTime,i);
//            String beginDate = DateUtils.format(summary);
//            ConvensionsVo convensionsVo = new ConvensionsVo();
//            convensionsVo.setSummaryDate(beginDate);
//            convensionsVo.setDeviceUpTime(0L);
//            convensionsVo.setDeviceUsageCount(0L);
//            System.out.println(beginDate);
//        }
//        DateUtils.dayslist("20231205","20240101");

        String batteryInfo = "{\"adapterDetectState\":\"detecting\"}";

        BatteryInfoTerminalDto batteryInfoTerminalDto = new Gson().fromJson(batteryInfo,BatteryInfoTerminalDto.class);
//        BatteryInfoTerminalDto batteryInfoTerminalDto = new BatteryInfoTerminalDto();
//        batteryInfoTerminalDto.setAdapterDetectState("detecting");
        System.out.println(batteryInfoTerminalDto.getAdapterDetectState());

        BatteryInfo batteryInfo1 = new BatteryInfo();
        BeanUtils.copyProperties(batteryInfoTerminalDto,batteryInfo1);
        System.out.println(batteryInfo1.getAdapterDetectState());
    }
    //@Test
    //public void testSchedule(){
    //    statisticDevDailyDao.insertStatisticDevDailyBatch("20231012", 1);
    //}

}
