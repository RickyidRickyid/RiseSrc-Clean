package net.optifine.model;

import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.world.l;
import net.optifine.bb;
import net.optifine.bj;
import net.optifine.j;

public class a {
   private static final List<BakedQuad> eoF = ImmutableList.of();

   public static IBakedModel a(IBakedModel var0, IBlockState var1, net.optifine.render.g var2) {
      if (var2.aEQ()) {
         var0 = bj.a(var0, var1);
      }

      return var0;
   }

   public static List<BakedQuad> a(
      List<BakedQuad> var0, l var1, IBlockState var2, net.minecraft.util.b var3, ao var4, av var5, long var6, net.optifine.render.g var8
   ) {
      if (var4 != null) {
         if (var8.aEQ() && bj.b(var1.L(var3.x(var4)), var2)) {
            return eoF;
         }

         if (!var8.R(var0) && net.minecraft.src.a.aoE()) {
            var0 = net.optifine.a.a(var1, var2, var3, var4, var0);
         }
      }

      List var9 = var8.aER();
      var9.clear();

      for (int var10 = 0; var10 < var0.size(); var10++) {
         BakedQuad var11 = (BakedQuad)var0.get(var10);
         BakedQuad[] var12 = a(var11, var1, var2, var3, var4, var6, var8);
         if (var10 == 0 && var0.size() == 1 && var12.length == 1 && var12[0] == var11 && var11.MO() == null) {
            return var0;
         }

         for (int var13 = 0; var13 < var12.length; var13++) {
            BakedQuad var14 = var12[var13];
            var9.add(var14);
            if (var14.MO() != null) {
               var8.k(j(var5)).a(var14.MO(), var2);
               var8.cQ(true);
            }
         }
      }

      return var9;
   }

   private static av j(av var0) {
      return var0 != null && var0 != av.dBl ? var0 : av.dBm;
   }

   private static BakedQuad[] a(BakedQuad var0, l var1, IBlockState var2, net.minecraft.util.b var3, ao var4, long var5, net.optifine.render.g var7) {
      if (var7.e(var0)) {
         return var7.f(var0);
      } else {
         BakedQuad var8 = var0;
         if (net.minecraft.src.a.apm()) {
            BakedQuad[] var9 = j.a(var1, var2, var3, var0, var7);
            if (var9.length != 1 || var9[0] != var0) {
               return var9;
            }
         }

         if (net.minecraft.src.a.apn()) {
            var0 = bb.a(var3, var0);
            if (var0 != var8) {
               return var7.f(var0);
            }
         }

         return var7.f(var0);
      }
   }
}
