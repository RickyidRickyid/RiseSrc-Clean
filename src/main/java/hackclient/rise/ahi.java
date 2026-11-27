package hackclient.rise;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Map.Entry;

public final class ahi {
   private static final String aNq = "*";
   private static final String aNr = "|";
   private static final ahi aNs = new ahi();
   private final Map<String, Integer> aNt = new HashMap<>();
   private boolean loaded;

   public static ahi vl() {
      return aNs;
   }

   private ahi() {
   }

   public synchronized int C(String var1, String var2) {
      this.tu();
      if (var2 != null && !var2.isEmpty()) {
         String var3 = E(var1, var2);
         Integer var4 = this.aNt.get(var3);
         return var4 == null ? 0 : var4;
      } else {
         return 0;
      }
   }

   public synchronized int cc(String var1) {
      this.tu();
      if (var1 != null && !var1.isEmpty()) {
         String var2 = E("*", var1);
         Integer var3 = this.aNt.get(var2);
         return var3 == null ? 0 : var3;
      } else {
         return 0;
      }
   }

   public synchronized void D(String var1, String var2) {
      this.tu();
      if (var2 != null && !var2.isEmpty()) {
         this.cd(E(var1, var2));
         this.cd(E("*", var2));
         this.td();
      }
   }

   private void cd(String var1) {
      int var2 = this.aNt.getOrDefault(var1, 0);
      int var3 = var2 >= 2147483646 ? Integer.MAX_VALUE : var2 + 1;
      this.aNt.put(var1, var3);
   }

   private synchronized void tu() {
      if (!this.loaded) {
         this.loaded = true;

         try {
            File var1 = vm();
            if (var1 == null || !var1.isFile()) {
               return;
            }

            Properties var2 = new Properties();

            try (FileInputStream var3 = new FileInputStream(var1)) {
               var2.load(var3);
            }

            for (String var4 : var2.stringPropertyNames()) {
               String var5 = var2.getProperty(var4);
               if (var5 != null) {
                  try {
                     int var6 = Integer.parseInt(var5.trim());
                     if (var6 > 0) {
                        this.aNt.put(var4, var6);
                     }
                  } catch (NumberFormatException var8) {
                  }
               }
            }
         } catch (Throwable var10) {
         }
      }
   }

   private synchronized void td() {
      try {
         File var1 = vm();
         if (var1 == null) {
            return;
         }

         File var2 = var1.getParentFile();
         if (var2 != null && !var2.isDirectory()) {
            var2.mkdirs();
         }

         Properties var3 = new Properties();

         for (Entry var5 : this.aNt.entrySet()) {
            if (var5.getKey() != null && !((String)var5.getKey()).isEmpty()) {
               Integer var6 = (Integer)var5.getValue();
               if (var6 != null && var6 > 0) {
                  var3.setProperty((String)var5.getKey(), String.valueOf(var6));
               }
            }
         }

         try (FileOutputStream var10 = new FileOutputStream(var1)) {
            var10.write("# Rise Pinyin IME usage weights (auto-generated)\n".getBytes(StandardCharsets.UTF_8));
            var10.write("# Format: pinyin|word = count, and *|word = global count\n".getBytes(StandardCharsets.UTF_8));
            var3.store(var10, null);
         }
      } catch (Throwable var9) {
      }
   }

   private static String E(String var0, String var1) {
      String var2 = var0 != null && !var0.isEmpty() ? var0 : "*";
      return var2 + "|" + var1;
   }

   private static File vm() {
      try {
         net.minecraft.client.d var0 = net.minecraft.client.d.BL();
         if (var0 != null && var0.bkD != null) {
            File var1 = new File(var0.bkD, "Rise");
            return new File(var1, "pinyin_usage.properties");
         } else {
            return null;
         }
      } catch (Throwable var2) {
         return null;
      }
   }
}
