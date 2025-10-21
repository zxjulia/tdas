package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAO6MUFsAAAAAAAAAAAAAAAAkAAAAMGE1OGRjZDEtNGNmYi00N2JiLWI2MzktMTQz%0AZmRiMWY0YzQwtVltd6JKEv6%2Bv2KOX5dwupv3%2BUYA73Ci4BVMNntzD4doJ3IGwQE013n571vdoGI0%0AuhlmTGK0q%2Fup6qqnuqubb708mfU%2B9vqS7pjYUG0kyaqq9W3Dxrqj67JtI2S\n" +
            "b17JlXiuygw0DOZoh%0Ay7ahO5KOZdMxsKUbek%2FolRngeKauIXhhRcfQtlqmeTwLkwUFGUFEwQirWJMMYoA0L57FGV0nU5D%2B%0A9a2XVHTxmW6g52NcVbTYRPEyicpN%2BX2axmX5PUujx%2Fns%2B8scOkZpUlYAsY7TFcPGAhEkQRYUQRU0%0AQRcMASMBYwETAUvQrwITyipeLE%2FZAaIyfgaYbJWmP4T%2F\n" +
            "25J1nlbRLHl6imhRfKdZ%2FJjStk2%2FSy8I%0AIybPVnGV5Nk7NesdNBe0BL%2FH2ZT%2BxJS7KIYxv1fjnMZpNY9%2BKb7t3DoDf%2BSMo6FvOy1Q1AE0CP2x%0A%2BYfDICcDJ3K9vt9C%2FvbQe3q5pUUJvHjofXzooX%2BQgQ5eDz3hoZcmT5Sl5bYP%2FsDeuGgRZyt3thXw%0AXN61e3EzpO%2Bp5Pr6ofejw\n" +
            "0xGk%2BBTZLuB5XueY4WOHVn%2BxAuD1nRIV%2FjfhB041mTshvdRaA4hvocB%0AAMBqVdYO7OihseuFQJ8gNMPJr7IdWOlaThS6Q%2Be%2Fvtem5b%2F1DrADM4wG3h%2BHrkjjivuBqCIikiKp%0ANfmyZ96KsSHKWNUMo5ubmhkF1thxPD4xfxK2vYVlTdYlVda6hPw%2BiPp3kWu3F4epJhuKOpW7rBKc%0AS050\n" +
            "7fthdOuMA9f3WipukSQijEQkoyuEFBHSsbsumMexJqv4IImgTBd1pbsKczQ6oWPImw1RkUSC%0ARLULjT%2BZY%2FvOBE2Q4n23zTuEiIol3McEHKfA3%2FaH9PkLY%2FaOcP0NEfYJSbiLXz0nvPPHN5E7upXb%0A%2FDCIiFVdVGCuXdZ8PzS3zoxu8WGKzeoM8wyMPoyKPDJxvcKXq8d1vQbV3%2BsvNhaxqCrd8i\n" +
            "1wh5EF%0A7m8Z8hdYAmgJV6KrMiIGMFZCqiaT2pw0r4LDhVF4c4xivDXm7w5mXw8mTghZ9ul4PeUk%2FVncO7fv%0A%2FmLILZ%2FC%2B1F7ge6U%2Bk3dYN6a7sC8HrRxZQVrRJEgYbq41wxhr7o%2FUZHEs3gJhZZNKzqtrHlcPO9r%0Aj6u66DjowmJeS2f8e8L2C%2BjU1GvmOk5SVqbVm0jD70bI4WEAUzBIFgn\n" +
            "LDo3s5f6SFrxqtvJVVtXE%0AIsoBBGTRbDVlfeytHQRLB13%2BXMVpUm22tNwLxlBGDuiapiACy%2FaCoC7HvIFzSzyN4RHFIAdjW1SX%0A2u1QziVPCZ3t3VIPmzZTHdJqnrOCjU3zCeJyXY8b7Gs8Zkhd4Y5pSYs1xacayalG6aBxZyPTNU%2Be%0A5yFdLNs%2Bb3onGViQxel4d2AAgaoySbntzlxUN%2BQZxHhF\n" +
            "%2FSxNsh1C6YEfiyCldLnrCaHhhMgzhxfq%0As6Zzmr%2B8Ycgi%2FsdOSu4qepunTWu2gw6mBaWZnSzAiKeE26SzHnlGbyiEc5nGU%2BqtFiCQ4cUkMNRa%0AFcWWXYSQphXwK0iOrYCdhEGyLLgzrDxP7fyF0QAr%2B%2Baa8TZN4w2nDJds%2BWdCoszhzDXP07ogN1Q4%0A0dbRX%2B5cMchf6M4aFR3IJsvlXsY\n" +
            "nVtAtb7Y8lY5bR3ERL7hGBc7TmmAoSNB0QTf4JwN%2B4YCtwvQ0%0ARdAl3sj%2BkVoMZ24QMTm3tKAzazNNKc84Pn2sgG90XJszu4uLDBT7WRNmaLqnKYQUkqnkxxjMDy5c%0AxOMxzGe04WDJ4zdiLgjiNd3TgiGVdLoqIE93GSnw6ryo9okNuFcIXzVnn13pziIEKxtfLFYF6yux%0AplVJj2ICq4tR17UgteNN2X\n" +
            "CM3Q44RbF3JYRdBncx3%2BhsOkiQBIIEIvG7CgjOpQ71Pl6TjIVTImjf%0A4OUvTVvtqpfaq%2B2U2JvCdWkqYYpk0KBzPaAbIioTFmvAgBlDU92VUVnH5FVXdWsp78rNa9S6R%2Fn%2F%0ASjkfqmyRZPik8hm%2FJeLgG06Lt8lUy9t8QmfrHO3Clun3Q15iws5mWjfHR8iz2%2BUF8F392oCzY0v7%0AzAJQVxhdY\n" +
            "fUKyx%2Blszv%2FOzUdTUM9W%2B9fclJz6vIn1qdTx2yogWVy9uB1QcHIv3PG15MwhOJ3NHaC%0A4JQW5Xz5fkGFZQ6dsRn5I8c7Ba4qitHFQ6zyCuGEN65vJF47CMsdwCfBNbMbFLDDwTE4Ms5ef150%0AzJj5wwPehANw%2FYlbFKmTb7iC4M4d%2Fdrkatt9wimwYnQhJLuVOYFKpO6oQxdq6BNuVhQsI9SFKM0l%\n" +
            "0AyWTEV5rok8toed%2B2Hw5g%2BtkboPdpCH3bbOPLmqF2cVAD79c3PNEktNrGw16kIk2Sz14pvGsCbSp%2B%0ARBKUf7%2FM%2BFfrfAOidDKeL5PnlgJJM7q4f%2BBbNfDBDVgU3X2Wvzzq1Zeb1dXa0sqYvMjxJl3FFv7y%0AJVyWhfp1vQ4jrdgMk%2Bom%2FyJnE%2BIRZ56H97kx2Kz8ZFNNC19VimE1vNnIRT\n" +
            "CWlWJdPtleoqt4TcOF%0AfLP5WkabKnoM0kIdKboK%2F7Xw5ev88%2FzchNSjCf1dP3OKl0v%2BwGk5%2FfzMbrRhYJzNijyZsQcPMGMY%0AyCpBFz6Wrx5NsQus8D9RODb7fbfNQNjmzibPgTW93qFzGer4FKouk7Mb20VUfjlxjAv5op5dty8C%0Ab%2B%2BjrHc82jiOyJuwnnmYgWJX4FeARwF%2FD40Yeos803w\n" +
            "hZvQlBUxxmZfLpbioFqU4TROaVWJmIHSB%0AUJOA3cycWPTJ2TXnwjPEN6kKFQeRz1%2B%2B%2Fhxb4cgnIelswfGzhCWarMjG2UL1ZykrqVj9PayVRFXs%0AjP0KM%2FSHwXvp2qx701VZ5Qvg398%2F%2FvU%2FUEsHCMTCStJMCAAA%2BR8AAFBLAQIUABQACAgIAO6MUFvE%0AwkrSTAgAAPkfAAAkAAAAAAAAAA\n" +
            "AAAAAAAAAAAAAwYTU4ZGNkMS00Y2ZiLTQ3YmItYjYzOS0xNDNm%0AZGIxZjRjNDBQSwUGAAAAAAEAAQBSAAAAnggAAAAA%0A";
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
