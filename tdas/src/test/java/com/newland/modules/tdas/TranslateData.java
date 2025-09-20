package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAOxENFsAAAAAAAAAAAAAAAAkAAAAYTQwYTgyZTgtNzA3OC00NGQ2LWJiNTItM2E4%0AOTQxNTJmMzBm3Vltc6LKEv5%2Bf8WWn4k1MzC8fUPEE2oNeBSTm3uyRREZE2oRLMDkpLb2v5%2BeARWj%0AeTskX65bG3W65%2Bme7md6evBXL0%2FintlTLGdoUWMwUIZDe4jpCFkKoRqhhk4\n" +
            "pVqllINXG1HBGQ4pG%0Alo6oY4xsrI0IUZQBUXtSr8wAx7NtFcm6SgxCYWyzTvMoDpIVAxlBhCKDIKTLBlFAmhd3%2FZg9JAuQ%0A%2FvWrl1Rs9ZM9gWbJqirJ7sLbqKpY8RTesyit7sPHe1AJ06SsYPJDlG44qi4ZEkYSxhImEpYlTVIl%0ARaKSLMFXCYFmBebLKlqtT%2FkAojK6A6Bsk6a%2Fpde8eMjTKoyT5T\n" +
            "JkRRGyLLpNWcsR%2FImm4D3kH7NN%0AVCV5dmzsM9dVsBJCGmUL9vULA7WvN9LQ5cjGJvuZ5Y9ZB0tD59IZ%2BxNnGl74Q%2BeT3J8F%2FtT6w%2BGQ%0A87ETut7IbyH%2FuuktHy9ZUQIPbnrmTQ%2F9jQx08LrpSTe9NFkyvtG2Ovgb%2FyNEqyjbuPFWAC9Md%2BNe%0A1Ez501HlweCm97vDSibz2Xk4dGe273m\n" +
            "OHTjD0PbnXjD7JOIK%2BC%2FCnjn2fOoG12FgXUB%2BDxMAgNWm%0ArAPYMUJT1wuAPrPACuZt30k3Vrq2EwbuhfM%2F32vTsjvozJ46jiew%2FXnQglY5kTrgn1vT4ZU1dXhC%0AR%2B4f7TQiomKKR5gijHT4X%2F8jCI%2FECzfv9aseRzLusgU9J7jyp99Dd3KptHe1QfpY1fsy7itaF3K5%0AF6EN621B%2FwW0\n" +
            "ArREkEpXkaYpSKNUpVghYnOWaV7NDnknvTiHGi%2FN%2BdHB7cF47gS%2BH5wf09UfjV4D%0All8HvnJH7glMrwPkNoPB9eTddfkNyG1dti4td2wNxge4CFHMuanrHSwMrACKwfWJkh%2FF0RrOsiGr%0A2KKy76Pibl%2Fcz%2BqqfqDCs15LY%2FEdjkOh1ByJ1kOUpPw0FCq4OTIaoYCHCdzAOFklFShpZC8fRYsq\n" +
            "%0AL57ARFHtnODLPEPqGTLaUOfi5D1lxF%2BzQvQydr7JqpqfGGttlUmRx5sF1xluF0MoUdoqf26iNKme%0A6tltwRQMj9kDS0EElveCWX1oemMsI46GsHHocmu%2FyO1xOHKTZcLifWRrg4smWhesus%2F5ocojtXha%0ApEysDAYMGFhCrgc10Hh%2FMHO%2F6uZkykpWPDB8apCcGpQPBndOc%2BP3yd19wFbrdh4\n" +
            "b7SQDD7Ione5a%0APB4fqBe6hnQsNMrtNC6pB%2FIM%2BLNhfpYm2Q6p9CC8xSxlbL0bgowJsuWZI3qtuJGk%2BeMLDq2iv4dJ%0AKWLILvO0Gc120LNFwVg2TFbgxDLhPskim3nGvjPI8jqNFszbrJqJOcyzN0WxpS1su%2B0woFew7bYS%0AWDCXrAsREjvP0yG0giIa%2B%2BF6Lw1ZGj0JHgnJlpQWbMF76JXv87\n" +
            "TupQwVrhw1yde7QIzzR7ZzR0UH%0Asvl6vZfpXFawLZ225JWPRydREa2ERY1KuiwZFIk3Ij7BGyc8hvNYekMuXC1YbLfZesAGEF5FRQaW%0A%2FawJMQxdsxQyClusFC0oFk2nEIl0XOQxa6hYivRNeAxm0QM7ZEXJFpsCdu9un0qisyqq%2FXYH3DOE%0Az5q%2Bddd28RRB0RQlZFMIY3yTbUp2lBQoXIYqZoN0GD2\n" +
            "VjXF%2BeXOKYh9LyLuiSrBsLOnQEcNdUZEI%0AkYgirpI6RE2TFI0rEK4AErhUcgUqLpp6Hc2HmmU8nzIy9gNe%2FijGiIw1bv6xjmp7R7RcgexImkq4%0AJwqWYG3wUYZ7rKbABw2OGUlWJQJ0E4oadxmTA0V1uwyuWHf3jUn3qATsDROOp1NOFMzxdSxxIE2s%0AFtZfi%2BALfCQgIlwkwJ8EJV4mUi0%2F4NKrbf\n" +
            "NbR7E%2FCkSzCAemZX%2F%2FYOv%2FBviuE23Aea%2Fb7szFSWec%0AYXyGKVSYT7R0tAylS4yaTt2f2%2BenbkeyjmkH%2BIl%2F5UwH8yDwvXAydWazUzbgcO1gwrYunKkVwv3a%0AOwVOOjdzgRMOpvUl8hP5M58NuM8A70JsjmOCXr06vBmTKQ%2BFB3wJxhD1E2FRu8LPrtzJCb%2B7sKXt%0A9gkqdsmkuEKfc\n" +
            "Lcz5IULzfiJAKti%2Br%2FFbu7R84moK%2BG5y5l43c4fMdRPNBD4Q%2BsL4P36GUA4D%2Bx2%0A0DWqy7JCjVcfX3xoAe3Am4SYtMvWPHT%2BWVEXIASrchfnRVl8bfvTLsEf%2B3YN67afHZx14Xp997Yt%0A79nDiLTpys5URfTpC9EhLHQzIqZ8a%2Bqxqd2a%2BLZ5DLHTNvBJbcq1kfxcm%2BotbUU1DRVumiY\n" +
            "zzFtq%0AqsoRNmppq8TUKHTN5q2ghR4%2F19banmBkKoqJkIl1UwVs9FxbV1vajJkx4vBLw4xlkx5jyy3tODIZ%0AwIMbhmks3oqJQkxlaRqyqRomic2F%2BlxbpS1tpPBIy7qJlnDzMbUjvw%2B0I2SqsmlgEZClGbG3Hvgc%0Ac%2BNH%2FTNMtF6L32DWi593%2FJEwTJyyFdyj4m8gKr9FWfwNGuqiBADelrvAp%\n" +
            "2FLZrzbWBHbwf8Ngao1G%0A7kGVUIj2gQrR6x0yluNOT%2BESQ8Hy%2B5%2B%2FnMIVu%2BEYWZFVQ35%2F4TmFfAlnSV0QDn4o6FLN2rCedVDP%0AUL8r8DPAF7P%2FEW5xKy1GAUyRJ3FYPpVg%2Bt8wiahE%2FwoiaXAN%2FAoeUVnW31%2F%2F%2Fw9pdJTyDvRZ5Kt%2B%0Axh5TwOyv83K97q%2BqVdlfpAnLq\n" +
            "n5miJ8jXqPUfMYf5x6d0G%2Fci954SP4iV6mCFf39PfS7yYploupa%0AN1a9QFesq7pMu1XUFwgrq7jLPeUVzsp9td8Z%2Bxlm4F%2FMPkrW5iRdbMoqXwH7fvz%2Bzz9QSwcIrfjn%0Ary0IAABeIQAAUEsBAhQAFAAICAgA7EQ0W634568tCAAAXiEAACQAAAAAAAAAAAAAAAAAAAAAAGE0%0AMGE4MmU4LTcwNzgt\n" +
            "NDRkNi1iYjUyLTNhODk0MTUyZjMwZlBLBQYAAAAAAQABAFIAAAB%2FCAAAAAA%3D%0A";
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
