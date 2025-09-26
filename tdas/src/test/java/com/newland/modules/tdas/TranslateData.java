package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAEZPMVsAAAAAAAAAAAAAAAAkAAAANjUyOGFmNTgtMTc4MS00YWQ1LThlMjctZmY2%0AZjk4OGI3YTE5tVhbc5tKDH4%2Fv6LD63GZ3YXl0jfMpWVig2uwc3LqDEPtPQlTDB7AyX\n" +
            "ja%2FvejBbvG%0AlzhJaZxJApL2k1bSaiV%2FF%2FJkIXwQZMO2DKr3%2B7JlmRamDjJkQlVCdY1SrFBDR4qJqW47FkWOoSFq%0A646JVYcQWe4TRegJZQY4nqoRhHUESyjQ1qs0jxdhsmTAI4hQpGMV6VTDBL\n" +
            "h5cScu2EMyB%2B6X70JS%0AseU3tgFJy57aA39kj6Ohb9kg%2BRCnaw6B4LkCtLKKl6tjSAxMYJXxHYhm6zT92WuDBqE%2FNj7aHHIy%0AsCPXc%2FwW8vefHaBHk%2BBTZLmB6XuebYa2FZn%2BxAuDFj7uCv\n" +
            "9G2IFtTsZueBOFxhAc3vbITADAal3O%0AhA8zAc2ETh4au14I8QxCI5y0bScdQCFNXNOOQndo%2F%2Bt77Tz5W%2BsOG5hj2%2FZqdH8Stt1NEHy6%2BPwm%0AiJzryLVaoKpO4dDIiOpdg2lHfd8Po6k9Dlzf\n" +
            "a6mYIiyi%2BlfprgPsP9UQzN9RURIlKuqi1V2HMRqd%0AUTKsybqIQRUSVamDnk%2FG2Lo2QNNBKAz1T0DCeXXcj%2B3ahYiENexA%2BmDIH7z9kRBx6g%2FG%2FC%2FCzRsC%0AqQ5meHZ47Y%2BvInc0ldup\n" +
            "qxMRK5ooYbFLDvSNwO4b3tW5FDA1pLyfqqboQaZh0KTNsiAQp0jstCFz%0AAvV7CBXkIFT5AytKFpddcs0dRiYELQra2%2FjRAREKhtuC0hRZlimSIdiyLqs%2F9u9U0ZUu6bszvaXs%0AC1RtQEvqmn2keSb0\n" +
            "oKSneRUclvXe%2BTW1dU%2Btub1kNnpRfR345tXpfeA7Tgfo%2FmBih1D9Pv1p4GvX%0Acc9geh0gd0c0vBm1r66Lh%2BQZyF2LY0wNd2D0B21cmSpE0ogmX7waX6gg9ENj0L69lDplZP1iVXku%0AeEYILcLN\n" +
            "SWc2E77GVcWKjfEQJ2n8NWV1GkIRrbNzyzTv4%2BIuye54szlIlkkFQirZ80dFvljPqyTP%0ArLhqEAghehvi8zpOk2qzS%2FI9I8hqmjfAmPBFUL0xPhDYnw6pTZ%2ByIvkvYQvOZy3c%2BdbYIavu8wUw%0A\n" +
            "EBDvWZxW92NWsuKBAfwHTDHVVASOO%2BaSi1zpPPeXkdwrSQb2ZXEKSxIIVjZnx4uScufSrX1AyLMq%0AydbMz9IkY7%2FIHoMyHKSMrbakPGNXbDNmqzSeM2%2B95NAYcwYITvO0ggzYxQj0ScBZFbVFZp6nV\n" +
            "v6Y%0A1cbsyRar2LyyWBrz6ChcR8F2ThyA%2BhTI0il1FBfxsqlrWg8SpgddVk%2BHR9w8YgTPBP4rwHtepI5d%0AwRbmZp4yM19nfAP8Mm%2FI13GRgWY%2F27oBSDcsTfPHMVxRebaV3UrXvhnmC7YNSMnm6\n" +
            "wKyb7cb7q5f%0A%2FTffGpyTFSuAUPAlEkdZl8yKN%2BVW3UPjWO5TrPLlj4097ZOxdwjsiPZUBXamIRn1iNaDR0LhrafK%0A8KhqYKhEOakRVbmLuCcORGvHoZ1o7aCtWvckw46Ua7TxcIPEgbiKp1k1%2BKZ\n" +
            "26EEA1NqjDeMgBBcH%0AlmeKEdxORgitzWG%2F8f5SdUb6CeRtM%2BTGq1U94a7m3%2B68uB6G5%2FlSzNhjGmcLscqXpThPE5ZVIJrA%0ATLzM%2BUAN0XfBoPJoOub97yTgZfh1kyC5vONWtw3AB2M3lv8Qr\n" +
            "mcMD3BFJHbGPsKELjEwa18aI9dq%0APPkK%2BFuu4HycslUl7oR%2FKzpEe6P4XJwZu4UHdcU%2Bwhw20u9MxstDt9hATIo8WUTlpgSVz8Qk%2FCcK%0Ax4bjuObBPHRxfjw80YJwurvxOVQJJuyXF4pzsHW7e\n" +
            "QosQ6lTLn3z8DzyExn0ctBXZRDkT0fgI8CT%0AkL%2BmGD99tMVVXq5W4rLaF%2BJMr7%2Fj%2BY1jLkkXu%2BAXnJmzuSpp2hvkKpaR3i2jnshVomlIvTRr%2FHau%0ASgqmb5OukqiInbHP3EevzdNt2zBfl\n" +
            "9AaQOLd%2Fvzrf1BLBwgwmAgCpwUAAKkXAABQSwECFAAUAAgI%0ACABGTzFbMJgIAqcFAACpFwAAJAAAAAAAAAAAAAAAAAAAAAAANjUyOGFmNTgtMTc4MS00YWQ1LThl%0AMjctZmY2Zjk4OGI3YTE5UEsFBgA\n" +
            "AAAABAAEAUgAAAPkFAAAAAA%3D%3D%0A";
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
