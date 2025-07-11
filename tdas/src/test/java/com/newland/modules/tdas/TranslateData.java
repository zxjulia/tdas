package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAIF261oAAAAAAAAAAAAAAAAkAAAAYzIzNGRmYWYtYWUzZi00MGI0LWIxYzItYTc4%0AMmFiN2RkNmExtVlbc5u6Fn4%2Fv%2BKMXw%2FxSOKeN8ylYeqAD%2BCk2TsdhtqKQ4vBGzCpd6f%2F%2FSwJO8GX%0AOs0h2x47WFr6tC6flpaUH4MinQ8uB4aiO9hGDnZUVSZIsxTNcZBu6Ya" +
            "sjlRFU7BqasZIkTRbIqpI%0AsIVtxzFGIGhblqUNhEGVA45naAqCFxY11rZeZUUyj9IlhT6CiIxUjLEEMxDoLcrFcE6bdAa9f%2F4Y%0ApDVdfqMbkLTsG3vsT%2BwgvvYtGySbJFszCATPNaBVdbJcHUJi6ISuKlmAaL7Osp9CFzSM%2FMD4YDPI%0A6diOXc%2FxO8g%2F7gcPTze0rNIivx9c3g%2FQd6Sjvdf9QL" +
            "gfZOkDZfbsZPC%2F2RfvWib52p3vOpgT5Od2%0AL9kOcTyFjEb3g589LJlMw6vYckPT9zzbjGwrNv2pF4Udc0hf%2BH8IO7TNaeBGd3FkXEN89wMAgPW6%0Aah3Y00OB60VAnzAyoul76Q6sdE07jtxr%2Bw%2Ff69LyP1oP2LERxWPvw74rsqTmfiDKEBFRUlsmZfmC%0At2KsDyWsqKrez01bi0IzsG2PG%2BZPo44" +
            "ifCn3wL8yAuvWCGzGJsftmogQkbCIHQwYSIbP7k0c%2FsKY%0AfSPc%2FkKEPfVQxLOjWz%2F4GLuTG6mjBdbJECvaUMRDrOp9aO1exyYY28H%2BE6IIaCkPmKZIiOhIQiLS%0AwEYezCor6nCf8cIvx2D0qzGfe6g9Gk%2FtyPejq%2BOF4vfy963ruCcwvXcIYXQ36S49%2FA47gnFjuGNj%0ANO7iElmEzU7TlT7u" +
            "NSJIQncntpovSV3TcmM0SZolX7J2a9A0HuNtn%2FmYlIs0X7DNZpwuU5YPVPLS%0A769omdSwW5nFOq9bPmAVdSEmZTFfz5iMldTtHIQQvSvy33WSpfVmx6aXjrDdBb0xxoQN4vvZnsAL%0ADcVuO%2Byh6UNK56yfdnBnW3uuaf1YsF0SQeMjTbL6MaAVLRsK8JeQAg6bYbVcgtcPm2HSSxGJz83P%0A%2BnDJdPEY0" +
            "eWq60SGLmNZU9kSBJk0B3XzJAO8FKKbz44lqt34rbrQUOR1mq%2Bpn2dpTp%2BbPdrQMswo%0AXW2bsqSqnbShe%2BDgCmH%2FDelPwKIIfzF8VNaCJXhqPZoVT68ZsUy%2BW2nFfUtviuywO3%2FWK5yVlOZW%0AugQLHtIFdx6TKHL6kW4CusqSGfXWS4bAQlDAQACsgdo79gEqc%2Feq5J4ziyKziqecT%2FnSbNG" +
            "azmqL%0AZgkjlcKmKOku9mNQh%2BkoHrdOkjJZbpeBgEE1XYYPPOL2ESOt9RbsScLrItx%2FJZ2bm1lG%2BQrh5EKt%0APvPbpMxhZp9r3zbd0Qz8HdCk4gUg5iUf7%2BKuuS7mdEuuirtyUjyBa5OG2jlbwTtGV3S2LmFF7Uxl%0A6M91DbMbsgNfueuS8iBA07qiVrKptggNeN0uyxeHEEnQRAECCl8IvkRBEYgoEA" +
            "WoI2DoIrKgSUxA%0AYgKSIAmqAIOAT4xMmsSd0bTBZFlEA5n7wVPrgy67XuYEL8qCqoA3QRgJRBPgkc2DBFWCR8BAgiiz%0AplZUZWFh3t8T5cFCO1Gux3Za92j1HUxOWETlHdLu16%2B7OPiGB3Ev6CqPYtuxF%2FY%2BhVPoOxEvbCDD%0AG%2BbH4xr5XaqmLTiry7o7E0BdIHKB0QXSL0mfivZwpiMzcK9af1tW%" +
            "2BlPz6tQ5AhKf1Ouc4t%2FawWga%0ARb4XTwI7DE9NIp0vYNH5KUzj2g6MGI6i3klw0geclx%2BRHY%2BC9sB1eMw6W9q8gj0NR0xrwHfBO8eK%0Aa1IvrwTMGR5wJhqD34%2FxNV0%2BWzj9zgThrTs5RlbfSe8TdIT82ccr%2FMx5IoyS2IslLey1C5XkCUcT%0AyNGKePbo8gr%2B9gw4nfA8E1%2B5jJZ33Sl0XS" +
            "dIfr8pIt8yuhPIoozewQK%2FPcHG08jsRlWVCYGKQOsT%0Ag30Dumke6oRL6R2gt8ofpPkWRML9CMTS5LlkIKp9aD%2F2zRbX7Z5%2By9hcKMonvZl8EYvJx4sq3oh1%0As07lhvxdPJgXDc2%2FKpNPulL%2BPfuqf4lQvK4XTXSn332dpso4Wsqbh7zaoHUlOvIftw%2BSNsnkiiRN%0AnPtpFT3KY%2FWbnKhfK6V" +
            "RYtpIf%2F2VlqXSPOmyjYzv6oe3GfS5vYtMVit%2BEbmafVuwCzsYmOTzskjn%0AcbWpwGJ2ywm1nAuP1cGVpTEBcnyKo8BwHHePgKKCfj9pDQb73mWwwSlYAhi%2Fv0GcguVn9GNgUVbI%0A2eusV4FvIFO1RPv9u9tXSNaF9Yz9JTjsC3wAeBTytxCJoXfoMyuWw5w%2BZYA5XBXVajVc1stqOMtS%0AmtfDXOcQ5y" +
            "g1DdkFxanSSTynGXnd6pNklZHCbuP%2BAbqy%2FyCob0jCb2GsqKga0fpp%2FQvSisr5Evj%2F%0A5604VIa9sQ8wI%2F86fCtht7lvtq7qYgkM%2FPzzX%2F8DUEsHCDKEbZL8BgAAFRoAAFBLAQIUABQACAgI%0AAIF261oyhG2S%2FAYAABUaAAAkAAAAAAAAAAAAAAAAAAAAAABjMjM0ZGZhZi1hZTNmLTQwYjQt" +
            "YjFj%0AMi1hNzgyYWI3ZGQ2YTFQSwUGAAAAAAEAAQBSAAAATgcAAAAA%0A";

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
