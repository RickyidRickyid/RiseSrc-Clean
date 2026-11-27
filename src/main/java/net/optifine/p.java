package net.optifine;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;

public class p {
   private static net.minecraft.util.av[] ebg = null;
   public static boolean dj = false;

   public static net.minecraft.util.av H(IBlockState var0) {
      if (ebg == null) {
         return null;
      } else if (var0.dg().xX()) {
         return null;
      } else if (!(var0 instanceof BlockStateBase var1)) {
         return null;
      } else {
         int var2 = var1.AI();
         return var2 > 0 && var2 < ebg.length ? ebg[var2] : null;
      }
   }

   public static void jR() {
      ebg = null;
      dj = false;
      ArrayList var0 = new ArrayList();
      String var1 = "optifine/block.properties";
      Properties var2 = net.optifine.util.ah.at("optifine/block.properties", "CustomBlockLayers");
      if (var2 != null) {
         a("optifine/block.properties", var2, var0);
      }

      if (net.minecraft.src.a.aps()) {
         net.optifine.util.af var3 = net.optifine.shaders.b.aFa();
         if (var3 != null) {
            String var4 = "shaders/block.properties";
            a("shaders/block.properties", var3, var0);
         }
      }

      if (!var0.isEmpty()) {
         ebg = var0.toArray(new net.minecraft.util.av[var0.size()]);
         dj = true;
      }
   }

   private static void a(String var0, Properties var1, List<net.minecraft.util.av> var2) {
      net.minecraft.src.a.fQ("CustomBlockLayers: " + var0);
      a("solid", net.minecraft.util.av.dBl, var1, var2);
      a("cutout", net.minecraft.util.av.dBn, var1, var2);
      a("cutout_mipped", net.minecraft.util.av.dBm, var1, var2);
      a("translucent", net.minecraft.util.av.dBo, var1, var2);
   }

   private static void a(String var0, net.minecraft.util.av var1, Properties var2, List<net.minecraft.util.av> var3) {
      String var4 = "layer." + var0;
      String var5 = var2.getProperty(var4);
      if (var5 != null) {
         net.optifine.config.a var6 = new net.optifine.config.a("CustomBlockLayers");
         net.optifine.config.j[] var7 = var6.hL(var5);
         if (var7 != null) {
            for (int var8 = 0; var8 < var7.length; var8++) {
               net.optifine.config.j var9 = var7[var8];
               int var10 = var9.AI();
               if (var10 > 0) {
                  while (var3.size() < var10 + 1) {
                     var3.add(null);
                  }

                  if (var3.get(var10) != null) {
                     net.minecraft.src.a.warn("CustomBlockLayers: Block layer is already set, block: " + var10 + ", layer: " + var0);
                  }

                  var3.set(var10, var1);
               }
            }
         }
      }
   }

   public static boolean bd() {
      return dj;
   }
}
