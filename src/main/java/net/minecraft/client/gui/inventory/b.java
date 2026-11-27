package net.minecraft.client.gui.inventory;

import io.netty.buffer.Unpooled;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Items;
import net.minecraft.inventory.ab;
import net.minecraft.item.ItemStack;
import net.minecraft.network.ak;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class b extends i {
   private static final Logger bzi = LogManager.getLogger();
   static final ResourceLocation bzj = new ResourceLocation("textures/gui/container/beacon.png");
   private final ab bzk;
   private e bzl;
   private boolean bzm;

   public b(net.minecraft.entity.player.g var1, ab var2) {
      super(new net.minecraft.inventory.c(var1, var2));
      this.bzk = var2;
      this.bzE = 230;
      this.bzF = 219;
   }

   @Override
   public void initGui() {
      super.initGui();
      this.buttonList.add(this.bzl = new e(this, -1, this.bzH + 164, this.bzI + 107));
      this.buttonList.add(new d(this, -2, this.bzH + 190, this.bzI + 107));
      this.bzm = true;
      this.bzl.enabled = false;
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      int var1 = this.bzk.cx(0);
      int var2 = this.bzk.cx(1);
      int var3 = this.bzk.cx(2);
      if (this.bzm && var1 >= 0) {
         this.bzm = false;

         for (int var4 = 0; var4 <= 2; var4++) {
            int var5 = net.minecraft.tileentity.j.dvx[var4].length;
            int var6 = var5 * 22 + (var5 - 1) * 2;

            for (int var7 = 0; var7 < var5; var7++) {
               int var8 = net.minecraft.tileentity.j.dvx[var4][var7].dkr;
               f var9 = new f(this, var4 << 8 | var8, this.bzH + 76 + var7 * 24 - var6 / 2, this.bzI + 22 + var4 * 25, var8, var4);
               this.buttonList.add(var9);
               if (var4 >= var1) {
                  var9.enabled = false;
               } else if (var8 == var2) {
                  var9.ak(true);
               }
            }
         }

         byte var10 = 3;
         int var11 = net.minecraft.tileentity.j.dvx[3].length + 1;
         int var12 = var11 * 22 + (var11 - 1) * 2;

         for (int var13 = 0; var13 < var11 - 1; var13++) {
            int var15 = net.minecraft.tileentity.j.dvx[3][var13].dkr;
            f var16 = new f(this, 768 | var15, this.bzH + 167 + var13 * 24 - var12 / 2, this.bzI + 47, var15, 3);
            this.buttonList.add(var16);
            if (3 >= var1) {
               var16.enabled = false;
            } else if (var15 == var3) {
               var16.ak(true);
            }
         }

         if (var2 > 0) {
            f var14 = new f(this, 768 | var2, this.bzH + 167 + (var11 - 1) * 24 - var12 / 2, this.bzI + 47, var2, 3);
            this.buttonList.add(var14);
            if (3 >= var1) {
               var14.enabled = false;
            } else if (var2 == var3) {
               var14.ak(true);
            }
         }
      }

      this.bzl.enabled = this.bzk.fi(0) != null && var2 > 0;
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == -2) {
         aHu.a(null);
      } else if (var1.id == -1) {
         String var2 = "MC|Beacon";
         ak var3 = new ak(Unpooled.buffer());
         var3.writeInt(this.bzk.cx(1));
         var3.writeInt(this.bzk.cx(2));
         aHu.BG().u(new net.minecraft.network.play.client.ab("MC|Beacon", var3));
         aHu.a(null);
      } else if (var1 instanceof f) {
         if (((f)var1).Ho()) {
            return;
         }

         int var5 = var1.id;
         int var6 = var5 & 0xFF;
         int var4 = var5 >> 8;
         if (var4 < 3) {
            this.bzk.M(1, var6);
         } else {
            this.bzk.M(2, var6);
         }

         this.buttonList.clear();
         this.initGui();
         this.updateScreen();
      }
   }

   @Override
   protected void u(int var1, int var2) {
      RenderHelper.LR();
      this.drawCenteredString(this.fontRendererObj, I18n.b("tile.beacon.primary"), 62, 10, 14737632);
      this.drawCenteredString(this.fontRendererObj, I18n.b("tile.beacon.secondary"), 169, 10, 14737632);

      for (GuiButton var4 : this.buttonList) {
         if (var4.isMouseOver()) {
            var4.drawButtonForegroundLayer(var1 - this.bzH, var2 - this.bzI);
            break;
         }
      }

      RenderHelper.LT();
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bzj);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
      this.itemRender.zLevel = 100.0F;
      this.itemRender.b(new ItemStack(Items.cVi), (double)(var4 + 42), (double)(var5 + 109));
      this.itemRender.b(new ItemStack(Items.cSC), (double)(var4 + 42 + 22), (double)(var5 + 109));
      this.itemRender.b(new ItemStack(Items.cSE), (double)(var4 + 42 + 44), (double)(var5 + 109));
      this.itemRender.b(new ItemStack(Items.cSD), (double)(var4 + 42 + 66), (double)(var5 + 109));
      this.itemRender.zLevel = 0.0F;
   }
}
