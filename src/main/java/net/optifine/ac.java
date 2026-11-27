package net.optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import net.minecraft.client.gui.bp;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class ac {
   private static final net.minecraft.client.d edz = net.minecraft.src.a.BL();
   private static final net.optifine.override.b edA = null;
   private static z[][] edB = null;
   public static boolean edC = aBs();

   public static ResourceLocation I(ResourceLocation var0) {
      return var0;
   }

   private static ResourceLocation a(aa var0, net.minecraft.util.b var1, net.minecraft.world.l var2, ResourceLocation var3, bp var4) {
      z[] var5 = edB[var0.ordinal()];
      if (var5 != null) {
         for (z var9 : var5) {
            if (var9.a(var0, var1, var2, var4)) {
               return var9.I(var3);
            }
         }
      }

      return var3;
   }

   private static ResourceLocation a(aa var0, Entity var1, net.minecraft.world.l var2, ResourceLocation var3) {
      z[] var4 = edB[var0.ordinal()];
      if (var4 != null) {
         for (z var8 : var4) {
            if (var8.a(var0, var1, var2)) {
               return var8.I(var3);
            }
         }
      }

      return var3;
   }

   public static void jR() {
      edB = null;
      if (net.minecraft.src.a.apQ()) {
         ArrayList var0 = new ArrayList();
         IResourcePack[] var1 = net.minecraft.src.a.aoA();

         for (int var2 = var1.length - 1; var2 >= 0; var2--) {
            IResourcePack var3 = var1[var2];
            a(var3, var0);
         }

         edB = O(var0);
      }
   }

   private static z[][] O(List<List<z>> var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         z[][] var1 = new z[aa.edq.length][];

         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var0.size() > var2) {
               List var3 = (List)var0.get(var2);
               if (var3 != null) {
                  z[] var4 = var3.toArray(new z[0]);
                  var1[var2] = var4;
               }
            }
         }

         return var1;
      }
   }

   private static void a(IResourcePack var0, List<List<z>> var1) {
      String[] var2 = net.optifine.util.ah.a(var0, "optifine/gui/container/", ".properties", null);
      Arrays.sort((Object[])var2);

      for (String var6 : var2) {
         net.minecraft.src.a.fQ("CustomGuis: " + var6);

         try {
            ResourceLocation var7 = new ResourceLocation(var6);
            InputStream var8 = var0.r(var7);
            if (var8 == null) {
               net.minecraft.src.a.warn("CustomGuis file not found: " + var6);
            } else {
               net.optifine.util.af var9 = new net.optifine.util.af();
               var9.load(var8);
               var8.close();
               z var10 = new z(var9, var6);
               if (var10.ha(var6)) {
                  a(var10, var1);
               }
            }
         } catch (FileNotFoundException var11) {
            net.minecraft.src.a.warn("CustomGuis file not found: " + var6);
         } catch (Exception var12) {
            var12.printStackTrace();
         }
      }
   }

   private static void a(z var0, List<List<z>> var1) {
      if (var0.aBo() == null) {
         warn("Invalid container: " + var0.aBo());
      } else {
         int var2 = var0.aBo().ordinal();

         while (var1.size() <= var2) {
            var1.add(null);
         }

         Object var3 = (List)var1.get(var2);
         if (var3 == null) {
            var3 = new ArrayList();
            var1.set(var2, var3);
         }

         var3.add(var0);
      }
   }

   public static net.optifine.override.b aBr() {
      return edA;
   }

   public static void a(net.optifine.override.b var0) {
   }

   private static boolean aBs() {
      Calendar var0 = Calendar.getInstance();
      return var0.get(2) + 1 == 12 && var0.get(5) >= 24 && var0.get(5) <= 26;
   }

   private static void warn(String var0) {
      net.minecraft.src.a.warn("[CustomGuis] " + var0);
   }
}
