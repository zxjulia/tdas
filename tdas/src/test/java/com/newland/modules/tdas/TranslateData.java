package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.utils.FileUtils;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws IOException {
//        String data = FileUtils.getTxtString("tdas/src/test/java/com/newland/modules/tdas/Data.txt");


        String data = "UEsDBBQACAgIALhKeFsAAAAAAAAAAAAAAAAkAAAAYTBmZTQxZTAtNWIyMS00ODQxLTk4NDAtYWI5%0AOWE3N2NkZjNhxVlbd9q6En7fvyKL10NYknz3mzFmx6vEZoPJpTtdXsaIxK2xiS8k6eW%2Fn5ENicEU%0AkjrtJk0KmtE3mplPmpH51oqDWUtt8ZrR0wSl2%2BV7Pb2HhT7SeCJIRFBkQcCioClI1LGgGP2egPqa%0AjARD6etY6hPC810ittqtNAIcS5M1hAjH8xKCsXwZxt7MCRYUZAQRAWPCI4VgXgFpnNx2ZnQV%2BCD9%0A91sryOjiC30CzamXZTR5cr1l4KZP6Xc%2F9NL0exS607vZ94c7UHTDIM0AYuWFOcPOoy9R%2FBDBSAbG%0A0sxbLHctyiAEUerdwoQoD8Mf7VfbXMVh5s6C%2BdylSfKdRt40pH%2FOOghdJo9yLwvi6I%2FbT2gK0fYi%0An%2F4n7sOcP2H3jnphduf%2BBis948IY2ENj5J7bPaMCjRqAjh17pP1tMMjJwHBNq29XkL%2FdtOYPFzRJ%0AgS83LfWmhR6RgrZeN632TSsM5pRtz40OPmF%2FCtHCi3JzthHACwvP45a3ntK3RNLt3rR%2BNPBkOBmf%0AuT1zrNuWZeiO0XN1e2I544o7pCn8b8IeG%2FpkZDrXrqOdQ363EwCAWZ6WAWwYoZFpOUCfsaM5k%2Fda%0AO7DS1A3XMc%2BNj7ZVpeX%2F5AawA81xB9bf26EIvayIAxE7rDjgkmFhdFuMYqx0eCgyPG4WprVHY31k%0AGFbhmD1xKgvBckH8BhbOtFHvUhsZjE99s%2BokFD0ec7iPCcJIgN%2FND%2BkXL4zZX4TLTwi0MG6wEMtw%0ALu3RB9ccXvBVDxXSwaLc4XAHc0IDfNvR3AtjNDZty73A28mclbm0FIxOhknsarg8S9J8uirZXn4u%0AP1zAUjpiw8yOzXNXh9hXFvIvrATQgsKILPKIKIhlQJTl9XLCOBtvb8H2T%2Bco8s%2FmfGqw7O5gYji2%0A7ZzVd65tNcC9NPvmO0NuCOVcD6tHQROObiqUdqGZA607qOLyBIucqGChyQnW1Rw4Fa%2F31L51XddW%0AXhCycl4eM2teroX6nZfcBtEtK3%2BDYBEwVkvkRW4vaVL0W3qcR1lJCOCLUMUA%2Bs9ynyn1vKy0QghR%0Aqir%2F5F4YZE8bPr0IRtBvDOiKhiDCAhZkCckYvcjHZeG2BhAOBoqQJG8hV4jKVceh7AfzgM6YnFbs%0A%2BmuHz2l2F7PCzoyVXc%2BIpjRZUdilKo93RwkbJbujHBvlnkefF1MoBrd3Dl0sqyHe9TKIYK2RF46e%0Am8uaRrqZv14rDMRRFkQ5taMwiOjzsAVhTMYhpcvnIchMRovMGEVDt%2FEXGsusH6zollmIUHv7B%2BhZ%0A%2BSSsm6X44ZhXC%2B%2BxF6RFpOlFXEtt9LzQsZ9QGvWCBbg0D5iHnMA04oh%2BoMCNZej51MoXLMqCyAQw%0AU8%2BTZEPVLVwmBHMZbJSNHGQsFcukCLQex2EPulg2sTLcoyxIPRp6jKBcKdkEbhA%2F0GdzItqSTZbL%0AF5nMZAnd8GtDaq4%2BOvQSb1GevnIb9mNbAacVeIvLtxjBewL%2FiyA7rlJkJaEz%2FckPabFNmX%2FQqZbD%0Al14SgWU7Wucehq5pCFmErZcWfTEuGoJCVAT8PJ7RNYfTIkFDFoOxt6LbLEqpnyewqzeuFmObHcD8%0AhjOqOD7ypMBjgHlKe95TutZmN0ojSV4CAjoyhn%2BweJl5gNs8sLBNePC8jUFEuLbMdCCtoEDapC20%0AYRIRIBygQMqaW5KAJYVAoJ4HrPhhlzMPZXSqbH5ZDcRXaEsixFlGPGwHuQ1vwRSkWuLhrQRLaHMC%0AGypVJZYwlpct1SKNaKNarHBt1qxt%2Fx3jslDmu0RiQMzEz0UF%2BFOR3i06SAUbSsEWIQ72I9KR0mb3%0AnaIPhAqk6R%2Fql4qDTeYR8Ocmcw3OGtlqzw9QpwifEv4UE5V%2FT0s1N7DUJEjrPtye6Gd7L17QAvNN%0ADAztS2PUnTgONKnDkTEe77OCOQkfvM8cMaJr58ZIc%2BH6bu2DF6WDbfaxELEWyTHc7qi8pO6AK1wD%0A7Mm4y1YN%2BKyJr8cFdtHB7u5oXEYsHBYQxxlA7PdYUJrCjy%2FN4Z6Qv9Oq68g8aoJd3NL3MaQx5rkJ%0Afe6%2BCBNy%2BDp7BH19YZ4MizPGPTMZH6%2BrW5RXsNQkjTsWHLunVfE5DrqU5vB2edt3J46%2BdXiJnCyK%0AHNdkF207UA0NUYmivgf2evU7RzyAcBgJBDexUJyQh04BIjYqIANbL4HN6tV8%2BeHzo%2BjaueR50b17%0AlQhijrLhIsznOblfDZer03uUf9Cz%2FPTrFebp4rNFzHvl9E4WhyTOrq6ij0lvkUrW16X49OV8cPbV%0AHvQziRJpuLgmHy8fs8HV53R4j7P7SHIlx43v7dWpGHHLReoo3j%2F5IYfE19ysdc3aedIQrhu9Uw4X%0AXb5fNCq%2BrHpE5aYqmqmSp%2Frc%2BhnDizZX0eZFVRHhiqlSRZ0KqsjXtMWKNscf0ear2B5SRU5VMLSa%0AqjxXPVrTFiraM1%2Bdyarkq7yvir5KvJp2dSVz0JaA6UwV5szlmra0rQ1KiKiKr04lVZ4e1PaLlfCc%0A6s3UOa9OUU1brnrJqx7sOaTO5upsqk7r61Yq2hipPK8ipGJZFQVV8I89zalz41P5JZW3XBbfUC39%0AL7fs0TdM9ONFJ6IPoRfNOlm8SDszuohhPrsFmECndOcrLW04dCdj9jiktgflg0XnyDMQhrt5UKdv%0Af7vQ5NFKFdbStg4n3EGdw4f2K7B3MB37fNwrA%2FgG1E8Mt5ITyEUSBzP2DRIYO5IM58p1Rlq%2Fb1ZL%0ABhE4orz%2BQGy16p6N9uFyvPCGVnofbHEw1YElQeH41xfofcg%2FYc%2FBKBw5RQ%2BwB7jTEHgHsJb0t2zv%0AHQJVN%2FUyTpfLziKDre2HAY2yTqQUzdYv7HAi8HKTp%2FE%2F56uEJdQs%2FXv5ygs84vjfQVgAEDFHXn9p%0AegNlObHRffUAa7mO2GmMvefMexviPrrSR5ga0qL8TL3IjxnY7BcrEX%2Bw11R%2BuRK9F2wtKwfPklcA%0A7wCyEnTSZVE8MYownpyeOFDc32bl06Zt8PMUWgMI%2F6cff%2F0fUEsHCImfw0zKCAAAaSMAAFBLAQIU%0AABQACAgIALhKeFuJn8NMyggAAGkjAAAkAAAAAAAAAAAAAAAAAAAAAABhMGZlNDFlMC01YjIxLTQ4%0ANDEtOTg0MC1hYjk5YTc3Y2RmM2FQSwUGAAAAAAEAAQBSAAAAHAkAAAAA%0A";
        data = data.replaceAll("\n","");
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
