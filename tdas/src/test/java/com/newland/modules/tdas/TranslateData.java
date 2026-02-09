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


        String data = "UEsDBBQACAgIACQERVwAAAAAAAAAAAAAAAAkAAAAMjMzNDRkZGItNmUzOC00MWE0LWEyM2MtNmY5%0AYWY1MzJkZGI0zZndcqM2FMfv%2BxQdrmONJCQEvsNYbJi1wQOys2mdYTAmGWb9Nf7ItrO7F73oE7R3%0AfYw%2BQt%2BnN32BChynOHZxbGU69UfGIPgdcfQ%2F50jKZ22ej7WmZnPkOhyZTptTmzELIpty6NCWQTlG%0AbU7cNreI3oIQcdchbbNFGWqZTG%2B5uokh1K601UxyfNbSISUWsTCR5zaLyTwZi3yayTYMsQExpBDq%0AOrRk63z5AMbZY57K1u8%2Fa%2Fk6m37MfpRXtvnAc3gc%2BLHwujzuC0de%2FZhMNgUGMQYx05FpypNriV6t%0Ak%2BniJb9olE2r5EHeM9tMJl%2Bvjlgo8N8FPq%2FgG4YCtmOLuOO%2Fq%2BA%2BD7VJsh5qzaGGTWBYlJjMYgZk%0ABOOhdiVbZw9lawNBCCilloURNohBTDLUvqr0JXBs4QX%2BWZ0ZrYbFWAy1NB%2BX1yFsQdOEbNucpCJJ%0Ah1tr8ng6S8uLKJRdvarchRFhxNQN8j%2B87%2B6U04v2eZpMvEV5DQTluzz%2FKb%2FPu8kWZppNrDfRfXOU%0ANPF9M2Nqw%2FWkyMgJOd%2FqPuiLytgZEJZhdik%2Fuo1i9yb22hVmgliGTEjvxwrgazts39gh30fb7C2Q%0ATuC7XjWcIMQUMeQiDOXQye%2F2rUPsli%2BEir8QbY%2BkPfkL6gpd8bm4CcL3sdcbkGoSggAXX10HiKrw%0A29y1%2Bx0R271qoAZCAC8QwBaiyz%2BA7oc%2Ff%2Fv1r19%2B%2BjmMO8E7zx9uJHpsWoZBFEy37Ii3bP99POBh%0AtJ8oIseERmPAHOAjABGQ2XY4iyIwkIGgkh8DYe%2BsxQO0n5nG28TkWwjG9jaOV5vR4z9R%2FFi2D2SH%0AAKFqweb0IxF0ebiv2fljtlxlyUolyrxu7Ej1xlHVnaZFMWRQLyVrQJlukPGloWBGZgevyjcsgyFI%0AZU2UZPPL87GlU2Za6llJ1pL3cSRs0Y%2BqKnVdFfl1%2BlwEgbg%2BAvYVuDee6711X3dZQNz2qnMFleiT%0AAgztd3IKImOiUx1LalqWTqiFlUJbCB7exoOgI6SRKl636BuAD%2FyrkgN3UHtgex271an2F6kVvcAV%0AZSGRFmwpYSfo%2B6LabRX4c5V6ghc1u4KWKNKAegPRBjKauDZtsvMsHTwGUoDvZhxB37nm7SNsZhKz%0A1k8nDPSCGx62%2BkLIpN8LeRQds2IahspDOLbM5nbshoEv4m7Q5tWQekjlBCFRp7cK3x%2FCKdRrQ%2Bp1%0A8KDH%2FWOOwaQ2tE4NbpFlBI9bYT%2B6fmPdPCWwY1FL5BKQWYiR2gx5wkA%2FahVeCctVzGHf1XweFq72%0AZTSJjlTkEc%2FIWaaqgejG6x2SVVxS7fcRqcild%2B2i%2BFSghp5%2FBIt0gpGKM7bcrieT%2FDFPE8s0dBWR%0A7%2BpHjViQWnp5mgb1e9sNiWuvEP9ttfxhhhitn46fZ0MEbbtqAUkvvRm9ysVNiJtIJcHvb9fsl8AC%0AQlChTJXelyWkNhmQMx%2Fgbrv9lCwW5d7TIv344CflNlU6n4LFZraegzRbrjeLcbLOlvJ%2BCV57sker%0AF5tVdq8X96MiEx5RXa2srfqHLsC7xZIjq85rpy1nYH17XwsnVnevIL8gOtKF%2FWcXngG%2BK9AvRiWZ%0AjZfzfAxW2Xqdzx5WJwblv%2FUdAwjUTtkvcN58dp8%2FbJZJmv%2Fx%2B0zdf7Ps00T6ECzmq8UCTNfTFUgn%0AeTZbg5m13cI9X%2BKEGvVT21c8tght1%2FWqe7yMYcpILZdUuZp2SC3XgYdoAgkxzdpicBL9L8rSdaO2%0A%2FJKLxaUDHSizXzBF0I3qiPpJTY2WoAzLxSJ%2Fjs3FfFnEZqGxT9kITDc%2F5JcJy0RGvQAuEhZlVCeK%0Ao%2F8vwsIyEIz6f0pcKixUu4Vzuaww0OkIogZCQH5w%2BXuZvq3M2vP047fd%2BSifZOeB73Y1Ot2s1vOp%0AVM7d12%2F%2BBlBLBwivZgY%2BjwUAALAaAABQSwECFAAUAAgICAAkBEVcr2YGPo8FAACwGgAAJAAAAAAA%0AAAAAAAAAAAAAAAAAMjMzNDRkZGItNmUzOC00MWE0LWEyM2MtNmY5YWY1MzJkZGI0UEsFBgAAAAAB%0AAAEAUgAAAOEFAAAAAA%3D%3D%0A";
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
