package net.minecraft.client.gui.achievement;

import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;
import net.minecraft.client.gui.cl;
import net.minecraft.client.gui.cw;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.aa;
import net.minecraft.network.play.client.z;
import net.minecraft.stats.m;

public class c extends bp implements cw {
   protected bp boL;
   protected String boM = "Select world";
   private g byK;
   private h byL;
   private e byM;
   private j byN;
   final m byO;
   private cl byP;
   private static final net.minecraft.client.d byQ = net.minecraft.client.d.BL();
   private boolean byR = true;

   public c(bp var1, m var2) {
      this.boL = var1;
      this.byO = var2;
   }

   @Override
   public void initGui() {
      this.boM = I18n.b("gui.stats");
      this.byR = true;
      byQ.BG().u(new z(aa.dfg));
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      if (this.byP != null) {
         this.byP.handleMouseInput();
      }
   }

   public void Hn() {
      this.byK = new g(this, byQ);
      this.byK.registerScrollButtons(1, 1);
      this.byL = new h(this, byQ);
      this.byL.registerScrollButtons(1, 1);
      this.byM = new e(this, byQ);
      this.byM.registerScrollButtons(1, 1);
      this.byN = new j(this, byQ);
      this.byN.registerScrollButtons(1, 1);
   }

   public void Fy() {
      this.buttonList.add(new GuiButton(0, this.width / 2 + 4, this.height - 28, 150, 20, I18n.b("gui.done")));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 160, this.height - 52, 80, 20, I18n.b("stat.generalButton")));
      GuiButton var1;
      this.buttonList.add(var1 = new GuiButton(2, this.width / 2 - 80, this.height - 52, 80, 20, I18n.b("stat.blocksButton")));
      GuiButton var2;
      this.buttonList.add(var2 = new GuiButton(3, this.width / 2, this.height - 52, 80, 20, I18n.b("stat.itemsButton")));
      GuiButton var3;
      this.buttonList.add(var3 = new GuiButton(4, this.width / 2 + 80, this.height - 52, 80, 20, I18n.b("stat.mobsButton")));
      if (this.byM.getSize() == 0) {
         var1.enabled = false;
      }

      if (this.byL.getSize() == 0) {
         var2.enabled = false;
      }

      if (this.byN.getSize() == 0) {
         var3.enabled = false;
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 0) {
            byQ.a(this.boL);
         } else if (var1.id == 1) {
            this.byP = this.byK;
         } else if (var1.id == 3) {
            this.byP = this.byL;
         } else if (var1.id == 2) {
            this.byP = this.byM;
         } else if (var1.id == 4) {
            this.byP = this.byN;
         } else {
            this.byP.actionPerformed(var1);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      if (this.byR) {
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
         this.byP.drawScreen(var1, var2, var3);
         this.drawCenteredString(this.fontRendererObj, this.boM, this.width / 2, 20, 16777215);
         super.drawScreen(var1, var2, var3);
      }
   }

   @Override
   public void GZ() {
      if (this.byR) {
         this.Hn();
         this.Fy();
         this.byP = this.byK;
         this.byR = false;
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return !this.byR;
   }

   void a(int var1, int var2, Item var3) {
      this.C(var1 + 1, var2 + 1);
      GlStateManager.KE();
      RenderHelper.LT();
      this.itemRender.a(new ItemStack(var3, 1, 0), (double)(var1 + 2), (double)(var2 + 2));
      RenderHelper.LR();
      GlStateManager.KF();
   }

   private void C(int var1, int var2) {
      this.f(var1, var2, 0, 0);
   }

   void f(int var1, int var2, int var3, int var4) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      byQ.Cc().a(statIcons);
      float var5 = 0.0078125F;
      float var6 = 0.0078125F;
      byte var7 = 18;
      byte var8 = 18;
      Tessellator var9 = Tessellator.LU();
      WorldRenderer var10 = var9.LV();
      var10.a(7, DefaultVertexFormats.cfe);
      var10.H((double)(var1 + 0), (double)(var2 + 18), (double)zLevel)
         .s((double)((float)(var3 + 0) * 0.0078125F), (double)((float)(var4 + 18) * 0.0078125F))
         .Mj();
      var10.H((double)(var1 + 18), (double)(var2 + 18), (double)zLevel)
         .s((double)((float)(var3 + 18) * 0.0078125F), (double)((float)(var4 + 18) * 0.0078125F))
         .Mj();
      var10.H((double)(var1 + 18), (double)(var2 + 0), (double)zLevel)
         .s((double)((float)(var3 + 18) * 0.0078125F), (double)((float)(var4 + 0) * 0.0078125F))
         .Mj();
      var10.H((double)(var1 + 0), (double)(var2 + 0), (double)zLevel)
         .s((double)((float)(var3 + 0) * 0.0078125F), (double)((float)(var4 + 0) * 0.0078125F))
         .Mj();
      var9.qu();
   }
}
