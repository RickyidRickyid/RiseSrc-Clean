package net.minecraft.client.gui.inventory;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.cq;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.ad;
import net.minecraft.inventory.ak;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.an;
import net.minecraft.util.bt;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class j extends InventoryEffectRenderer {
   private static final ResourceLocation bAf = new ResourceLocation("textures/gui/container/creative_inventory/tabs.png");
   static final ad bAg = new ad("tmp", true, 45);
   private static int bAh = net.minecraft.creativetab.a.csV.TA();
   private float bAi;
   private boolean bAj;
   private boolean bAk;
   private cq bAl;
   private List<ak> bAm;
   private ak bAn;
   private boolean bAo;
   private a bAp;

   public j(EntityPlayer var1) {
      super(new k(var1));
      var1.cLq = this.bzG;
      this.allowUserInput = true;
      this.bzF = 136;
      this.bzE = 195;
   }

   @Override
   public void updateScreen() {
      if (!aHu.bjS.Ij()) {
         aHu.a(new q(aHu.bki));
      }

      this.Hq();
   }

   @Override
   protected void a(ak var1, int var2, int var3, int var4) {
      this.bAo = true;
      boolean var5 = var4 == 1;
      var4 = var2 == -999 && var4 == 0 ? 4 : var4;
      if (var1 == null && bAh != net.minecraft.creativetab.a.ctg.TA() && var4 != 5) {
         net.minecraft.entity.player.g var15 = aHu.bki.cLn;
         if (var15.bO() != null) {
            if (var3 == 0) {
               aHu.bki.d(var15.bO(), true);
               aHu.bjS.K(var15.bO());
               var15.e(null);
            }

            if (var3 == 1) {
               ItemStack var17 = var15.bO().ge(1);
               aHu.bki.d(var17, true);
               aHu.bjS.K(var17);
               if (var15.bO().dap == 0) {
                  var15.e(null);
               }
            }
         }
      } else if (var1 == this.bAn && var5) {
         for (int var14 = 0; var14 < aHu.bki.cLp.adN().size(); var14++) {
            aHu.bjS.a(null, var14);
         }
      } else if (bAh == net.minecraft.creativetab.a.ctg.TA()) {
         if (var1 == this.bAn) {
            aHu.bki.cLn.e(null);
         } else if (var4 == 4 && var1 != null && var1.Hv()) {
            ItemStack var6 = var1.cf(var3 == 0 ? 1 : var1.lN().aeN());
            aHu.bki.d(var6, true);
            aHu.bjS.K(var6);
         } else if (var4 == 4 && aHu.bki.cLn.bO() != null) {
            aHu.bki.d(aHu.bki.cLn.bO(), true);
            aHu.bjS.K(aHu.bki.cLn.bO());
            aHu.bki.cLn.e(null);
         } else {
            aHu.bki.cLp.a(var1 == null ? var2 : ((l)var1).bAr.cXA, var3, var4, aHu.bki);
            aHu.bki.cLp.adO();
         }
      } else if (var4 != 5 && var1.cXz == bAg) {
         net.minecraft.entity.player.g var13 = aHu.bki.cLn;
         ItemStack var7 = var13.bO();
         ItemStack var8 = var1.lN();
         if (var4 == 2) {
            if (var8 != null && var3 >= 0 && var3 < 9) {
               ItemStack var19 = var8.aeS();
               var19.dap = var19.aeN();
               aHu.bki.cLn.g(var3, var19);
               aHu.bki.cLp.adO();
            }

            return;
         }

         if (var4 == 3) {
            if (var13.bO() == null && var1.Hv()) {
               ItemStack var18 = var1.lN().aeS();
               var18.dap = var18.aeN();
               var13.e(var18);
            }

            return;
         }

         if (var4 == 4) {
            if (var8 != null) {
               ItemStack var9 = var8.aeS();
               var9.dap = var3 == 0 ? 1 : var9.aeN();
               aHu.bki.d(var9, true);
               aHu.bjS.K(var9);
            }

            return;
         }

         if (var7 != null && var8 != null && var7.aJ(var8)) {
            if (var3 == 0) {
               if (var5) {
                  var7.dap = var7.aeN();
               } else if (var7.dap < var7.aeN()) {
                  var7.dap++;
               }
            } else if (var7.dap <= 1) {
               var13.e(null);
            } else {
               var7.dap--;
            }
         } else if (var8 != null && var7 == null) {
            var13.e(ItemStack.aK(var8));
            var7 = var13.bO();
            if (var5) {
               var7.dap = var7.aeN();
            }
         } else {
            var13.e(null);
         }
      } else {
         this.bzG.a(var1 == null ? var2 : var1.cXA, var3, var4, aHu.bki);
         if (net.minecraft.inventory.b.fO(var3) == 2) {
            for (int var11 = 0; var11 < 9; var11++) {
               aHu.bjS.a(this.bzG.fM(45 + var11).lN(), 36 + var11);
            }
         } else if (var1 != null) {
            ItemStack var12 = this.bzG.fM(var1.cXA).lN();
            aHu.bjS.a(var12, var1.cXA - this.bzG.cWa.size() + 9 + 36);
         }
      }
   }

   @Override
   protected void Hq() {
      int var1 = this.bzH;
      super.Hq();
      if (this.bAl != null && this.bzH != var1) {
         this.bAl.xPosition = this.bzH + 82;
      }
   }

   @Override
   public void initGui() {
      if (aHu.bjS.Ij()) {
         super.initGui();
         this.buttonList.clear();
         Keyboard.enableRepeatEvents(true);
         this.bAl = new cq(0, this.fontRendererObj, this.bzH + 82, this.bzI + 6, 89, RiseFontRenderer.aLi);
         this.bAl.bV(15);
         this.bAl.ag(false);
         this.bAl.N(false);
         this.bAl.bW(16777215);
         int var1 = bAh;
         bAh = -1;
         this.b(net.minecraft.creativetab.a.csU[var1]);
         this.bAp = new a(aHu);
         aHu.bki.cLp.a(this.bAp);
      } else {
         aHu.a(new q(aHu.bki));
      }
   }

   @Override
   public void onGuiClosed() {
      super.onGuiClosed();
      if (aHu.bki != null && aHu.bki.cLn != null) {
         aHu.bki.cLp.b(this.bAp);
      }

      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (bAh != net.minecraft.creativetab.a.cta.TA()) {
         if (net.minecraft.client.settings.a.a(aHu.aLB.ckW)) {
            this.b(net.minecraft.creativetab.a.cta);
         } else {
            super.keyTyped(var1, var2);
         }
      } else {
         if (this.bAo) {
            this.bAo = false;
            this.bAl.bX("");
         }

         if (!this.ce(var2)) {
            if (this.bAl.f(var1, var2)) {
               this.Hr();
            } else {
               super.keyTyped(var1, var2);
            }
         }
      }
   }

   private void Hr() {
      k var1 = (k)this.bzG;
      var1.bAq.clear();

      for (Item var3 : Item.cYy) {
         if (var3 != null && var3.aep() != null) {
            var3.b(var3, null, var1.bAq);
         }
      }

      for (net.minecraft.enchantment.a var5 : net.minecraft.enchantment.a.ctt) {
         if (var5 != null && var5.ctW != null) {
            Items.cVx.a(var5, var1.bAq);
         }
      }

      Iterator var9 = var1.bAq.iterator();
      String var11 = this.bAl.getText().toLowerCase();

      while (var9.hasNext()) {
         ItemStack var12 = (ItemStack)var9.next();
         boolean var13 = false;

         for (String var7 : var12.d(aHu.bki, aHu.aLB.ckj)) {
            if (an.gg(var7).toLowerCase().contains(var11)) {
               var13 = true;
               break;
            }
         }

         if (!var13) {
            var9.remove();
         }
      }

      this.bAi = 0.0F;
      var1.W(0.0F);
   }

   @Override
   protected void u(int var1, int var2) {
      net.minecraft.creativetab.a var3 = net.minecraft.creativetab.a.csU[bAh];
      if (var3.TF()) {
         GlStateManager.ul();
         this.fontRendererObj.a(I18n.b(var3.cD()), 8.0, 6.0, 4210752);
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (var3 == 0) {
         int var4 = var1 - this.bzH;
         int var5 = var2 - this.bzI;

         for (net.minecraft.creativetab.a var9 : net.minecraft.creativetab.a.csU) {
            if (this.a(var9, var4, var5)) {
               return;
            }
         }
      }

      super.mouseClicked(var1, var2, var3);
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      if (var3 == 0) {
         int var4 = var1 - this.bzH;
         int var5 = var2 - this.bzI;

         for (net.minecraft.creativetab.a var9 : net.minecraft.creativetab.a.csU) {
            if (this.a(var9, var4, var5)) {
               this.b(var9);
               return;
            }
         }
      }

      super.mouseReleased(var1, var2, var3);
   }

   private boolean Hs() {
      return bAh != net.minecraft.creativetab.a.ctg.TA() && net.minecraft.creativetab.a.csU[bAh].TH() && ((k)this.bzG).Hu();
   }

   private void b(net.minecraft.creativetab.a var1) {
      int var2 = bAh;
      bAh = var1.TA();
      k var3 = (k)this.bzG;
      this.bzU.clear();
      var3.bAq.clear();
      var1.c(var3.bAq);
      if (var1 == net.minecraft.creativetab.a.ctg) {
         net.minecraft.inventory.b var4 = aHu.bki.cLp;
         if (this.bAm == null) {
            this.bAm = var3.cWa;
         }

         var3.cWa = Lists.newArrayList();

         for (int var5 = 0; var5 < var4.cWa.size(); var5++) {
            l var6 = new l(this, var4.cWa.get(var5), var5);
            var3.cWa.add(var6);
            if (var5 >= 5 && var5 < 9) {
               int var10 = var5 - 5;
               int var11 = var10 / 2;
               int var12 = var10 % 2;
               var6.cXB = 9 + var11 * 54;
               var6.cXC = 6 + var12 * 27;
            } else if (var5 >= 0 && var5 < 5) {
               var6.cXC = -2000;
               var6.cXB = -2000;
            } else if (var5 < var4.cWa.size()) {
               int var7 = var5 - 9;
               int var8 = var7 % 9;
               int var9 = var7 / 9;
               var6.cXB = 9 + var8 * 18;
               if (var5 >= 36) {
                  var6.cXC = 112;
               } else {
                  var6.cXC = 54 + var9 * 18;
               }
            }
         }

         this.bAn = new ak(bAg, 0, 173, 112);
         var3.cWa.add(this.bAn);
      } else if (var2 == net.minecraft.creativetab.a.ctg.TA()) {
         var3.cWa = this.bAm;
         this.bAm = null;
      }

      if (this.bAl != null) {
         if (var1 == net.minecraft.creativetab.a.cta) {
            this.bAl.N(true);
            this.bAl.ai(false);
            this.bAl.ah(true);
            this.bAl.bX("");
            this.Hr();
         } else {
            this.bAl.N(false);
            this.bAl.ai(true);
            this.bAl.ah(false);
         }
      }

      this.bAi = 0.0F;
      var3.W(0.0F);
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0 && this.Hs()) {
         int var2 = ((k)this.bzG).bAq.size() / 9 - 5;
         if (var1 > 0) {
            var1 = 1;
         }

         if (var1 < 0) {
            var1 = -1;
         }

         this.bAi = (float)((double)this.bAi - (double)var1 / (double)var2);
         this.bAi = bt.I(this.bAi, 0.0F, 1.0F);
         ((k)this.bzG).W(this.bAi);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      boolean var4 = Mouse.isButtonDown(0);
      int var5 = this.bzH;
      int var6 = this.bzI;
      int var7 = var5 + 175;
      int var8 = var6 + 18;
      int var9 = var7 + 14;
      int var10 = var8 + 112;
      if (!this.bAk && var4 && var1 >= var7 && var2 >= var8 && var1 < var9 && var2 < var10) {
         this.bAj = this.Hs();
      }

      if (!var4) {
         this.bAj = false;
      }

      this.bAk = var4;
      if (this.bAj) {
         this.bAi = ((float)(var2 - var8) - 7.5F) / ((float)(var10 - var8) - 15.0F);
         this.bAi = bt.I(this.bAi, 0.0F, 1.0F);
         ((k)this.bzG).W(this.bAi);
      }

      super.drawScreen(var1, var2, var3);

      for (net.minecraft.creativetab.a var14 : net.minecraft.creativetab.a.csU) {
         if (this.b(var14, var1, var2)) {
            break;
         }
      }

      if (this.bAn != null && bAh == net.minecraft.creativetab.a.ctg.TA() && this.c(this.bAn.cXB, this.bAn.cXC, 16, 16, var1, var2)) {
         this.drawCreativeTabHoveringText(I18n.b("inventory.binSlot"), var1, var2);
      }

      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.Km();
   }

   @Override
   protected void renderToolTip(ItemStack var1, int var2, int var3) {
      if (bAh == net.minecraft.creativetab.a.cta.TA()) {
         List var4 = var1.d(aHu.bki, aHu.aLB.ckj);
         net.minecraft.creativetab.a var5 = var1.bP().aep();
         if (var5 == null && var1.bP() == Items.cVx) {
            Map var6 = net.minecraft.enchantment.l.U(var1);
            if (var6.size() == 1) {
               net.minecraft.enchantment.a var7 = net.minecraft.enchantment.a.eh((Integer)var6.keySet().iterator().next());

               for (net.minecraft.creativetab.a var11 : net.minecraft.creativetab.a.csU) {
                  if (var11.a(var7.ctW)) {
                     var5 = var11;
                     break;
                  }
               }
            }
         }

         if (var5 != null) {
            var4.add(1, "" + an.dzt + an.dzk + I18n.b(var5.cD()));
         }

         for (int var12 = 0; var12 < var4.size(); var12++) {
            if (var12 == 0) {
               var4.set(var12, var1.afb().cYv + (String)var4.get(var12));
            } else {
               var4.set(var12, an.dzi + (String)var4.get(var12));
            }
         }

         this.drawHoveringText(var4, var2, var3);
      } else {
         super.renderToolTip(var1, var2, var3);
      }
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      RenderHelper.LT();
      net.minecraft.creativetab.a var4 = net.minecraft.creativetab.a.csU[bAh];

      for (net.minecraft.creativetab.a var8 : net.minecraft.creativetab.a.csU) {
         aHu.Cc().a(bAf);
         if (var8.TA() != bAh) {
            this.c(var8);
         }
      }

      aHu.Cc().a(new ResourceLocation("textures/gui/container/creative_inventory/tab_" + var4.TE()));
      this.drawTexturedModalRect((float)this.bzH, this.bzI, 0, 0, this.bzE, this.bzF);
      this.bAl.GR();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      int var9 = this.bzH + 175;
      int var10 = this.bzI + 18;
      int var11 = var10 + 112;
      aHu.Cc().a(bAf);
      if (var4.TH()) {
         this.drawTexturedModalRect((float)var9, var10 + (int)((float)(var11 - var10 - 17) * this.bAi), 232 + (this.Hs() ? 0 : 12), 0, 12, 15);
      }

      this.c(var4);
      if (var4 == net.minecraft.creativetab.a.ctg) {
         q.a(this.bzH + 43, this.bzI + 45, 20, (float)(this.bzH + 43 - var2), (float)(this.bzI + 45 - 30 - var3), aHu.bki);
      }
   }

   protected boolean a(net.minecraft.creativetab.a var1, int var2, int var3) {
      int var4 = var1.TJ();
      int var5 = 28 * var4;
      int var6 = 0;
      if (var4 == 5) {
         var5 = this.bzE - 28 + 2;
      } else if (var4 > 0) {
         var5 += var4;
      }

      if (var1.TK()) {
         var6 -= 32;
      } else {
         var6 += this.bzF;
      }

      if (var1.TA() == 12) {
         var5 = this.bzE - 55;
      }

      return var2 >= var5 && var2 <= var5 + 28 && var3 >= var6 && var3 <= var6 + 32;
   }

   protected boolean b(net.minecraft.creativetab.a var1, int var2, int var3) {
      int var4 = var1.TJ();
      int var5 = 28 * var4;
      int var6 = 0;
      if (var4 == 5) {
         var5 = this.bzE - 28 + 2;
      } else if (var4 > 0) {
         var5 += var4;
      }

      if (var1.TK()) {
         var6 -= 32;
      } else {
         var6 += this.bzF;
      }

      if (var1.TA() == 12) {
         var5 = this.bzE - 55;
      }

      if (this.c(var5 + 3, var6 + 3, 23, 27, var2, var3)) {
         this.drawCreativeTabHoveringText(I18n.b(var1.cD()), var2, var3);
         return true;
      } else {
         return false;
      }
   }

   protected void c(net.minecraft.creativetab.a var1) {
      boolean var2 = var1.TA() == bAh;
      boolean var3 = var1.TK();
      int var4 = var1.TJ();
      int var5 = var4 * 28;
      byte var6 = 0;
      int var7 = this.bzH + 28 * var4;
      int var8 = this.bzI;
      byte var9 = 32;
      if (var2) {
         var6 += 32;
      }

      if (var4 == 5) {
         var7 = this.bzH + this.bzE - 28;
      }

      if (var4 == 6) {
         var7 += var4;
      }

      if (var3) {
         var8 -= 28;
      } else {
         var6 += 64;
         var8 += this.bzF - 4;
      }

      if (var1.TA() == 12) {
         var7 = this.bzH + this.bzE - 55;
         var5 += 56;
      }

      GlStateManager.Km();
      this.drawTexturedModalRect((float)var7, var8, var5, var6, 28, 32);
      zLevel = 100.0F;
      this.itemRender.zLevel = 100.0F;
      var7 += 6;
      var8 = var8 + 8 + (var3 ? 1 : -1);
      GlStateManager.Kl();
      GlStateManager.KE();
      ItemStack var10 = var1.TC();
      this.itemRender.b(var10, (double)var7, (double)var8);
      this.itemRender.a(this.fontRendererObj, var10, var7, var8);
      GlStateManager.Km();
      this.itemRender.zLevel = 0.0F;
      zLevel = 0.0F;
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 0) {
         aHu.a(new net.minecraft.client.gui.achievement.b(this, aHu.bki.Ej()));
      }

      if (var1.id == 1) {
         aHu.a(new net.minecraft.client.gui.achievement.c(this, aHu.bki.Ej()));
      }
   }

   public int Ht() {
      return bAh;
   }
}
