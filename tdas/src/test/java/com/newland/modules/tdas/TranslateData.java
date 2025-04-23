package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAPhUbVoAAAAAAAAAAAAAAAAkAAAANzQ5ODYzNDItNDE0My00MWE4LWEyZTktNzI2%0AMGMyYjg4MGIz5Zhdc5s4FIbv91d0fLsxow8QkDsMcs3EBgpy0rTJMMQmKVswBLC7bqf%2FfQX2pjh2%0AunHlXi2Jk4mOeCSd8%2BroKN96eTLvnfeGWKMG1IkFsEyIOrR0C2pU02TLAsAyBrJpDBSZQl0HVNVl%0A2dI1ijUoG1SHpqZrvbNeteCcAA0GoH0Q5G3LIs2jOUuymNsQQArAEEOAdVnn1rx8kObxKplx68dv%0AvaSOs8%2Fxmvf0psEotOzAdB2HmoxaoelOHRbwd1ZRumxgDb3m3KqOsuIQnJuq6IF3XSzT9PvZHv43%0AsQNqTn2bXYfMmHjU71C%2F3fQ4sF5WN73zmx646X0XWYJvO4z6YcAMNu3OHQhALXppmzRk9oR%2BcB3a%0Aof6pCWDHBgvHzttdV6RR3foBEQkgjDX5pnfGWxcPbSuEuiRDosiamJu2KwpMn1KnXZg7ZZ2JkEap%0AAvyR4VtXhk8bNQ3t7hL5BlChAocQAQhU%2Fvn3Cw3bB8Jh5wG8F%2F%2BJIQREYDoOZVeufxHa3qXc1bOO%0AJEg0CcPml4i47Ulo8iV32B95LDktacOmEUUFCl8uwECVlTakVZrXwa7uz158R0EvvXMrMO3BeEqZ%0A67LR%2FnZxh0MB8JU9tA8wnROEkF173Q0olJKY6xtvaWhcGvbYGIy7XAShghWCCJJFHGwwnoyuQ9sZ%0Aurvb%2FC6q67hcG6soSaO7NN7sbgDaMG%2BNozhK60%2BHLG4Rl1Gd5AszXy7qjRh01O3hlfl8OWu6WFG9%0AoSN5q7xtl3fLKE3q9YbfNQSLts0Zc602LwEAtd0OPySIu%2B2XcZncJ%2FG8sccd7mw9S%2BN2qrwR8YZP%0A7cqeME1TUpmfovIhaRMdaBuceBWXQRrHxVMTX1Ydt8uii8Zt862leGof51%2FicpxkSTOWsmubFsUP%0Am9bYng4ezP9Y5WnNA9nYCFBE0mvgDlmb%2Fnj8DfNi%2FyQ9SW7dwpvs3VUuR%2FUB6kO1D9RzpJ5wpP2C%0AAIk4aXv4uFNzdKjakCEWwXvuFfUHU8ZcJ%2FR8GgSHxsCKyPY2jQn1jdD1qHOwXGrfF8pOjIYDf1OV%0APYMjLMCeBoNm1pxvc%2B%2FsszWRw7A5CJtzn0uGjbnfDzhG5Cxv8cGV7Z22Pu3O%2BgBZZMO2NemJK%2FUW%0AObH56XLAvzIUUfW2Npx6bWYJR3ajxOudsokoHHO6IZhrGd0BsIa1E9Tr7qayDafM7M5elaGqakAR%0A2Zy7C%2BjSlXPEv0%2FA3s7%2BWWbnEAR1KEOREdrU%2BLMEAGWR6I5dc8O1uwXx4%2BoeVfdvs9XFepFHbFVd%0AlFm9Win1%2FWO%2FDO8LEmdf1ZUnL93Rh8Q2J31ydwcd6wPURyy3v15mE1MjE0bXRfY%2Bm1356aSPl3dk%0Anj26EZgFaj3ur%2BsLBJXHFSnGf4U5iR61MASl9vc87d%2F%2FtJzV9hZ0u7mFR0XRXsGL2ecHJ2pv636c%0A5at4%2FoabqjfRYv5mWcVl1dzzeS1hcydUzy7thsdV8j5kvjEc2jtKJJqCX6%2FzXm%2FXzQ3XP8TFisYZ%0AQty2gN8nK4ioR%2BzMQ%2BRLnrE2mrO62hbZ7l2sY%2BxsGSCJgp8BX4z%2BEWPcNqN0FMUxZZ7Mw2pd8aF%2F%0ASUlQxa9PCK8WEtRV9PpT6ggdYSiT%2F7WM9kIuIJ9ZnkmL%2BEvKmVKdZ5U0S5N4UfPclUhzLtf%2FENQ0%0AaO7Ae0cAUU7kymcREjq4fhIiKAFJmP2MydxJYLbONDzb2rjyRIEq8qoopKz%2BEa6F3v7H7RdChVSR%0A0%2FrlpCJr4Ii699VZhSAVH3EzOiKtqKqCjyjrjsgrmIDfpFssEUmYfUC3x0p1W%2FDMlhXPIVx7t9%2F%2F%0A%2BAdQSwcIj9CcXlEFAAAEGQAAUEsBAhQAFAAICAgA%2BFRtWo%2FQnF5RBQAABBkAACQAAAAAAAAAAAAA%0AAAAAAAAAADc0OTg2MzQyLTQxNDMtNDFhOC1hMmU5LTcyNjBjMmI4ODBiM1BLBQYAAAAAAQABAFIA%0AAACjBQAAAAA%3D%0A";

        //String data = "UEsDBBQACAgIAMqStFgAAAAAAAAAAAAAAAAkAAAAMTUwZmFiMmEtMjAyMS00MTRkLWFjOTgtMmZi%0AYjgzYWM0OGM15VtbcuJIFv2fVVTwO%2BWMzNTbfwKErTCWaCTsqW5XKGQhUwpAUkuiXK6K%2BuglzApm%0AFR09PzNrcO9oUgIzvJwgpVwDMXZA8DyZuufec2%2FeTL41omDYOG%2B0tWsTiQLmMCdiqfG%2BkYbkVUNS%0AJMgLCCpYJq%2FN4knkDu1g6pP3MMQ8FDBEMsYYknejZASG%2FufAI%2B%2F%2B8q0RZP507D%2BRTzZV29b6H5yf%0ABmpXtz%2BQj352J7McI%2F9aRuDSzJ3GG5hIJG%2BSt1J3RD4aziaT7%2B93od5ofb2ja23HslVbqwm819cN%0Agl5gDqyaQNvajd7SHNNwbP1acwZ2awUYSUhEsog4kX2EHP5n01g1xl8RZsDtqrbTNS5W8L7dNSZu%0Adtc4v2uc8QhgWZRFfNd4T14OR8XLSOKBJAkSJ9w1vrNfk9Xqa9rccubAXpkJRrzEy5zISwyDXKr9%0A9q3a15yWaXT01QuFEAuIQx1EgKBIbvN%2FDuJO8YdQfg%2FR%2FBnE%2BSPIMUzF0Oxbs3%2Fl6L0bftU%2FFAyQ%0AKAMIBBYftPRrp0UudgX5F8IlQQsK1mSRh1iBvETcEYtCwWg6iTIrc7NZWnwEEj7fv%2FodiXvtOx9Z%0Agr070GzTtC%2B3I9LsdBiAb4l27MA0aiDQ%2FtBbjUDEwppt9tULzVFvVL2rNruruDkIcQyi07QBBPoA%0ALRIABH%2FLENRJ78FcCrTZtcnkV1BlHlOD9UDgrdlSw%2B5A0F0mRpAacnuQLbNjF9pCRlBbV0RiBoZ9%0AcE7ZA74UrgV4ro%2Br4ggxPoPyGRbPEH8usFh9c6Sty2Cx%2Fou6m4PWJUnlW9hIRphjGaBn3mr95sC2%0ASfbt9TXL2jWKwsssMaRea33VMXuasfMSkMJioFwBbM1p9gfW5TY4S%2BwPrGY%2BaQKvE%2BNsz1sSBSar%0A9HNjGMRn7C6x%2B%2FYATFpQwFu3em%2BHTXiRRb5WJ75j0pBnsXlRX26jSpDNyQvUa50I2Q47k1oMc3Xo%0ALsVZRIVFzBal3qA3L5Av9dzrP6xZHZEijF4AlRvDNtvq2ggY0yvwUvCrYXQO4TnP4pDry4d1kZ%2BD%0ASBixiyRVCyBkuYKu2ZoD66v1p8MH2a96KzxzcCt%2BuNLiYfsrNK9uhDQMQ7%2BXfklcTjgzH7%2FIt7ex%0A3rqG0df7x8xsPilXl%2BPhrfro%2Fe1inDpmV%2FE%2BSU82oE2Q35rgx%2FnC1Y3jYtUae%2BOR4RYLXDccJmRx%0A7KRPKbmCfElM6lmdPEw31rdqr%2BcUdaTdVzsdfW1VJ4pQEQ5XikZj3WI5NFngWnM22gcvb%2FcQsQpr%0AqGvOBAEr8AbglhlLYH%2FM0Vco8aIpeAgSf%2BqGPniYxlEKRsksjibRKAjBfeglGHhJAIb%2B%2FWy0h7GB%0AlVfU21kDSwI1hpTDTVuGsRKwGwa%2ByC3QLSzQNFp9DFp9nSwTIeBAe2EHllE3Rutc90wLtLXm4KIc%0AcEku3TB2gxR8isLhLHHTamSKvEwV86PmcmGBy4UFACKU0mvIimy%2BKY8kJvOQrBiMSKHFYtF23HPB%0ArwizjEtkshKqzFI7HB7jyxBnHa6sOzBLtBt6Ueh6Abmb%2BMCLyChJ4Lksio0QOuUg9yJjaY9Wbo9%2B%0Abo8i2E9Yv73EHwZf2LOxoChUCTjEAq9IgCRCmY5dVQQ4aq%2B9FhVoLey7zPV4v7NU1IP9zsKqCqH%2F%0AOCFl4jLZs3gMFhC1XSG%2FjRqUgH2dVGNhh%2FWUz%2B9n9oDRqzG7DbyL2Rf%2B0uF46E%2BjasQJfF1y%2B2NU%0AHNEXSuWV2WpftefWY1Tl0SS6dyfAm4CMwFQUXlkQqLXm0cXRHj7Kh0grmsZuFtwHkyB7etd1n%2Fzk%0AnT03aE3x4nq%2FzogognjiZg9Rsq%2FH8Noih97Uq54gEebg4ZmsRH6k12vV86PR0x3VcBBAImDastkV%0AncF0RmgihRp7JnzhP2QSTFn8PxdMozbFfCEkiv0wnOTNwDSLEr%2FieiTfDH%2BbiOQEDori4dFTIiYx%0AS%2BOYyjr5Z9l12EG8GsfWgp%2BaIjGJZpmfpH7VbLlnQ%2FsYYxHQ6%2BTy4diOvPG%2B%2FFh3W5BlpSAhxAvU%0A%2FHZAzfBae0mQOO7w%2Fd4yuRNC6Qc0mXY1HyXxhNeYqRdlgUv8ZwxiN3SnTC0nnkwNsZabr7iOIpRo%0AH5RzHP7t%2BxLWf83cm5s59xz%2BlLsTK55TS78Sk7nRq9PqzoMFReQOP65Rzn2YDg%2BUdp%2F1XignHb0H%0AjaNZ%2BikYD2dZ5oLPT2mUVKwfT2rZzQMMWJPoBuTNwnY1rbKH4wA8zLJZ4n%2BpGLCQvu12dJwU1R21%0ASChPSvtKZ6ekRHqumJg54bTCZ2%2FqRNR1WcXGb%2B1MLp%2BmUzfJYvcpj76vvjsPwOq5Usb0M6tHt7Dq%0AvBjCyg3RI4Yw%2FMefF4Yo%2BJRPbVcvdO%2BL2yxlKnsUTE0TR8ekoTZBfiOXcyK7sS8Jj5AWx2CaTVPg%0ATQI%2FzECoFAVnFdYgop6Jrl6qSnmfjMAcfuS6zA6sgFkOLVPcggMCYMbewLTN6%2FpPXSyfEjUmLjC6%0AT1iiV1SoPB1d9C51uFdc%2FUWzfyJB%2FBqLQ%2F9zTTlVoW%2FqHF2JtKSyTUywmU2Pfm98%2F9E4trNPmMPU%0A48UM52MEjPGb9DB%2F9CG5o28djPzEH5Hi2Z34KfESrqIznFaBhQAGNR9nff778z%2Bf%2F3j%2B1%2FPvf%2F72%0A7vkfz%2F%2F%2B87caFZkwU40Yjpfl0zqUlGsrrvk8xRuvPJcPZiGZxjCnyWfaH0KQZ27T%2Fo8y5fLBoLCF%0ANbfFocvPo82YuzrxFctZRP9RztGJ5SE98pr3cyv9NmDxcypvlmbRlPDx8ftf%2FgNQSwcINs1IyioI%0AAABjRAAAUEsBAhQAFAAICAgAypK0WDbNSMoqCAAAY0QAACQAAAAAAAAAAAAAAAAAAAAAADE1MGZh%0AYjJhLTIwMjEtNDE0ZC1hYzk4LTJmYmI4M2FjNDhjNVBLBQYAAAAAAQABAFIAAAB8CAAAAAA%3D%0A";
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
