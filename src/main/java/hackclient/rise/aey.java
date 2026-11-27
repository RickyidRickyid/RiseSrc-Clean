package hackclient.rise;

import java.util.UUID;

public class aey extends aev {
   public aey(String var1) {
      super(aew.aIc, var1, bl(var1), "accessToken");
   }

   private static String bl(String var0) {
      String var1 = "OfflinePlayer:" + var0;
      return UUID.nameUUIDFromBytes(var1.getBytes()).toString().replace("-", "");
   }
}
