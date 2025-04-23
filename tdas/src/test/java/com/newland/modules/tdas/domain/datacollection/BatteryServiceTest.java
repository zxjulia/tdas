package com.newland.modules.tdas.domain.datacollection;

import com.newland.modules.tdas.domain.datacollection.service.BatteryInfoService;
import com.newland.modules.tdas.domain.datacollection.service.StatusDeviceService;
import com.newland.modules.tdas.domain.datacollection.vo.BatterySummaryReasonVo;
import com.newland.modules.tdas.properties.ExceptionType;
import com.newland.modules.tdas.properties.TdasProperties;
import com.newland.modules.tdasapi.dto.BatteryInfoDto;
import com.newland.modules.tdasapi.dto.BatterySyncDto;
import com.newland.modules.tdasapi.entity.BatteryExceptionVo;
import com.newland.modules.tdasapi.entity.PieDataVo;
import com.newland.modules.tdasapi.entity.TypicalDataVo;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
public class BatteryServiceTest {

    @Autowired
    private BatteryInfoService batteryInfoService;

    @Autowired
    private TdasProperties tdasProperties;
    @Test
    public void summaryWarnedCount(){
        List<PieDataVo> list = batteryInfoService.summaryBatteryInfoByWarned(new BatteryInfoDto());
        System.out.println(list);
    }

    @Test
    public void summaryHealthCount(){
        TypicalDataVo typicalDataVo = batteryInfoService.summaryBatteryInfoByHealthStatus(new BatteryInfoDto());
        System.out.println(typicalDataVo);
    }

    @Test
    public void summaryReasonCount(){
        BatteryInfoDto batteryInfoDto = new BatteryInfoDto();
        batteryInfoDto.setDeviceModel("N910 Pro");
        List<PieDataVo> typicalDataVo = batteryInfoService.summaryBatteryInfoByReason(batteryInfoDto);
        System.out.println(typicalDataVo);
    }

    @Test
    public void initHealth(){
        batteryInfoService.initHealth("938233DFD008C0A6B3E4716F37A15F6625484EC59F9EB3670E262A52D2F3F4AC","J58700198080");
    }


    @Test
    public void testCode(){
        List<ExceptionType> exceptionTypeList = tdasProperties.getExceptionList();
        List<BatterySummaryReasonVo> list = new ArrayList<>();
        BatterySummaryReasonVo batterySummaryReasonVo2 = new BatterySummaryReasonVo();
        batterySummaryReasonVo2.setNum(31L);
        batterySummaryReasonVo2.setRedYellowReason(100019L);
        list.add(batterySummaryReasonVo2);
        List<PieDataVo> pieDataVoList = new ArrayList<>();
        List<Long> dataList = new ArrayList<>();
        for(int i =0;i < exceptionTypeList.size();i++){
            dataList.add(0L);
        }
        list.forEach(batterySummaryReasonVo -> {
            for(int i =0;i < exceptionTypeList.size();i++){
                ExceptionType exceptionType = exceptionTypeList.get(i);
                if(exceptionType.getValue().indexOf(String.valueOf(batterySummaryReasonVo.getRedYellowReason())) >= 0){
                    Long data = dataList.get(i);
                    if(batterySummaryReasonVo.getNum() != null) {
                        data += batterySummaryReasonVo.getNum();
                    }
                    dataList.set(i,data);
                    break;
                }
            }

        });
        for(int i = 0; i < exceptionTypeList.size(); i++){
            ExceptionType exceptionType= exceptionTypeList.get(i);
            Long data = dataList.get(i);
            PieDataVo pieDataVo = new PieDataVo();
            pieDataVo.setValue(data);
            pieDataVo.setName(exceptionType.getCode());
            pieDataVoList.add(pieDataVo);
        }
        System.out.println(pieDataVoList);
    }


    @Test
    public void findBatteryGeo(){
        BatteryInfoDto batteryInfoDto = new BatteryInfoDto();

        List<BatteryExceptionVo> list = batteryInfoService.findBatteryGeo(batteryInfoDto);
        System.out.println(list);
    }

    @Test
    public void syncBattery(){
        String oid = "1BD291A39C39517B1E970C2CD0A98FBE1B61D899876881B1A1BEA5B3F6D0F33B";
        String devSn = "N67C10000162";
        BatterySyncDto batterySyncDto = new BatterySyncDto();
        batterySyncDto.setBatterySn("333");
        batterySyncDto.setBatteryReplaceDate(Instant.now().getEpochSecond());

        batteryInfoService.syncInfo(oid,devSn,batterySyncDto);
    }

}
