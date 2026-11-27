package net.minecraft.client.gui.inventory;

import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.client.gui.bp;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.inventory.ak;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.an;
import net.minecraft.util.bt;
import org.lwjgl.input.Keyboard;

public abstract class i extends bp {
   public static final ResourceLocation bzD = new ResourceLocation("textures/gui/container/inventory.png");
   protected int bzE = 176;
   protected int bzF = 166;
   public net.minecraft.inventory.b bzG;
   protected int bzH;
   protected int bzI;
   private ak bzJ;
   private ak bzK;
   private boolean bzL;
   private ItemStack bzM;
   private int bzN;
   private int bzO;
   private ak bzP;
   private long bzQ;
   private ItemStack bzR;
   private ak bzS;
   private long bzT;
   protected final Set<ak> bzU = Sets.newHashSet();
   protected boolean bzV;
   private int bzW;
   private int bzX;
   private boolean bzY;
   private int bzZ;
   private long bAa;
   private ak bAb;
   private int bAc;
   private boolean bAd;
   private ItemStack bAe;

   public i(net.minecraft.inventory.b var1) {
      this.bzG = var1;
      this.bzY = true;
   }

   @Override
   public void initGui() {
      super.initGui();
      aHu.bki.cLq = this.bzG;
      this.bzH = (this.width - this.bzE) / 2;
      this.bzI = (this.height - this.bzF) / 2;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      int var4 = this.bzH;
      int var5 = this.bzI;
      this.b(var3, var1, var2);
      GlStateManager.KF();
      RenderHelper.LR();
      GlStateManager.Km();
      GlStateManager.Kp();
      super.drawScreen(var1, var2, var3);
      RenderHelper.LT();
      GlStateManager.KH();
      GlStateManager.j((float)var4, (float)var5, 0.0F);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.KE();
      this.bzJ = null;
      short var6 = 240;
      short var7 = 240;
      OpenGlHelper.a(OpenGlHelper.bQh, 240.0F, 240.0F);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);

      for (int var8 = 0; var8 < this.bzG.cWa.size(); var8++) {
         ak var9 = this.bzG.cWa.get(var8);
         this.a(var9);
         if (this.a(var9, var1, var2) && var9.adT()) {
            this.bzJ = var9;
            GlStateManager.Km();
            GlStateManager.Kp();
            int var10 = var9.cXB;
            int var11 = var9.cXC;
            GlStateManager.a(true, true, true, false);
            this.drawGradientRect(var10, var11, var10 + 16, var11 + 16, -2130706433, -2130706433);
            GlStateManager.a(true, true, true, true);
            GlStateManager.Kl();
            GlStateManager.Kq();
         }
      }

      RenderHelper.LR();
      this.u(var1, var2);
      RenderHelper.LT();
      net.minecraft.entity.player.g var15 = aHu.bki.cLn;
      ItemStack var16 = this.bzM == null ? var15.bO() : this.bzM;
      if (var16 != null) {
         byte var17 = 8;
         int var20 = this.bzM == null ? 8 : 16;
         String var12 = null;
         if (this.bzM != null && this.bzL) {
            var16 = var16.aeS();
            var16.dap = bt.bM((float)var16.dap / 2.0F);
         } else if (this.bzV && this.bzU.size() > 1) {
            var16 = var16.aeS();
            var16.dap = this.bzZ;
            if (var16.dap == 0) {
               var12 = an.dzp + "0";
            }
         }

         this.a(var16, var1 - var4 - 8, var2 - var5 - var20, var12);
      }

      if (this.bzR != null) {
         float var18 = (float)(net.minecraft.client.d.BV() - this.bzQ) / 100.0F;
         if (var18 >= 1.0F) {
            var18 = 1.0F;
            this.bzR = null;
         }

         int var21 = this.bzP.cXB - this.bzN;
         int var22 = this.bzP.cXC - this.bzO;
         int var13 = this.bzN + (int)((float)var21 * var18);
         int var14 = this.bzO + (int)((float)var22 * var18);
         this.a(this.bzR, var13, var14, null);
      }

      GlStateManager.KI();
      if (var15.bO() == null && this.bzJ != null && this.bzJ.Hv()) {
         ItemStack var19 = this.bzJ.lN();
         this.renderToolTip(var19, var1, var2);
      }

      GlStateManager.Kl();
      GlStateManager.Kq();
      RenderHelper.LS();
   }

   private void a(ItemStack var1, int var2, int var3, String var4) {
      GlStateManager.j(0.0F, 0.0F, 32.0F);
      zLevel = 200.0F;
      this.itemRender.zLevel = 200.0F;
      this.itemRender.b(var1, (double)var2, (double)var3);
      this.itemRender.a(this.fontRendererObj, var1, var2, var3 - (this.bzM == null ? 0 : 8), var4);
      zLevel = 0.0F;
      this.itemRender.zLevel = 0.0F;
   }

   protected void u(int var1, int var2) {
   }

   protected abstract void b(float var1, int var2, int var3);

   private void a(ak var1) {
      int var2 = var1.cXB;
      int var3 = var1.cXC;
      ItemStack var4 = var1.lN();
      boolean var5 = false;
      boolean var6 = var1 == this.bzK && this.bzM != null && !this.bzL;
      ItemStack var7 = aHu.bki.cLn.bO();
      String var8 = null;
      if (var1 == this.bzK && this.bzM != null && this.bzL && var4 != null) {
         var4 = var4.aeS();
         var4.dap /= 2;
      } else if (this.bzV && this.bzU.contains(var1) && var7 != null) {
         if (this.bzU.size() == 1) {
            return;
         }

         if (net.minecraft.inventory.b.a(var1, var7, true) && this.bzG.b(var1)) {
            var4 = var7.aeS();
            var5 = true;
            net.minecraft.inventory.b.a(this.bzU, this.bzW, var4, var1.lN() == null ? 0 : var1.lN().dap);
            if (var4.dap > var4.aeN()) {
               var8 = "" + an.dzp + var4.aeN();
               var4.dap = var4.aeN();
            }

            if (var4.dap > var1.J(var4)) {
               var8 = "" + an.dzp + var1.J(var4);
               var4.dap = var1.J(var4);
            }
         } else {
            this.bzU.remove(var1);
            this.Hp();
         }
      }

      zLevel = 100.0F;
      this.itemRender.zLevel = 100.0F;
      if (var4 == null) {
         String var9 = var1.Hy();
         if (var9 != null) {
            TextureAtlasSprite var10 = aHu.Cg().dt(var9);
            GlStateManager.Km();
            aHu.Cc().a(TextureMap.cdc);
            this.drawTexturedModalRect(var2, var3, var10, 16, 16);
            GlStateManager.Kl();
            var6 = true;
         }
      }

      if (!var6) {
         if (var5) {
            drawRect(var2, var3, var2 + 16, var3 + 16, -2130706433);
         }

         GlStateManager.Kq();
         this.itemRender.b(var4, (double)var2, (double)var3);
         this.itemRender.a(this.fontRendererObj, var4, var2, var3, var8);
      }

      this.itemRender.zLevel = 0.0F;
      zLevel = 0.0F;
   }

   private void Hp() {
      ItemStack var1 = aHu.bki.cLn.bO();
      if (var1 != null && this.bzV) {
         this.bzZ = var1.dap;

         for (ak var3 : this.bzU) {
            ItemStack var4 = var1.aeS();
            int var5 = var3.lN() == null ? 0 : var3.lN().dap;
            net.minecraft.inventory.b.a(this.bzU, this.bzW, var4, var5);
            if (var4.dap > var4.aeN()) {
               var4.dap = var4.aeN();
            }

            if (var4.dap > var3.J(var4)) {
               var4.dap = var3.J(var4);
            }

            this.bzZ = this.bzZ - (var4.dap - var5);
         }
      }
   }

   private ak D(int var1, int var2) {
      for (int var3 = 0; var3 < this.bzG.cWa.size(); var3++) {
         ak var4 = this.bzG.cWa.get(var3);
         if (this.a(var4, var1, var2)) {
            return var4;
         }
      }

      return null;
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (var3 >= 3) {
         int var14 = -100 + var3;
         int var15 = 0;

         for (net.minecraft.client.settings.d var18 : aHu.aLB.cli) {
            if (var18.cO() == var14 && aHu.bki.cLn.bO() == null && this.bzJ != null) {
               for (int var19 = 0; var19 < 9; var19++) {
                  if (var15 == var19) {
                     this.a(this.bzJ, this.bzJ.cXA, var19, 2);
                  }
               }
            }

            var15++;
         }
      } else {
         super.mouseClicked(var1, var2, var3);
         boolean var4 = var3 == aHu.aLB.ckV.cO() + 100;
         ak var5 = this.D(var1, var2);
         long var6 = net.minecraft.client.d.BV();
         this.bAd = this.bAb == var5 && var6 - this.bAa < 250L && this.bAc == var3;
         this.bzY = false;
         if (var3 == 0 || var3 == 1 || var4) {
            int var8 = this.bzH;
            int var9 = this.bzI;
            boolean var10 = var1 < var8 || var2 < var9 || var1 >= var8 + this.bzE || var2 >= var9 + this.bzF;
            int var11 = -1;
            if (var5 != null) {
               var11 = var5.cXA;
            }

            if (var10) {
               var11 = -999;
            }

            if (aHu.aLB.ckm && var10 && aHu.bki.cLn.bO() == null) {
               aHu.a(null);
               return;
            }

            if (var11 != -1) {
               if (aHu.aLB.ckm) {
                  if (var5 != null && var5.Hv()) {
                     this.bzK = var5;
                     this.bzM = null;
                     this.bzL = var3 == 1;
                  } else {
                     this.bzK = null;
                  }
               } else if (!this.bzV) {
                  if (aHu.bki.cLn.bO() == null) {
                     if (var3 == aHu.aLB.ckV.cO() + 100) {
                        this.a(var5, var11, var3, 3);
                     } else {
                        boolean var12 = var11 != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
                        byte var13 = 0;
                        if (var12) {
                           this.bAe = var5 != null && var5.Hv() ? var5.lN() : null;
                           var13 = 1;
                        } else if (var11 == -999) {
                           var13 = 4;
                        }

                        this.a(var5, var11, var3, var13);
                     }

                     this.bzY = true;
                  } else {
                     this.bzV = true;
                     this.bzX = var3;
                     this.bzU.clear();
                     if (var3 == 0) {
                        this.bzW = 0;
                     } else if (var3 == 1) {
                        this.bzW = 1;
                     } else if (var3 == aHu.aLB.ckV.cO() + 100) {
                        this.bzW = 2;
                     }
                  }
               }
            }
         }

         this.bAb = var5;
         this.bAa = var6;
         this.bAc = var3;
      }
   }

   @Override
   protected void mouseClickMove(int var1, int var2, int var3, long var4) {
      ak var6 = this.D(var1, var2);
      ItemStack var7 = aHu.bki.cLn.bO();
      if (this.bzK != null && aHu.aLB.ckm) {
         if (var3 == 0 || var3 == 1) {
            if (this.bzM == null) {
               if (var6 != this.bzK && this.bzK.lN() != null) {
                  this.bzM = this.bzK.lN().aeS();
               }
            } else if (this.bzM.dap > 1 && var6 != null && net.minecraft.inventory.b.a(var6, this.bzM, false)) {
               long var8 = net.minecraft.client.d.BV();
               if (this.bzS == var6) {
                  if (var8 - this.bzT > 500L) {
                     this.a(this.bzK, this.bzK.cXA, 0, 0);
                     this.a(var6, var6.cXA, 1, 0);
                     this.a(this.bzK, this.bzK.cXA, 0, 0);
                     this.bzT = var8 + 750L;
                     this.bzM.dap--;
                  }
               } else {
                  this.bzS = var6;
                  this.bzT = var8;
               }
            }
         }
      } else if (this.bzV
         && var6 != null
         && var7 != null
         && var7.dap > this.bzU.size()
         && net.minecraft.inventory.b.a(var6, var7, true)
         && var6.H(var7)
         && this.bzG.b(var6)) {
         this.bzU.add(var6);
         this.Hp();
      }
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      ak var4 = this.D(var1, var2);
      int var5 = this.bzH;
      int var6 = this.bzI;
      boolean var7 = var1 < var5 || var2 < var6 || var1 >= var5 + this.bzE || var2 >= var6 + this.bzF;
      int var8 = -1;
      if (var4 != null) {
         var8 = var4.cXA;
      }

      if (var7) {
         var8 = -999;
      }

      if (this.bAd && var4 != null && var3 == 0 && this.bzG.a(null, var4)) {
         if (isShiftKeyDown()) {
            if (var4 != null && var4.cXz != null && this.bAe != null) {
               for (ak var14 : this.bzG.cWa) {
                  if (var14 != null && var14.G(aHu.bki) && var14.Hv() && var14.cXz == var4.cXz && net.minecraft.inventory.b.a(var14, this.bAe, true)) {
                     this.a(var14, var14.cXA, var3, 1);
                  }
               }
            }
         } else {
            this.a(var4, var8, var3, 6);
         }

         this.bAd = false;
         this.bAa = 0L;
      } else {
         if (this.bzV && this.bzX != var3) {
            this.bzV = false;
            this.bzU.clear();
            this.bzY = true;
            return;
         }

         if (this.bzY) {
            this.bzY = false;
            return;
         }

         if (this.bzK != null && aHu.aLB.ckm) {
            if (var3 == 0 || var3 == 1) {
               if (this.bzM == null && var4 != this.bzK) {
                  this.bzM = this.bzK.lN();
               }

               boolean var12 = net.minecraft.inventory.b.a(var4, this.bzM, false);
               if (var8 != -1 && this.bzM != null && var12) {
                  this.a(this.bzK, this.bzK.cXA, var3, 0);
                  this.a(var4, var8, 0, 0);
                  if (aHu.bki.cLn.bO() != null) {
                     this.a(this.bzK, this.bzK.cXA, var3, 0);
                     this.bzN = var1 - var5;
                     this.bzO = var2 - var6;
                     this.bzP = this.bzK;
                     this.bzR = this.bzM;
                     this.bzQ = net.minecraft.client.d.BV();
                  } else {
                     this.bzR = null;
                  }
               } else if (this.bzM != null) {
                  this.bzN = var1 - var5;
                  this.bzO = var2 - var6;
                  this.bzP = this.bzK;
                  this.bzR = this.bzM;
                  this.bzQ = net.minecraft.client.d.BV();
               }

               this.bzM = null;
               this.bzK = null;
            }
         } else if (this.bzV && !this.bzU.isEmpty()) {
            this.a(null, -999, net.minecraft.inventory.b.at(0, this.bzW), 5);

            for (ak var10 : this.bzU) {
               this.a(var10, var10.cXA, net.minecraft.inventory.b.at(1, this.bzW), 5);
            }

            this.a(null, -999, net.minecraft.inventory.b.at(2, this.bzW), 5);
         } else if (aHu.bki.cLn.bO() != null) {
            if (var3 == aHu.aLB.ckV.cO() + 100) {
               this.a(var4, var8, var3, 3);
            } else {
               boolean var9 = var8 != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
               if (var9) {
                  this.bAe = var4 != null && var4.Hv() ? var4.lN() : null;
               }

               this.a(var4, var8, var3, var9 ? 1 : 0);
            }
         }
      }

      if (aHu.bki.cLn.bO() == null) {
         this.bAa = 0L;
      }

      this.bzV = false;
   }

   private boolean a(ak var1, int var2, int var3) {
      return this.c(var1.cXB, var1.cXC, 16, 16, var2, var3);
   }

   protected boolean c(int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = this.bzH;
      int var8 = this.bzI;
      var5 -= var7;
      var6 -= var8;
      return var5 >= var1 - 1 && var5 < var1 + var3 + 1 && var6 >= var2 - 1 && var6 < var2 + var4 + 1;
   }

   protected void a(ak var1, int var2, int var3, int var4) {
      if (var1 != null) {
         var2 = var1.cXA;
      }

      aHu.bjS.a(this.bzG.cWb, var2, var3, var4, aHu.bki);
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1 || var2 == aHu.aLB.ckR.cO()) {
         aHu.bki.Ec();
      }

      this.ce(var2);
      if (this.bzJ != null && this.bzJ.Hv()) {
         if (var2 == aHu.aLB.ckV.cO()) {
            this.a(this.bzJ, this.bzJ.cXA, 0, 3);
         } else if (var2 == aHu.aLB.ckT.cO()) {
            this.a(this.bzJ, this.bzJ.cXA, isCtrlKeyDown() ? 1 : 0, 4);
         }
      }
   }

   protected boolean ce(int var1) {
      if (aHu.bki.cLn.bO() == null && this.bzJ != null) {
         for (int var2 = 0; var2 < 9; var2++) {
            if (var1 == aHu.aLB.cli[var2].cO()) {
               this.a(this.bzJ, this.bzJ.cXA, var2, 2);
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public void onGuiClosed() {
      if (aHu.bki != null) {
         this.bzG.E(aHu.bki);
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      if (!aHu.bki.UE() || aHu.bki.cvw) {
         aHu.bki.Ec();
      }
   }
}
