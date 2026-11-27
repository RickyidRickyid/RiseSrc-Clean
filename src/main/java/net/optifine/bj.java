package net.optifine;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;

public class bj {
   private static IBakedModel ehF = null;
   private static IBakedModel ehG = null;
   private static IBakedModel ehH = null;
   private static IBakedModel ehI = null;
   private static IBakedModel ehJ = null;
   private static IBakedModel ehK = null;
   private static List ehL = null;
   private static List ehM = null;
   private static List ehN = null;
   private static List ehO = null;
   private static List ehP = null;
   private static List ehQ = null;
   private static IBakedModel ehR = null;
   private static IBakedModel ehS = null;
   private static IBakedModel ehT = null;
   private static IBakedModel ehU = null;
   private static IBakedModel ehV = null;
   private static IBakedModel ehW = null;

   public static IBakedModel a(IBakedModel var0, IBlockState var1) {
      if (!net.minecraft.src.a.aog()) {
         return var0;
      } else {
         List var2 = var0.QW();
         return var2 == ehL ? ehR : (var2 == ehM ? ehS : (var2 == ehN ? ehT : (var2 == ehO ? ehU : (var2 == ehP ? ehV : (var2 == ehQ ? ehW : var0)))));
      }
   }

   public static boolean b(IBlockState var0, IBlockState var1) {
      if (var0 == var1) {
         return true;
      } else {
         Block var2 = var0.dg();
         Block var3 = var1.dg();
         return var2 == var3
            && (
               var2 instanceof BlockOldLeaf
                  ? var0.b(BlockOldLeaf.baJ).equals(var1.b(BlockOldLeaf.baJ))
                  : var2 instanceof BlockNewLeaf && var0.b(BlockNewLeaf.baE).equals(var1.b(BlockNewLeaf.baE))
            );
      }
   }

   public static void aCy() {
      ArrayList var0 = new ArrayList();
      ehF = a("acacia", var0);
      ehG = a("birch", var0);
      ehH = a("dark_oak", var0);
      ehI = a("jungle", var0);
      ehJ = a("oak", var0);
      ehK = a("spruce", var0);
      ehL = c(ehF);
      ehM = c(ehG);
      ehN = c(ehH);
      ehO = c(ehI);
      ehP = c(ehJ);
      ehQ = c(ehK);
      ehR = d(ehF);
      ehS = d(ehG);
      ehT = d(ehH);
      ehU = d(ehI);
      ehV = d(ehJ);
      ehW = d(ehK);
      if (var0.size() > 0) {
         net.minecraft.src.a.fQ("Enable face culling: " + net.minecraft.src.a.c(var0.toArray()));
      }
   }

   private static List c(IBakedModel var0) {
      return var0 == null ? null : var0.QW();
   }

   static IBakedModel a(String var0, List var1) {
      ModelManager var2 = net.minecraft.src.a.JH();
      if (var2 == null) {
         return null;
      } else {
         ResourceLocation var3 = new ResourceLocation("blockstates/" + var0 + "_leaves.json");
         if (net.minecraft.src.a.H(var3) != net.minecraft.src.a.aoC()) {
            return null;
         } else {
            ResourceLocation var4 = new ResourceLocation("models/block/" + var0 + "_leaves.json");
            if (net.minecraft.src.a.H(var4) != net.minecraft.src.a.aoC()) {
               return null;
            } else {
               ModelResourceLocation var5 = new ModelResourceLocation(var0 + "_leaves", "normal");
               IBakedModel var6 = var2.a(var5);
               if (var6 != null && var6 != var2.Rm()) {
                  List var7 = var6.QW();
                  if (var7.size() == 0) {
                     return var6;
                  } else if (var7.size() != 6) {
                     return null;
                  } else {
                     for (Object var9 : var7) {
                        BakedQuad var10 = (BakedQuad)var9;
                        List var11 = var6.p(var10.ME());
                        if (var11.size() > 0) {
                           return null;
                        }

                        var11.add(var10);
                     }

                     var7.clear();
                     var1.add(var0 + "_leaves");
                     return var6;
                  }
               } else {
                  return null;
               }
            }
         }
      }
   }

   private static IBakedModel d(IBakedModel var0) {
      if (var0 == null) {
         return null;
      } else if (var0.QW().size() > 0) {
         net.minecraft.src.a.warn("SmartLeaves: Model is not cube, general quads: " + var0.QW().size() + ", model: " + var0);
         return var0;
      } else {
         net.minecraft.util.ao[] var1 = net.minecraft.util.ao.dzT;

         for (int var2 = 0; var2 < var1.length; var2++) {
            net.minecraft.util.ao var3 = var1[var2];
            List var4 = var0.p(var3);
            if (var4.size() != 1) {
               net.minecraft.src.a.warn("SmartLeaves: Model is not cube, side: " + var3 + ", quads: " + var4.size() + ", model: " + var0);
               return var0;
            }
         }

         IBakedModel var12 = net.optifine.model.e.f(var0);
         List[] var13 = new List[var1.length];

         for (int var14 = 0; var14 < var1.length; var14++) {
            net.minecraft.util.ao var5 = var1[var14];
            List var6 = var12.p(var5);
            BakedQuad var7 = (BakedQuad)var6.get(0);
            BakedQuad var8 = new BakedQuad((int[])var7.MB().clone(), var7.MD(), var7.ME(), var7.MA());
            int[] var9 = var8.MB();
            int[] var10 = (int[])var9.clone();
            int var11 = var9.length / 4;
            System.arraycopy(var9, 0 * var11, var10, 3 * var11, var11);
            System.arraycopy(var9, 1 * var11, var10, 2 * var11, var11);
            System.arraycopy(var9, 2 * var11, var10, 1 * var11, var11);
            System.arraycopy(var9, 3 * var11, var10, 0 * var11, var11);
            System.arraycopy(var10, 0, var9, 0, var10.length);
            var6.add(var8);
         }

         return var12;
      }
   }
}
