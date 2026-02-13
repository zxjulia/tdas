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


        String data = "UEsDBBQACAgIAHuCS1wAAAAAAAAAAAAAAAAkAAAAYzM1ZGE3NGYtMmE0Yi00MGJkLThiOGItMDAx%0ANGU1OGYzMDc45Vnfd5u4En7fv6LHrzfxkQQSoDeCccPGBi%2Fg5OZuejgY5IQWY9eA0%2FTH%2F34lcFKM%0A3e4GJ92HxSc%2BRjN8Mxp9mhmUL73l%2BrYfrlY9%2BueX3ir6cGuHC9ajPZc\n" +
            "tlhsWv%2BGi%2FE2YxW%2FKnK3z%0A3kkvL8LCKtgir55I%2BK8P7IE%2FoE8mgf%2FfwHf14dAyuOKC5Xl4K7D4TZHw2yJccDs9BBABCEJIoIYR%0AF27CtBR6UFIVJPe%2BnbRx3SNxOSzUDuBeWUPrKGQJYU2WDiBfmq5nOXZgOAOziZyVafo3scFPYG19%0A3Bm2fwj4CMAfMOXbO2GlwSguWi%2BTOMgfcm76dZ\n" +
            "mkKOTlaaRJhyJ3NIegAg45%2By9iUIsZe8yJlot%2B%0Axu5TrtdfLfPVqr8oFnk%2FShOWFf1MA%2BAv2DT19Lcmj%2BTU9r1n%2BCg3fERAJfjAtI8kqiwjhcCX56oK%0AgQbUV6ErwhIhh7LpCzBWIuiVSCv1Sf8g9hGYvjP2BFvfnVRVNCrzYrng9Nvex2yTRKxFx1lYFGz9%0AEISrRPD9a5SGef41S4PZXfz1%\n" +
            "2Fo4rBmmSFx1ZWmYfsuV91prmT21ulmkRxMl8HrD1%2BivLwlnKfp11%0ALgyEPCvDIllmv9z%2BmuU82mEWsX9k%2BtzEr7B7x8K0uAtewcrAvDRHzsR0g%2FHzdn0Tup3%2FPN9xRcLm%0AkNORGVj20HkGstRA%2FnLTm99f8naEc%2BumR2964BOQwM510zu56aXJnPkc8FEHvhFflWgRZqUVPwr4%0ABfHTuKhP\n" +
            "lUT%2F3R%2FI7k3vW2smk6l3Hgwsz3Bs2zR8c%2FD8ItScTjt%2FVfCvhO2ZxtS1%2FOvA18d8fbsv%0AgCjMZV4H8ECEXMv2OX08X%2FenXX0%2FbTOI09IyzMC3xub%2FHPs5vGzC%2FqddQEe6H4zst91jkYZFFQhE%0A%2BgBJkqbU7Mtuq1EItb4MCcbSfpy2M%2FIM1zTtamLO1O%2FoCBE0buGf6%2B7gSndF\n" +
            "l2QPra5TBFwAMRxC%0ABCAg%2FK%2F%2BSAANqwvCYeMCQgsACbaXzzb9K8e9CKzJpdzRE6ihPiRqX4J9qLa7FcfXn3qKS9h9OeN6%0ANW0NAy%2FQIXqLqvXMy9mm5nudXeqbgdTnnfOBLeBZ48Dg4e%2Fox5%2FcEa6XVEZUHn5JBgrieUoCcu1O%0Auiy83U148sNnIPrRM%2B9abp%2BNpqbvOP75cXvXsVu4VYf\n" +
            "6spCPfPKvJ11zwY9qlH6pWyP9bNQVV1MA%0A0pCM1HauOdN9nhevj6x%2B2y5A34RJKop%2FtZpErdZ4KzuvmoM6AW0Ju5U4K7au2jJjWWZFzQSRm75r%0ATNbLuIyEyiAsanCEwQ78H2WYJsVDjd8UeHVFtkcQqeIhICvqrsJ3%2FqHmOK%2FnyTxhsZCzBm50F65v%0Ak%2Bx2zIq7pajYUAw%2BRCmr%2FOcDMh%2\n" +
            "Boe6EnbMSHktzYPrp9KMlttmFrL2VsxYdANcTnWrBqrmbVR8Vb%0AyeppfLS8Z%2BtRskiELbwrm65W32WqkOVNF0QXzpeX3ylEBXsZwhn6VXLmnNCNi5ct9E%2BZfwsuaktH%0AaC7Ap4CcAv6t0b1jjbalo6bRPnV7rIzO1Dg%2FtheC%2ByVj4lyZ7tnU93nJmLim5x1rQ22vg8FfRF09%0A4M20fbT%2Fh5KVbwZ\n" +
            "nbt0wHgGttKCn3plwmcPXr%2F5HQMuoHXRRFUVDwtnij3jMj2QMOgTvXVmT5%2BP%2B%0A7Jit6fVxyHsHjlW3%2FLLe1pBjixebDvHdORmS22f326Z1OqmSSnBuCSJed4RHECgE%2F4UJ3xnoXQ1g%0ASZHaKWsL79QtdzD1ja7BURSgqARp7fjvTqArUSjEFLT5vet817A%2FCng7iffII7LiMft%2F5yx073XL%0A\n" +
            "MWpY6zm9cRPy9GKEcnKOywvn%2FTpcBPLmQSku2KKcS7fLuRNs1rP3CuHroiQj6XogI5msUDy4Qtf%2B%0Ap1v74a5YfTbJanFfjr3PnzFxy8hzMVucyh%2FPL97nBshHToCD4H35cbE4nfnyKUnyVZisA6B9%2BjiR%0AxgdbW0O3O05HtPop70xS3iecEqk6hYiqDihSaYioNKMqpPOIMmXb5H%2FXJoe0QUyVGUVa\n" +
            "W1uRG9oE%0AUCmkCkdlNFSopLa1MWpqRxRrVAZUVmgY07m85wlsaMuEaoQqiDKNzjAle9pY%2FYknpK1dNVaP2hqi%0Ac0AxEs5gQGfRnnbTEyZTDi%2FHlMyoNKcE7fndjAnkqjIFgEKVEu43aGvLSkM7lGmoUQnQeE7jGZ1p%0Ah16ndM%2BsXns44f8%2BPfie2aVHlIi%2BVEOagjQoGJJWPmCM69lG4k4mVZwy8\n" +
            "RsKT8SJdRKLPaibAx1r%0AZ2fyYGAMIB4CXUZYQVhTMYYE6xogBsSaORxgMNRVgE1taEBliJAsnyEi%2FhGTVW9cBn%2BdBESGQONj%0A5SpdhrE4Yds%2FB%2Fz22%2F8BUEsHCKDkdBbtBgAAhR4AAFBLAQIUABQACAgIAHuCS1yg5HQW7QYAAIUe%0AAAAkAAAAAAAAAAAAAAAAAAAAAABjMzVkYTc0Zi0yYTRiLT\n" +
            "QwYmQtOGI4Yi0wMDE0ZTU4ZjMwNzhQ%0ASwUGAAAAAAEAAQBSAAAAPwcAAAAA%0A";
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
