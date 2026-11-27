package hackclient.rise;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class akj {
   static String aUI = j(xb()) + "dleotn6oc94kb" + wY();

   public static String wX() {
      return aUI;
   }

   private static String wY() {
      String var0 = wZ();
      String var1 = xa();
      return akk.xc().equals(akl.aUK) && var0.length() >= 5 && var1.length() >= 5
         ? new String(Base64.getEncoder().encode((var0 + "_" + var1).getBytes())).replaceAll("==", "")
         : j(xb());
   }

   private static String wZ() {
      return f(new String[]{"cmd.exe", "/c", "wmic baseboard get serialnumber"});
   }

   private static String xa() {
      return f(new String[]{"cmd.exe", "/c", "wmic cpu get processorid"});
   }

   private static String f(String[] var0) {
      StringBuilder var1 = new StringBuilder();

      try {
         Process var2 = Runtime.getRuntime().exec(var0);
         var2.waitFor();
         BufferedReader var3 = new BufferedReader(new InputStreamReader(var2.getInputStream()));

         String var4;
         for (boolean var5 = false; (var4 = var3.readLine()) != null; var5 = true) {
            if (var5 && !var4.trim().isEmpty()) {
               var1.append(var4.trim());
               break;
            }
         }

         var3.close();
      } catch (Exception var6) {
         return "unknown";
      }

      return var1.toString();
   }

   private static byte[] xb() {
      try {
         akl var0 = akk.xc();
         MessageDigest var1 = MessageDigest.getInstance("SHA-256");
         String var2;
         if (var0.equals(akl.aUK)) {
            var2 = "VANTAGE_"
               + System.getProperty("os.name")
               + System.getProperty("os.arch")
               + System.getProperty("os.version")
               + System.getProperty("user.name")
               + System.getProperty("user.home")
               + System.getenv("NUMBER_OF_PROCESSORS");
         } else {
            var2 = "VANTAGE_"
               + var0.xd()
               + System.getProperty("os.arch")
               + Runtime.getRuntime().availableProcessors()
               + System.getenv("PROCESSOR_IDENTIFIER")
               + System.getenv("PROCESSOR_ARCHITECTURE")
               + System.getenv("PROCESSOR_ARCHITEW6432")
               + System.getenv("NUMBER_OF_PROCESSORS")
               + System.getenv("COMPUTERNAME")
               + System.getenv("os")
               + System.getenv("SystemRoot")
               + System.getenv("HOMEDRIVE")
               + System.getenv("PROCESSOR_LEVEL")
               + System.getenv("PROCESSOR_REVISION")
               + System.getenv("HOME")
               + System.getenv("HOSTNAME")
               + System.getenv("SHELL")
               + System.getenv("LOGNAME")
               + System.getenv("USERNAME");
         }

         return var1.digest(var2.getBytes());
      } catch (NoSuchAlgorithmException var3) {
         throw new Error("HWIDException: ", var3);
      }
   }

   private static String j(byte[] var0) {
      StringBuilder var1 = new StringBuilder(2 * var0.length);

      for (byte var5 : var0) {
         String var6 = Integer.toHexString(255 & var5);
         if (var6.length() == 1) {
            var1.append('0');
         }

         var1.append(var6);
      }

      return var1.toString();
   }
}
