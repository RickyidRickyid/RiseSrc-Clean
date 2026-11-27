package net.minecraft.client.gui.achievement;

import hackclient.rise.RiseFontRenderer;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.as;
import net.minecraft.client.gui.bp;
import net.minecraft.client.gui.cw;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.aa;
import net.minecraft.network.play.client.z;
import net.minecraft.stats.m;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import net.minecraft.util.t;
import org.lwjgl.input.Mouse;

public class b extends bp implements cw {
   private static final int byq = net.minecraft.stats.b.drP * 24 - 112;
   private static final int byr = net.minecraft.stats.b.drQ * 24 - 112;
   private static final int bys = net.minecraft.stats.b.drR * 24 - 77;
   private static final int byt = net.minecraft.stats.b.drS * 24 - 77;
   private static final ResourceLocation byu = new ResourceLocation("textures/gui/achievement/achievement_background.png");
   protected bp boL;
   private static final net.minecraft.client.d byv = net.minecraft.client.d.BL();
   protected int byw = 256;
   protected int byx = 202;
   protected int byy;
   protected int byz;
   protected float byA = 1.0F;
   protected double byB;
   protected double byC;
   protected double byD;
   protected double byE;
   protected double byF;
   protected double byG;
   private int byH;
   private final m byI;
   private boolean byJ = true;

   public b(bp var1, m var2) {
      this.boL = var1;
      this.byI = var2;
      short var3 = 141;
      short var4 = 141;
      this.byB = this.byD = this.byF = (double)(net.minecraft.stats.b.drU.drI * 24 - 70 - 12);
      this.byC = this.byE = this.byG = (double)(net.minecraft.stats.b.drU.drJ * 24 - 70);
   }

   @Override
   public void initGui() {
      byv.BG().u(new z(aa.dfg));
      this.buttonList.clear();
      this.buttonList.add(new as(1, this.width / 2 + 24, this.height / 2 + 74, 80, 20, I18n.b("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (!this.byJ && var1.id == 1) {
         byv.a(this.boL);
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == byv.aLB.ckR.cO()) {
         byv.a(null);
         byv.Bw();
      } else {
         super.keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      if (this.byJ) {
         this.drawDefaultBackground();
         this.drawCenteredString(this.fontRendererObj, I18n.b("multiplayer.downloadingStats"), this.width / 2, this.height / 2, 16777215);
         this.drawCenteredString(
            this.fontRendererObj,
            bxt[(int)(net.minecraft.client.d.BV() / 150L % (long)bxt.length)],
            this.width / 2,
            this.height / 2 + RiseFontRenderer.aLi * 2,
            16777215
         );
      } else {
         if (Mouse.isButtonDown(0)) {
            int var4 = (this.width - this.byw) / 2;
            int var5 = (this.height - this.byx) / 2;
            int var6 = var4 + 8;
            int var7 = var5 + 17;
            if ((this.byH == 0 || this.byH == 1) && var1 >= var6 && var1 < var6 + 224 && var2 >= var7 && var2 < var7 + 155) {
               if (this.byH == 0) {
                  this.byH = 1;
               } else {
                  this.byD = this.byD - (double)((float)(var1 - this.byy) * this.byA);
                  this.byE = this.byE - (double)((float)(var2 - this.byz) * this.byA);
                  this.byF = this.byB = this.byD;
                  this.byG = this.byC = this.byE;
               }

               this.byy = var1;
               this.byz = var2;
            }
         } else {
            this.byH = 0;
         }

         int var11 = Mouse.getDWheel();
         float var12 = this.byA;
         if (var11 < 0) {
            this.byA += 0.25F;
         } else if (var11 > 0) {
            this.byA -= 0.25F;
         }

         this.byA = bt.I(this.byA, 1.0F, 2.0F);
         if (this.byA != var12) {
            float var13 = var12 - this.byA;
            float var14 = var12 * (float)this.byw;
            float var8 = var12 * (float)this.byx;
            float var9 = this.byA * (float)this.byw;
            float var10 = this.byA * (float)this.byx;
            this.byD -= (double)((var9 - var14) * 0.5F);
            this.byE -= (double)((var10 - var8) * 0.5F);
            this.byF = this.byB = this.byD;
            this.byG = this.byC = this.byE;
         }

         if (this.byF < (double)byq) {
            this.byF = (double)byq;
         }

         if (this.byG < (double)byr) {
            this.byG = (double)byr;
         }

         if (this.byF >= (double)bys) {
            this.byF = (double)(bys - 1);
         }

         if (this.byG >= (double)byt) {
            this.byG = (double)(byt - 1);
         }

         this.drawDefaultBackground();
         this.h(var1, var2, var3);
         GlStateManager.Km();
         GlStateManager.Kp();
         this.Hm();
         GlStateManager.Kl();
         GlStateManager.Kq();
      }
   }

   @Override
   public void GZ() {
      if (this.byJ) {
         this.byJ = false;
      }
   }

   @Override
   public void updateScreen() {
      if (!this.byJ) {
         this.byB = this.byD;
         this.byC = this.byE;
         double var1 = this.byF - this.byD;
         double var3 = this.byG - this.byE;
         if (var1 * var1 + var3 * var3 < 4.0) {
            this.byD += var1;
            this.byE += var3;
         } else {
            this.byD += var1 * 0.85;
            this.byE += var3 * 0.85;
         }
      }
   }

   protected void Hm() {
      int var1 = (this.width - this.byw) / 2;
      int var2 = (this.height - this.byx) / 2;
      this.fontRendererObj.a(I18n.b("gui.achievements"), (double)(var1 + 15), (double)(var2 + 5), 4210752);
   }

   protected void h(int var1, int var2, float var3) {
      int var4 = bt.aI(this.byB + (this.byD - this.byB) * (double)var3);
      int var5 = bt.aI(this.byC + (this.byE - this.byC) * (double)var3);
      if (var4 < byq) {
         var4 = byq;
      }

      if (var5 < byr) {
         var5 = byr;
      }

      if (var4 >= bys) {
         var4 = bys - 1;
      }

      if (var5 >= byt) {
         var5 = byt - 1;
      }

      int var6 = (this.width - this.byw) / 2;
      int var7 = (this.height - this.byx) / 2;
      int var8 = var6 + 16;
      int var9 = var7 + 17;
      zLevel = 0.0F;
      GlStateManager.cJ(518);
      GlStateManager.KH();
      GlStateManager.j((float)var8, (float)var9, -200.0F);
      GlStateManager.i(1.0F / this.byA, 1.0F / this.byA, 0.0F);
      GlStateManager.Kz();
      GlStateManager.Km();
      GlStateManager.KE();
      GlStateManager.Kn();
      int var10 = var4 + 288 >> 4;
      int var11 = var5 + 288 >> 4;
      int var12 = (var4 + 288) % 16;
      int var13 = (var5 + 288) % 16;
      byte var14 = 4;
      byte var15 = 8;
      byte var16 = 10;
      byte var17 = 22;
      byte var18 = 37;
      Random var19 = new Random();
      float var20 = 16.0F / this.byA;
      float var21 = 16.0F / this.byA;

      for (int var22 = 0; (float)var22 * var20 - (float)var13 < 155.0F; var22++) {
         float var23 = 0.6F - (float)(var11 + var22) / 25.0F * 0.3F;
         GlStateManager.e(var23, var23, var23, 1.0F);

         for (int var24 = 0; (float)var24 * var21 - (float)var12 < 224.0F; var24++) {
            var19.setSeed((long)(byv.BX().getPlayerID().hashCode() + var10 + var24 + (var11 + var22) * 16));
            int var25 = var19.nextInt(1 + var11 + var22) + (var11 + var22) / 2;
            TextureAtlasSprite var26 = this.z(Blocks.cOE);
            if (var25 > 37 || var11 + var22 == 35) {
               Block var27 = Blocks.cOz;
               var26 = this.z(var27);
            } else if (var25 == 22) {
               if (var19.nextInt(2) == 0) {
                  var26 = this.z(Blocks.cPy);
               } else {
                  var26 = this.z(Blocks.cPU);
               }
            } else if (var25 == 10) {
               var26 = this.z(Blocks.cOH);
            } else if (var25 == 8) {
               var26 = this.z(Blocks.cOI);
            } else if (var25 > 4) {
               var26 = this.z(Blocks.cOt);
            } else if (var25 > 0) {
               var26 = this.z(Blocks.cOv);
            }

            byv.Cc().a(TextureMap.cdc);
            this.drawTexturedModalRect(var24 * 16 - var12, var22 * 16 - var13, var26, 16, 16);
         }
      }

      GlStateManager.Kq();
      GlStateManager.cJ(515);
      byv.Cc().a(byu);

      for (int var33 = 0; var33 < net.minecraft.stats.b.drT.size(); var33++) {
         net.minecraft.stats.a var35 = net.minecraft.stats.b.drT.get(var33);
         if (var35.drK != null) {
            int var37 = var35.drI * 24 - var4 + 11;
            int var39 = var35.drJ * 24 - var5 + 11;
            int var42 = var35.drK.drI * 24 - var4 + 11;
            int var45 = var35.drK.drJ * 24 - var5 + 11;
            boolean var28 = this.byI.d(var35);
            boolean var29 = this.byI.e(var35);
            int var30 = this.byI.f(var35);
            if (var30 <= 4) {
               int var31 = -16777216;
               if (var28) {
                  var31 = -6250336;
               } else if (var29) {
                  var31 = -16711936;
               }

               this.drawHorizontalLine(var37, var42, var39, var31);
               this.drawVerticalLine(var42, var39, var45, var31);
               if (var37 > var42) {
                  this.drawTexturedModalRect((float)(var37 - 11 - 7), var39 - 5, 114, 234, 7, 11);
               } else if (var37 < var42) {
                  this.drawTexturedModalRect((float)(var37 + 11), var39 - 5, 107, 234, 7, 11);
               } else if (var39 > var45) {
                  this.drawTexturedModalRect((float)(var37 - 5), var39 - 11 - 7, 96, 234, 11, 7);
               } else if (var39 < var45) {
                  this.drawTexturedModalRect((float)(var37 - 5), var39 + 11, 96, 241, 11, 7);
               }
            }
         }
      }

      net.minecraft.stats.a var34 = null;
      float var36 = (float)(var1 - var8) * this.byA;
      float var38 = (float)(var2 - var9) * this.byA;
      RenderHelper.LT();
      GlStateManager.Km();
      GlStateManager.KE();
      GlStateManager.Kn();

      for (int var40 = 0; var40 < net.minecraft.stats.b.drT.size(); var40++) {
         net.minecraft.stats.a var43 = net.minecraft.stats.b.drT.get(var40);
         int var46 = var43.drI * 24 - var4;
         int var48 = var43.drJ * 24 - var5;
         if (var46 >= -24 && var48 >= -24 && (float)var46 <= 224.0F * this.byA && (float)var48 <= 155.0F * this.byA) {
            int var50 = this.byI.f(var43);
            if (this.byI.d(var43)) {
               float var52 = 0.75F;
               GlStateManager.e(0.75F, 0.75F, 0.75F, 1.0F);
            } else if (this.byI.e(var43)) {
               float var53 = 1.0F;
               GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
            } else if (var50 < 3) {
               float var54 = 0.3F;
               GlStateManager.e(0.3F, 0.3F, 0.3F, 1.0F);
            } else if (var50 == 3) {
               float var55 = 0.2F;
               GlStateManager.e(0.2F, 0.2F, 0.2F, 1.0F);
            } else {
               if (var50 != 4) {
                  continue;
               }

               float var56 = 0.1F;
               GlStateManager.e(0.1F, 0.1F, 0.1F, 1.0F);
            }

            byv.Cc().a(byu);
            if (var43.aqc()) {
               this.drawTexturedModalRect((float)(var46 - 2), var48 - 2, 26, 202, 26, 26);
            } else {
               this.drawTexturedModalRect((float)(var46 - 2), var48 - 2, 0, 202, 26, 26);
            }

            if (!this.byI.e(var43)) {
               float var57 = 0.1F;
               GlStateManager.e(0.1F, 0.1F, 0.1F, 1.0F);
               this.itemRender.as(false);
            }

            GlStateManager.Kl();
            GlStateManager.Kt();
            this.itemRender.b(var43.drN, (double)(var46 + 3), (double)(var48 + 3));
            GlStateManager.R(770, 771);
            GlStateManager.Km();
            if (!this.byI.e(var43)) {
               this.itemRender.as(true);
            }

            GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
            if (var36 >= (float)var46 && var36 <= (float)(var46 + 22) && var38 >= (float)var48 && var38 <= (float)(var48 + 22)) {
               var34 = var43;
            }
         }
      }

      GlStateManager.Kp();
      GlStateManager.uk();
      GlStateManager.KI();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      byv.Cc().a(byu);
      this.drawTexturedModalRect((float)var6, var7, 0, 0, this.byw, this.byx);
      zLevel = 0.0F;
      GlStateManager.cJ(515);
      GlStateManager.Kp();
      GlStateManager.Kz();
      super.drawScreen(var1, var2, var3);
      if (var34 != null) {
         String var41 = var34.aqb().asc();
         String var44 = var34.getDescription();
         int var47 = var1 + 12;
         int var49 = var2 - 4;
         int var51 = this.byI.f(var34);
         if (this.byI.e(var34)) {
            int var58 = Math.max(this.fontRendererObj.bQ(var41), 120);
            int var61 = this.fontRendererObj.l(var44, var58);
            if (this.byI.d(var34)) {
               var61 += 12;
            }

            this.drawGradientRect(var47 - 3, var49 - 3, var47 + var58 + 3, var49 + var61 + 3 + 12, -1073741824, -1073741824);
            this.fontRendererObj.a(var44, var47, var49 + 12, var58, -6250336);
            if (this.byI.d(var34)) {
               this.fontRendererObj.b(I18n.b("achievement.taken"), (double)((float)var47), (double)((float)(var49 + var61 + 4)), -7302913);
            }
         } else if (var51 == 3) {
            var41 = I18n.b("achievement.unknown");
            int var59 = Math.max(this.fontRendererObj.bQ(var41), 120);
            String var62 = new t("achievement.requires", var34.drK.aqb()).asc();
            int var32 = this.fontRendererObj.l(var62, var59);
            this.drawGradientRect(var47 - 3, var49 - 3, var47 + var59 + 3, var49 + var32 + 12 + 3, -1073741824, -1073741824);
            this.fontRendererObj.a(var62, var47, var49 + 12, var59, -9416624);
         } else if (var51 < 3) {
            int var60 = Math.max(this.fontRendererObj.bQ(var41), 120);
            String var63 = new t("achievement.requires", var34.drK.aqb()).asc();
            int var64 = this.fontRendererObj.l(var63, var60);
            this.drawGradientRect(var47 - 3, var49 - 3, var47 + var60 + 3, var49 + var64 + 12 + 3, -1073741824, -1073741824);
            this.fontRendererObj.a(var63, var47, var49 + 12, var60, -9416624);
         } else {
            var41 = null;
         }

         if (var41 != null) {
            this.fontRendererObj
               .b(var41, (double)((float)var47), (double)((float)var49), this.byI.e(var34) ? (var34.aqc() ? -128 : -1) : (var34.aqc() ? -8355776 : -8355712));
         }
      }

      GlStateManager.Kq();
      GlStateManager.Kl();
      RenderHelper.LR();
   }

   private TextureAtlasSprite z(Block var1) {
      return net.minecraft.client.d.BL().Cq().JK().A(var1.yz());
   }

   @Override
   public boolean doesGuiPauseGame() {
      return !this.byJ;
   }
}
