package net.minecraft.client.gui;

import io.netty.buffer.Unpooled;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.b;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;

public class bl extends net.minecraft.client.gui.inventory.i implements net.minecraft.inventory.z {
   private static final ResourceLocation buw = new ResourceLocation("textures/gui/container/anvil.png");
   private final net.minecraft.inventory.v bux;
   private cq buy;
   private final net.minecraft.entity.player.g buz;

   public bl(net.minecraft.entity.player.g var1, World var2) {
      super(new net.minecraft.inventory.v(var1, var2, net.minecraft.client.d.BL().bki));
      this.buz = var1;
      this.bux = (net.minecraft.inventory.v)this.bzG;
   }

   @Override
   public void initGui() {
      super.initGui();
      Keyboard.enableRepeatEvents(true);
      int var1 = (this.width - this.bzE) / 2;
      int var2 = (this.height - this.bzF) / 2;
      this.buy = new cq(0, this.fontRendererObj, var1 + 62, var2 + 24, 103, 12);
      this.buy.bW(-1);
      this.buy.bX(-1);
      this.buy.ag(false);
      this.buy.bV(30);
      this.bzG.b(this);
      this.bzG.a(this);
   }

   @Override
   public void onGuiClosed() {
      super.onGuiClosed();
      Keyboard.enableRepeatEvents(false);
      this.bzG.b(this);
   }

   @Override
   protected void u(int var1, int var2) {
      GlStateManager.Km();
      GlStateManager.ul();
      this.fontRendererObj.a(I18n.b("container.repair"), 60.0, 6.0, 4210752);
      if (this.bux.cWU > 0) {
         int var3 = 8453920;
         boolean var4 = true;
         String var5 = I18n.b("container.repair.cost", this.bux.cWU);
         if (this.bux.cWU >= 40 && !aHu.bki.cLJ.cNc) {
            var5 = I18n.b("container.repair.expensive");
            var3 = 16736352;
         } else if (!this.bux.fM(2).Hv()) {
            var4 = false;
         } else if (!this.bux.fM(2).G(this.buz.blH)) {
            var3 = 16736352;
         }

         if (var4) {
            int var6 = 0xFF000000 | (var3 & 16579836) >> 2 | var3 & 0xFF000000;
            int var7 = this.bzE - 8 - this.fontRendererObj.bQ(var5);
            byte var8 = 67;
            if (this.fontRendererObj.ud()) {
               drawRect(var7 - 3, 65, this.bzE - 7, 77, -16777216);
               drawRect(var7 - 2, 66, this.bzE - 8, 76, -12895429);
            } else {
               this.fontRendererObj.a(var5, (double)var7, 68.0, var6);
               this.fontRendererObj.a(var5, (double)(var7 + 1), 67.0, var6);
               this.fontRendererObj.a(var5, (double)(var7 + 1), 68.0, var6);
            }

            this.fontRendererObj.a(var5, (double)var7, 67.0, var3);
         }
      }

      GlStateManager.Kl();
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (this.buy.f(var1, var2)) {
         this.Gl();
      } else {
         super.keyTyped(var1, var2);
      }
   }

   private void Gl() {
      String var1 = this.buy.getText();
      net.minecraft.inventory.ak var2 = this.bux.fM(0);
      if (var2 != null && var2.Hv() && !var2.lN().aeZ() && var1.equals(var2.lN().getDisplayName())) {
         var1 = "";
      }

      this.bux.eu(var1);
      aHu.bki.bnB.u(new net.minecraft.network.play.client.ab("MC|ItemName", new net.minecraft.network.ak(Unpooled.buffer()).eV(var1)));
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.buy.mouseClicked(var1, var2, var3);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      super.drawScreen(var1, var2, var3);
      GlStateManager.Km();
      GlStateManager.ul();
      this.buy.GR();
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(buw);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
      this.drawTexturedModalRect((float)(var4 + 59), var5 + 20, 0, this.bzF + (this.bux.fM(0).Hv() ? 0 : 16), 110, 16);
      if ((this.bux.fM(0).Hv() || this.bux.fM(1).Hv()) && !this.bux.fM(2).Hv()) {
         this.drawTexturedModalRect((float)(var4 + 99), var5 + 45, this.bzE, 0, 28, 21);
      }
   }

   @Override
   public void a(b var1, List<ItemStack> var2) {
      this.a(var1, 0, var1.fM(0).lN());
   }

   @Override
   public void a(b var1, int var2, ItemStack var3) {
      if (var2 == 0) {
         this.buy.bX(var3 == null ? "" : var3.getDisplayName());
         this.buy.setEnabled(var3 != null);
         if (var3 != null) {
            this.Gl();
         }
      }
   }

   @Override
   public void a(b var1, int var2, int var3) {
   }

   @Override
   public void a(b var1, net.minecraft.inventory.ab var2) {
   }
}
