package hackclient.rise;

import java.awt.Font;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Supplier;
import lombok.Generated;

public enum gc {
   ku("product_sans_%s", "ttf"),
   kv("Minecraft", () -> net.minecraft.client.d.BL().fontRendererObj),
   kw("Icon-1", "ttf"),
   kx("Icon-3", "ttf"),
   ky("", "ttf");

   Supplier<agm> kz;
   agm kA;
   String gK;
   final String kB;
   private final HashMap<Integer, agp> kC = new HashMap<>();
   private static final gc[] kD = dS();

   private gc(String var3, String var4) {
      this.gK = var3;
      this.kB = var4;
   }

   private gc(String var3, Supplier<agm> var4) {
      this.gK = var3;
      this.kB = "";
      this.kA = (agm)var4.get();
      this.kz = var4;
   }

   public agm o(int var1) {
      try {
         return this.a(var1, ge.kF);
      } catch (Throwable var3) {
         throw var3;
      }
   }

   public agm dO() {
      try {
      try {
         if (this.kz == null) {
            throw new Exception("Please specify a size, this doesn't have a predefined font");
         } else {
            return this.a(0, ge.kF);
         }
      } catch (Throwable var2) {
         throw var2;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public agm a(int var1, ge var2) {
      try {
      try {
         if (this.kz != null) {
            if (this.kA == null) {
               this.kA = this.kz.get();
            }

            return this.kA;
         } else {
            int var3 = Integer.parseInt("" + var1 + var2.dT());
            if (!this.kC.containsKey(var3)) {
               Font var4 = null;
               String var5 = "unknown";
               if (this.gK.contains(":")) {
                  var5 = this.gK;
                  var4 = agq.q(var5, var1);
               } else {
                  for (String var9 : var2.getAliases()) {
                     var5 = "rise/font/" + String.format(this.gK, var9) + "." + this.kB;
                     var4 = agq.p(var5, var1);
                     if (var4 != null) {
                        break;
                     }
                  }
               }

               if (var4 == null) {
                  throw new Exception("Unknown Font " + var5);
               }

               agp var12 = new agp(var4, true, true, false);
               if (this == ku) {
                  Font var13 = b(var1, var2);
                  if (var13 != null) {
                     var12.a(new agr(var13, true, true));
                  }

                  Font var14 = agq.p("rise/font/product_sans_medium.ttf", var1);
                  if (var14 != null) {
                     var12.b(new agr(var14, true, true));
                  }

                  Font var15 = c(var1, var2);
                  if (var15 != null) {
                     var12.c(new agr(var15, true, true));
                  }

                  Font var10 = d(var1, var2);
                  if (var10 != null) {
                     var12.d(new agr(var10, true, true));
                  }
               }

               this.kC.put(var3, var12);
            }

            return this.kC.get(var3);
         }
      } catch (Throwable var11) {
         throw var11;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static Font b(int var0, ge var1) {
      String var2 = switch (gd.kE[var1.ordinal()]) {
         case 1 -> "Light";
         case 2 -> "Medium";
         case 3 -> "Bold";
         default -> "Regular";
      };
      String var3 = "rise/font/HarmonyOS_Sans_SC_" + var2 + ".ttf";
      Font var4 = agq.p(var3, var0);
      if (var4 != null) {
         return var4;
      } else {
         String var5 = System.getProperty("rise.harmonyos_sans_sc_dir");
         if (var5 != null && !var5.trim().isEmpty()) {
            String var6 = var5 + File.separator + "HarmonyOS_Sans_SC_" + var2 + ".ttf";
            return agq.q(var6, var0);
         } else {
            return null;
         }
      }
   }

   private static Font c(int var0, ge var1) {
      return agq.p("rise/font/" + switch (gd.kE[var1.ordinal()]) {
         case 1 -> "LINESeedJP_TTF_Th.ttf";
         default -> "LINESeedJP_TTF_Rg.ttf";
         case 3 -> "LINESeedJP_TTF_Bd.ttf";
      }, var0);
   }

   private static Font d(int var0, ge var1) {
      return agq.p("rise/font/" + switch (gd.kE[var1.ordinal()]) {
         case 1 -> "LINESeedKR-Th.ttf";
         default -> "LINESeedKR-Rg.ttf";
         case 3 -> "LINESeedKR-Bd.ttf";
      }, var0);
   }

   public static ArrayList<String> dP() {
      ArrayList var0 = new ArrayList();
      a(var0, "/System/Library/Fonts");
      a(var0, "/Library/Fonts");
      a(var0, System.getProperty("user.home") + "/Library/Fonts");
      a(var0, "C:\\Windows\\Fonts");
      a(var0, System.getProperty("user.home") + "\\AppData\\Local\\Microsoft\\Windows\\Fonts");
      a(var0, "/usr/share/fonts");
      a(var0, "/usr/local/share/fonts");
      a(var0, System.getProperty("user.home") + "/.fonts");
      a(var0, System.getProperty("user.home") + "/.local/share/fonts");
      return var0;
   }

   private static void a(ArrayList<String> var0, String var1) {
      File var2 = new File(var1);
      if (var2.exists() && var2.isDirectory()) {
         File[] var3 = var2.listFiles();
         if (var3 != null) {
            for (File var7 : var3) {
               if (var7.isFile() && var7.getName().toLowerCase().endsWith(".ttf")) {
                  var0.add(var7.getAbsolutePath());
               } else if (var7.isDirectory()) {
                  a(var0, var7.getAbsolutePath());
               }
            }
         }
      }
   }

   @Generated
   public void setName(String var1) {
      this.gK = var1;
   }

   @Generated
   public String getName() {
      return this.gK;
   }

   @Generated
   public HashMap<Integer, agp> dQ() {
      return this.kC;
   }

   private static gc[] dS() {
      return new gc[]{ku, kv, kw, kx, ky};
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
