package net.minecraft.client.renderer.tileentity;

import hackclient.rise.RiseFontRenderer;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.d;
import net.minecraft.client.gui.cr;
import net.minecraft.client.model.aj;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.src.a;
import net.minecraft.tileentity.ag;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ba;
import net.optifine.s;
import net.optifine.shaders.ah;
import org.lwjgl.opengl.GL11;

public class TileEntitySignRenderer extends TileEntitySpecialRenderer<ag> {
   private static final ResourceLocation ceF = new ResourceLocation("textures/entity/sign.png");
   private final aj ceG = new aj();
   private static double ceH = 4096.0;

   public void a(ag var1, double var2, double var4, double var6, float var8, int var9) {
      Block var10 = var1.ahX();
      GlStateManager.KH();
      float var11 = 0.6666667F;
      if (var10 == Blocks.cPF) {
         GlStateManager.j((float)var2 + 0.5F, (float)var4 + 0.5F, (float)var6 + 0.5F);
         float var12 = (float)(var1.zS() * 360) / 16.0F;
         GlStateManager.d(-var12, 0.0F, 1.0F, 0.0F);
         this.ceG.bFD.bFj = true;
      } else {
         int var19 = var1.zS();
         float var13 = 0.0F;
         if (var19 == 2) {
            var13 = 180.0F;
         }

         if (var19 == 4) {
            var13 = 90.0F;
         }

         if (var19 == 5) {
            var13 = -90.0F;
         }

         GlStateManager.j((float)var2 + 0.5F, (float)var4 + 0.5F, (float)var6 + 0.5F);
         GlStateManager.d(-var13, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(0.0F, -0.3125F, -0.4375F);
         this.ceG.bFD.bFj = false;
      }

      if (var9 >= 0) {
         this.a(ceQ[var9]);
         GlStateManager.cR(5890);
         GlStateManager.KH();
         GlStateManager.i(4.0F, 2.0F, 1.0F);
         GlStateManager.j(0.0625F, 0.0625F, 0.0625F);
         GlStateManager.cR(5888);
      } else {
         this.a(ceF);
      }

      GlStateManager.KE();
      GlStateManager.KH();
      GlStateManager.i(0.6666667F, -0.6666667F, -0.6666667F);
      this.ceG.HT();
      GlStateManager.KI();
      if (b(var1)) {
         RiseFontRenderer var20 = this.Fm();
         float var21 = 0.010416667F;
         GlStateManager.j(0.0F, 0.33333334F, 0.046666667F);
         GlStateManager.i(0.010416667F, -0.010416667F, 0.010416667F);
         GL11.glNormal3f(0.0F, 0.0F, -0.010416667F);
         GlStateManager.ao(false);
         int var14 = 0;
         if (a.api()) {
            var14 = s.jd(var14);
         }

         if (var9 < 0) {
            for (int var15 = 0; var15 < var1.dwN.length; var15++) {
               if (var1.dwN[var15] != null) {
                  ba var16 = var1.dwN[var15];
                  List var17 = cr.a(var16, 90, var20, false, true);
                  String var18 = var17 != null && var17.size() > 0 ? ((ba)var17.get(0)).getFormattedText() : "";
                  if (var15 == var1.dwO) {
                     var18 = "> " + var18 + " <";
                     var20.a(var18, (double)(-var20.bQ(var18) / 2), (double)(var15 * 10 - var1.dwN.length * 5), var14);
                  } else {
                     var20.a(var18, (double)(-var20.bQ(var18) / 2), (double)(var15 * 10 - var1.dwN.length * 5), var14);
                  }
               }
            }
         }
      }

      GlStateManager.ao(true);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.KI();
      if (var9 >= 0) {
         GlStateManager.cR(5890);
         GlStateManager.KI();
         GlStateManager.cR(5888);
      }
   }

   public void b(ag var1, double var2, double var4, double var6, float var8, int var9) {
   }

   private static boolean b(ag var0) {
      if (ah.eBu) {
         return false;
      } else if (!a.drx && var0.dwO < 0) {
         Entity var1 = a.BL().Co();
         double var2 = var0.O(var1.gW, var1.gX, var1.gY);
         return !(var2 > ceH);
      } else {
         return true;
      }
   }

   public static void Ps() {
      d var0 = a.BL();
      double var1 = (double)a.F(var0.aLB.clt, 1.0F, 120.0F);
      double var3 = Math.max(1.5 * (double)var0.bjY / var1, 16.0);
      ceH = var3 * var3;
   }
}
