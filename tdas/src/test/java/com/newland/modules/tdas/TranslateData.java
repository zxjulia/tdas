package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.utils.FileUtils;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws IOException {
//        String data = FileUtils.getTxtString("tdas/src/test/java/com/newland/modules/tdas/Data.txt");


        String data = "UEsDBBQACAgIAEV4QlwAAAAAAAAAAAAAAAAkAAAAZjkwMWZlNDQtYzc0ZC00NGE2LThiYjktODJi%0ANDUzZWI3OTY0tVltd6LIEv5%2Bf8Uev96R0807fEPACRsFr2AyuZs5HMTW4Q6C4cWMMzv%2F%2FVYDRoiu%0AyRx2k%2BiJ1cVT1VXVVdXlj0EarQbqYMzJpoYV0UAcL4rS2FAMLJuyzBsGQoY24nVtJPAmVhRkSgrP%0AG4pscjLmNVPBuqzIgw%2BDPAEce6wLCCFOlmUMtHIXp8HKi7YE1ljEigjesAAvBKtptmFWZB%2BFsPrH%0Aj0FUkO1XcgBOw7wzJ87MnPtTxzCBcx%2FEJYWgTxWAlhfBdncJEpbyYAOsSRnHPz%2B0QV3PmWsfTQq5%0AmJi%2BZY%2BdFvKPx8H6%2BY5keZQmjwP1cYC%2BIRF1fh4HHx4HcbQmdD9HHvY3%2BlYtbYOktFbHBfjBwgvd%0ADppHtN89g58%2FDn722Mls4d74huXqjm2bumcavu4sbM9tbUeU5L4CrqBzfdxg6ou55T34njYFD3dd%0AAIBFmdcm7GmjuWV7EECup3mLtu5sD1CIS0s3fc%2Bamv917HZg%2FruPuSea50%2Fsj11TxEFR2YEVGcRy%0AAovr8Es2FRVjheGxKCOln5maHbn63DTtamPOwmtbC%2FMSL3MiL%2FVx%2BYPrj%2B99y2gH6DpcswEvrPi%2B%0AsWT6I8fx%2FDtz7lqO3RJxhzjGnrAMwtIQITAj6uP7Rhbs41ySnv3GMYLAIJ4RBd%2Be9BejzWYX5Ewr%0AsswIIsMjRsI95Nxoc%2BNeA0kdr2iY%2FdjHSC%2BokDzGVjuiwfgyFvAYswgjGV70l6W%2F4%2BoHY%2FqOcP0J%0AcZSOOMo9HvdQyDa9e2d%2B61uzO76lDVZYBk4PIyCGRX2KimGOtcXEA3914mEKcnugjjTXHGn27YUQ%0AsCf6aIgwBDO86F%2Bfg%2Bl42lGEf4e7%2BWdVpx9bEdCtX8VFlYDycrmv83NdD%2BsPdzyDGCT1y0X6Akr0%0AFHJ2JyTTPRRlEuR9zpQ19XWITN9tWxK6FhGJkFqhzAuygCUFiX%2F2kAK502rDi0jgWSQhjDnIPn92%0APuNrWQ8p79tOS9gf4DBAiypnvJJcuSndkSwo0qzpT3jYsygokgiMsO%2Fas9EmCWK3yEiyKb5UbENF%0AqpfitHBPpbkuRXndJ10yI8TBh7%2FUCPOXMGm5%2F9zDKE0hmzj67XnNd67mkLegR5OF6UGJufm7ge%2Bt%0AsXUB0%2B4Becx33sOs3Z5cqxRvhlvTN2t3mjXRRpM2rsIrHMtJkngth75XgAfpaNJW%2BtR%2F9%2FGe5kEf%0A%2BHCh3w9Wwa4gmUEKEhb6lyDbnDr7YR3jHRYarfVqkmbbID7n8I461sdEEhWFp5mj4lwGBTAetH0Q%0AxcEyrpFwk0abxUqLKNlQoEm0jWgORqflGxLEzdFsTmaz4FTHG64uelomRX2iZEFss8yydFWGlMc4%0AboPleLbN8p8yiKPi0DrjzcIc5E7InsRdddw6A9gTONUUixfErlqt88216XDPitYRWZ0sWosLm%2B1P%0ASfElXTXCwkMYk2pfQMBIAdIavDyqoSan%2Bxhl%2FlJZaE5yku0JvkRkLxG5DvFF7YoUbb54ZLtru6ZZ%0AihLQAHImgETg9iR8WciP3CdCmhRRUhIniaPkxGeDVTM3JoSGDK5I4CgaS%2BAoM6FxcrRDnD7%2FhR7b%0A4JsR5ZXxyF16dFLyAu2GGSGJEW1BiXVEdYK6QItCQm4JOHcXByGxy23zIK24epll7QCkNIAu4JC1%0AybussoGeprGRPiddan0mDBIHh5eF49Ym6TN5EaB01xa73WkNV5pm5Bga7TDMyEpvB0dDuw%2ByBDid%0A5ER6IDGYD8I4T0%2FUatvTdHU0Y16ZaUY1c4M9OVmf%2BiUnYZnB4WjLf7mtcvABEk51CMvsiFfmxAgO%0Axzja19aDT9AHSyeCnT43HIdKybMd1eTOpq51WW9mW2fsVS065EUNiuXZ5b5Psn3p%2FxtweqFs3yYR%0AKwwxO8R4iGSVF%2F5GSeczims38jeN1NyHnYV%2Bc2kAgmVonXrgz5x7cz5aeB403rO56bqXhPCc2EOE%0ArkErrfnjuWN71RitXVrL5GsC57U%2F%2FIja%2Fh9Dd2amfXG6hfjeHY1n%2BqN5Ped6HTl9mvOFO6JqAz69%0AVF2Iyj5hWV1i4GoNEe9NIGouWEa4dn1%2FF757b83OgftEe1vtC2EuKn1OEp3znYMqvZxYg04taBwv%0A2BhjLPF9smRzV1nMqvzo31g0IB%2FaUcIiLLB9TP5KhOcYWluAwGO2zwlq4J16ZOgvPL1tn6rv5RXl%0A2mji1zbQGd2onKz2CvOu9t36REEwVlju6mDlXfn9Wh6QlD65HW65NW5nUpIFs4Ow1p%2F2axI93c4i%0A%2FnZ7EAKJz2%2BjYbb%2B%2BH2%2FPBzKp0%2FCfigRzvK8SJGCqLghnJh8R4pj7KVP9nd55hzC%2B8P30P2WT9fj%0A50mAkz1ZcuGnTb4McLln2dyPyt2ELXZP7j59KuP0Ad0vtfx%2FvW%2FCutaez9CZRtx0W0OerfrcsLos%0AhLK6XKt8SN8RUte4mTe8cHPyFW72NTePW9wyUtmVigNVWqr8SlXk19wCe4VbOcOWupoErMotVVmg%0ADyDhDFvocnOBygn0GZao%2BIxbEi9iK%2Bo6VIPlmSZtbAH0XqoSp4qSugxUegl9pQlqcYPVFEQtKMvV%0A3%2BqXuMOekx06DK2mJN1BKA2PMKracyRjmRMqc8SVEiyPJJ6qFNJPvFipl9D%2FMb6ui3imy%2Bf6e8pg%0At6u%2BpNyFXzf0yzx4MEy3TEKe4yBZMbs03%2B2YbbHNmTCOSFIwiVKNLegdwYK95K%2B%2B4qST%2FIVLxx7n%0ABZG9VhDfGkNSYO%2BT78218djSOynn%2FXV2MDgHnV8CheL9%2FjpyCfUcUuCV9xfXS5DHibbe%2Fe6YE3Gf%0ARqONbGudssExIoOVIb30buoxTE85r%2FA9Z%2Br%2BGuLnY9iGZV6kW4i9zz%2F%2F9X9QSwcItkHWfWAIAADs%0AHwAAUEsBAhQAFAAICAgARXhCXLZB1n1gCAAA7B8AACQAAAAAAAAAAAAAAAAAAAAAAGY5MDFmZTQ0%0ALWM3NGQtNDRhNi04YmI5LTgyYjQ1M2ViNzk2NFBLBQYAAAAAAQABAFIAAACyCAAAAAA%3D%0A";
        data = data.replaceAll("\n","");
        data = URLDecoder.decode(data, "utf-8");

//        if (StringUtils.isNotBlank(clientSubjectDn)) {
//            X500NameTokenizer tokenizer = new X500NameTokenizer(clientSubjectDn);
//            Map dnMap = new HashMap<>();
//            while (tokenizer.hasMoreTokens()) {
//                String[] keyAndValue = tokenizer.nextToken().split("=");
//                if (keyAndValue.length == 2) {
//                    dnMap.put(keyAndValue[0], keyAndValue[1]);
//                }
//            }
//            if (!sn.equals(dnMap.get("CN"))) {
//                log.error("Signature is wrong.");
//                throw new TdasRuntimeException(ResultStatus.CHECK_MAC_FAIL);
//            }
//        } else {
//            if (!checkAuth(timestamp, oid, sn, data, signature, authalg)) {
//                log.error("Signature is wrong.");
//                throw new TdasRuntimeException(ResultStatus.CHECK_MAC_FAIL);
//            }
//        }
        String content = Const.readContentFromZip.apply(data);
//
            System.out.println(content);
            String ssid = "ZhengwxPC";
        try {
            ssid = new String(HexUtils.fromHexString("225a54452d64346b78687822"));
        }catch (Exception e){

        }
        System.out.println(ssid);

    }
}
