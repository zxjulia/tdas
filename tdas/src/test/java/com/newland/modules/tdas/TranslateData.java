package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAING41oAAAAAAAAAAAAAAAAkAAAAMDEyYTY4YmItZmZjYy00ZDNmLWE5OGQtM2Ri%0AMjkzNTVkMDBltVjbcptIEH3fz9DrJhTDHb8hGGxKMrBcrFXWKYpIYxkbAeIiRUnl37dBsoUsRVvJ%0AeLEfRDec7j7Tlxm%2BD%2FJkPrgamLyCNaRKBssLkiSbhmogBSuKYBgsa2hDQdeGooCRqrJYVgXBUBXM%0AK0jQsIp0RVUGHwZVBji2zu4uxIoga4o0j%2BdBsiSg41hOZGWWZxWRY2XQ5uWCmZN1MgPtP98HSU2W%0Az2QLT%2FqB42nXOLp1jHCMI8s2HXh8HadNi%2FP9frCMs8aOl%2BR%2BcAU3yxl7P%2FgBT9RgqKrjZXHOGqiq%0AeAEAWZOmPz707bmhfxMZlq87to31ABuR7oR24PeMsrTw%2FxO2j%2FXQs4JpFGi3LvaOaQLAuqk6kigZ%0AMvCdpeMosG7xJ8fGPTN%2FKhSwYy2Ixvb1sddpXHcucxLDcrygcPeDDyDNFp0UIZURkCTL%2FLtE5Ose%0AxnYXmBMGPUekNosp8G80z5hoHm4X3rT6IbIsJyEemYiDKpG6Wmn%2FANzsLoTM3gVyuGd5CldsHEwc%0AbxRZ7p3Q8wOpHIMkhREZnqMi0tTCcRBprt0DT7KalBmpmXU%2Bjx%2FyjDCzfElhZTgOceA4wU3kB1oQ%0A9svHMU0K4IllWmcw7XfgO5i6%2FUpBNGW%2B74janWaNteH4CJdFMrRuVeQlGoK1IMDe9Eyz%2FRLXsJZb%0AbR0nafwl3TVdEXVVudfpj3G5SLJF2%2BnHyTJpC5g9qJ2ClHGd5JmeN1m9a0iIU4Q%2BxF9NnCb19qVZ%0AHRT%2BoYlxffkdKZOHhMxbPem99kjitH58fYsD0S4Z49QjVQLcZDOy9y%2BpXjw%2FCPKsTrKGOFmaZIfn%0AbLImpZ8SUryK3DKvyawNC2ctL3PQINBkr4%2F6s5KQzEiWAPqQtDZ4tn0XymFEth4p0nhG7Ga5h8zh%0Avbs8rWGF%2BiQWZee%2FnuepkW%2ByY6lBWh8MksbbV8WLW%2BN8Q8oXJO5YFxbFQae2upLM9lyMIYB0j1aS%0Aub6dpaRbuYNsEpcZPOlkB9GUpGm%2B8Uhc5QdpF%2BFtPn8hsuoYcVvH%2FHhNjomryKwpIQf69l9HmAA3%0AkKxdJjXlC15TESPeVvu79Y48uJNhGwOCbefTSQA78VEMNKPEd8yga%2FVQQpo%2Bet8B%2FzpH9uDtpOpB%0At1AfWeEjgn%2FpSnhPSydhICTTsLSftE6o35zbBcE4lFiBZpvlTLA3DIPAsSPXw75%2FzorEqTRB6Not%0A9rTIcbF9Dp1XqPZybZMPcDT0dhvGt%2BAizSYg9Iet22DAAn5OeVEpefFaOmxInGAM1J9LHpq17fD9%0AieWeAX4vv0%2BhFZqRvd9ghm5XstGN1S7vtF%2B6MLRlkYaVNyYCx9D6BnjY4Yn08M5uexyFgX5Eu4gE%0AESkS3d6xH0AfXbji5CvhHcjZe%2F%2BmZQIIhxRO4Gi87xrOpaJCgkITwdjRd8CW0QNdra6fhQdXktaT%0Ax5VEomb1bSGOHja1u34q3ahew4l6vXJWcrP%2BxNej6smVzGgeP7HTUcPlN2gjc0L6catuimQjNoH5%0AtbiefC1lq3Gd6dOncVKVk6%2FiiHwT3WVWfskidTV5jkbrrVKJ2HbS%2BlJA0klAn3fH%2FLgoujN%2BMXte%0AtAd3eDHO5mWezKNqW0HE7QcEGPUW%2FKzefA3QXEiPv6PA00zT0o%2Fy%2B%2BKG98iZweCY2xbUOwt6uWT%2B%0AE7Q7T5zCIkVkVSrgO%2Bz5uywz%2Btl8ceCcrsdPYW3tqEhYhhb4DeDJcv9KErXovdSBoySTkU0KmEyR%0AV0XBLOtlxczShGQ1k6ndwf1SOoV%2Be5g6qVeOp5mwP81TiePUi33g9zIVJqp0eaj%2BbrKK0Nsl9eKH%0And9NV15C%2F1PG8ozEUGO%2FwQycW%2F9XU3Xf8WZNVedLyL3PP%2F74F1BLBwgS0AADdAUAAGYVAABQSwEC%0AFAAUAAgICACDRuNaEtAAA3QFAABmFQAAJAAAAAAAAAAAAAAAAAAAAAAAMDEyYTY4YmItZmZjYy00%0AZDNmLWE5OGQtM2RiMjkzNTVkMDBlUEsFBgAAAAABAAEAUgAAAMYFAAAAAA%3D%3D%0A";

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
