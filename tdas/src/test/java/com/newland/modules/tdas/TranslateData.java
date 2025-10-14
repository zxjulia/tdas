package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAAM1TVsAAAAAAAAAAAAAAAAkAAAAYzY5NTA0MTktYzI4ZS00ZDIyLTk5M2YtZTMz%0AODBhMjA3MzI2tVlbc6rKEn4%2FvyLl62FTzDBc3G8ImEVpwK2Y7HV2VlFEJwkVLoaLiXvV%2Bu%2BnBzRB%0ATfBCVqUSZBq%2B6f76Mt3mZycJ5p0%2FOz1sqqQndQ3NwETEal%2BRidQX%2BrKODV0TkCZ2pZ7SE3QsSSYS%0ADdLrYmIoBEkE9%2Fp9qcN1shhwbEUWBYSxSFQZ1opFmPhzN4goyLCAJSQgUZCJIDBpkj7wc7oMZiD9%0A52cnyGn0RFfwpGFem0NnZI69K8cw4cmlHxYMAsHnHNCy3I8Wu5BMCRBl%2FgM8Ghdh%2BIurg05cZ6xd%0AmgxyOjQ9y%2B47NeSfv1pAj6aTb55hTXTHtk3dNQ1Pd6a2O6nhC23hfxP2xNSnY8v97rnaFRBeZ%2BS2%0AA4B5kd12%2FrztCLedNgyBRy3d9FzryvyfY9dd%2Bt822g811xval9tah35eqoxlXsCiqEq3HQ5W44dy%0AFaEuT5AsEeVLLJroY9O0S8OcqVtTBCOiEFWUidJik2%2Fa2LjRxibzft%2Bq2ykIAiSagFEb%2BmzTvXHG%0AA88aXZN6lnUxj2SVFxGPRdwC33E179ocTyzH9q7RtpfmlZPsLhI8TSldlBV3y9sKB%2B6WpdxAvMDL%0A5ICvyIEgt648HaisafAPqABoQbmJKhMiCkAn%2B%2B2iSpkwySfb8c99%2Fg7%2B7J0fLdTuDaem6zjuN2%2Fi%0Aau60nvJOv9%2BGj4lV5%2BK2M6bzKPD6ogmOaIF7Y%2FWtD3S1W0BuQtT9Pjr6IDhk%2Ffog0K41a6j1hnVc%0AKBciFgUikzZ%2B01zXHH%2FfO2JuO3d%2BntN0pS39IPTvQlqGCZHL4FnL9Ec%2FfQjiB3ZoDoMoYGmiiO%2Fy%0AUZrMi1keJLHh5xUAljCpQ%2FxV%2BGGQrzYx%2BC4YUz8c0iUNQYQkJKmKoCLhXT6Jq5wcgp0MVEBdoVsH%0AqAU3qq9f0zS4D%2BicyWlt39namCuaPyZzELDNHkGL%2FHFMM5ouKdpVZUuKG6Xix9I3JTFbCh4eXRot%0A6rTuvhbEYEPshwAbgL%2Fj2f4T2eb9tQ2wkMR5EBfUicMgpm%2FLNtCbTkJKFwyjXAKP5bT0mBkzp294%0ACP0s7wdLurUtMMc1%2FFRHWfJyyKTIfzWCrKSfXid7%2Fo7ftJzMUkpjI4jAnvuAmScipnYS0wGFgFmE%0A%2FozaRcQQGJ8JvKgXaboJzS1YJoTdcsiLjRxkTLJIS5L1JAmN5IWFmYzelw3KCDJo6LOgRXIp2ZA2%0ATF7o23aysCWbLhbvMpXJUrqJubdA318d%2BakflWQrMqcSriuh8iKWn%2BACmc4hGf4oCqdKsIqrS%2FkJ%0ALnDwMnlV9VM611ezkOpJEZeUwIlQLd%2F4aQx7OvHa47D0nYbgPkjELImrZwWhEpVMXyVzuo7crPTM%0AiFk%2F8Zd0O3YyOitSyPGNkeULm7gncAPFCKiBhZThiRIsFRk1%2FFW2RliCn8w0facCaCfABjNdZRYg%0AjnAYcZhwEBBIhV%2BFIwp7ALMHMIc5icNwATqADbUiY1m5nxUtmALeF%2BzkZTdaXip26mFc0wb45RQZ%0AM2UIYorAPWb6cQqBO0UFFdnWXdADNFMUpjdiCpf3GDTFALCxBl7FVfast7X2kn5n8%2FJVCa03JfCJ%0ArZTgMqMAIqHapBJV5q9K926Fg1JGQyXYCog2HY1jDy3b%2FOisZetNwOKBjtrRNZf1a1sdwvPgMskG%0AN5n8PHh69o1ckv99Ku7%2FxcUgek0Hw1xJvUgZKErhKHdiLlvPfjF67upBYuujZHSZRWrcL9Tgj2gh%0AT1%2Bl%2B4fl0H%2FJ77DyOhg6WBqgXKE4Xz6vJNntPis32fPgb%2BItg0idLq7iudB4GOM9g35Uo6W%2FWJRz%0A5WL29GD75Qg6SyI%2Bpi%2BhH8%2F5PIkyfhYGNM7h0QAm0ShhYyxkkQV0ZDszqTYaedMJ6xv25i%2FcbdJP%0Abiac4W56ZH172sXiF%2BHa2tVW8wQtdWvsHUzXuZroJZnayDIqKk%2BA%2F8E2qDkKHJQmwdzLVhnsesAt%0A7t%2BeO9b6fUuvKaR2pUYTt8Km09k3cPwRKhLFLm4cuQ7ilk3yPjLMi5J6fKB%2FhPxJGB2v7klRJPBt%0AgXcA93x%2BSsrvxE890ZMFjeOQvw9Xc5o9HYilT7wjE0lCWD66sJ7gHoyFRiIPFOwGD2Ee862xdzD7%0A4cqoWDwBtMk7iyRbLPgofy%2FGcbdU%2BpxCTITmWnzg%2B4pPiwmRiEoak%2FOg9z8uJ0SVZVVqBfxJxELA%0AEiRI6u8IWVFGx6fCSSEr8jKPZM%2B81FzTc82J%2B7XRy06prwvd9fAb%2BTE8H0Honhe1RGnM0fP7h8Yv%0ASVq1D1%2FbO%2FQqHi%2Fatw0flH3oArM8SemZFUWQ2nx%2F25CfSAEEJP6WI0U8vlSd6HnE4%2BMrylHO1xaL%0Aydo%2FLdOSvsKrIS0b%2BTsY6BIGNj%2Bzp%2F%2Bq1nvXM78nJcWvTkmWihc9RuKFWbJ48ceFCwPT16VnOX6d%0AP3OhbmPmnO%2BhxtRpN3M1z7HnzVxfUzPXrTc%2Fe0yT6NxSKYuo7YnzSa2UBKKqxzeyJ3UyWIYuSWr8%0AL9f5BVOBBpxne%2FBIOL7LO8r5%2BsZVJ1XN9VcjswLOxAh8%2B%2BPXf%2F4PUEsHCOTl%2Bbx3BwAAAyAAAFBL%0AAQIUABQACAgIAAM1TVvk5fm8dwcAAAMgAAAkAAAAAAAAAAAAAAAAAAAAAABjNjk1MDQxOS1jMjhl%0ALTRkMjItOTkzZi1lMzM4MGEyMDczMjZQSwUGAAAAAAEAAQBSAAAAyQcAAAAA%0A";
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
