package net.minecraft.client.renderer;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.src.a;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.l;
import net.optifine.s;
import net.optifine.render.g;
import net.optifine.shaders.z;

public class BlockFluidRenderer {
   private final TextureAtlasSprite[] bKS = new TextureAtlasSprite[2];
   private final TextureAtlasSprite[] bKT = new TextureAtlasSprite[2];

   public BlockFluidRenderer() {
      this.JA();
   }

   protected void JA() {
      TextureMap var1 = d.BL().Cg();
      this.bKS[0] = var1.dt("minecraft:blocks/lava_still");
      this.bKS[1] = var1.dt("minecraft:blocks/lava_flow");
      this.bKT[0] = var1.dt("minecraft:blocks/water_still");
      this.bKT[1] = var1.dt("minecraft:blocks/water_flow");
   }

   public boolean a(l var1, IBlockState var2, b var3, WorldRenderer var4) {
      boolean var5;
      try {
         if (a.aps()) {
            z.b(var2, var3, var1, var4);
         }

         BlockLiquid var6 = (BlockLiquid)var2.dg();
         var6.c(var1, var3);
         TextureAtlasSprite[] var7 = var6.xO() == Material.bhU ? this.bKS : this.bKT;
         g var8 = var4.b(var2, var3);
         int var9 = s.a(var1, var2, var3, var8);
         float var10 = (float)(var9 >> 16 & 0xFF) / 255.0F;
         float var11 = (float)(var9 >> 8 & 0xFF) / 255.0F;
         float var12 = (float)(var9 & 0xFF) / 255.0F;
         boolean var13 = var6.a(var1, var3.arJ(), ao.dzH);
         boolean var14 = var6.a(var1, var3.arK(), ao.dzG);
         boolean[] var15 = var8.aEM();
         var15[0] = var6.a(var1, var3.arL(), ao.dzI);
         var15[1] = var6.a(var1, var3.arM(), ao.dzJ);
         var15[2] = var6.a(var1, var3.arN(), ao.dzK);
         var15[3] = var6.a(var1, var3.arO(), ao.dzL);
         if (var13 || var14 || var15[0] || var15[1] || var15[2] || var15[3]) {
            var5 = false;
            float var16 = 0.5F;
            float var17 = 1.0F;
            float var18 = 0.8F;
            float var19 = 0.6F;
            Material var20 = var6.xO();
            float var21 = this.b(var1, var3, var20);
            float var22 = this.b(var1, var3.arM(), var20);
            float var23 = this.b(var1, var3.arO().arM(), var20);
            float var24 = this.b(var1, var3.arO(), var20);
            double var25 = (double)var3.xf();
            double var27 = (double)var3.xg();
            double var29 = (double)var3.xj();
            float var31 = 0.001F;
            if (var13) {
               var5 = true;
               TextureAtlasSprite var32 = var7[0];
               float var33 = (float)BlockLiquid.a(var1, var3, var20);
               if (var33 > -999.0F) {
                  var32 = var7[1];
               }

               var4.c(var32);
               var21 -= 0.001F;
               var22 -= 0.001F;
               var23 -= 0.001F;
               var24 -= 0.001F;
               float var34;
               float var35;
               float var36;
               float var37;
               float var38;
               float var39;
               float var40;
               float var41;
               if (var33 < -999.0F) {
                  var34 = var32.ao(0.0);
                  var38 = var32.ap(0.0);
                  var35 = var34;
                  var39 = var32.ap(16.0);
                  var36 = var32.ao(16.0);
                  var40 = var39;
                  var37 = var36;
                  var41 = var38;
               } else {
                  float var42 = bt.bx(var33) * 0.25F;
                  float var43 = bt.bB(var33) * 0.25F;
                  float var44 = 8.0F;
                  var34 = var32.ao((double)(8.0F + (-var43 - var42) * 16.0F));
                  var38 = var32.ap((double)(8.0F + (-var43 + var42) * 16.0F));
                  var35 = var32.ao((double)(8.0F + (-var43 + var42) * 16.0F));
                  var39 = var32.ap((double)(8.0F + (var43 + var42) * 16.0F));
                  var36 = var32.ao((double)(8.0F + (var43 + var42) * 16.0F));
                  var40 = var32.ap((double)(8.0F + (var43 - var42) * 16.0F));
                  var37 = var32.ao((double)(8.0F + (var43 - var42) * 16.0F));
                  var41 = var32.ap((double)(8.0F + (-var43 - var42) * 16.0F));
               }

               int var81 = var6.b(var1, var3);
               int var82 = var81 >> 16 & 65535;
               int var84 = var81 & 65535;
               float var45 = 1.0F * var10;
               float var46 = 1.0F * var11;
               float var47 = 1.0F * var12;
               var4.H(var25 + 0.0, var27 + (double)var21, var29 + 0.0).g(var45, var46, var47, 1.0F).s((double)var34, (double)var38).ac(var82, var84).Mj();
               var4.H(var25 + 0.0, var27 + (double)var22, var29 + 1.0).g(var45, var46, var47, 1.0F).s((double)var35, (double)var39).ac(var82, var84).Mj();
               var4.H(var25 + 1.0, var27 + (double)var23, var29 + 1.0).g(var45, var46, var47, 1.0F).s((double)var36, (double)var40).ac(var82, var84).Mj();
               var4.H(var25 + 1.0, var27 + (double)var24, var29 + 0.0).g(var45, var46, var47, 1.0F).s((double)var37, (double)var41).ac(var82, var84).Mj();
               if (var6.m(var1, var3.arJ())) {
                  var4.H(var25 + 0.0, var27 + (double)var21, var29 + 0.0).g(var45, var46, var47, 1.0F).s((double)var34, (double)var38).ac(var82, var84).Mj();
                  var4.H(var25 + 1.0, var27 + (double)var24, var29 + 0.0).g(var45, var46, var47, 1.0F).s((double)var37, (double)var41).ac(var82, var84).Mj();
                  var4.H(var25 + 1.0, var27 + (double)var23, var29 + 1.0).g(var45, var46, var47, 1.0F).s((double)var36, (double)var40).ac(var82, var84).Mj();
                  var4.H(var25 + 0.0, var27 + (double)var22, var29 + 1.0).g(var45, var46, var47, 1.0F).s((double)var35, (double)var39).ac(var82, var84).Mj();
               }
            }

            if (var14) {
               var4.c(var7[0]);
               float var63 = var7[0].OK();
               float var65 = var7[0].OL();
               float var68 = var7[0].OM();
               float var70 = var7[0].ON();
               int var72 = var6.b(var1, var3.arK());
               int var74 = var72 >> 16 & 65535;
               int var76 = var72 & 65535;
               float var78 = FaceBakery.l(ao.dzG);
               var4.H(var25, var27, var29 + 1.0).g(var10 * var78, var11 * var78, var12 * var78, 1.0F).s((double)var63, (double)var70).ac(var74, var76).Mj();
               var4.H(var25, var27, var29).g(var10 * var78, var11 * var78, var12 * var78, 1.0F).s((double)var63, (double)var68).ac(var74, var76).Mj();
               var4.H(var25 + 1.0, var27, var29).g(var10 * var78, var11 * var78, var12 * var78, 1.0F).s((double)var65, (double)var68).ac(var74, var76).Mj();
               var4.H(var25 + 1.0, var27, var29 + 1.0)
                  .g(var10 * var78, var11 * var78, var12 * var78, 1.0F)
                  .s((double)var65, (double)var70)
                  .ac(var74, var76)
                  .Mj();
               var5 = true;
            }

            for (int var64 = 0; var64 < 4; var64++) {
               int var66 = 0;
               int var69 = 0;
               if (var64 == 0) {
                  var69--;
               }

               if (var64 == 1) {
                  var69++;
               }

               if (var64 == 2) {
                  var66--;
               }

               if (var64 == 3) {
                  var66++;
               }

               b var71 = var3.C(var66, 0, var69);
               TextureAtlasSprite var73 = var7[1];
               var4.c(var73);
               if (var15[var64]) {
                  float var75;
                  float var77;
                  double var79;
                  double var80;
                  double var83;
                  double var85;
                  if (var64 == 0) {
                     var75 = var21;
                     var77 = var24;
                     var79 = var25;
                     var83 = var25 + 1.0;
                     var80 = var29 + 0.001F;
                     var85 = var29 + 0.001F;
                  } else if (var64 == 1) {
                     var75 = var23;
                     var77 = var22;
                     var79 = var25 + 1.0;
                     var83 = var25;
                     var80 = var29 + 1.0 - 0.001F;
                     var85 = var29 + 1.0 - 0.001F;
                  } else if (var64 == 2) {
                     var75 = var22;
                     var77 = var21;
                     var79 = var25 + 0.001F;
                     var83 = var25 + 0.001F;
                     var80 = var29 + 1.0;
                     var85 = var29;
                  } else {
                     var75 = var24;
                     var77 = var23;
                     var79 = var25 + 1.0 - 0.001F;
                     var83 = var25 + 1.0 - 0.001F;
                     var80 = var29;
                     var85 = var29 + 1.0;
                  }

                  var5 = true;
                  float var86 = var73.ao(0.0);
                  float var48 = var73.ao(8.0);
                  float var49 = var73.ap((double)((1.0F - var75) * 16.0F * 0.5F));
                  float var50 = var73.ap((double)((1.0F - var77) * 16.0F * 0.5F));
                  float var51 = var73.ap(8.0);
                  int var52 = var6.b(var1, var71);
                  int var53 = var52 >> 16 & 65535;
                  int var54 = var52 & 65535;
                  float var55 = var64 < 2 ? FaceBakery.l(ao.dzI) : FaceBakery.l(ao.dzK);
                  float var56 = 1.0F * var55 * var10;
                  float var57 = 1.0F * var55 * var11;
                  float var58 = 1.0F * var55 * var12;
                  var4.H(var79, var27 + (double)var75, var80).g(var56, var57, var58, 1.0F).s((double)var86, (double)var49).ac(var53, var54).Mj();
                  var4.H(var83, var27 + (double)var77, var85).g(var56, var57, var58, 1.0F).s((double)var48, (double)var50).ac(var53, var54).Mj();
                  var4.H(var83, var27 + 0.0, var85).g(var56, var57, var58, 1.0F).s((double)var48, (double)var51).ac(var53, var54).Mj();
                  var4.H(var79, var27 + 0.0, var80).g(var56, var57, var58, 1.0F).s((double)var86, (double)var51).ac(var53, var54).Mj();
                  var4.H(var79, var27 + 0.0, var80).g(var56, var57, var58, 1.0F).s((double)var86, (double)var51).ac(var53, var54).Mj();
                  var4.H(var83, var27 + 0.0, var85).g(var56, var57, var58, 1.0F).s((double)var48, (double)var51).ac(var53, var54).Mj();
                  var4.H(var83, var27 + (double)var77, var85).g(var56, var57, var58, 1.0F).s((double)var48, (double)var50).ac(var53, var54).Mj();
                  var4.H(var79, var27 + (double)var75, var80).g(var56, var57, var58, 1.0F).s((double)var86, (double)var49).ac(var53, var54).Mj();
               }
            }

            var4.c(null);
            return var5;
         }

         var5 = false;
      } finally {
         if (a.aps()) {
            z.e(var4);
         }
      }

      return var5;
   }

   private float b(l var1, b var2, Material var3) {
      int var4 = 0;
      float var5 = 0.0F;

      for (int var6 = 0; var6 < 4; var6++) {
         b var7 = var2.C(-(var6 & 1), 0, -(var6 >> 1 & 1));
         if (var1.L(var7.arJ()).dg().xO() == var3) {
            return 1.0F;
         }

         IBlockState var8 = var1.L(var7);
         Material var9 = var8.dg().xO();
         if (var9 != var3) {
            if (!var9.Ai()) {
               var5++;
               var4++;
            }
         } else {
            int var10 = var8.b(BlockLiquid.bat);
            if (var10 >= 8 || var10 == 0) {
               var5 += BlockLiquid.bb(var10) * 10.0F;
               var4 += 10;
            }

            var5 += BlockLiquid.bb(var10);
            var4++;
         }
      }

      return 1.0F - var5 / (float)var4;
   }
}
