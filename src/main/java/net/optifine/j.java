package net.optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;

public class j {
   private static Map[] eah = null;
   private static Map[] eai = null;
   private static Map[][] eaj = null;
   private static i[][] eak = null;
   private static i[][] eal = null;
   private static boolean eam = false;
   protected static final int ean = -1;
   protected static final int eao = 0;
   protected static final int eap = 1;
   protected static final int eaq = 2;
   protected static final int ear = 3;
   protected static final int eas = 4;
   protected static final int eat = 5;
   private static final int eau = 0;
   private static final int eav = 1;
   private static final int eaw = 2;
   public static final IBlockState eax = Blocks.cOs.yz();
   private static TextureAtlasSprite eay = null;
   private static final c[] eaz = new c[]{c.dYu, c.dYv, c.dYs, c.dYt};
   private static final c[] eaA = new c[]{c.dYu, c.dYv, c.dYt, c.dYs};
   private static final c[] eaB = new c[]{c.dYv, c.dYu, c.dYq, c.dYr};
   private static final c[] eaC = new c[]{c.dYu, c.dYv, c.dYq, c.dYr};
   private static final c[] eaD = new c[]{c.dYs, c.dYt, c.dYq, c.dYr};
   private static final c[] eaE = new c[]{c.dYt, c.dYs, c.dYq, c.dYr};
   private static final c[] eaF = new c[]{c.dYu, c.dYv, c.dYr, c.dYq};
   private static final c[] eaG = new c[]{c.dYs, c.dYt, c.dYr, c.dYq};
   private static final c[] eaH = new c[]{c.dYx, c.dYw, c.dYz, c.dYy};
   private static final c[] eaI = new c[]{c.dYz, c.dYy, c.dYx, c.dYw};
   private static final c[] eaJ = new c[]{c.dYE, c.dYF, c.dYG, c.dYH};
   private static final c[] eaK = new c[]{c.dYF, c.dYE, c.dYH, c.dYG};
   private static final c[] eaL = new c[]{c.dYB, c.dYA, c.dYD, c.dYC};
   private static final c[] eaM = new c[]{c.dYA, c.dYB, c.dYC, c.dYD};
   private static final c[] eaN = new c[]{c.dYH, c.dYG, c.dYF, c.dYE};
   private static final c[] eaO = new c[]{c.dYD, c.dYC, c.dYB, c.dYA};
   public static final TextureAtlasSprite eaP = new TextureAtlasSprite("<default>");

   public static BakedQuad[] a(net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2, BakedQuad var3, net.optifine.render.g var4) {
      TextureAtlasSprite var5 = var3.MA();
      if (var5 == null) {
         return var4.f(var3);
      } else {
         Block var6 = var1.dg();
         if (b(var0, var1, var2, var3, var4)) {
            var3 = a(eay, var3);
            return var4.f(var3);
         } else {
            net.minecraft.util.ao var7 = var3.ME();
            return a(var0, var1, var2, var7, var3, var4);
         }
      }
   }

   private static boolean b(net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2, BakedQuad var3, net.optifine.render.g var4) {
      Block var5 = var1.dg();
      if (var5 instanceof BlockPane) {
         TextureAtlasSprite var6 = var3.MA();
         if (var6.OO().startsWith("minecraft:blocks/glass_pane_top")) {
            IBlockState var14 = var0.L(var2.x(var3.ME()));
            return var14 == var1;
         }
      }

      if (var5 instanceof BlockPane) {
         net.minecraft.util.ao var13 = var3.ME();
         if (var13 != net.minecraft.util.ao.dzH && var13 != net.minecraft.util.ao.dzG) {
            return false;
         } else if (!var3.ML()) {
            return false;
         } else {
            net.minecraft.util.b var7 = var2.x(var3.ME());
            IBlockState var8 = var0.L(var7);
            if (var8.dg() != var5) {
               return false;
            } else if (var5 == Blocks.cRZ && var8.b(BlockStainedGlassPane.bew) != var1.b(BlockStainedGlassPane.bew)) {
               return false;
            } else {
               var8 = var8.dg().a(var8, var0, var7);
               double var9 = (double)var3.MI();
               if (var9 < 0.4) {
                  return var8.b(BlockPane.baQ);
               } else if (var9 > 0.6) {
                  return var8.b(BlockPane.baO);
               } else {
                  double var11 = var3.MK();
                  if (var11 < 0.4) {
                     return var8.b(BlockPane.baN);
                  } else {
                     return var11 <= 0.6 ? true : var8.b(BlockPane.baP);
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   protected static BakedQuad[] a(TextureAtlasSprite var0, BakedQuad var1, net.optifine.render.g var2) {
      if (var0 == null) {
         return null;
      } else if (var0 == eaP) {
         return var2.f(var1);
      } else {
         BakedQuad var3 = a(var0, var1);
         return var2.f(var3);
      }
   }

   private static synchronized BakedQuad a(TextureAtlasSprite var0, BakedQuad var1) {
      if (eah == null) {
         return var1;
      } else {
         int var2 = var0.OV();
         if (var2 >= 0 && var2 < eah.length) {
            Object var3 = eah[var2];
            if (var3 == null) {
               var3 = new IdentityHashMap(1);
               eah[var2] = (Map)var3;
            }

            BakedQuad var4 = (BakedQuad)var3.get(var1);
            if (var4 == null) {
               var4 = a(var1, var0);
               var3.put(var1, var4);
            }

            return var4;
         } else {
            return var1;
         }
      }
   }

   private static synchronized BakedQuad a(TextureAtlasSprite var0, BakedQuad var1, int var2) {
      if (eai == null) {
         return null;
      } else if (var0 == null) {
         return null;
      } else {
         int var3 = var0.OV();
         if (var3 >= 0 && var3 < eai.length) {
            Object var4 = eai[var3];
            if (var4 == null) {
               var4 = new EnumMap<>(net.minecraft.util.ao.class);
               eai[var3] = (Map)var4;
            }

            net.minecraft.util.ao var5 = var1.ME();
            BakedQuad var6 = (BakedQuad)var4.get(var5);
            if (var6 == null) {
               var6 = net.optifine.model.b.a(var5, var0, var2);
               var4.put(var5, var6);
            }

            return var6;
         } else {
            return null;
         }
      }
   }

   private static BakedQuad a(BakedQuad var0, TextureAtlasSprite var1) {
      int[] var2 = (int[])var0.MB().clone();
      TextureAtlasSprite var3 = var0.MA();

      for (int var4 = 0; var4 < 4; var4++) {
         a(var2, var4, var3, var1);
      }

      return new BakedQuad(var2, var0.MD(), var0.ME(), var1);
   }

   private static void a(int[] var0, int var1, TextureAtlasSprite var2, TextureAtlasSprite var3) {
      int var4 = var0.length / 4;
      int var5 = var4 * var1;
      float var6 = Float.intBitsToFloat(var0[var5 + 4]);
      float var7 = Float.intBitsToFloat(var0[var5 + 4 + 1]);
      double var8 = var2.aD(var6);
      double var10 = var2.aE(var7);
      var0[var5 + 4] = Float.floatToRawIntBits(var3.ao(var8));
      var0[var5 + 4 + 1] = Float.floatToRawIntBits(var3.ap(var10));
   }

   private static BakedQuad[] a(
      net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2, net.minecraft.util.ao var3, BakedQuad var4, net.optifine.render.g var5
   ) {
      BakedQuad[] var6 = a(var0, var1, var2, var3, var4, true, 0, var5);
      if (!eam) {
         return var6;
      } else if (var6.length == 1 && var6[0] == var4) {
         return var6;
      } else {
         List var7 = var5.a(var6);

         for (int var8 = 0; var8 < var7.size(); var8++) {
            BakedQuad var9 = (BakedQuad)var7.get(var8);
            BakedQuad var10 = var9;

            for (int var11 = 0; var11 < 3; var11++) {
               BakedQuad[] var12 = a(var0, var1, var2, var3, var10, false, var11 + 1, var5);
               if (var12.length != 1 || var12[0] == var10) {
                  break;
               }

               var10 = var12[0];
            }

            var7.set(var8, var10);
         }

         for (int var13 = 0; var13 < var6.length; var13++) {
            var6[var13] = (BakedQuad)var7.get(var13);
         }

         return var6;
      }
   }

   public static BakedQuad[] a(
      net.minecraft.world.l var0,
      IBlockState var1,
      net.minecraft.util.b var2,
      net.minecraft.util.ao var3,
      BakedQuad var4,
      boolean var5,
      int var6,
      net.optifine.render.g var7
   ) {
      Block var8 = var1.dg();
      if (!(var1 instanceof BlockStateBase var9)) {
         return var7.f(var4);
      } else {
         TextureAtlasSprite var10 = var4.MA();
         if (eal != null) {
            int var11 = var10.OV();
            if (var11 >= 0 && var11 < eal.length) {
               i[] var12 = eal[var11];
               if (var12 != null) {
                  int var13 = B(var3);

                  for (int var14 = 0; var14 < var12.length; var14++) {
                     i var15 = var12[var14];
                     if (var15 != null && var15.iX(var9.AI())) {
                        BakedQuad[] var16 = a(var15, var0, var9, var2, var13, var4, var6, var7);
                        if (var16 != null) {
                           return var16;
                        }
                     }
                  }
               }
            }
         }

         if (eak != null && var5) {
            int var17 = var7.AI();
            if (var17 >= 0 && var17 < eak.length) {
               i[] var18 = eak[var17];
               if (var18 != null) {
                  int var19 = B(var3);

                  for (int var20 = 0; var20 < var18.length; var20++) {
                     i var21 = var18[var20];
                     if (var21 != null && var21.j(var10)) {
                        BakedQuad[] var22 = a(var21, var0, var9, var2, var19, var4, var6, var7);
                        if (var22 != null) {
                           return var22;
                        }
                     }
                  }
               }
            }
         }

         return var7.f(var4);
      }
   }

   public static int B(net.minecraft.util.ao var0) {
      if (var0 == null) {
         return -1;
      } else {
         switch (var0) {
            case dzG:
               return 0;
            case dzH:
               return 1;
            case dzL:
               return 5;
            case dzK:
               return 4;
            case dzI:
               return 2;
            case dzJ:
               return 3;
            default:
               return -1;
         }
      }
   }

   private static net.minecraft.util.ao aQ(int var0) {
      switch (var0) {
         case 0:
            return net.minecraft.util.ao.dzG;
         case 1:
            return net.minecraft.util.ao.dzH;
         case 2:
            return net.minecraft.util.ao.dzI;
         case 3:
            return net.minecraft.util.ao.dzJ;
         case 4:
            return net.minecraft.util.ao.dzK;
         case 5:
            return net.minecraft.util.ao.dzL;
         default:
            return net.minecraft.util.ao.dzH;
      }
   }

   private static BakedQuad[] a(
      i var0, net.minecraft.world.l var1, BlockStateBase var2, net.minecraft.util.b var3, int var4, BakedQuad var5, int var6, net.optifine.render.g var7
   ) {
      int var8 = 0;
      int var9 = var2.yP();
      int var10 = var9;
      Block var11 = var2.dg();
      if (var11 instanceof BlockRotatedPillar) {
         var8 = bx(var4, var9);
         if (var0.aBa() <= 3) {
            var10 = var9 & 3;
         }
      }

      if (var11 instanceof BlockQuartz) {
         var8 = by(var4, var9);
         if (var0.aBa() <= 2 && var10 > 2) {
            var10 = 2;
         }
      }

      if (!var0.bv(var2.AI(), var10)) {
         return null;
      } else {
         if (var4 >= 0 && var0.dZe != 63) {
            int var12 = var4;
            if (var8 != 0) {
               var12 = bw(var4, var8);
            }

            if ((1 << var12 & var0.dZe) == 0) {
               return null;
            }
         }

         int var14 = var3.xg();
         if (var0.dZf != null && !var0.dZf.jt(var14)) {
            return null;
         } else {
            if (var0.dIl != null) {
               net.minecraft.world.biome.j var13 = var1.aF(var3);
               if (!var0.d(var13)) {
                  return null;
               }
            }

            if (var0.dZn != null) {
               String var15 = net.optifine.util.an.D(var1, var3);
               if (!var0.dZn.hY(var15)) {
                  return null;
               }
            }

            TextureAtlasSprite var16 = var5.MA();
            switch (var0.dZb) {
               case 1:
                  return a(a(var0, var1, var2, var3, var8, var4, var16, var9, var7), var5, var7);
               case 2:
                  return a(a(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 3:
                  return a(e(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 4:
                  return a(a(var0, var1, var2, var3, var4), var5, var7);
               case 5:
                  return a(a(var0, var3, var4), var5, var7);
               case 6:
                  return a(b(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 7:
                  return a(a(var0), var5, var7);
               case 8:
                  return a(c(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 9:
                  return a(d(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 10:
                  if (var6 == 0) {
                     return a(var0, var1, var2, var3, var8, var4, var5, var9, var7);
                  }
               default:
                  return null;
               case 11:
                  return b(var0, var1, var2, var3, var8, var4, var5, var9, var7);
               case 12:
                  return a(var0, var5, var7);
               case 13:
                  return a(var0, var1, var2, var3, var4, var5, var7);
               case 14:
                  return a(var0, var3, var4, var5, var7);
               case 15:
                  return c(var0, var1, var2, var3, var8, var4, var5, var9, var7);
            }
         }
      }
   }

   private static int bw(int var0, int var1) {
      switch (var1) {
         case 0:
            return var0;
         case 1:
            switch (var0) {
               case 0:
                  return 2;
               case 1:
                  return 3;
               case 2:
                  return 1;
               case 3:
                  return 0;
               default:
                  return var0;
            }
         case 2:
            switch (var0) {
               case 0:
                  return 4;
               case 1:
                  return 5;
               case 2:
               case 3:
               default:
                  return var0;
               case 4:
                  return 1;
               case 5:
                  return 0;
            }
         default:
            return var0;
      }
   }

   private static int bx(int var0, int var1) {
      int var2 = (var1 & 12) >> 2;
      switch (var2) {
         case 1:
            return 2;
         case 2:
            return 1;
         default:
            return 0;
      }
   }

   private static int by(int var0, int var1) {
      switch (var1) {
         case 3:
            return 2;
         case 4:
            return 1;
         default:
            return 0;
      }
   }

   private static TextureAtlasSprite a(i var0, net.minecraft.world.l var1, BlockStateBase var2, net.minecraft.util.b var3, int var4) {
      if (var0.dZr.length == 1) {
         return var0.dZr[0];
      } else {
         int var5 = var4 / var0.dZl * var0.dZl;
         if (var0.dZm) {
            net.minecraft.util.b var6 = var3.arK();

            for (IBlockState var7 = var1.L(var6); var7.dg() == var2.dg(); var7 = var1.L(var6)) {
               var3 = var6;
               var6 = var6.arK();
               if (var6.xg() < 0) {
                  break;
               }
            }
         }

         int var11 = net.minecraft.src.a.d(var3, var5) & 2147483647;

         for (int var12 = 0; var12 < var0.dZk; var12++) {
            var11 = net.minecraft.src.a.hh(var11);
         }

         int var13 = 0;
         if (var0.dZj == null) {
            var13 = var11 % var0.dZr.length;
         } else {
            int var8 = var11 % var0.dZp;
            int[] var9 = var0.dZo;

            for (int var10 = 0; var10 < var9.length; var10++) {
               if (var8 < var9[var10]) {
                  var13 = var10;
                  break;
               }
            }
         }

         return var0.dZr[var13];
      }
   }

   private static TextureAtlasSprite a(i var0) {
      return var0.dZr[0];
   }

   private static TextureAtlasSprite a(i var0, net.minecraft.util.b var1, int var2) {
      if (var0.dZr.length == 1) {
         return var0.dZr[0];
      } else {
         int var3 = var1.xf();
         int var4 = var1.xg();
         int var5 = var1.xj();
         int var6 = 0;
         int var7 = 0;
         switch (var2) {
            case 0:
               var6 = var3;
               var7 = -var5 - 1;
               break;
            case 1:
               var6 = var3;
               var7 = var5;
               break;
            case 2:
               var6 = -var3 - 1;
               var7 = -var4;
               break;
            case 3:
               var6 = var3;
               var7 = -var4;
               break;
            case 4:
               var6 = var5;
               var7 = -var4;
               break;
            case 5:
               var6 = -var5 - 1;
               var7 = -var4;
         }

         var6 %= var0.width;
         var7 %= var0.height;
         if (var6 < 0) {
            var6 += var0.width;
         }

         if (var7 < 0) {
            var7 += var0.height;
         }

         int var8 = var7 * var0.width + var6;
         return var0.dZr[var8];
      }
   }

   private static TextureAtlasSprite a(
      i var0,
      net.minecraft.world.l var1,
      IBlockState var2,
      net.minecraft.util.b var3,
      int var4,
      int var5,
      TextureAtlasSprite var6,
      int var7,
      net.optifine.render.g var8
   ) {
      int var9 = b(var0, var1, var2, var3, var4, var5, var6, var7, var8);
      return var0.dZr[var9];
   }

   private static synchronized BakedQuad[] a(
      i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, int var5, BakedQuad var6, int var7, net.optifine.render.g var8
   ) {
      TextureAtlasSprite var9 = var6.MA();
      int var10 = b(var0, var1, var2, var3, var4, var5, var9, var7, var8);
      return l.a(var10, var0, var5, var6, var8);
   }

   private static BakedQuad[] b(
      i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, int var5, BakedQuad var6, int var7, net.optifine.render.g var8
   ) {
      if (!var6.MM()) {
         return null;
      } else {
         TextureAtlasSprite var9 = var6.MA();
         c[] var10 = bz(var5, var4);
         boolean[] var11 = var8.aEM();

         for (int var12 = 0; var12 < 4; var12++) {
            var11[var12] = a(var0, var1, var2, var10[var12].by(var3), var5, var9, var7);
         }

         net.optifine.model.c var22 = var8.k(var0.dZw);

         Object var13;
         try {
            if (!var11[0] || !var11[1] || !var11[2] || !var11[3]) {
               if (var11[0] && var11[1] && var11[2]) {
                  var22.a(a(var0.dZr[5], var6, var0.bTQ), var0.dZv);
                  var13 = null;
                  return (BakedQuad[])var13;
               }

               if (var11[0] && var11[2] && var11[3]) {
                  var22.a(a(var0.dZr[6], var6, var0.bTQ), var0.dZv);
                  var13 = null;
                  return (BakedQuad[])var13;
               }

               if (var11[1] && var11[2] && var11[3]) {
                  var22.a(a(var0.dZr[12], var6, var0.bTQ), var0.dZv);
                  var13 = null;
                  return (BakedQuad[])var13;
               }

               if (var11[0] && var11[1] && var11[3]) {
                  var22.a(a(var0.dZr[13], var6, var0.bTQ), var0.dZv);
                  var13 = null;
                  return (BakedQuad[])var13;
               }

               c[] var14 = bA(var5, var4);
               boolean[] var15 = var8.aEN();

               for (int var16 = 0; var16 < 4; var16++) {
                  var15[var16] = a(var0, var1, var2, var14[var16].by(var3), var5, var9, var7);
               }

               if (var11[1] && var11[2]) {
                  var22.a(a(var0.dZr[3], var6, var0.bTQ), var0.dZv);
                  if (var15[3]) {
                     var22.a(a(var0.dZr[16], var6, var0.bTQ), var0.dZv);
                  }

                  Object var35 = null;
                  return (BakedQuad[])var35;
               }

               if (var11[0] && var11[2]) {
                  var22.a(a(var0.dZr[4], var6, var0.bTQ), var0.dZv);
                  if (var15[2]) {
                     var22.a(a(var0.dZr[14], var6, var0.bTQ), var0.dZv);
                  }

                  Object var34 = null;
                  return (BakedQuad[])var34;
               }

               if (var11[1] && var11[3]) {
                  var22.a(a(var0.dZr[10], var6, var0.bTQ), var0.dZv);
                  if (var15[1]) {
                     var22.a(a(var0.dZr[2], var6, var0.bTQ), var0.dZv);
                  }

                  Object var33 = null;
                  return (BakedQuad[])var33;
               }

               if (var11[0] && var11[3]) {
                  var22.a(a(var0.dZr[11], var6, var0.bTQ), var0.dZv);
                  if (var15[0]) {
                     var22.a(a(var0.dZr[0], var6, var0.bTQ), var0.dZv);
                  }

                  Object var32 = null;
                  return (BakedQuad[])var32;
               }

               boolean[] var31 = var8.aEO();

               for (int var17 = 0; var17 < 4; var17++) {
                  var31[var17] = b(var0, var1, var2, var10[var17].by(var3), var5, var9, var7);
               }

               if (var11[0]) {
                  var22.a(a(var0.dZr[9], var6, var0.bTQ), var0.dZv);
               }

               if (var11[1]) {
                  var22.a(a(var0.dZr[7], var6, var0.bTQ), var0.dZv);
               }

               if (var11[2]) {
                  var22.a(a(var0.dZr[1], var6, var0.bTQ), var0.dZv);
               }

               if (var11[3]) {
                  var22.a(a(var0.dZr[15], var6, var0.bTQ), var0.dZv);
               }

               if (var15[0] && (var31[1] || var31[2]) && !var11[1] && !var11[2]) {
                  var22.a(a(var0.dZr[0], var6, var0.bTQ), var0.dZv);
               }

               if (var15[1] && (var31[0] || var31[2]) && !var11[0] && !var11[2]) {
                  var22.a(a(var0.dZr[2], var6, var0.bTQ), var0.dZv);
               }

               if (var15[2] && (var31[1] || var31[3]) && !var11[1] && !var11[3]) {
                  var22.a(a(var0.dZr[14], var6, var0.bTQ), var0.dZv);
               }

               if (var15[3] && (var31[0] || var31[3]) && !var11[0] && !var11[3]) {
                  var22.a(a(var0.dZr[16], var6, var0.bTQ), var0.dZv);
               }

               Object var36 = null;
               return (BakedQuad[])var36;
            }

            var22.a(a(var0.dZr[8], var6, var0.bTQ), var0.dZv);
            var13 = null;
         } finally {
            if (var22.size() > 0) {
               var8.cQ(true);
            }
         }

         return (BakedQuad[])var13;
      }
   }

   private static BakedQuad[] a(i var0, BakedQuad var1, net.optifine.render.g var2) {
      if (!var1.MM()) {
         return null;
      } else {
         net.optifine.model.c var3 = var2.k(var0.dZw);

         Object var4;
         try {
            TextureAtlasSprite var5 = a(var0);
            if (var5 != null) {
               var3.a(a(var5, var1, var0.bTQ), var0.dZv);
            }

            var4 = null;
         } finally {
            if (var3.size() > 0) {
               var2.cQ(true);
            }
         }

         return (BakedQuad[])var4;
      }
   }

   private static BakedQuad[] a(
      i var0, net.minecraft.world.l var1, BlockStateBase var2, net.minecraft.util.b var3, int var4, BakedQuad var5, net.optifine.render.g var6
   ) {
      if (!var5.MM()) {
         return null;
      } else {
         net.optifine.model.c var7 = var6.k(var0.dZw);

         Object var8;
         try {
            TextureAtlasSprite var9 = a(var0, var1, var2, var3, var4);
            if (var9 != null) {
               var7.a(a(var9, var5, var0.bTQ), var0.dZv);
            }

            var8 = null;
         } finally {
            if (var7.size() > 0) {
               var6.cQ(true);
            }
         }

         return (BakedQuad[])var8;
      }
   }

   private static BakedQuad[] a(i var0, net.minecraft.util.b var1, int var2, BakedQuad var3, net.optifine.render.g var4) {
      if (!var3.MM()) {
         return null;
      } else {
         net.optifine.model.c var5 = var4.k(var0.dZw);

         Object var6;
         try {
            TextureAtlasSprite var7 = a(var0, var1, var2);
            if (var7 != null) {
               var5.a(a(var7, var3, var0.bTQ), var0.dZv);
            }

            var6 = null;
         } finally {
            if (var5.size() > 0) {
               var4.cQ(true);
            }
         }

         return (BakedQuad[])var6;
      }
   }

   private static BakedQuad[] c(
      i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, int var5, BakedQuad var6, int var7, net.optifine.render.g var8
   ) {
      if (!var6.MM()) {
         return null;
      } else {
         net.optifine.model.c var9 = var8.k(var0.dZw);

         Object var10;
         try {
            TextureAtlasSprite var11 = a(var0, var1, var2, var3, var4, var5, var6.MA(), var7, var8);
            if (var11 != null) {
               var9.a(a(var11, var6, var0.bTQ), var0.dZv);
            }

            var10 = null;
         } finally {
            if (var9.size() > 0) {
               var8.cQ(true);
            }
         }

         return (BakedQuad[])var10;
      }
   }

   private static c[] bz(int var0, int var1) {
      switch (var0) {
         case 0:
            return eaz;
         case 1:
            return eaA;
         case 2:
            if (var1 == 1) {
               return eaF;
            }

            return eaB;
         case 3:
            return eaC;
         case 4:
            return eaD;
         case 5:
            if (var1 == 2) {
               return eaG;
            }

            return eaE;
         default:
            throw new IllegalArgumentException("Unknown side: " + var0);
      }
   }

   private static c[] bA(int var0, int var1) {
      switch (var0) {
         case 0:
            return eaH;
         case 1:
            return eaI;
         case 2:
            if (var1 == 1) {
               return eaN;
            }

            return eaJ;
         case 3:
            return eaK;
         case 4:
            return eaL;
         case 5:
            if (var1 == 2) {
               return eaO;
            }

            return eaM;
         default:
            throw new IllegalArgumentException("Unknown side: " + var0);
      }
   }

   protected static Map[][] aBb() {
      return eaj;
   }

   private static int b(
      i var0,
      net.minecraft.world.l var1,
      IBlockState var2,
      net.minecraft.util.b var3,
      int var4,
      int var5,
      TextureAtlasSprite var6,
      int var7,
      net.optifine.render.g var8
   ) {
      boolean[] var9 = var8.aEM();
      switch (var5) {
         case 0:
            var9[0] = c(var0, var1, var2, var3.arN(), var5, var6, var7);
            var9[1] = c(var0, var1, var2, var3.arO(), var5, var6, var7);
            var9[2] = c(var0, var1, var2, var3.arL(), var5, var6, var7);
            var9[3] = c(var0, var1, var2, var3.arM(), var5, var6, var7);
            if (var0.dZh) {
               net.minecraft.util.b var16 = var3.arK();
               var9[0] = var9[0] && !c(var0, var1, var2, var16.arN(), var5, var6, var7);
               var9[1] = var9[1] && !c(var0, var1, var2, var16.arO(), var5, var6, var7);
               var9[2] = var9[2] && !c(var0, var1, var2, var16.arL(), var5, var6, var7);
               var9[3] = var9[3] && !c(var0, var1, var2, var16.arM(), var5, var6, var7);
            }
            break;
         case 1:
            var9[0] = c(var0, var1, var2, var3.arN(), var5, var6, var7);
            var9[1] = c(var0, var1, var2, var3.arO(), var5, var6, var7);
            var9[2] = c(var0, var1, var2, var3.arM(), var5, var6, var7);
            var9[3] = c(var0, var1, var2, var3.arL(), var5, var6, var7);
            if (var0.dZh) {
               net.minecraft.util.b var15 = var3.arJ();
               var9[0] = var9[0] && !c(var0, var1, var2, var15.arN(), var5, var6, var7);
               var9[1] = var9[1] && !c(var0, var1, var2, var15.arO(), var5, var6, var7);
               var9[2] = var9[2] && !c(var0, var1, var2, var15.arM(), var5, var6, var7);
               var9[3] = var9[3] && !c(var0, var1, var2, var15.arL(), var5, var6, var7);
            }
            break;
         case 2:
            var9[0] = c(var0, var1, var2, var3.arO(), var5, var6, var7);
            var9[1] = c(var0, var1, var2, var3.arN(), var5, var6, var7);
            var9[2] = c(var0, var1, var2, var3.arK(), var5, var6, var7);
            var9[3] = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
            if (var0.dZh) {
               net.minecraft.util.b var14 = var3.arL();
               var9[0] = var9[0] && !c(var0, var1, var2, var14.arO(), var5, var6, var7);
               var9[1] = var9[1] && !c(var0, var1, var2, var14.arN(), var5, var6, var7);
               var9[2] = var9[2] && !c(var0, var1, var2, var14.arK(), var5, var6, var7);
               var9[3] = var9[3] && !c(var0, var1, var2, var14.arJ(), var5, var6, var7);
            }

            if (var4 == 1) {
               a(0, 1, var9);
               a(2, 3, var9);
            }
            break;
         case 3:
            var9[0] = c(var0, var1, var2, var3.arN(), var5, var6, var7);
            var9[1] = c(var0, var1, var2, var3.arO(), var5, var6, var7);
            var9[2] = c(var0, var1, var2, var3.arK(), var5, var6, var7);
            var9[3] = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
            if (var0.dZh) {
               net.minecraft.util.b var13 = var3.arM();
               var9[0] = var9[0] && !c(var0, var1, var2, var13.arN(), var5, var6, var7);
               var9[1] = var9[1] && !c(var0, var1, var2, var13.arO(), var5, var6, var7);
               var9[2] = var9[2] && !c(var0, var1, var2, var13.arK(), var5, var6, var7);
               var9[3] = var9[3] && !c(var0, var1, var2, var13.arJ(), var5, var6, var7);
            }
            break;
         case 4:
            var9[0] = c(var0, var1, var2, var3.arL(), var5, var6, var7);
            var9[1] = c(var0, var1, var2, var3.arM(), var5, var6, var7);
            var9[2] = c(var0, var1, var2, var3.arK(), var5, var6, var7);
            var9[3] = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
            if (var0.dZh) {
               net.minecraft.util.b var12 = var3.arN();
               var9[0] = var9[0] && !c(var0, var1, var2, var12.arL(), var5, var6, var7);
               var9[1] = var9[1] && !c(var0, var1, var2, var12.arM(), var5, var6, var7);
               var9[2] = var9[2] && !c(var0, var1, var2, var12.arK(), var5, var6, var7);
               var9[3] = var9[3] && !c(var0, var1, var2, var12.arJ(), var5, var6, var7);
            }
            break;
         case 5:
            var9[0] = c(var0, var1, var2, var3.arM(), var5, var6, var7);
            var9[1] = c(var0, var1, var2, var3.arL(), var5, var6, var7);
            var9[2] = c(var0, var1, var2, var3.arK(), var5, var6, var7);
            var9[3] = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
            if (var0.dZh) {
               net.minecraft.util.b var10 = var3.arO();
               var9[0] = var9[0] && !c(var0, var1, var2, var10.arM(), var5, var6, var7);
               var9[1] = var9[1] && !c(var0, var1, var2, var10.arL(), var5, var6, var7);
               var9[2] = var9[2] && !c(var0, var1, var2, var10.arK(), var5, var6, var7);
               var9[3] = var9[3] && !c(var0, var1, var2, var10.arJ(), var5, var6, var7);
            }

            if (var4 == 2) {
               a(0, 1, var9);
               a(2, 3, var9);
            }
      }

      byte var17 = 0;
      if (var9[0] & !var9[1] & !var9[2] & !var9[3]) {
         var17 = 3;
      } else if (!var9[0] & var9[1] & !var9[2] & !var9[3]) {
         var17 = 1;
      } else if (!var9[0] & !var9[1] & var9[2] & !var9[3]) {
         var17 = 12;
      } else if (!var9[0] & !var9[1] & !var9[2] & var9[3]) {
         var17 = 36;
      } else if (var9[0] & var9[1] & !var9[2] & !var9[3]) {
         var17 = 2;
      } else if (!var9[0] & !var9[1] & var9[2] & var9[3]) {
         var17 = 24;
      } else if (var9[0] & !var9[1] & var9[2] & !var9[3]) {
         var17 = 15;
      } else if (var9[0] & !var9[1] & !var9[2] & var9[3]) {
         var17 = 39;
      } else if (!var9[0] & var9[1] & var9[2] & !var9[3]) {
         var17 = 13;
      } else if (!var9[0] & var9[1] & !var9[2] & var9[3]) {
         var17 = 37;
      } else if (!var9[0] & var9[1] & var9[2] & var9[3]) {
         var17 = 25;
      } else if (var9[0] & !var9[1] & var9[2] & var9[3]) {
         var17 = 27;
      } else if (var9[0] & var9[1] & !var9[2] & var9[3]) {
         var17 = 38;
      } else if (var9[0] & var9[1] & var9[2] & !var9[3]) {
         var17 = 14;
      } else if (var9[0] & var9[1] & var9[2] & var9[3]) {
         var17 = 26;
      }

      if (var17 == 0) {
         return var17;
      } else if (!net.minecraft.src.a.app()) {
         return var17;
      } else {
         switch (var5) {
            case 0:
               var9[0] = !c(var0, var1, var2, var3.arO().arL(), var5, var6, var7);
               var9[1] = !c(var0, var1, var2, var3.arN().arL(), var5, var6, var7);
               var9[2] = !c(var0, var1, var2, var3.arO().arM(), var5, var6, var7);
               var9[3] = !c(var0, var1, var2, var3.arN().arM(), var5, var6, var7);
               if (var0.dZh) {
                  net.minecraft.util.b var22 = var3.arK();
                  var9[0] = var9[0] || c(var0, var1, var2, var22.arO().arL(), var5, var6, var7);
                  var9[1] = var9[1] || c(var0, var1, var2, var22.arN().arL(), var5, var6, var7);
                  var9[2] = var9[2] || c(var0, var1, var2, var22.arO().arM(), var5, var6, var7);
                  var9[3] = var9[3] || c(var0, var1, var2, var22.arN().arM(), var5, var6, var7);
               }
               break;
            case 1:
               var9[0] = !c(var0, var1, var2, var3.arO().arM(), var5, var6, var7);
               var9[1] = !c(var0, var1, var2, var3.arN().arM(), var5, var6, var7);
               var9[2] = !c(var0, var1, var2, var3.arO().arL(), var5, var6, var7);
               var9[3] = !c(var0, var1, var2, var3.arN().arL(), var5, var6, var7);
               if (var0.dZh) {
                  net.minecraft.util.b var21 = var3.arJ();
                  var9[0] = var9[0] || c(var0, var1, var2, var21.arO().arM(), var5, var6, var7);
                  var9[1] = var9[1] || c(var0, var1, var2, var21.arN().arM(), var5, var6, var7);
                  var9[2] = var9[2] || c(var0, var1, var2, var21.arO().arL(), var5, var6, var7);
                  var9[3] = var9[3] || c(var0, var1, var2, var21.arN().arL(), var5, var6, var7);
               }
               break;
            case 2:
               var9[0] = !c(var0, var1, var2, var3.arN().arK(), var5, var6, var7);
               var9[1] = !c(var0, var1, var2, var3.arO().arK(), var5, var6, var7);
               var9[2] = !c(var0, var1, var2, var3.arN().arJ(), var5, var6, var7);
               var9[3] = !c(var0, var1, var2, var3.arO().arJ(), var5, var6, var7);
               if (var0.dZh) {
                  net.minecraft.util.b var20 = var3.arL();
                  var9[0] = var9[0] || c(var0, var1, var2, var20.arN().arK(), var5, var6, var7);
                  var9[1] = var9[1] || c(var0, var1, var2, var20.arO().arK(), var5, var6, var7);
                  var9[2] = var9[2] || c(var0, var1, var2, var20.arN().arJ(), var5, var6, var7);
                  var9[3] = var9[3] || c(var0, var1, var2, var20.arO().arJ(), var5, var6, var7);
               }

               if (var4 == 1) {
                  a(0, 3, var9);
                  a(1, 2, var9);
               }
               break;
            case 3:
               var9[0] = !c(var0, var1, var2, var3.arO().arK(), var5, var6, var7);
               var9[1] = !c(var0, var1, var2, var3.arN().arK(), var5, var6, var7);
               var9[2] = !c(var0, var1, var2, var3.arO().arJ(), var5, var6, var7);
               var9[3] = !c(var0, var1, var2, var3.arN().arJ(), var5, var6, var7);
               if (var0.dZh) {
                  net.minecraft.util.b var19 = var3.arM();
                  var9[0] = var9[0] || c(var0, var1, var2, var19.arO().arK(), var5, var6, var7);
                  var9[1] = var9[1] || c(var0, var1, var2, var19.arN().arK(), var5, var6, var7);
                  var9[2] = var9[2] || c(var0, var1, var2, var19.arO().arJ(), var5, var6, var7);
                  var9[3] = var9[3] || c(var0, var1, var2, var19.arN().arJ(), var5, var6, var7);
               }
               break;
            case 4:
               var9[0] = !c(var0, var1, var2, var3.arK().arM(), var5, var6, var7);
               var9[1] = !c(var0, var1, var2, var3.arK().arL(), var5, var6, var7);
               var9[2] = !c(var0, var1, var2, var3.arJ().arM(), var5, var6, var7);
               var9[3] = !c(var0, var1, var2, var3.arJ().arL(), var5, var6, var7);
               if (var0.dZh) {
                  net.minecraft.util.b var18 = var3.arN();
                  var9[0] = var9[0] || c(var0, var1, var2, var18.arK().arM(), var5, var6, var7);
                  var9[1] = var9[1] || c(var0, var1, var2, var18.arK().arL(), var5, var6, var7);
                  var9[2] = var9[2] || c(var0, var1, var2, var18.arJ().arM(), var5, var6, var7);
                  var9[3] = var9[3] || c(var0, var1, var2, var18.arJ().arL(), var5, var6, var7);
               }
               break;
            case 5:
               var9[0] = !c(var0, var1, var2, var3.arK().arL(), var5, var6, var7);
               var9[1] = !c(var0, var1, var2, var3.arK().arM(), var5, var6, var7);
               var9[2] = !c(var0, var1, var2, var3.arJ().arL(), var5, var6, var7);
               var9[3] = !c(var0, var1, var2, var3.arJ().arM(), var5, var6, var7);
               if (var0.dZh) {
                  net.minecraft.util.b var11 = var3.arO();
                  var9[0] = var9[0] || c(var0, var1, var2, var11.arK().arL(), var5, var6, var7);
                  var9[1] = var9[1] || c(var0, var1, var2, var11.arK().arM(), var5, var6, var7);
                  var9[2] = var9[2] || c(var0, var1, var2, var11.arJ().arL(), var5, var6, var7);
                  var9[3] = var9[3] || c(var0, var1, var2, var11.arJ().arM(), var5, var6, var7);
               }

               if (var4 == 2) {
                  a(0, 3, var9);
                  a(1, 2, var9);
               }
         }

         if (var17 == 13 && var9[0]) {
            var17 = 4;
         } else if (var17 == 15 && var9[1]) {
            var17 = 5;
         } else if (var17 == 37 && var9[2]) {
            var17 = 16;
         } else if (var17 == 39 && var9[3]) {
            var17 = 17;
         } else if (var17 == 14 && var9[0] && var9[1]) {
            var17 = 7;
         } else if (var17 == 25 && var9[0] && var9[2]) {
            var17 = 6;
         } else if (var17 == 27 && var9[3] && var9[1]) {
            var17 = 19;
         } else if (var17 == 38 && var9[3] && var9[2]) {
            var17 = 18;
         } else if (var17 == 14 && !var9[0] && var9[1]) {
            var17 = 31;
         } else if (var17 == 25 && var9[0] && !var9[2]) {
            var17 = 30;
         } else if (var17 == 27 && !var9[3] && var9[1]) {
            var17 = 41;
         } else if (var17 == 38 && var9[3] && !var9[2]) {
            var17 = 40;
         } else if (var17 == 14 && var9[0] && !var9[1]) {
            var17 = 29;
         } else if (var17 == 25 && !var9[0] && var9[2]) {
            var17 = 28;
         } else if (var17 == 27 && var9[3] && !var9[1]) {
            var17 = 43;
         } else if (var17 == 38 && !var9[3] && var9[2]) {
            var17 = 42;
         } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 46;
         } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 9;
         } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 21;
         } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 8;
         } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 20;
         } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 11;
         } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 22;
         } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 23;
         } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 10;
         } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 34;
         } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 35;
         } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && !var9[3]) {
            var17 = 32;
         } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 33;
         } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 44;
         } else if (var17 == 26 && !var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 45;
         }

         return var17;
      }
   }

   private static void a(int var0, int var1, boolean[] var2) {
      boolean var3 = var2[var0];
      var2[var0] = var2[var1];
      var2[var1] = var3;
   }

   private static boolean a(i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, TextureAtlasSprite var5, int var6) {
      IBlockState var7 = var1.L(var3);
      if (!G(var7)) {
         return false;
      } else {
         if (var0.dZs != null) {
            BlockStateBase var8 = (BlockStateBase)var7;
            if (!net.optifine.config.k.a(var8.AI(), var8.yP(), var0.dZs)) {
               return false;
            }
         }

         if (var0.dZu != null) {
            TextureAtlasSprite var9 = a(var1, var2, var3, var7, var4);
            if (!net.minecraft.src.a.f(var9, var0.dZu)) {
               return false;
            }
         }

         IBlockState var10 = var1.L(var3.x(aQ(var4)));
         return !var10.dg().xX() && (var4 != 1 || var10.dg() != Blocks.cPZ) && !a(var0, var1, var2, var3, var7, var4, var5, var6);
      }
   }

   private static boolean G(IBlockState var0) {
      if (var0.dg().xS()) {
         return true;
      } else {
         Block var1 = var0.dg();
         return var1 instanceof BlockGlass || var1 instanceof BlockStainedGlass;
      }
   }

   private static boolean b(i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, TextureAtlasSprite var5, int var6) {
      IBlockState var7 = var1.L(var3);
      if (var7 == eax) {
         return false;
      } else {
         if (var0.dYY != null && var7 instanceof BlockStateBase var8 && !var0.bv(var8.AI(), var8.yP())) {
            return false;
         }

         if (var0.dZq != null) {
            TextureAtlasSprite var9 = a(var1, var2, var3, var7, var4);
            if (var9 != var5) {
               return false;
            }
         }

         IBlockState var10 = var1.L(var3.x(aQ(var4)));
         return !var10.dg().xX() && (var4 != 1 || var10.dg() != Blocks.cPZ);
      }
   }

   private static boolean c(i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, TextureAtlasSprite var5, int var6) {
      IBlockState var7 = var1.L(var3);
      return a(var0, var1, var2, var3, var7, var4, var5, var6);
   }

   private static boolean a(
      i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, IBlockState var4, int var5, TextureAtlasSprite var6, int var7
   ) {
      if (var2 == var4) {
         return true;
      } else if (var0.dZd == 2) {
         if (var4 == null) {
            return false;
         } else if (var4 == eax) {
            return false;
         } else {
            TextureAtlasSprite var11 = a(var1, var2, var3, var4, var5);
            return var11 == var6;
         }
      } else if (var0.dZd == 3) {
         return var4 != null && var4 != eax && var4.dg().xO() == var2.dg().xO();
      } else if (!(var4 instanceof BlockStateBase var8)) {
         return false;
      } else {
         Block var9 = var8.dg();
         int var10 = var8.yP();
         return var9 == var2.dg() && var10 == var7;
      }
   }

   private static TextureAtlasSprite a(net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2, IBlockState var3, int var4) {
      var3 = var3.dg().a(var3, var0, var2);
      IBakedModel var5 = net.minecraft.client.d.BL().Cq().JK().B(var3);
      if (var5 == null) {
         return null;
      } else {
         if (net.optifine.reflect.g.erC.aEm()) {
            var3 = (IBlockState)net.optifine.reflect.g.g(var3.dg(), net.optifine.reflect.g.erC, var3, var0, var2);
         }

         net.minecraft.util.ao var6 = aQ(var4);
         List var7 = var5.p(var6);
         if (var7 == null) {
            return null;
         } else {
            if (net.minecraft.src.a.aoE()) {
               var7 = a.a(var0, var3, var2, var6, var7);
            }

            if (var7.size() > 0) {
               BakedQuad var12 = (BakedQuad)var7.get(0);
               return var12.MA();
            } else {
               List var8 = var5.QW();
               if (var8 == null) {
                  return null;
               } else {
                  for (int var9 = 0; var9 < var8.size(); var9++) {
                     BakedQuad var10 = (BakedQuad)var8.get(var9);
                     if (var10.ME() == var6) {
                        return var10.MA();
                     }
                  }

                  return null;
               }
            }
         }
      }
   }

   private static TextureAtlasSprite a(
      i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, int var5, TextureAtlasSprite var6, int var7
   ) {
      boolean var8;
      boolean var9;
      var8 = false;
      var9 = false;
      label46:
      switch (var4) {
         case 0:
            switch (var5) {
               case 0:
                  var8 = c(var0, var1, var2, var3.arN(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
                  break label46;
               case 1:
                  var8 = c(var0, var1, var2, var3.arN(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
                  break label46;
               case 2:
                  var8 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arN(), var5, var6, var7);
                  break label46;
               case 3:
                  var8 = c(var0, var1, var2, var3.arN(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
                  break label46;
               case 4:
                  var8 = c(var0, var1, var2, var3.arL(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
                  break label46;
               case 5:
                  var8 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arL(), var5, var6, var7);
               default:
                  break label46;
            }
         case 1:
            switch (var5) {
               case 0:
                  var8 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arN(), var5, var6, var7);
                  break label46;
               case 1:
                  var8 = c(var0, var1, var2, var3.arN(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
                  break label46;
               case 2:
                  var8 = c(var0, var1, var2, var3.arN(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
                  break label46;
               case 3:
                  var8 = c(var0, var1, var2, var3.arN(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
                  break label46;
               case 4:
                  var8 = c(var0, var1, var2, var3.arK(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
                  break label46;
               case 5:
                  var8 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arK(), var5, var6, var7);
               default:
                  break label46;
            }
         case 2:
            switch (var5) {
               case 0:
                  var8 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arL(), var5, var6, var7);
                  break;
               case 1:
                  var8 = c(var0, var1, var2, var3.arL(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
                  break;
               case 2:
                  var8 = c(var0, var1, var2, var3.arK(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
                  break;
               case 3:
                  var8 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arK(), var5, var6, var7);
                  break;
               case 4:
                  var8 = c(var0, var1, var2, var3.arL(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
                  break;
               case 5:
                  var8 = c(var0, var1, var2, var3.arL(), var5, var6, var7);
                  var9 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
            }
      }

      byte var10 = 3;
      if (var8) {
         if (var9) {
            var10 = 1;
         } else {
            var10 = 2;
         }
      } else if (var9) {
         var10 = 0;
      } else {
         var10 = 3;
      }

      return var0.dZr[var10];
   }

   private static TextureAtlasSprite b(
      i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, int var5, TextureAtlasSprite var6, int var7
   ) {
      boolean var8 = false;
      boolean var9 = false;
      switch (var4) {
         case 0:
            if (var5 == 1) {
               var8 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
               var9 = c(var0, var1, var2, var3.arL(), var5, var6, var7);
            } else if (var5 == 0) {
               var8 = c(var0, var1, var2, var3.arL(), var5, var6, var7);
               var9 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
            } else {
               var8 = c(var0, var1, var2, var3.arK(), var5, var6, var7);
               var9 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
            }
            break;
         case 1:
            if (var5 == 3) {
               var8 = c(var0, var1, var2, var3.arK(), var5, var6, var7);
               var9 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
            } else if (var5 == 2) {
               var8 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
               var9 = c(var0, var1, var2, var3.arK(), var5, var6, var7);
            } else {
               var8 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
               var9 = c(var0, var1, var2, var3.arL(), var5, var6, var7);
            }
            break;
         case 2:
            if (var5 == 5) {
               var8 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
               var9 = c(var0, var1, var2, var3.arK(), var5, var6, var7);
            } else if (var5 == 4) {
               var8 = c(var0, var1, var2, var3.arK(), var5, var6, var7);
               var9 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
            } else {
               var8 = c(var0, var1, var2, var3.arN(), var5, var6, var7);
               var9 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
            }
      }

      byte var10 = 3;
      if (var8) {
         if (var9) {
            var10 = 1;
         } else {
            var10 = 2;
         }
      } else if (var9) {
         var10 = 0;
      } else {
         var10 = 3;
      }

      return var0.dZr[var10];
   }

   private static TextureAtlasSprite c(
      i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, int var5, TextureAtlasSprite var6, int var7
   ) {
      TextureAtlasSprite[] var8 = var0.dZr;
      TextureAtlasSprite var9 = a(var0, var1, var2, var3, var4, var5, var6, var7);
      if (var9 != null && var9 != var6 && var9 != var8[3]) {
         return var9;
      } else {
         TextureAtlasSprite var10 = b(var0, var1, var2, var3, var4, var5, var6, var7);
         return var10 == var8[0] ? var8[4] : (var10 == var8[1] ? var8[5] : (var10 == var8[2] ? var8[6] : var10));
      }
   }

   private static TextureAtlasSprite d(
      i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, int var5, TextureAtlasSprite var6, int var7
   ) {
      TextureAtlasSprite[] var8 = var0.dZr;
      TextureAtlasSprite var9 = b(var0, var1, var2, var3, var4, var5, var6, var7);
      if (var9 != null && var9 != var6 && var9 != var8[3]) {
         return var9;
      } else {
         TextureAtlasSprite var10 = a(var0, var1, var2, var3, var4, var5, var6, var7);
         return var10 == var8[0] ? var8[4] : (var10 == var8[1] ? var8[5] : (var10 == var8[2] ? var8[6] : var10));
      }
   }

   private static TextureAtlasSprite e(
      i var0, net.minecraft.world.l var1, IBlockState var2, net.minecraft.util.b var3, int var4, int var5, TextureAtlasSprite var6, int var7
   ) {
      boolean var8 = false;
      switch (var4) {
         case 0:
            if (var5 == 1 || var5 == 0) {
               return null;
            }

            var8 = c(var0, var1, var2, var3.arJ(), var5, var6, var7);
            break;
         case 1:
            if (var5 == 3 || var5 == 2) {
               return null;
            }

            var8 = c(var0, var1, var2, var3.arM(), var5, var6, var7);
            break;
         case 2:
            if (var5 == 5 || var5 == 4) {
               return null;
            }

            var8 = c(var0, var1, var2, var3.arO(), var5, var6, var7);
      }

      return var8 ? var0.dZr[0] : null;
   }

   public static void b(TextureMap var0) {
      eak = null;
      eal = null;
      eah = null;
      eaj = null;
      if (net.minecraft.src.a.apm()) {
         IResourcePack[] var1 = net.minecraft.src.a.aoA();

         for (int var2 = var1.length - 1; var2 >= 0; var2--) {
            IResourcePack var3 = var1[var2];
            a(var0, var3);
         }

         a(var0, net.minecraft.src.a.aoC());
         ResourceLocation var4 = new ResourceLocation("mcpatcher/ctm/default/empty");
         eay = var0.n(var4);
         eah = new Map[var0.Pj() + 1];
         eai = new Map[var0.Pj() + 1];
         eaj = new Map[var0.Pj() + 1][];
         if (eak.length <= 0) {
            eak = null;
         }

         if (eal.length <= 0) {
            eal = null;
         }
      }
   }

   private static void d(TextureMap var0) {
   }

   public static void a(TextureMap var0, IResourcePack var1) {
      String[] var2 = net.optifine.util.ah.a(var1, "mcpatcher/ctm/", ".properties", aBd());
      Arrays.sort((Object[])var2);
      List var3 = a(eal);
      List var4 = a(eak);

      for (int var5 = 0; var5 < var2.length; var5++) {
         String var6 = var2[var5];
         net.minecraft.src.a.fQ("ConnectedTextures: " + var6);

         try {
            ResourceLocation var7 = new ResourceLocation(var6);
            InputStream var8 = var1.r(var7);
            if (var8 == null) {
               net.minecraft.src.a.warn("ConnectedTextures file not found: " + var6);
            } else {
               net.optifine.util.af var9 = new net.optifine.util.af();
               var9.load(var8);
               i var10 = new i(var9, var6);
               if (var10.ha(var6)) {
                  var10.b(var0);
                  a(var10, var3);
                  b(var10, var4);
               }
            }
         } catch (FileNotFoundException var11) {
            net.minecraft.src.a.warn("ConnectedTextures file not found: " + var6);
         } catch (Exception var12) {
            var12.printStackTrace();
         }
      }

      eak = M(var4);
      eal = M(var3);
      eam = aBc();
      net.minecraft.src.a.fQ("Multipass connected textures: " + eam);
   }

   private static List a(i[][] var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            i[] var3 = var0[var2];
            ArrayList var4 = null;
            if (var3 != null) {
               var4 = new ArrayList<>(Arrays.asList(var3));
            }

            var1.add(var4);
         }
      }

      return var1;
   }

   private static boolean aBc() {
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 < eal.length; var1++) {
         i[] var2 = eal[var1];
         if (var2 != null) {
            var0.addAll(Arrays.asList(var2));
         }
      }

      for (int var6 = 0; var6 < eak.length; var6++) {
         i[] var8 = eak[var6];
         if (var8 != null) {
            var0.addAll(Arrays.asList(var8));
         }
      }

      i[] var7 = var0.toArray(new i[var0.size()]);
      HashSet var9 = new HashSet();
      HashSet var3 = new HashSet();

      for (int var4 = 0; var4 < var7.length; var4++) {
         i var5 = var7[var4];
         if (var5.dZq != null) {
            var9.addAll(Arrays.asList(var5.dZq));
         }

         if (var5.dZr != null) {
            var3.addAll(Arrays.asList(var5.dZr));
         }
      }

      var9.retainAll(var3);
      return !var9.isEmpty();
   }

   private static i[][] M(List var0) {
      i[][] var1 = new i[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         List var3 = (List)var0.get(var2);
         if (var3 != null) {
            i[] var4 = var3.toArray(new i[var3.size()]);
            var1[var2] = var4;
         }
      }

      return var1;
   }

   private static void a(i var0, List var1) {
      if (var0.dZq != null) {
         for (int var2 = 0; var2 < var0.dZq.length; var2++) {
            TextureAtlasSprite var3 = var0.dZq[var2];
            if (!(var3 instanceof TextureAtlasSprite)) {
               net.minecraft.src.a.warn("TextureAtlasSprite is not TextureAtlasSprite: " + var3 + ", name: " + var3.OO());
            } else {
               int var4 = var3.OV();
               if (var4 < 0) {
                  net.minecraft.src.a.warn("Invalid tile ID: " + var4 + ", icon: " + var3.OO());
               } else {
                  a(var0, var1, var4);
               }
            }
         }
      }
   }

   private static void b(i var0, List var1) {
      if (var0.dYY != null) {
         for (int var2 = 0; var2 < var0.dYY.length; var2++) {
            int var3 = var0.dYY[var2].AI();
            if (var3 < 0) {
               net.minecraft.src.a.warn("Invalid block ID: " + var3);
            } else {
               a(var0, var1, var3);
            }
         }
      }
   }

   private static void a(i var0, List var1, int var2) {
      while (var2 >= var1.size()) {
         var1.add(null);
      }

      Object var3 = (List)var1.get(var2);
      if (var3 == null) {
         var3 = new ArrayList();
         var1.set(var2, var3);
      }

      var3.add(var0);
   }

   private static String[] aBd() {
      ArrayList var0 = new ArrayList();
      String var1 = "mcpatcher/ctm/default/";
      if (net.minecraft.src.a.G(new ResourceLocation("textures/blocks/glass.png"))) {
         var0.add("mcpatcher/ctm/default/glass.properties");
         var0.add("mcpatcher/ctm/default/glasspane.properties");
      }

      if (net.minecraft.src.a.G(new ResourceLocation("textures/blocks/bookshelf.png"))) {
         var0.add("mcpatcher/ctm/default/bookshelf.properties");
      }

      if (net.minecraft.src.a.G(new ResourceLocation("textures/blocks/sandstone_normal.png"))) {
         var0.add("mcpatcher/ctm/default/sandstone.properties");
      }

      String[] var2 = new String[]{
         "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "silver", "cyan", "purple", "blue", "brown", "green", "red", "black"
      };

      for (int var3 = 0; var3 < var2.length; var3++) {
         String var4 = var2[var3];
         if (net.minecraft.src.a.G(new ResourceLocation("textures/blocks/glass_" + var4 + ".png"))) {
            var0.add("mcpatcher/ctm/default/" + var3 + "_glass_" + var4 + "/glass_" + var4 + ".properties");
            var0.add("mcpatcher/ctm/default/" + var3 + "_glass_" + var4 + "/glass_pane_" + var4 + ".properties");
         }
      }

      return var0.toArray(new String[var0.size()]);
   }
}
