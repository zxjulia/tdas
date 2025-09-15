package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAEU4KlsAAAAAAAAAAAAAAAAkAAAANTljNjQyYWItNWRiNS00NDYyLThiNzAtY2Zm%0AOWNmZTVmM2VhtZhbc6JIFIDf91dM%2BZxQ3dzJGwJGNggONHHdMUURJQkbBBQ0k52a%2F77dYDKgBjfp%0ADFYM9uXrPhfOOfSPXhYvehe9AScbKlREHXC8KEoDXdGhbMgyr%2BsA6Gqf19S%2\n" +
            "BwBtQUYAhKTyvK7LB%0AyZBXDQVqsiL3znpFijn2oK8BfLGCzOG2TZ5k4QLFywj3sbgVKBAACbAQ4N5sfc8som08x73ffvTi%0AMlo%2BRs94pG5cG5YzNtxg5OgGHrkNkw1BQHxfYlpRhsv8GBJ3FeE9HppukuTnWRPqIcdVLw2C9C0j%0AMO2B0yD%2FmPXunq6jdRFn6ax3MeuB70ABrWvWO5v1kvguIvK8jIFfyF\n" +
            "fVtQzTjbl46cAXFF7b7XA3%0ARf0T6bw76%2F2kkGTse8NANz3NsW1DQ4YeaI5vI%2B%2BTFFXhfxPbMzTfNdE0QOoI27dtAAwsN0WtQEoN%0AuaaNsPt4SEV%2Bc%2B8sBRR7pakZATJHxt%2BO3XRLCqilosCyL9uKSMKy0gIrMoDlBKjUrpfeV60QKgwP%0ARUkR6JS0k8fTXMOwK7EcHzU2IhIfpuAPVVefqK5Bf\n" +
            "GlgNkXE8UGGAhxAFkAg4z%2FyYclnUF0Qkm8A%0A61%2B4Hd8BDlb%2FKTZkG2jiuFeBOb7mm%2F6ssAwUZUZgeI7Gtc1RoGGRG%2BRv2JaYFldmk0WehE%2BJBAbA%0A8pVJiyQrvbbXn705h2PfmnNDse2%2B5RvIcdDw8GFxqLQ9MQfmEab9CQZE0%2FFnZwX1WjUttW81uYos%0ASoKkcApN1OirCEei6ZF8cxuW\n" +
            "ZbR%2BVrdhnIS3SZ0fxDqX7PqGUZiUD%2FVTv0tAux4nj9ZhiZOVlm3S%0AsnYFtj1kvM4WmzkZo4dlTWc5nm0O%2BboJk7h8rhdodnh1ErQtyAEySRAEkWsN%2BOWBLSJOofFdHC1I%0Af9Tgzh%2FC9X2c3o%2Bi8iEjSRKQxud5ElUC4AZWxC0PlcCvcBY3xYW2m7ubFRd2tI3WXhJF%2BWsTFraM%0AKmGNlCjzZ\n" +
            "Yn8td3KnqK1FS9jspjQ7vPz%2FFefTPpecxGHf2yzpMTmxb8kTmS7Yi5QTribM0BVTMRe%0AoWpXh8m1K%2BCegr8G3B2chPRm7sOocyCfs9I5ELEGPnGld9UIJ3W0S0iOrw2P1h%2BcxEoU%2FLEzMdy%2B%0Aj5BjB2PX8LxjiyiSTLGEpo4MVw0GrmOjqoa1Guj7OeBAOEvp%2BX2i%2ByN4dgk%2FA48rcPuoAVh\n" +
            "F5GkM%0ATGIuMoK%2BW1eae3ihK9yeYvten%2Bwb801s3gM2y1HtnOR3Us5gp0cW9pzDBXi2q4b4X3xvYo4PwTQe%0A39z2EXPSRIKq0j5kitTIkYnT5hEFQ16mge%2BKXn9cRcdgaBJnnDYNyAFOgTQP%2F94SyNHV5gIsD6hi%0Ayw7v1CV74COtqR1csPCyJCo0AbgtQDM5XQBwwdF4Ynvze8lpB4Eczear6N4VAj\n" +
            "hAEwEsR6u5ZrPQ%0AX4lawl9NltvV5XIlOkJ5JS0LUfp3c5Wm5%2BOIFy32WRwPg%2B25NOUUZ7taWNOVPZxk2a2bZQhtRtvR%0A1vmn3Iwc%2F6m4%2BpqMrOF3S1S2d5YD5iFb3k4gv1p%2Bl67E7fp2UgTBZb66Ex8zZz3VTOGxSyD5QKCb%0A%2BuglzPPq3CWfP96T8wk8MUwX6yxeBMVzgSUmhzq4DDLxbbF3Q\n" +
            "qOOsXP8FSBXHQzMlgPyndptbabX%0Aa%2BuWQN1j0Hrex6HVq8gRLMfRca9xhKp9rHVK1RlPD83xJtZW208fQwveAx5Y%2Bz0%2BROgNz5lnSyaN%0AnhLMTPOSmWdpuc4SZpMv8HsAMw%2BLqDjhTr5H3sMOE6rUFW9OvX11WAnSvNV1mAkygKFm7zG1Wp1%2B%0Apc33oTsMxeRZkefMslwWzDyJo7RkUqU68vmAnc\n" +
            "SuR%2Bn%2FiHw0nOBMLHYWVB8LKFCSFCj8jpgi8Ryn%0AyMrvCCuc%2BI4tv8tlOUZkqNl7TOSMvE8NKS%2BDu73zDbNA4UQOUT5oFJp3lRNBBNCy95ijevQXDT%2Fo%0A0fp97JuXomG%2BKcpsiRV%2F8%2FOP%2FwBQSwcIPQReY9UFAAA9GgAAUEsBAhQAFAAICAgARTgqWz0EXmPV%0ABQAAPRoAACQAAAAAAAA\n" +
            "AAAAAAAAAAAAAADU5YzY0MmFiLTVkYjUtNDQ2Mi04YjcwLWNmZjljZmU1%0AZjNlYVBLBQYAAAAAAQABAFIAAAAnBgAAAAA%3D%0A";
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
