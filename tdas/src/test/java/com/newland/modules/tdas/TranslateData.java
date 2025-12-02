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


        String data = "UEsDBBQACAgIABl8glsAAAAAAAAAAAAAAAAkAAAAYjBlODU2YTYtOTA0YS00OWM1LTk3YWQtOGQ2%0ANzY3ZTE1YTYyxVltd6LIEv5%2Bf8Uev1710A3N2zdE3DBjwBVMJruZw0FtE%2B4gGF7MOi%2F%2FfasBE1BH%0AM4fZuSYx2FX9VFfV093V7ZdOHCw7akfQjKFGlMFAGA71ISIjThMwkTBRZEK\n" +
            "QSDSFE3VEFGM0JNxI%0AkzliKCMdSSOMBWGAxU63k0aAY2myxnGYFwSJg7Z8E8b%2B0g3WFGSYwwTBGyI8JkwaJw%2F9Jd0GC5D%2B%0A9aUTZHT9ie5Ac%2B5nGU12nr8JvHSXfl2Efpp%2BjUJv%2Frj8%2BvwIil4YpBlAbP0wZ9h59CmKnyNoycBY%0AmvnrzSmLIEr9B%2BgQ5WH4rftmm9s4zLxlsFp5NEm%2B\n" +
            "0sifh%2FTXWQehx%2BRR7mdBHP1y%2BwlNIdp%2BtKD%2F%0AF%2Fehz6%2Bw%2B0j9MHv0%2FgUrQ%2BPGGNsTY%2Bpd20OjBs21AHVce6r9bjDI2djwTGtk15C%2F3HdWzzc0SYEv%0A9x31vsP9zSlc43Xf6d53wmBF2fTc66Df2FshWvtRbi73Angh8tJu%2BVWXkSXiweC%2B862FJ5OZc%2BUN%0ATUe3LcvQX\n" +
            "WPo6fbMcp2aO6gt%2FL%2BE7Rj6bGq6d56rXUN%2BmwkAwCxPywC2jNDUtFygj%2BNq7qw%2BdtyO%0AlaZueK55bfxpW3Va%2FlduATvWXG9s%2Fd4MRehnRRyw2GebQ0m96KFoQ0jpC7DFCHy7IFX%2BOPrUMKzC%0ALXvm1vMsF7RvYeFKmw5vtanB2DQy6y7ClicgHo0ACXEE%2FvY%2FeFS8EGLvHCo%2FcaCF2tDOMtxbe%2Fre%0AMyc3Qt1DBfeRKPd51Ec8aYFvu5p3Y0wd07a8G9RM5bLMpKUg7rdJEnsaKleSNJ9vS66Xn8sPNzCU%0Avii0y6xjXns6xL42kL9gJIAWFEZkUeCwwrEMiLJcDSeMM6c5Abvf7aPI3%2BvzscWwB%2BOZ4dq2e3U8%0Ab22rBe6tOTJ%2FMuSeUO7dpL4QtFoaq%2F1Ju9HMsTYY13EFpBCFh0nQZv0aaC6siXcndr5qV9e2fhCy%0AzbzIplLuXpVMf%2FSThyB6YHvfOFgHjNQSfpXbG5oUxZYe51FW8gHoItYxgP3LfMGUhn5WGsEYK3WV%0AP3I%2FDLLdnk6vgikUG2O6pSGIEEFEljgZca9yp9y1rTHEiIFynCQ3kGs85evtsOcHq4AumZzW7C4q%0Ah69p9hizXZ0ZK0ueKU1psqWw66sCOmzFrBUftvKslX9pfRlMoRg8PLp0vamH%2BNDLIIKxRn44faks%0AjzTSff9qrNAQR1kQ5dSOwiCiL80WhDFxQko3L02QmYwWmTGKam7vL1SV2SjY0oZZiFC3%2BYORWPtE%0Aqkopfr7k1dr%2FexikRaTpTXyU2uhloM4ioTQaBmtwaRUwD3nCNOKIvqfAjU3oL6iVr1mUicgE0FPP%0Ak2RP1QYuE4K5DObJXg4ylopNUgRaj%2BNwCCUs61hrHlIWpCENfUZQvpTsAzeOn%2BmLOZFryGabzatM%0AZrKE7vm1JzV%2F3DrxE39dLr5yF3FcVwGnFXhE5SPi4BnDfxFkl1WKrCR0qe8WIS2mKfMPytSy%2BdZP%0AIrBsR1XuoemOhpBFmHppURSjoh4oREXAr%2BMlrTicFgmasBg4%2FpY2WZTSRZ7ArN67WrTtZwDzG5ao%0AYvnIE4bHM3me0qG%2FSyttdpw0kuQ1IBh3ZQS%2FMHiZeYC6ArCwiwXwvItAhPmuzHQgraCAu7hLutAJ%0AEwgHKOByyy1JwJYyRZJeG6z4%2BZAzz2V06mx%2BHQ3El3QlEeIscwJMB7kLj2AKUi0J8CjBELo8YU2l%0AqsQSxvLSUC3SyO1VixFWZs2j6X9gXCZlvkskBsRMfF9UgO%2BK9DboIBVsKAUNQpwrRwTlws5mj9yi%0ADIQNSNPfH58oztWYl8BfaswKnNWx9YIfoHoc6mGhh7Aq%2FExLxwcjqU2QqjLcnulXp05dGCFeUVoY%0AmNi3xnQwc12oUSdTw3FOnu14IGwLI7p2bUw1D87u1il4UTpXZV8MEauQXMMbTMsT6gG4IrTAnjkD%0ANmrAZzX8cVxgFrXJLqvG2SkIiOOOIfYnLLTJbQHv3JqTEyH%2FSaM%2BRha4NtjFEf0UQ1pjXptQ5p6K%0AMMZnT7OX0Kvz8mxSrDHelcn4eFcPiKDwpA3BDyy49lBr4EuydO6m4Y3wdnnY92au3li8REEkIs%2B3%0A4WHTgTq6inhV%2BAnQ1eAPVvgCRIBJ2nqBPLcIYJGcO%2BBdwh%2Fbegls1g%2FmvSc7SldzWRRvP%2FVWkzSd%0AeOts%2B%2FkzWfGBN%2FnwJCbb9Xb7gUj5%2Bh1vXcnBXc9%2Bsj5%2FVnznUYlXN%2Bvr3Sp69zTfveOj5z%2BHg%2FXc%0A%2FyPN10r%2BZC8DYu%2By3irMRP6RiFs56f1P6G1v4563i2RCtumMmC0cKs%2FVumYd3DOEVZ0Hm25R5C%2BK%0AOmUhqz5W%2BbnKEVXy1QVf3TC8ais1bV5QFRFOmCpV1DlRixuRhjbPncRensYuivW9ts%2BpIq8qSMVY%0AlVeqT4%2B0%2BZq2IF4aiVTHFlRfgRJWXa7U5Vyd%2B4faQh17wakrQaWiSjjVX0F5clZb5FTeV6WF6vMq%0Agj6rI21S0yagx6kcpxIIyFKVj8YtiMfaSJVF1RdVJF%2B4yznBjY%2FlF1T%2BZlN8O7VZfHpg197Q0Y%2BW%0ASRws2TcVQB7oyKp%2FEx7Tg%2B%2BxtAmsHB88d6qNRmZjdRJF9PaVtdNpEpXBTk%2FBQlElvH3DOQVbzIFj%0AYF6C40Ar4P11ov72b0Auzdc6rKU1FlGu3xb4APAo5T9CJIZeo88iXvcj%2BhwCZn8Tp5tNf52t0%2F4i%0ADGiU9SOl2NXPUWrmsIu1o%2FVcks9VjJeu077LVcwuzt%2B%2BT7%2BZrLwktiXVd9hKFEGS3k6AH6ArL7Y6%0AFJ1hLN8X%2B62xDzBd%2B9r5UapWq94iT7N4Ddz7%2BO0%2F%2FwBQSwcIgj8I8lQIAAAkIAAAUEsBAhQAFAAI%0ACAgAGXyCW4I%2FCPJUCAAAJCAAACQAAAAAAAAAAAAAAAAAAAAAAGIwZTg1NmE2LTkwNGEtNDljNS05%0AN2FkLThkNjc2N2UxNWE2MlBLBQYAAAAAAQABAFIAAACmCAAAAAA%3D%0A";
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
