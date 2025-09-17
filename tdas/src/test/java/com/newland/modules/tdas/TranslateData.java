package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIADlNMVsAAAAAAAAAAAAAAAAkAAAANjdlMWI4MDItNWEyOS00OTIyLWE1NDktMjQ4%0ANmRhYmNjZjVkvVptU6NIF%2F2%2BvyKVr89I0bw04DdCQFkTyALRdUeLYpI2skOA4SVOnJr%2F%2FlwgUaIY%0Aja2LZaq8tzl9%2B%2FTp27c7%2Fuon4bx%2F3BdUfaiKymAgDIfaEIkGqwqcKHGiIosiwqKqsFhDoqIbQ5E1%0AVJkVdcXQkGRwnCAMONz%2F0s9jwLE0RWLhQUhQwFamURLMvXBJwMexnMgqSGIVAYkIvEm2YOZkFc7A%0A%2B%2FVXPyzI8jtZQ8uhfq6P7Inu%2BGN7qEPLVRCVFUT1VgFoeREs0y5IcOXBAprGZRT9%2FtIGdT3bUU%2F0%0ACnI60n3TMuwW8q%2Br%2Fs3dOcnyMImv%2BsdXffYnq7A7z1X%2Fy1U%2FCm9INZ5tG9SrPmrXMohLc751VCSI%0AD3Yr2Lzyl475weCq%2F5tiJJOpe%2BoPTVezLUvXPH3oa%2FbU8twPIqqG%2FyRsV9emjuld%2Bp46hvndnQAA%0ALMq8IZCSIce0PJCP66netB07RwEKqjQ13ffMsf6PbbVl%2BT%2BZAnakev7IOtmlIgqKmgcOMyzH87LS%0AiC9e1FaEFEaAVSkiOpo2I3I1R9etemD21GuzhQRJkHksSBSdnKrO8EJ19EpShtkeJ8tyGF43EMci%0AFsNv8wPgRv0gZLQetmplsDyi0Z%2Blexe2c%2Babk3OhLWmFYxCWGR4xiMdUjBrqdOT56sRqwc%2BKmBQ0%0Aq8Yc%2BxrQ2IL8CiIBtLDWg4xFnkesyAoyhzFfayWPksLdXVBfXnxHajJYkpIsKJJsk8UEmBMkcpyC%0AIN%2BLcgMbLuIgcouMxIvitm52tFHnkx4byLzJprIiY5bnECeICuIFQRARhPn7moKUwWiqe7btnT5f%0A5bZhUABfmIbZgWl9gOy8y8lHb2fquWqO1MGojatIoiQC25il4Vf1IIVedmyU34KiINlaXQVhFHyL%0Amo1NaUSw8Wm3QbYI40W1VY7CZVhlM%2FbRbddCg61WS8q42OhFEXAb4q8yiMJivVXvo8MhQTQiKxLt%0AYrakx7ebw6Ye3oRkXvlJC222CXFMitukEjwHxlvALm4dkpNsRdCmgx0j12Xkd4wPkdSmcHHrkWXa%0AZmTjCmOID1YTgIQwQ%2FHswZFvW4MBNYYkLsK4JHYchfFjOwt4yNyIkPSh5SRLCjKryNXjanbmm8ZR%0AcvdCHMvg5zDMaz7IebKlNYnJGQGy0yiYEatcbs3QoVZmWXtWKxu8WICS2uY0q0eoJUk0TO7iXeuQ%0AVFEOSRSsHxzbwEfJHXnogNv1TdP00cdXvoxsp7KtiozMtfUsIrXCHm0XQRZDSzt%2BNF2SCLgBVeXJ%0Ao7Ue9TiZbznKyazMQI7tLh7qlUo5sG5qUZfZ9pUyJ8NgvdXBquEH%2FpIURX40WMndpsW6juNZ0I15%0AJ26aPd%2B1Da%2FejmF5q9rZ8%2FKOJmc87PUb8KqkaNcTAHXEykcIHSH2mOM%2FsKdnw5BEGpI2FZE91U67%0ASmCssFRlyMS%2B0J3B1PNsy584uut2dSJgnmYMmjrWHdWHY5TVhS7SlML15uPp%2FsBpzgpPsGWaenjq%0ADqqgAd8Edp6fPqCCoAm9qqOqUhRU442A%2BY4eRIFmDdQduBfmpEOTHxT3c2QOcso%2BcPYN56UOJuAI%0AS406NqGM6KJZgOqfJujN6WU6qdOMf2pWqrxsr1IsynspP6wDzx6qnwBvNycvf%2BppbXYkUWYlBAX6%0Ahw2gneOPeXwsfAD0JvgnOb4BgbMFlXqqHLk3EyCRhv6RrTXAZvtc9QOHS%2FHmmyIFQeyf%2FZ2Vq%2FV9%0AjoNl8SOOksmkWGU%2F1qsf33xM7i%2BRMpz9m6wkrghOUotbhXh0kYtrf5WuTso%2FJa2Q8c%2B7zLstpKP7%0Ae5%2FMw%2FTiZ2Gf3ednN%2F%2BWAY59qSxkCNyHPlOFnZ1OSmfPgOobtd0BXTeXaEGa1jdo6ez7orppghcd%0AsoSqbN4DV94L4nkPqpEsr67poGgxgYT8yZ2bOgGV%2FO17jmoYZluJAuI5zO9NuTtM9%2Fu7PFfAThcw%0A4qTqdkHYWwa8Cl2f1jrAeSTLrLK%2FCngV%2FBwyV6O9nWvIvdvDK7Jrw1rq7qpk9gF3TP8z4CeAL4rg%0AEIlVvbSENUuWzCJJFhFhADFLwnklv5xZBum75CUqvCx8vLg4EdNN%2FQu6wnBMVT5DU4jFEoclXqLJ%0AaXvEhRADXTCQlN%2B%2BlN8ksnEz8QcgPpXURkd%2Bvs6ho%2FeISBYFfl8a2dX1m0WEZXnfZeDrqC%2BISOF4%0AtE9ErwO%2FIzG9JX%2F8V4np2YxTJqSY3EWAyRTJMmdmUUjiArJSyMwhAb6ip6lb3aJ96JcceyaI6sy7%0Ab3UzLEON%2FQTTs8euVnOpTsxhw%2BQB8F3ztN0xViSeh%2FHiPUsdCmNR%2BoRqRETogMPOAYud4zA%2B4Jxw%0AwGqXeZZHAvqkaoRnGZ5BwhGHel%2FZ697XiXPdEwRe4gSJ6qzZobSTup7oTaJg3XOLJCN0%2B0k7I6RJ%0AnqbMsnjMC7HCsu%2FLCdx%2BgbxhhXUqmqu%2B%2F0J0CunevgSkYFGkq65eqoMwjzCW9qbJ9%2Bqax1TXDvs0%0AzWCGGrsjTdLr9UlJvchv3lUH8UiiO051C4mnlOcLIpKhln579jpEQW%2FX5WHbLHckiViS8OckQJdk%0A1X%2FD5D0jA2XcJdn3Q4W1uRCYlTmUQqCa699%2F%2FB9QSwcIq3cgrKYHAADjIwAAUEsBAhQAFAAICAgA%0AOU0xW6t3IKymBwAA4yMAACQAAAAAAAAAAAAAAAAAAAAAADY3ZTFiODAyLTVhMjktNDkyMi1hNTQ5%0ALTI0ODZkYWJjY2Y1ZFBLBQYAAAAAAQABAFIAAAD4BwAAAAA%3D%0A";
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
