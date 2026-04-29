package com.newland.modules.tdas;

import com.fasterxml.jackson.core.type.TypeReference;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;
import com.newland.modules.tdas.domain.datacollection.service.LocalDBV3Service;
import com.newland.modules.tdas.domain.datacollection.service.MapSdkUsageStatsService;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.util.JacksonUtil;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import com.newland.modules.tdas.domain.datacollection.entity.Item;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.LinkedList;
import java.util.List;

/**
 * MapSdkStatsTest 类描述
 *
 * @author linbin
 * @date 2026/4/2 9:30
 * @since 1.0
 */
@SpringBootTest
@RunWith(SpringRunner.class)
public class MapSdkStatsTest {

    @Autowired
    private MapSdkUsageStatsService mapSdkUsageStatsService;

    @Test
    public void mapSdkTest() throws UnsupportedEncodingException {


//        String data = "UEsDBBQACAgIAG6IglwAAAAAAAAAAAAAAAAkAAAAY2ExMDljMzctNWM0ZC00ZGVjLTlkNWUtYmJk%0ANTY4ODUzY2U5vVpbc6M6En7fX7Hl1yUuSdx5wxhPXOMYH4OTnZ1JURiUhBoMLsDJSc3kv29LYBvf%0AM0PmJBUntFpft%2FoidYv86GRx1DE6kmn3TVnv9aR%2B3%2BpjeYBMicgqkXVNlrEimzpSLCzr9qAvo4Gp%0AIdnWBxZWB4RIUo8oHaFTpIAzHlg9hIgkKrIMtNUyyYLIixcUxggiCpIQwSoSiQ6jWf7YjehzHMLo%0A1x%2BduKSL7%2FQVOOdBWdL81Q%2BWsV%2B8Fj%2FDJCiKn2niz5%2Biny9PwOgncVECxHOQrBg2FoggCpIgC4qg%0ACpqgCxgJGAuYCFgEvhJUKMpgsTymBwwVwSPApKskeRPerclzlpR%2BFD88%2BDTPf9I0mCe0qdOfkguD%0APhtPV0EZZ%2Bk%2FKDmnBdg9SEP6Dy8Z5vxZiU80SMon%2F0Px%2B%2FatPXIm9tS%2Fcfr2B4G6njM1P9kMcjay%0A%2FeF44DSQf3zrPLzc0ryAuPjWMb510N9o%2FSXNEUYi%2FtYRvnWS%2BIGytFzz4H%2BzDz60CNLVMGpMfpA2%0A9HFQT%2BnFLzEIeGuxkMnMvfb7Q9dyxmPb8uy%2Bbzmzsec2VoPawv8hbNe2ZtOh98X3zBtw7679AbBc%0AFZX9WlpoOhx7ED2uZ3qzd%2BuuXQzKoWX73vDG%2Fp8zbkblf7QWsCPT80fjT7umSIKS24EoXUSQqIlV%0A7KWPnIqx3pWwpGr6BTO9b0WuNbXtMV%2BYM%2FMaiigsiFvgX5vT%2Fp05tVk0DYbNJcJJp2EZDzCBzNLg%0Ah30T9j3gXxizT4SrJyQyOmQgZpQWCo1t786ZfvaHk1upuavopIsVrSviLqC0wHc807%2B1p%2B7QGfu3%0AeNelUeXRsS6jz76JyUTlPi1W8%2Bcq5BF%2Frh76Yhd1kdbOve7wxrfABQ09voIigBZzIZqigO2RIusK%0AxFIlvkiy0t3NQ%2BHkHF07Nee%2Bhdq90cz2HMe7Pkxfp5X374aD4RHM8QcElPdl8u5j6pLX6mPKvDWH%0AI7M32sFFSJc1RdZkpY2BTQ82xy9HTsAgCpZwsPdpScPSegryx%2B1Zd1UdcjsszOvV6CqNaM5K1kMm%0Ab61mtXepqgz7F9aq2KkrCfM5iBNWQFQ8dS7Ug1yROH1kQKN4EbNEUsl2fBCEZZa%2FgjJ5uVEXDCJf%0AYXyF1SbUNS9WjglxljTnRaGVrdKyimRRb3JM8ixahYylv141kaUd%2BL9WQRKXrxV%2Bc2AKckf0mSYw%0ABIK3A25VbIxHWBMZGmy4ZEdqI7HEJh1KlfghptHWBZXAsDbWDS2fMlaMMGHha5hQvjAgSEB4gKDo%0AVUCjbUHDWKtybkoLmj9TfIxIjhHFHeJGaealp%2FjxyaOLZdONNXecggZpkEw31TGzj4xlTUUa5hzF%0Aetp6SmFlaRmnK%2BqkSZzyCZw8BvPmbkLpsuZMspcTYhfB3%2F244Jait1lSU9MNgBvmlKb9eAGiHmIm%0AWWEMWUo%2FU3DlMglCOl4t6nkZTLNWeb4OTYLQmgzgJSThegRWxUaWOV%2B3lWVJP3tJ%2BZK35Cpp%2BjQJ%0AXuu1LTeBZ0I%2BPkEr8ZQlVZ2pK9CoVXEMXGwicI2yF7rRRkE7Y7PlcjumsbGcrkNmE6CH1EmQBwsu%0AUZUFTRTgEOO%2FCP8LfrGgxlAvCBfGuao5jaxmRO54HAbvgjwFyU5aWxhIX2gC%2FoQ0Knh5jnldzoe4%0AN26yiNbhVnDnTZgN3OCZ2rwvieplFTRc5ZChzaUWbN%2FYpjTgXiF8Vdf0m5pUhAfYQfkuscq5MBVI%0Aq4IeOAX2Jl3hs2G0H7wW9TJY12vn%2BdaW4HYJzMVWourwgaATJ0ggIu%2FBwTuXGKqKoQoy5k8iKlvC%0AOHvhNElSVZbzL5VVm%2FmwVeVKRMIV0QVVAXwNThImB8QTroEqwROUCECVQK6w4WYBrWGyx83igCvN%0AubmStfDhQcJvVeAIfCqEDGHLBjDEKaeHOPgrD47TIVWN70RVq7rKGXi8rIVz1LQ%2B%2F2KH9N6auQZn%0AVXkDujrWyBUhcLgZ0kdKOlgGaWOjuqdwZtb1sSYSK%2FLZ26UL8BPnzp72Zp4HhfZkarvuURmi2kKE%0AZd7YU9N3Jvb4KDiS2hZ5nu33plWzvQcut4CeuT2mNMCzLuQAWm2jNusmWDMH8eKNwOrHzNIW3r0b%0ATg5x2wRLU%2BsjUd6mWOcXDUes0BryZggl%2BhH76qRNTNcN%2F2zCtxX%2Fesji8EtTcUlXVbVNc7EnwnP6%0AZlMAbNlym9uSGt6priv8mWc1tee9hSrhNjvX7gKau7ohi3CufJjyu7t6BaJg1Ep5vi%2BeS3%2BMWt1V%0AOdYJXHbBAS0cb1dYvfOVEzY1VSViU1GtOR5gyvrEZgVWEX3nE1gfFWaLRX1DEoag0uZkR%2FxGojmV%0ANKZ%2BmrhHZ73dv91z8mIR5K9H5GP8XgXkAwXUywrIoMA5y6vvtPyweZ3TArC6DLHM8d7tUFJXxleK%0AyDulkC8q1IyAGOLc0CJDnRt4Xt8LbbjVJjcmxjw05MAQHwwdG2G0z61pR7Flho3EfW6xiS0phq5A%0A%2B29Q3ZjLhiLtc%2BuowS1SQ1KNEFgl44EYSnCgidLgphK0S4YUGcqcqa6Qg1XKzVUCq2QgZGDNUEAT%0AdMDdXKVEDAmsIRqKbpDIiPCBJmqDmwQGokYgsS2Hzg16sEpVPY0dKpdu4C7ERs90bX5RNnT2wyOM%0AWY%2BjE10lOmZ%2BSbgOsixrLH8WIXuSeNO5SMMq8c5pIh9ocl%2B93gyWS%2F5ucxl%2Bf2QvT2BikEZ5Fkfs%0AHReoChPZVjKEP4u9t6DmBDbv%2F%2Fre1BwMhjsHBEKa%2Fm7DdDq7ZmGw02Owmnz%2BWLiIypPxiLoYFD57%0AGF9EXt9GW7vv0c5WaReiowk7NnePyG5b4D3AA5f%2FAvY9Q2%2BED%2Bzn3ZS%2BJIDZXWbFctldlIuiGyYx%0ATctuqvNXHedCauaye9kjrYzW5kX5yWAViYil95%2FW745WiRDpfBZcxD0VrzJSMGmXYCcCVlTIWSP%2F%0AfsyKXaXbGnsP03Nu3I8O1ogusm5ByzJOHyEZ%2BD9x%2FEa0SvL5HeUd0XrCRWcby1%2BA3bMlZm%2FC2ibY%0AHqZbm9EDwD7Y9dfQz%2FgqXZZd5hvurd9zkHy%2BP%2Fp9%2F7T534lL%2FmmLvZ8%2Fv%2BmXunYIV0WZLcDk92%2F%2F%0A%2Bj9QSwcIZR5K7hoJAACoJQAAUEsBAhQAFAAICAgAboiCXGUeSu4aCQAAqCUAACQAAAAAAAAAAAAA%0AAAAAAAAAAGNhMTA5YzM3LTVjNGQtNGRlYy05ZDVlLWJiZDU2ODg1M2NlOVBLBQYAAAAAAQABAFIA%0AAABsCQAAAAA%3D%0A";
//
//        data = data.replaceAll("\n","");
//        data = URLDecoder.decode(data, "utf-8");
//
//
//        String content = Const.readContentFromZip.apply(data);
//        System.out.println(content);
//        DataObj dataObj = JacksonUtil.str2Obj(content, new TypeReference<DataObj>() {
//        });
//        String parameterJson = "{\"summary\":[{\"sdk\":\"Qualcomm\",\"successCount\":1200,\"failCount\":300},{\"sdk\":\"GMS\",\"successCount\":256,\"failCount\":18},{\"sdk\":\"Baidu\",\"successCount\":800,\"failCount\":200}],\"dailyStats\":[{\"date\":\"20260412\",\"stats\":[{\"sdk\":\"SkyHook\",\"successCount\":1200,\"failCount\":300},{\"sdk\":\"GMS\",\"successCount\":256,\"failCount\":18}]},{\"date\":\"20260413\",\"stats\":[{\"sdk\":\"GMS\",\"successCount\":120,\"failCount\":30}]}]}";
        String parameterJson = "{\"dailyStats\":[{\"date\":\"20260501\",\"stats\":[{\"sdk\":\"Qualcomm\",\"successCount\":21,\"failCount\":3}]},{\"date\":\"20260502\",\"stats\":[{\"sdk\":\"Qualcomm\",\"successCount\":12,\"failCount\":12}]}]}";

        DataObj dataObj = new DataObj();
        Item item = new Item();
        item.setItemkey("LOCATION_COUNTS");
        item.setValue(parameterJson);
        List<Item> devices = new LinkedList<>();
        devices.add(item);

        dataObj.setDevices(devices);
        dataObj.setSn("VB80P00001");
        dataObj.setOid("2222");
//        System.out.println(content);
//        if (dataObj == null) {
//            System.out.println("上送数据转换失败:"+StringUtils.defaultString(content));
//            return;
//        }
        DeviceBindEntity deviceBindEntity = new DeviceBindEntity();
        deviceBindEntity.setOrgId(11l);
        deviceBindEntity.setMerchantId(22l);
        deviceBindEntity.setModelCode("33");
        mapSdkUsageStatsService.saveMapSdkUsage(dataObj,dataObj.getSn(),dataObj.getOid(),deviceBindEntity);
    }
}
