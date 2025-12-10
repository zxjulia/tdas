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


        String data = "UEsDBBQACAgIAGkVhFsAAAAAAAAAAAAAAAAkAAAAMDE0ZGQ2MTctNmU0NC00NTgwLWIyNWEtNGNl%0AMDFmNWE3MGU5vVltd6K6Fv5%2Bf8Vdfr3oSgKEl28UcOrUikexnd7TWSyKseUcBAvYTtfM%2FPe7E7SC%0A2pe5dE67ajV758l%2BeXayg987WTzvmJ2%2BrLsWNqiDZIVSre8YDtZdXVccByHHOlFs60RVXGwYyNUM%0ARXEM3ZV1rFiugW3d0DtSp0gBZ9S3VYSQrOs6hrH1KsnCuR8vGcgIIiomSEFEkTGfkeW3vTl7iCOQ%0A%2Fvm9E5ds%2BTd7As2bsCxZ%2FhSEqzgonoofURIWxY80CW7u5j8e70AxSOKiBIiHMFlzbCwRSZYUSZWo%0ApEm6ZEgYSRhLmEhYBr0STCjKcLk6ZgeIivAWYNJ1kvyU3m3JQ5aUwTxeLAKW5z9YGt4krG7T71oX%0AhAGXp%2BuwjLP0H1w5ZwXEPUwj9g%2B7DHN%2B74p3LEzKu%2BBD8R33wh16Y3cSnHuO%2B0GgU9%2BbWJ9cDjkb%0AusFg1PdqyN%2BvO4vHC5YXwIvrjnndQd8QRY2f64503UniBeNludXB%2F%2BYvQrQM0%2FVgvhXAD1afx0fh%0AZor12XeUyXXnZwtPxrPpaeAMprY3Grm27zqB7c1G%2FvSDAiXgfxP21LVnk4F%2FFfjWOeS3mQAALNdF%0AFcCWEZoMRj7QZ%2Bpb%2FqxuO2rHyoHtBv7g3P2vN6rT8j9tYIeWHwxHn5qhSMJSxIHQHiKyioyKfOmt%0AGMXY6CmYarrWLkwbj6b2xHVHwjFv5tcMIVjRFF2mitZikVNr4lxaE5dTqj%2Bo%2B4kQ0bGK%2B4CEkQ5%2F%0A%2FJfw3774wZi%2FIlx9QjIfRzLX7vdbGDRy%2FUtvchYMxhdKndYG6WGq93AP4zb%2Ber4VXLiT6cAbBRe4%0AmdZ5ldWRoaKzwMLkExF5LdY3DxXtq02m%2BuAoPdRDarsUTwfngQ0ZqNnxJxgCaLFYRKdIVQjSEMYy%0AQrQyJ8nKabMWpRfnYOWlOV9bmH0ynLm%2B5%2FmnhyXstUr%2B5aA%2FOII5%2BgA%2B%2BVfjjz6rrAtrMLROhnVc%0Ag1KsqIToepv4Wj7sj1dHTsFwHq7gcHdYyaLSvgvz2915160OuoYKT3olnYvPMd%2BjQGnTI1gPYZzw%0A1qDazoy6TKCDPscfxsuYFwfZifthVGb5EyyQl88mgJNKF5MupnWkU9GEVHvjpoY2Em%2FFctHs2dk6%0ALStyamrDjHGezdcR13G2rhBFxXWVP9ZhEpdP1QJ1wQQWHrIHlnDT8W58WjURoyFUCAfDukYaFtdq%0ApQEILUi8iNl8F9ZKHG1idc7Ku4w3GYgPPkUJE47BgAwDC0j0SQU03DUqXLVq0yasYPkDw8cGybFB%0AuTH4bDTP0l18e%2Bez5aqexY12nIIFaZhMnrteEMBOr%2Boa0rHQKLbTtlMKO0uBPGvmpUmcPiMVI4hu%0APk0YW3EMMQQJE0zLUld0ndtwJNnjCwYtw29OXIgYsoss2YxmKTtjkMJVEkZstF5uh2FBe53nz5SE%0AVm4zDHNLqKitBNzhklUuHLazLHGyx1T4uhuuysRhScj5g6sJW8ZZUF13cDm4y5KqczQoXL0qBq%2Be%0A3Rxmj%2BzZHIoastlqtZPpXJazLVm2zMSHo%2BMwD5ebapB0WYITSfwj4h38gzqSMHTA0htyYWrO5nad%0Ai41cg%2FAyzFNY2UufjZlfsQTyBfVTiIYbixZbiEQ6zrM52xCtYNE6h%2Bqre1PwTWFXrjC1i3B304g%2F%0A95G8JGDLE1vAOhd4CgytC3YQdw0cqwoUpE74VGzIwK%2Bqbp7vwgWpVSAi3H2dW4zg%2BkyQRGRxcYYE%0AvKVQnfAVkQBRQ5q6Gxhlj2JMl7GI3WMVuDqld6aItTRK%2BEIK4ovAZyKW1%2BB8ljRYXwKPsS5Vqpyu%0AOiZ7qnRrqVAV5m2WHRzU8d7iYirwAZDAcwXeUeHxSyIB%2FiQy%2FzJfKnmDMq92QNobZ6nX90X%2FCUee%0AZZ8d3mdebd7fAH9ubjfgvIeuN9AA1cW4S7QuoiYyPnClAzfkV5vWt4K0uQJ4M%2Fv06J2PyKgN%2Fti7%0AdCcnM9%2BHpng8cafTY4sQ9GpL88YStnXuTqzAG7ujY%2BAUyW3CLzoy3w1OJtXteD8%2BbYIzm55wswGf%0A3xkOE4vaMJQ3%2F%2FzqBaTxhxD4I5FRSVv86eVgfAisfpDZh8gKbZNL8XTgENSQldag5wNoq4%2FEGMOd%0AUmmTxs1VfTYWW0xwOuCEvGqEBDbRNvWzt4LvOVYd39CMNhzfoHvVY4Zg5tuN6qGKplAdt2FM0%2F7G%0Axd7E1CRtSN60fm%2BDBxDYHAlV21gvNsjXdgEqt4EfenaFO6g%2FCVgtHKLQabkeLx6792eBcj%2BlZfiX%0ArIRpnN97qpYTmS58rHnO5V%2BKE5HwadXNnG%2Fo6lP%2F%2Fj64eDoP1t8%2BLz6nUfeyiL4s1SKerc89lj6c%0Ajknh3CrdKVLHXbqmcZazpyKgC%2FV%2BESfZF1Ueh5rbwqHqHm9bo70HG8mmSezKWPT9kWhWIt28WZhK%0AxF8RMhd480hjpy2%2Fok32tRVa09aRSeYmDk3txlTmpqHva6tqE1sOTVk1Q2ISZvJHxHvYRk2bKiZl%0ApqGZRDYxOYJN69gMtBG3gd6Y8sKkB3bTupeImGFkMmTS0IwW5vwgJqpS01Z0EzGTRSYCL6GVmb%2Fq%0AJcRO00xKTX1ustC8kQ%2B81F%2FRxm89PDrkxtfqS7FwtRLfiK2iv2%2F5I3eYGKbzPIvn%2FJsRIA9M5LeD%0AAbwt9r47s8awc3wJ%2FInV7w%2FsZuW9f%2BfudJo85aiTY6iEqO8%2Fw46higo4xNXpL7SZx3C3zy7t5lcv%0AbQ6vOuzIamygqNcWeA%2FwIN%2B%2FwiKOXuNOlC17KXtMALO3yorVqrcsl0UvSmKWlr3UEI3Za3yaTflT%0AvMOOjrZ4dPciTxWNyu8%2F5N5NVMNQtfc3Rr%2FAVKxoBL0aif%2BXqzJt1Y%2B%2FQle5R3utsfcwfe98%2Bqs8%0A3ex30boosyUQ7%2BvPf%2F0PUEsHCH4ue%2Fh8CAAAkiAAAFBLAQIUABQACAgIAGkVhFt%2BLnv4fAgAAJIg%0AAAAkAAAAAAAAAAAAAAAAAAAAAAAwMTRkZDYxNy02ZTQ0LTQ1ODAtYjI1YS00Y2UwMWY1YTcwZTlQ%0ASwUGAAAAAAEAAQBSAAAAzggAAAAA%0A";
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
