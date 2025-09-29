package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIADdSLFsAAAAAAAAAAAAAAAAkAAAAMjRlYjA1YmItNzhlMC00ZWZmLTk1NWQtNGNi%0AYmYxZTcwM2JltVhbU6NIFH7fX7GV54Tqbm7BNwJkpYzAAtF1xikKk1ZxCCAXY2pq%2FvueBlRiMoku%0AswlS8ZzmO93fufRpfgzSaDk4GWiiYKjj6VSQDZEIkoCnE1XBk7E4MQwiShKv84YsT0ReRzqa6oKs%0AqioRic4rhKhIx4PhoEgAxzqdaAg%2BgqwoIKuyOA2XfrSioCOIiEjBBCMsCzJo0%2FyOW9KnaAHarz8G%0AUUlX3%2BkGRjpz7zTQTU%2BzLcvQfEMPNHtu%2BR488xTGFQND8LsE3KIMV9k%2BcFAV4R0MTao4%2Fjncgf%2Bf%0AsD1Dm7umfxX46rljuB3UH9cDACyr4npwcj1A14OffZbgmpZvuIHnq%2F78d81dNy5MzQhsK%2FDNcyOY%0A%2B1oHGMuiLI15JMn9LTD4L7ZldOB7gM5UP5hZf21THYdlzfOI8JwoKKKArwdDECd3jViQOCIoRFb6%0A%2BaFdkKe5htHQZs%2F9zkwIFmRhzEtCH9ZOVVe%2FVF2DxezU7C4UIR5hEU8xQRiN4Y99CftO6w%2FG7I5w%0A8x8MJuyOMRKYFOEek7IM%2F9J2zwLTuRC6YYI4xGGicP3QdWOqzmd%2BoDpWB7wqaJZukjKnS8ot0hV3%0Ak%2FdJVfM80IDajoGvEDmAFtUxMpYk4BRJQK6AkFLHT5rRPCzT3FzWQ2QiIFHmsUB4RSSkHlJEd0kY%0AezDJ5K68b6INnNLo4rT03opAE5NF0phTRBGJvCDz4FWRF%2FFYhIdgyr%2BaEpb3YbLC8q0HK5PZ3PBt%0A2z%2FdrS32dNoD%2BNKcmnswrUOQ0sdi0L9yurVE6AHp%2Bbar%2FmUE6oVqztTJrIuryEiCrU0YHyyyRwxM%0AVB8K91VgWlN7u2TdhGVJ8436FEZxeBPT2p08qp3c6rT7ML%2BLkju2o86iVcRqnEze9Kc0jNuYU5Tu%0Ag3Ydt1GaaGmVlG30YbE7xMnTZbVgY%2FSwbIwTQSTdIX9XYRyVm07stgqvCWFrhmSePYR4SdqyvxP0%0ArfyC5tFtRJdMTzvqxWYR03quIBREkNzXS3vFkUAUJQABuebSIgJXJAuGQBTMVMULVSBCjSBNyiip%0AqJ3EUUJfxRZ9orkXU5qBqHkUmChpzYSRMEcs28HJ61BvkVOa6NEKQG8jZkNiA9KEntGNS7M4XFCr%0AWrXPpfDYRRqXEBEvTlOgRwJNltdr0NI01tM1IxGLb2KdsmnoNA43Lxay16nN0jXNX%2BDItm6eZW86%0Anulyumj5mMEiYibelTphHq7agjX81SWLwzHPfsBdIewH3DGsZsTIq0GXWtd7sD%2BJYxmNcTOP5WWY%0AJ2DRTlp2QHRF4zhduzQs0poD1kE2qprJ83T54q%2BiJt5ha%2FfCJ%2FrmH2a8oIsqh%2Fh8WWItK8O8fAto%0AwB0hDFdTOl%2BiSYB%2FIEPrJKnyOoyYH2C%2F0cNN0dp%2BalzIUg7KNAjWzUq6SfkhCl8vNAR3j9laobFC%0AQ%2FAUIUPCRENZYVLCpPKQSA21rUFzJ%2B6Pm30xxVyFWhsSM1ETDdem9sGvPdfot5x3sHE6VmftqV%2F3%0ANFAOVe3sk034EfDXhqkFZ31Ztyl7jYIRQidI%2FI2WdpZxsAk6xlHbVdpz7XTfOUUQDjfjR%2BAd%2B9Jw%0AJ3Pfh4bfcQ3P22tjzPcwoannhqsGtmNY%2B8AJ34setlX7RjBxm%2FPcbwyguTdhkwZ4E8jZgR73osRl%0ATFgQLv4MSN%2FDiiz1xfcuTWePL3%2FTtHeRpT7Q9Vl2F5PHfRKzAT03odfaQzEWRLmPE9tj39xpTsqn%0AJovFq26rSHiioD7Z%2Bc6Eb%2Btq1wAPvWif5NmG71IzPkHkROiT9dvvEbYKbw2CsYRFRPqWrkMZinst%0AYGZrDa7ZPRzmkp0Kki7JwQ0fnDkPxaMklbePD%2BUj%2F%2FAoOZlkPz5X4c2oGskL3pLD%2FCoYjYSb58zi%0AfVyukuQLb60pkRNxdh8XzmS98Mg6z811cDp7%2BHJ7L9pnuDobPRdnD3IgV3kgzcbBrcyndGNH1eaT%0AfH1r3q%2BFWVa%2FXMsW3%2B%2BssH4Pd5PXZ2dobupzNLvdxvSZSxSJ1UzWFJlARfHupZzqOMHcY2ej3fRX%0ABJjDwYQ6cjhk4L6rTqfm1jsnDOdd%2BeO1ZTDYRb2AAtCEiL4V5uyNCXz6VIEuvKVuZxHhMDceWUDp%0ASPNHTk8r79AvaLKkB1997IkHhtqJgjBZ5mm0DIpNAaaO%2BH3XNaKgfDwgP%2BGXPrv2AX8gri%2FwO8Ad%0A%2Bnq4gmVjQtcxYHIFjW8X93Tx%2Fb9lIsZKzyz8hV8OOvsTsO%2FzhCNcX%2Bh3kFbD5J8eMKm1TH4C%2FpBz%0AsrTIMm5VrgpuEUc0KaFmomM10%2F9nb2VTJOHjIbkvgdx9uEQh4ie2vn24eyYLAJKCPt6VfiLfealX%0Al3QgtHhO4npjv8P07XPvs7nebsSLqijTFcTHt59%2F%2FAtQSwcIMFbs3f4GAAB2GwAAUEsBAhQAFAAI%0ACAgAN1IsWzBW7N3%2BBgAAdhsAACQAAAAAAAAAAAAAAAAAAAAAADI0ZWIwNWJiLTc4ZTAtNGVmZi05%0ANTVkLTRjYmJmMWU3MDNiZVBLBQYAAAAAAQABAFIAAABQBwAAAAA%3D%0A";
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
