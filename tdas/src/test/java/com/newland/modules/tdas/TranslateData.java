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


        String data = "UEsDBBQACAgIADJPTVwAAAAAAAAAAAAAAAAkAAAAMzliYzg0YWUtNWZmZi00ZDZkLTk4MTAtYTFh%0AMWFjNzkyMzZlxVlfc6M4En%2B%2FT3HlqnnZS1ySQPx7IxhP2NjGZ3Cys5cpSsaywwSDB7Cz2Zl895MQ%0AdjBxdi44O4cTl%2Blu%2FbrVanW34FsnzZZdsl53jP9866zD%2B%2BWIrGjH6JBknqXRPMgf84KuOmedvCCF%0Aw37mpWTEft3TRyZojseB%2F1vgT8x%2B37GY4IrmOVlyDHZTROy2ICuG30EAKQBBCehYlRTG3JJ4w%2BUU%0ACXWezpqgk7eD4hqoio6B3jh95yRYKGH5CO61PfEcdxRYbs%2Bu4yabOP4fkcFfwI7MYWvY7jHgEwAb%0AkfH0maPXIidMV92EPsRMrrtO8%2FW6uypWeTeMI5oU3UQH4AfRNPXMjzbz5HTke2%2BwUT2IqGOTPjFM%0AoSRp%2BrHFbxGpdVykKJqsv1ew1pFlAFRZer9wrWNLCnrHiD1A7irdo9gnYPru0OOh%2BvmsTHjhJi%2FS%0AFYu96n5Ot1FIG7Fo2YPBdGBOAs83fcfzHattOH677eTJbce47YxsCwEAFBmo0m3n7LbDhkclR1Mg%0AlhiZs2UkmKt0TuOS60lgR9nEdEiSzYKExSajWQV7MzBHvbrIfugnD0JgD0veIyXZaLMq6dzakvhA%0A6f2OKCghjeNNTDInWaRmlpHHnDHZJGYkj8Je6SsvWo1o8ZBm91xoz6Yztu2FSQMAu%2FwPCEzmpKzo%0AkYLulQP2VbJoMm8ytJIxS9Oit8lIEaXCfQqQNSA8kUcrjyWRTV4yYOXMXDhTVpgX4S%2B7SzDDMBKm%0AabrG%2BL8cXKUIWSc8iZVC0jKhRUnN1vEq2cMyTU%2BcSJcRy38ZnVdu8Gl4N%2BGWCl%2FEBT2wXNaQLuMS%0Ab7Mq8gOeygqgmNQyXx1wEGLjKtMaHAlgESRM004vg9K7Gv6wV%2FPMgKiroA87Jc90qatWZKahTtbg%0ABzFTumV5W0yK741dpMjCqTyH3%2FKNUwn6j2vhP1IUhHmEfqFhYQuIhoc3SbRzcUg2uSBCgRumm6TY%0AqSpd3k7BA1k3FeCXCtBRBet58gP0FVp1l3%2Byb0ZvqJGkl2qkNmrmdEE2cREcUfGKqz7zVUvT3H5e%0AOHZXm6tgD4vZQmwHWSz0nBSEbak4rg3c03bDRZzuyXsQBGVV1iRFVgUYT10rM89pVtjHAwj%2BIIBo%0AlgVRwh0ThBnJ75rrKKmvTP9Q%2B95CqLCk8vT01CgsMxZHNHtk%2Fo14S%2FM9jEmef0%2FiYHY3%2F%2F5wxwSD%0AmO30lpl%2Fk9wn6UPyFp3blK32PFosAuaB7zQhs5j%2BPO2MGXB%2BsilzzU%2FXn9GceZskIf2%2FTJ%2Bp%2BBl6%0A7yiJi7vgb9DSs6%2FtgTu2J8Hwbb1dHRo2QD3fnfCenEFOB3bgjPpu%2B05o8XBNs3xXx8AfQAIHlyhq%0A0YL6UZUCmQz8J%2F8S%2FQ1rfpz5jsHrPN7T91nT%2FNXvyRO23xszGU%2B9y6DneJY7Yq2Yb%2FdOO2c0j5gl%0A%2FN%2BE7dnWdOL4nwLfHLL1PaEVfW6bwBEPTZyRb4umd9rW9vNmBLGwdCw78J2h%2Fbs7ahuX%2F9IasAPT%0ADwajj%2B19EZNClC%2BlC5Ak6aKkxslSlAyod2WoYFl56adqRp41se1ROTF36rc9rvIwbuBfmpPejTnh%0AB%2BFR32k7RcAYEMM%2BRAAChf2LjwRQv7wg7NcuwKUAkGBz%2BUa2f%2BNOrgJnfC23zSk66rIS3JVgF2rN%0A067rm%2FuT4zVsv5xzsZojHQMvMCH6KLqdfDPbingX2UXc9KQu6IIjW8BzhoHF3N%2FyrMlbmWPHOiYq%0AwiuP08I73IRnr46B6LUxnxtmXwymtu%2B6%2FuXb927dfHfUwC0fQ7wv5C6e%2FE%2Fjtif612qUeW06A%2FNi%0A0BZXVzBQFaiiZq65MH2WFz%2B9tfophxFadQHmlkQxL%2F4iz1RxWTEvy%2B7gGMddU3EGtHjXK0IB47rE%0AOGPH%2F5CLPB%2Bp8e44LUT%2BvSFxVDzWmvCK4VXPKAYQaXwQkFXtUOA5AKU6nRX0aBHROefTGm54R7Jl%0AlCyHtLhLecmGnPgYxrS0nxFkRhDN0B4b8VNBblVDq0FRPmKng8yLKWUHOgOUJDbXgpZztctGal5x%0A1nv6IH2g2SBaRVwXPuRN1%2BtnngbOaoUR8xzB2nC2vpyHsPYiRbh9v8zOLChM6%2Brtlb4eFq%2Bm%2Fgqc%0AF5eW0IyBz4FyDti3bgDlB5pOmkbzQeOuNLpT67JNM3Sw2xFSm42Ke2NPLqa%2Bz2rGeGJ73qk6tKYG%0AyxzaEzNg3fToZPuPZSvfDi4momM8Abpp9dS74CYzePGE9wRoWWrazcsi70hYtPgD5vMTI6bZ45bw%0A3o0zft8NVbf6RIub0GW7%2FL7WCsihw6rNif6FcvN1RdW1TsdlUgkuHR6In9omF1YkZLWZUxoqfLdn%0AtlUgYQ03vVPBu6LnDqa%2B1dY5qgo0FcEXr14OJ9DWN9AA0JBfcU5lffukzhnsg%2FEL68u0%2BG4JoIk%2B%0AcC0B67ylO66%2FPvy6vVnmyp%2B42NJl8PUKY8V7KEj2WIy%2FgmxLtDxTsBL45xtX%2Bj0qZjJMleTL3O2D%0AdADQiC432pdf1RAF25AGf2jetazNrHywXRdXl5dfcnWZn1tAXnxVcxJlmZqcp1e0%2BHrl3WcALqbk%0A8v5oc2uZo5bT4c1%2BzFoT%2Fq7lXMHlc4iwbIFCzSDIkGaGBo1FaFC1avP30hgdlZ4bKjFCqSmtSTVp%0AKhsyNSAyCDUWC4OAprSi1qQVYEjEUJkN1CCqIWlNaVWrSSNgqIqhS4aMDG1hiKfDdWkd1KQBMHRg%0AyKGhaeXf%2FMUslboloYF1Q2YDVIPMjcULbAXWpGVmhmKoyKC6McOG8kL6wCcS5aghE5WNBTIU8gK7%0APktFNhRq6KqBJO5HXTt2oDI9W7z8c98SHqgRHuK1k450FemQWxyXNmCMtXK2Ib%2BTldKrCf8NuSX8%0AzWQ053vQtHsm1i8u5F7P6kHcB6aMsIqwrmEMFWzqQLEg1u1%2BD4O%2BqQFs630Lqn2EZPkC8e2cJ%2BWZ%0Aq3r1CIHOaJt1nJI5f8b28kz99I%2F%2FAlBLBwioXYR5vAgAABgiAABQSwECFAAUAAgICAAyT01cqF2E%0AebwIAAAYIgAAJAAAAAAAAAAAAAAAAAAAAAAAMzliYzg0YWUtNWZmZi00ZDZkLTk4MTAtYTFhMWFj%0ANzkyMzZlUEsFBgAAAAABAAEAUgAAAA4JAAAAAA%3D%3D%0A";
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
