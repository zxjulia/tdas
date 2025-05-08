package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIANQTqFoAAAAAAAAAAAAAAAAkAAAAODRhZDM1YmYtYjhmYi00NWQ0LWI4ZDEtMDMz%0ANTU2Njc4ZTExtVhbd6JIEH7fn%2BGz8XQDzSVvBHDCRMEVTDa7M4dDtKNMuBguZt0589%2B3usGI0SQ7%0AS8Zc1Krqr6qrvi66%2B3svixa9856kW6ZOtIsLyTQNE5Mh0iWBKALRVEKwTHQNy" +
            "QYmmjU0CRrqKiKW%0ANjSwMhQESboQ5F6%2FV6SA4xg6QQgRRVEJyKp1nIULP0oo6AQkEESQigQRSQi0Wb4cLOgmmoP2r%2B%2B9%0AqKTJA92Cpee7U%2F2TFYxdczayAtsZumC%2BCeOK4Xz%2F0kvCtHLChH7pncOXZI6%2B9H6ARQmOijJM1qe8%0AgaoIlwCQVnH8o9%2F2N5l5l4Fpe4brOJbhW2ZguDPH91pO" +
            "cVf4X4TtWcZsavu3ga%2BPJ9b0ME0AWFYF%0AT1LXDE1tx7emgefr%2Fqwdu9AB1LSubcMKfHts%2Fek6Vgu1A%2BhI94OR8%2BkwEXFY8iwI8gAwJKx%2B6fVB%0Ami65FGNtIAHJFbFbkpr5eMbUshw%2BLXfmt3OFJUVSRVlSOji51KfmjT61GKGGdnueCAkyJniICcKA%0AhZsfAB%2FyF8bD1gvk8B2JuAv7HMu" +
            "%2FcadXgT25ltqE1oQBltUBGShSF27b48CA6baQ%2F4JiAlrE66bK%0AWJMJUlRZVmQJ85oWcVZ6h7TvvzqGqK%2BN%2Bdoh7IvRzPJd1788Xi3ucNgB%2BMYe2icwnQ8ooH87aa%2B%2F%0ATh2pad76tW6P9IvRAS5CGpE1RRNQlwTrPvSi2xPPhbuwLGm%2B1TdhFId3cf18kCRe5UZnrMJ8GaVL%0A9lAaRUnEGo" +
            "Mi7PXDcF5m%2BRb4kJfMpu4bEN0ZEs6Q2Ia6pGFcruoWglBb465pHpZRlhpZlZY1rZSD%0AsZM8W1RzZmKGZeOEILlt8nsVxlG5rfHbiin4HdENjUElob3cS7mtM8KixsBkRVTU9sAWyQ8Ar2ke%0A3Ud0wfS0pZ43uRrTcpUtQMHyNN%2FOY8rnBQLmfcXTMKUFzTcUnxIKp4TigfA5NOZiFS1XPk3W7Vo1%0A1lEKA" +
            "adhDCARcCedM4WoME2xMwcJrgVZWkZpRd00jtJnhMKB3OVeTOn62RLKUVJeDitlxFk0xnH2%0A9EogSfi3GRU8Q%2FQ6ixtp%2BgztzXNKUzNKIIj7iMWkMoMspVcUKriOwzl1qqQZl8Ewo8rzHSMJaYQA%0AXcIy2MlVBTHzdc7zYGRZbGZPrOyY7MUmZXMxaRwy8sj1gB3d9CX1VzktVlm84KWW5b6i8HKvn5Mw%0A" +
            "yp7ocywCOtDN1uu9TmS6nO6IsmOleCydhHmY1AuB9FWxrxHE3wT%2BCd5gCfWxDP%2Fe0fNQc7ow2jyE%0A5x6B3Ki4jmdxE%2BYpeHbTpsIguqUxVBPWTpFxKWIvruK1GGeLXWkLXroJy4EXbuieEQypoPMqh2W5%0AmyqXsWaxX8eAe4Yw%2FNZPlzazoYfx1lDldJe9qqBHNVHVvqbx0aA1w23RRLYBNlh5vs8l1A" +
            "ZopbLc%0AqGw6qC%2F2QSaIkK4%2BBtV7BtzJpiYZ74Sqshc42VMtQ5LG5vlUZ7W9GvahABzpKzJ3CF1JULkfwtwr%0AEnxUwH9fJExUmzIqq1h4YSrvIuWmPLzGrX209F8450PJDkmCTzKf8WsqDr7ltHidTLX%2BgE9d9oie%0AO%2FT59g2eYbpxdXwYeOvBKGr%2FcW%2FYgLMtaHv%2F%2BUzMM4TOkfyBno6mQ" +
            "TqA7zbQ7sy4PHVeEgRN6wA%2F%0AcW%2Bs6cXM910nmEwtzzvto8sMDH1sTfXAnVjOKXC1S3LY9sq3gotpfar8QPrMvAsWMsDbkJrjlChd%0AwNlGnp1ZgC7%2BCJL%2BsaFzdO%2FGnvwC2CboY%2BS3zjbvkpAdqD822BpybMPe%2BIOz2xxsZxPeUYJLm5Hw%0Atk1oCcldSP3Cge%2BaehtewWKXZtWgu%2FWZPJ" +
            "j5RvtIokiwUYbNcpdqHsbfzvo5Fs7JB0A3wR908x0I%0ATKETFVk%2FfGvhY9ylF45co8a12wf54PFqRe7vlc3j1cPjZJST%2B0og4TYu5G1wdjV5LPL7RA7vgk3%2B%0A6IiL%2B7tv9rcwv%2FJnquOZy9IdVlXwaVv8USWfk2D7mU6L8eXnB3qmbO%2Fp%2FNs4xKVy91BMvsFfVKiK%0AvM42l2dnofeoisE%2FS" +
            "2vx6ecm9LW%2BrAzXa35TuZ4%2FLNn1IwwM00WeRYug2BYwY3YNCts9Gz4WL%2B40%0A9QmQ44%2FAn%2BrDod0moCS%2BdYd2GEyvd5hbBjo9BUq0bqD8quEYFiPhvzPtFO419KaaY%2BbBMunArzas%0Aox%2BuvkFX4BeAR9X%2BGQ4x9BZz5lkySOlTDJiDdVas14OkTIrBPI5oWg5SDaF32DTz2DXL8VMJC281%" +
            "0Ay%2Fc2qK%2FyVBMVaJUfT1VRVDAW37oS%2Fd90lUSkqqr4Kxgrym9enHYgrTiQB52xX2D67tj7WbY2PW9e%0AFWWWAP2%2B%2FvjtX1BLBwg5UYp66AYAAC4aAABQSwECFAAUAAgICADUE6haOVGKeugGAAAuGgAAJAAA%0AAAAAAAAAAAAAAAAAAAAAODRhZDM1YmYtYjhmYi00NWQ0LWI4ZDEtMDMzNTU2Njc4ZT" +
            "ExUEsFBgAA%0AAAABAAEAUgAAADoHAAAAAA%3D%3D%0A";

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
