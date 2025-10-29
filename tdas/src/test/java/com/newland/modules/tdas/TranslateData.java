package com.newland.modules.tdas;

import com.newland.modules.tdas.common.Const;
import org.apache.poi.util.SystemOutLogger;
import org.apache.tomcat.util.buf.HexUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public class TranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String data = "UEsDBBQACAgIAMg4UFsAAAAAAAAAAAAAAAAkAAAAOWRlYTdlNDAtMzcwOC00NTE1LThlODUtY2Q2%0AN2ZmYjM5NzA4xVltc6M2EP7eX9Hx1yYeSYjXbxjwhZ4DLuCkaXPDYCwnzGHw8JI0c3f%2FvSuwE%2FxS%0AJzfkrs7Egd3Vs6vd1WqlfBnkyWKgDcaCYulYlUwkUEmSx6ZqYsVSFGqaCJn6iBr\n" +
            "6SKQWVlVkySql%0ApqpYgoKpbqnYUFRlcDYoM8BxxoaMEBJVRURAq9dpHi2CZMWARxARMcISkpGEZeDmxd1wwR6SGLh%2F%0AfxkkFVt9Zk8gOY%2BqihVPYbROwvKp%2FBqnUVl%2BzdJwfr%2F4%2BngPgmGalBVAPERpzbHr7HOWP2ZAqUBZ%0AWUWr9b5GCZjAKqM7GJDVafrt7M06H%2FK0ChfJchmyovjKsmie\n" +
            "sp%2BnHZgh52d1VCV59tP1F6wEb0dZ%0AzP6X6cOYn6H3nkVpdR%2F%2BAC2mdWVN3KnlhZeuaXWgUQ9QP3A9%2FYPFIWcTK7SdsdtB%2FnI7WD5esaKE%0AfLkdaLcD9A%2BS0M7ndnB2O0iTJePLcyuDf%2BVfDWsVZbW92DLgg8VnuhNthui%2FByb1bgffesxkOvMv%0AQtP2DddxLCOwzNBwZ07gv5OjGvgfhO1\n" +
            "bxsyzg5sw0C8hvrsBAMCqLlsH9vSQZzsBpI8f6MHsvWyH%0ArLQNKwzsS%2Bsv1%2Bmm5W9Kf1jf8CzLadDdWdABJ5jKVBEkKvdQcqF75rXuWTyuY%2FtD1yOIKFjEYyQg%0AjBT45T%2Bk%2FTseY0zg%2B%2BXT8EQkYMKfexjkWMG1630M7ekV7ViDVTLEkjIU0RAr%2FYI11meTINSnTgc%2B%0ArjJW9UB1Az28\n" +
            "sjzfdp3wCu9m76JqMtdRRfTRCHVMPpBm%2BZf1%2FKHN6baCtC9XeIiGvHD0SXPfvgwN%0AiGzHkL%2FBEkBL2mKDeRkiVDZUy2qLVL5mRVTlxaZQUQlhCKmEiQr6WgPL5C6LUr8qWHZX3Tdi54ra%0AstK88l9WaQtZtgUTmhoJEkMiVFSxQBQkyDJM71OP%2BY0mMytw3eDicCG743EP4Gt7bB%2FBdN4hoYOb%0Aa\n" +
            "bc09Fkj2x1Lv9LtiT6adHFVlcgKFRTaZ5GM9ACq5M2RvXCzzxv3UXGXZHd8x5skq4SnODp7ZrtN%0AMsGOaeR1Vm1yAilNVmxE%2FqijNKmetkX9heFB9zBhDyzdhYQtOFkmbMGzjHVGtc2Gx0pWPDC8GbND%0AJMeIwg7xOXUbUnJ3H7DVujvHDSvJwBRYA95zH7dllFtpIOCWkGdVktXMzdIke5FzYGqFnzK2fpac%\n" +
            "0AFnnFYu4uq2mZFhvhNH%2F8DztW0T9mUsacwa7yrafyjH1k4L91GsXMqVdbMig06qLoxonTYGAF8e%2BS%0A10UzQyPPUxM6tV2qybiVJkujp2fG1vBJ%2FsieFUi7vNl6%2FcJTOK9g8WZO3UAXbGE8xSlrcuaFdh0V%0AGUi62QvphqXgG0iUMn%2BhNrO%2BzBdbH5UsrgvIsK4KSPAmM%2BtiK1WXzIyetqF%2F\n" +
            "aF2y%2B%2BbkjxvCU6P3%0AwMiWvGNnr%2BLtjoNmS4ZFqBsf37fPet7vN%2BC8rej2FAB1jtE5xueYavg9NR1MQz0FLr7io01T5M6M%0Ai2OtqEoR7QE%2Fda8tbzQLAtjOp57l%2B8d0YCL2UGHol5anh3CYcY6Bk5Ouf807fH8IrHDktR37HrbQ%0Ax%2B6ZP%2BJGAz7vdQ7tlkkvp3jcFw4kTDABtx%2FBP7lvv\n" +
            "gXev7anR4L5TlYfQe6ViPy8cojZJ4At5KUN%0AG%2FwR%2F0Lr0AN7c2SZTZu6El7YPBNvOvASHBJwH1%2FvaQhcU%2B%2FiE1HslYAbeLc9b4WzwOhGUpaQSGRV%0Akt5tAl10rAmCRvpUxV3r98o6gIhYFQjtY31TGE%2Btfyz1yZ%2BJa7S4dvfocn4yYehbOnpD7572%2BFko%0A3bQF57RtqOKmp4wVbb7UaMy%\n" +
            "2FEdKW%2FBx21pUWpY50FGsq07CsRaK2WGpLZV%2BaKCewyb40FTrSCtLI%0AQsORJs81utDUA2wRnZBWD7DxriUR0YS5poh8ABJPzhKkhUgTRD6GwHQPpeWONEGaiDQma%2FBA5toc%0A7UtLylFLVG0Za9H8wO4uNlW4%2BxSJD8ALTaSvHSNfyY2R7lvNac9299MjTngXTiSCVUmhvBlvbCAU%0AyfxtFfM32nS6q\n" +
            "4w%2FY9wY%2Fv3jTs4AqQcz%2BNRe90frdXPXv44%2F3%2FFLRBgYZYsiTxb83hemCAP5vZkN%0Aj%2BXefwX0KVQfTx%2BP7W55IwQpb68Ng8GuLzlms9aOAEtEffsmeAx4e7VifMet7yulpgvr6DvVEg37%0AAu8BHgTmO7A%2FcfROkON8NczYYwqYw3VertfDVbUqh3GasKwaZipCrwR%2B5vOrg4PCTbEknrytl\n" +
            "F%2Bf%0AdvDnkehLkorevqkdi753DBZjSTp9Efgq7iGoIFCFKqoo9gP%2Bj3WARVGgVAD4H7EYhPZE9gPWgzCU%0Ahr2x9zAD99L%2F3oWwqXxxXVb5CjL707df%2FgVQSwcIwrWAHvgGAAB2HQAAUEsBAhQAFAAICAgAyDhQ%0AW8K1gB74BgAAdh0AACQAAAAAAAAAAAAAAAAAAAAAADlkZWE3ZTQwLTM3MDgtNDUx\n" +
            "NS04ZTg1LWNk%0ANjdmZmIzOTcwOFBLBQYAAAAAAQABAFIAAABKBwAAAAA%3D%0A";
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
