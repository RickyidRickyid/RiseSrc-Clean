package hackclient.rise;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public final class afm {
   public static final File aJm = new File(agb.aKM, "alts/localts_orders");
   private static final SimpleDateFormat aJn = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");

   private afm() {
   }

   public static void init() {
      if (!aJm.exists()) {
         aJm.mkdirs();
      }
   }

   public static File g(long var0) {
      File[] var2 = aJm.listFiles(var0x -> var0x.isDirectory() && var0x.getName().startsWith("order_"));
      if (var2 != null && var2.length != 0) {
         File var3 = null;
         long var4 = 0L;

         for (File var9 : var2) {
            File var10 = new File(var9, "order.txt");
            long var11 = var10.isFile() ? var10.lastModified() : var9.lastModified();
            if (var11 > var4) {
               var3 = var9;
               var4 = var11;
            }
         }

         return var3 != null && System.currentTimeMillis() - var4 <= var0 ? var3 : null;
      } else {
         return null;
      }
   }

   public static afn a(afe var0) {
      return a(var0, null);
   }

   public static afn a(afe var0, File var1) {
      init();
      String var2 = var0.aIE.isEmpty() ? "pending" : var0.aIE;
      boolean var3 = var1 != null;
      File var4 = var3 ? var1 : new File(aJm, "order_" + var2);
      if (!var4.exists() && !var4.mkdirs()) {
         return null;
      } else {
         File var5 = new File(var4, "order.txt");
         int var6 = 0;
         int var7 = 0;
         int var8 = 0;
         int var9 = var3 ? b(var4) : 1;

         try {
            afn var19;
            try (BufferedWriter var10 = new BufferedWriter(new FileWriter(var5, var3))) {
               if (var3) {
                  var10.write("\nReplacement order ID: " + var2 + "\n");
                  var10.write("Saved: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + "\n");
               } else {
                  var10.write("===========================================\n");
                  var10.write("             LOCALTS ORDER\n");
                  var10.write("===========================================\n");
                  var10.write("Order ID: " + var2 + "\n");
                  var10.write("Status: " + var0.aIF + "\n");
                  var10.write("Product: " + var0.aIG + "\n");
                  var10.write("Saved: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + "\n");
                  var10.write("===========================================\n\n");
               }

               for (JsonElement var12 : var0.aIH) {
                  if (var12.isJsonObject()) {
                     JsonObject var13 = var12.getAsJsonObject();
                     String var14 = f(var13, "content");
                     if (!var14.trim().isEmpty()) {
                        String var15 = String.format("item-%02d", var9++);
                        var8++;
                        if (a(var14, var4, var15 + ".zip")) {
                           var7++;
                           var10.write("Item #" + var8 + ": extracted archive\n");
                        } else if (afb.bo(var14)) {
                           d(new File(var4, var15 + ".txt"), var14);
                           var6++;
                           var10.write("Item #" + var8 + ": MSAAUTH cookie saved as " + var15 + ".txt\n");
                        } else {
                           c(new File(var4, var15 + ".txt"), var14);
                           var10.write("Item #" + var8 + ": delivery saved as " + var15 + ".txt\n");
                        }
                     }
                  }
               }

               var10.write("\nPurchased via Localts: https://localts.store/?campaign=rise\n");
               var19 = new afn(var4, var8, var6, var7);
            }

            return var19;
         } catch (Exception var18) {
            System.err.println("Failed to save Localts order: " + var18.getMessage());
            return null;
         }
      }
   }

   private static int b(File var0) {
      int var1 = 0;
      File[] var2 = var0.listFiles();
      if (var2 == null) {
         return 1;
      } else {
         for (File var6 : var2) {
            String var7 = var6.getName();
            if (var7.startsWith("item-")) {
               int var8 = var7.indexOf(46, 5);
               String var9 = var8 < 0 ? var7.substring(5) : var7.substring(5, var8);

               try {
                  var1 = Math.max(var1, Integer.parseInt(var9));
               } catch (NumberFormatException var10) {
               }
            }
         }

         return var1 + 1;
      }
   }

   private static void c(File var0, String var1) {
      try {
      try (BufferedWriter var2 = new BufferedWriter(new FileWriter(var0))) {
         var2.write(var1);
         var2.newLine();
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static void d(File var0, String var1) {
      try {
      String var2 = var1.trim();
      int var3 = var2.indexOf(59);
      if (var3 >= 0) {
         var2 = var2.substring(0, var3);
      }

      int var4 = var2.indexOf(61);
      if (var4 > 0 && var4 != var2.length() - 1) {
         String var5 = var2.substring(0, var4);
         String var6 = var2.substring(var4 + 1);

         try (BufferedWriter var7 = new BufferedWriter(new FileWriter(var0))) {
            var7.write("# Netscape HTTP Cookie File\n");
            var7.write(".login.live.com\tTRUE\t/\tTRUE\t2147483647\t" + var5 + "\t" + var6 + "\n");
         }
      } else {
         throw new IOException("Invalid MSAAUTH cookie");
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static boolean a(String var0, File var1, String var2) {
      try {
         String var3 = var0.startsWith("data:") && var0.contains(",") ? var0.substring(var0.indexOf(44) + 1) : var0;
         byte[] var4 = Base64.getDecoder().decode(var3.replaceAll("\\s", ""));
         if (var4.length >= 4 && var4[0] == 80 && var4[1] == 75) {
            File var5 = new File(var1, var2);

            try (FileOutputStream var6 = new FileOutputStream(var5)) {
               var6.write(var4);
            }

            String var16 = var1.getCanonicalPath() + File.separator;

            ZipEntry var8;
            try (ZipInputStream var7 = new ZipInputStream(new ByteArrayInputStream(var4))) {
               while ((var8 = var7.getNextEntry()) != null) {
                  File var9 = new File(var1, var8.getName());
                  if (!var9.getCanonicalPath().startsWith(var16)) {
                     throw new IOException("Invalid archive path");
                  }

                  if (var8.isDirectory()) {
                     var9.mkdirs();
                  } else {
                     File var10 = var9.getParentFile();
                     if (!var10.exists() && !var10.mkdirs()) {
                        throw new IOException("Could not create delivery folder");
                     }

                     a(var7, var9);
                  }
               }
            }

            return true;
         } else {
            return false;
         }
      } catch (Exception var15) {
         return false;
      }
   }

   private static void a(InputStream var0, File var1) {
      try {
      byte[] var2 = new byte[8192];

      int var4;
      try (FileOutputStream var3 = new FileOutputStream(var1)) {
         while ((var4 = var0.read(var2)) >= 0) {
            var3.write(var2, 0, var4);
         }
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static String f(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : "";
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
