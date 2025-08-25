package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAEOLDFsAAAAAAAAAAAAAAAAkAAAANTk3MGZjZmQtOWVlYS00ZmU1LWExMDktOWU2%0AZTZlZmQxYTI53Vjbcts2EH3vV2T01E5jDniDSL9RvMSqJZLlxYrbZDi0CMuseVF4kaNm\n" +
            "8u9dUpJF%0AWoriBupLZT9YC%2FgsdvdgcYAvgzyOBpcDg5d0hZWxhngB46GhyRor6ZIkaBpCmjISVGUkCjory0gf%0AyoKgyZLOS6yg6DKrSrI0eDsoM8AxVbT5sEgEW71M8jDy4pTAGIc4EUksxw45jDCM5s\n" +
            "WCicgqnsPo%0An18GcUXSR7KGmZp%2Bo08sW3eCqaXpMHMVJnUDwcLfFaCVVZguj0HCUBkuYGpWJ8nXt11Q17Mc5Z3e%0AQPoTPRibhtVB%2FvJhkIZZbYYp%2BTC4hC%2FpHH0YfKXwZ%2FvuVaCNXdUyTV31\n" +
            "dC1QLd%2F03DOF08L%2FR9iu%0ArvrO2LsNPGUKVeinCQCrumyTRJkhKPNY1QNvPNX%2FsMxunX%2BVKGAnihdMzHf9VSdh1S6ZwwzieFH8%0AMHgLxmzRGllWZgQWSyx%2FloBc1dF1s43L8r3OOnC7NWgKc%\n" +
            "2BsGxiwYax1QmRMjGd%2Bx0R1txfVgZFle%0AcKM77tgyOy5uEA9ZQwwSxQuERAa2N70viOPQk1q84RkoEWLYM7hQbPuIj2lrlhnMM21MFH6uFEeb%0AKeCpVxGF5c6BCZvbGHdpjBCHWZ41WA7aK26bbPMD4E\n" +
            "b7YVmj8wE7fEc8xVJM3ZtZznUwtm%2BEbmuR%0AOQZ2CyMyHKbaLYbiTzyoUrc6cVaRIiMVs8qj8D7PCDPPUwovI8XVR4p5fYQIIxuxQDXuZ1flENL1%0Aqac4iFMQF5iTXyhcqj6cNVM4vXqsyFekKElY0veX\n" +
            "iaVeB66neH634VuGQZOmia97sPuvzg08Gxvj%0AI5jmGWjp3drnFgfKjTKeKKNJF1fmWBBFgjikIfvOgWd5yqS7aIx2HyqSe57u3B4RNXdhBftprazC%0AOAnvko24EXB7%2FG3H1IewWMTZopFpkziNm4MS7Y\n" +
            "etJSnCKs4zNa%2BzanPwszzfg%2Fi9DpO4Wu9EwX7A%0AIWEyISuS9DHdvYZgu9NvSBHfxyRqxkkHbb5d4pRUD3kEAxwYHwC7enBISYoVYbcOekbumJHvGZ9X%0A0prixYNH0mU3I9uhTVsKEwCJoULZ%2FHmg\n" +
            "3M0GA7sx5FkVZzWxsiTO9vNMyEPhJoQst6Ykf%2FqGtzT8%0ArMVlGzW5yXfJy54B3HlBSKbFKbi6jxvPPGpmQLu8JpD0ZRLOiVmn239sWo9aF0W3uo0NoCtgVNe8%0ALNpI1TxPtPwp61s1UpF5pZEkXG8HCr\n" +
            "IrTbfKBYnU9TwhLWP2tllYZDDTyvamW5JAFoAlZb63tquf%0A5tEuG2UbrZ0%2FQfThiuhZQ%2BRom%2B6SzOsCuNf1%2FyxRG5rAJmkZXBc7vLokWrjeFX21SQJ8G%2FLicG8w%0A86ftjHW7yIOINuZeUDTi\n" +
            "0bUMrz33YS8r0OAPFD1Ng3gWFVvwRpt2oBuoCyRcsPCLL4Vzejq8mLBD%0AmixttbXlq1dHrz0cJyGaRm1bM90Z%2BZ5nmYHt6K57zAsW8MkgxO8IBAXUgRIYjmV67RW3eyIs5ohH%0AIT36qMn%2BIbiI%2BJ\n" +
            "OK93XgcDk3jyWGl05y5zvg7SHpwTXE2VxuX4KLJ8Xsd8B9d9QsGxyACjwEHwpY%0ApsqL06TDBM57E2DNMd4LtPjubGwfAaaj4n7dh9DSSU31HeitWvXtttsEV%2BOmvLcddBENJczT1PSF%0AC8%2FSlJ4DWe\n" +
            "JpirqFtzZ3%2BcD31F7aRUEWJRHTbKd%2BAN3MX4r48oyLf9HsGxAkcTJHs%2Fi2VZ7aU6xI%0AhQ%2F3nA1w7x518cnKyvs7CePZ48W9XZZ2kFarv%2F8W7%2Fk4sN9%2FwsUqXa3ei8M6%2FY03ryQQlHoR2\n" +
            "Z8f%0AoneP8S3J0slw%2BUj4av1bkFW1ZjxOr2efreF1ja0oFq11dXGfVJhfDMOVXFz8JVzYs2UQrGM58fXS%0AF8enAhIOAvq4eeYMl8v2jXM5f1w0b4zwjw5JQYNFb2CofBNm0RuQJUVzO2zUyxiSUL54FW2\n" +
            "eLbz3%0AgecohjHuMpETWE54%2FTYaDPppbnCdY7i8xAHw67vWMeD2%2BncILSDMCdLrG9cx6O2FHmjXeyOmOYC6%0AsKbS2zWIoQV%2BAfjN%2Bv8LHx8bLx1OAUyRx1FQrktw%2FSNcwlg6%2Bfb6Y0wSMX%\n" +
            "2FySexHacRyPPf6svwP%0ASXRQcAryzPOUychTApjMMi%2BXSyat0pKZJzHJKiaT2xeKU4Ty3eaF41BZSTR6%2FJtMZQVeHgqvP19e%0AT1ZBxgLP0zWnbxBWxAIS4OD9LzjLYyqFeYK2zZM8NfYLTM%2Bauv%\n" +
            "2BWr9vDdF6XVZ4CAT9%2B%2FekfUEsH%0ACOpTqjmiBgAAwRwAAFBLAQIUABQACAgIAEOLDFvqU6o5ogYAAMEcAAAkAAAAAAAAAAAAAAAAAAAA%0AAAA1OTcwZmNmZC05ZWVhLTRmZTUtYTEwOS05ZTZlNmVmZ\n" +
            "DFhMjlQSwUGAAAAAAEAAQBSAAAA9AYA%0AAAAA%0A";
        data = data.replaceAll("\n","");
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
