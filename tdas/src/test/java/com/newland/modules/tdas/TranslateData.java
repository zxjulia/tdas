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


        String data = "UEsDBBQACAgIAN1UnVsAAAAAAAAAAAAAAAAkAAAANTZjNzM4NjktMDIwZS00YWU0LWI2ZTktM2M1%0ANDBmM2UxODgw1VjNbuPIEb7nKRa6hha6SYo%2Fc6NJakyMRGpJyo4TDwhabFvEUiRBUvYKM3PIA%2BQB%0AcswtQA5\n" +
            "7zyJvkwXmMVLdpCTK0sjWUrtAJP9IVc2vq6u%2Brq7qT70sjnrvekNBMTWsSgYSREmSh4Zq%0AYMVUFNEwEDK0S1HXLgeiiVUVmbIqioaqmIKCRc1Usa6oSo%2FrlSng2LouI0FVeGkgg2yZJ1kY%2BfGC%0AgI5H%2FADzvIqRoAxU0GbFY\n" +
            "z8iT%2FEMtH%2F51IsrsviBrGDkfVhVpFgFYR4H5ar8PEvCsvycJsH9PPr8%0APIeBQRKXFUA8hcmSYiMOCxzmOYw5jDiVUziZk7gBJ3ICB1IYWYERZRUu8kOWgKoMHwEoXSbJF%2B7N%0AtjxlSRVE8cNDQIriM0nD%2B4S0rPrN5gVlQPX\n" +
            "pMqziLP0dZy5ICZ4P0xn5nZcMz%2Fy2M85JmFTz4Kz4%0AhnltjpyJ6QZjxzDPBOr5jqu9NynkdGQGlj10Wsif7noPz9ekKIEXd713dz30Ixqgndddj7vrJfED%0AoRtzPeb%2BO%2FjDM9UiTJdWtFbAS9jK7bB5ZDzWsfT%2Brvelw0omU\n" +
            "%2B8qMCxPd2zb1H3TCHRnavteazl8%0AV%2Fgj2EKXIJj61LX828DXxhDf3QAAYLUsawd29JBr2T7Qx%2FM1f3ouvwArLd0MfGts%2Ftmx27T8o9Id%0A1tNd07QZujP125xXGPs6zHClucaN5po0qEPrfTv%2FI17CAzzEPMJIgd%2F6DeB\n" +
            "D9sJ42HqBHL4jAXfZ%0Aho6vBdem61mOHVzjXQJEFQu%2BrQ5QoOF695TL%2B6eaEvUGrL8YuI%2F6wuAVlijHTbkcTU3fcfyrfZ44%0Aw2EH4BtraB3AtDtA2qZ%2F47gfAv928uaE%2BArkOiFq15o10i5HbVxVwSoWFV45yuzX%2FKv5s\n" +
            "AlvD6Ta%0AMApzOEEMUpFZpc%2FD4nGbVC8wi%2FPOEA8yQ62N2Pc4fWSDmoNIewrjhJ4%2FbAiP2jqGDuMp%2FihexJRi%0AUPFs9MNwVmXFCmYoqo0NsErxAqkXwg7UFTvq2ABVbSucnBSsotCzZVrVGUxV2iMmRRYtZ3SIsV4J%0AL4o7\n" +
            "6N8vwySuVkyH2woXph2RJ5JQywdbuVcfVPYIC4iCYVnh5faD3k4%2B3crhmIsfYhJtvVrPN2tc%0ANSbVPKMHGaLC1SwhbF0gGMggeYBAX9ZIo%2B1pSMfWtYBLSlI8EXxIyB8SCjvCjdU0SPP4ce6TRd6O%0AYjM6TsGCNEzcTWlF%2FSNL\n" +
            "VFWux6%2FHlnqWAmuWxEmTON1AlDb4tfASQvKNCELFKJalJqtp1o5Isudv%0AWLIIfzTiknmPXGdJI0030N6sICQ14gUY8RBTmwRER2Qp%2BUAgvHkSzoi9XDQPZvCcviyKDVsbGUBX%0AsNPWYkViIHnBHKFnWWJkz5QSwlZa7x6DJOGqAc\n" +
            "o3RNRgz82hLp1nSV20qBK0AjVR8o0PRtkz2Vgi%0AoR3dNM%2B3OoXqCrLm0Iaw%2B9JJWISLmnaY4xFHncHzHIDL8EkQOBVaEfgEPQnTvfjPDCxIpLeJCYfY%0AQJGRgmsropuwSGE%2BJ218CqJbkkAIYTOVrMLD7FRlKub%2FcRaRhnQl\n" +
            "i9eErtwLn8guDUoyWxawT9sL%0ALGny2G5sSJEXSLrgpfoAW%2FOZxgVyI8sVy4JNJoJoWZK9UMg8p9ZPg9YIV%2FRxrFBq09bJLIqWD7n6%0ATVs22rwp0MatZbSVk0AKsvrsrBkEz0G3KW0FdvbMZEhRBBXEz7X32lRvTwixEsF1Cv1T94\n" +
            "oiSCCY%0A0kCS2KSbMUxMe8lmDBVDrKG3ZAY1E1l7W3k7HWqiT9EoDI9qxogwDf0viCJbIw%2FE4aXaaSsW6m8T%0ApNbvcKRLHeE5Q5%2FVV3DeafqH%2FYr5aPH2CvimeGvAaYHYLmgZ2eQLTH%2BA1Gec6bSm4jUfNeWtM9Wv%0ADjUVG\n" +
            "Eni0cbiFfyJc2O6l1Pfh7Jy4pqed7BzUcQOU%2Bja2HS1APpS%2BxC42gWb1WK%2BGVy6dfN1RgJN%0AvUtqM8DTknsPWsJdwqoDZ2hbAYTxR%2BD1Q4HtCu%2FdWJMTu9ATrD5gcZeimnWe5w1gDTm2oJY%2B4F9e%0A6MK7pvmcTlheCa4\n" +
            "sSsTbtptFQVIl9XxT%2BI6h7UygCEKXWDbwTt06B1Nfb4dSliRVxqraheO7C2ij%0Av0ODd6J0NuNfpHUKglRB6LRBWV48tv8H%2BMTgfqxvoMM8Z9fP%2BeyHR3q7BQ%2BGaVRkcUQvIWF%2BercN%0ApY8FH8sXF9XaBHz5p8B3teHQasd\n" +
            "LENBRNstta3q93aVSVPcgKi8dbWNfRWX9%2FD6uNJCPhuZV3PU9%0AiL57y3k0WcjH492GtbUdTqF%2BV%2BAXgHvxPgH7I0VvcWeWLfopeU4Asx9Hs7CIXuGPeW1CVpzalu35%0A2mj0q8qUE2LSZQ8eiQm9xkJdsV9gfv33v%2F7783%2B\n" +
            "%2B%2FvTXrz%2F9%2FMvf%2FvHL3%2F954gY%2FEpo8K%2FO8v6gW%0AZX%2BWxCSt%2BqnK7iaPhWrq0Wum%2FXNWELrcm34ziUDWhN6jEwkOpxEV86Ly9uLghEwi8gjSfDfobxBX%0AkHCXO7wj3BX6Uh8r%2FS6H9wH2%2Bs7YO1sqSfO\n" +
            "qvx78K44jaLnfXly9mUeDgfz2muEEEsliR9b%2F%2F6e%2B%0AcT36O53QG4VT015T2cyWZZUtgCMfv%2Fzhf1BLBwgqCv1RogcAAOkfAABQSwECFAAUAAgICADdVJ1b%0AKgr9UaIHAADpHwAAJAAAAAAAAAAAAAAAAAAAAAAANTZjNzM4N\n" +
            "jktMDIwZS00YWU0LWI2ZTktM2M1%0ANDBmM2UxODgwUEsFBgAAAAABAAEAUgAAAPQHAAAAAA%3D%3D%0A";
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
