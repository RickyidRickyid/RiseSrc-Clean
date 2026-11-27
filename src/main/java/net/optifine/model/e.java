package net.optifine.model;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.util.ao;

public class e {
   public static void e(IBakedModel var0) {
      if (var0 != null) {
         net.minecraft.src.a.fQ("Model: " + var0 + ", ao: " + var0.Nd() + ", gui3d: " + var0.Ne() + ", builtIn: " + var0.QX() + ", particle: " + var0.QY());
         ao[] var1 = ao.dzT;

         for (int var2 = 0; var2 < var1.length; var2++) {
            ao var3 = var1[var2];
            List var4 = var0.p(var3);
            a(var3.getName(), var4, "  ");
         }

         List var5 = var0.QW();
         a("General", var5, "  ");
      }
   }

   private static void a(String var0, List var1, String var2) {
      for (Object var4 : var1) {
         BakedQuad var5 = (BakedQuad)var4;
         a(var0, var5, var2);
      }
   }

   public static void a(String var0, BakedQuad var1, String var2) {
      net.minecraft.src.a.fQ(
         var2 + "Quad: " + var1.getClass().getName() + ", type: " + var0 + ", face: " + var1.ME() + ", tint: " + var1.MD() + ", sprite: " + var1.MA()
      );
      b(var1.MB(), "  " + var2);
   }

   public static void b(int[] var0, String var1) {
      int var2 = var0.length / 4;
      net.minecraft.src.a.fQ(var1 + "Length: " + var0.length + ", step: " + var2);

      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = var3 * var2;
         float var5 = Float.intBitsToFloat(var0[var4 + 0]);
         float var6 = Float.intBitsToFloat(var0[var4 + 1]);
         float var7 = Float.intBitsToFloat(var0[var4 + 2]);
         int var8 = var0[var4 + 3];
         float var9 = Float.intBitsToFloat(var0[var4 + 4]);
         float var10 = Float.intBitsToFloat(var0[var4 + 5]);
         net.minecraft.src.a.fQ(
            var1 + var3 + " xyz: " + var5 + "," + var6 + "," + var7 + " col: " + var8 + " com.alan.clients.protection.external.u,v: " + var9 + "," + var10
         );
      }
   }

   public static IBakedModel f(IBakedModel var0) {
      List var1 = Q(var0.QW());
      ao[] var2 = ao.dzT;
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < var2.length; var4++) {
         ao var5 = var2[var4];
         List var6 = var0.p(var5);
         List var7 = Q(var6);
         var3.add(var7);
      }

      return new SimpleBakedModel(var1, var3, var0.Nd(), var0.Ne(), var0.QY(), var0.QZ());
   }

   public static List Q(List var0) {
      ArrayList var1 = new ArrayList();

      for (Object var3 : var0) {
         BakedQuad var4 = (BakedQuad)var3;
         BakedQuad var5 = d(var4);
         var1.add(var5);
      }

      return var1;
   }

   public static BakedQuad d(BakedQuad var0) {
      return new BakedQuad((int[])var0.MB().clone(), var0.MD(), var0.ME(), var0.MA());
   }
}
