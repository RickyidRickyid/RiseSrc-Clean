package net.minecraft.client.gui.inventory;

import net.minecraft.block.Block;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.v;
import net.minecraft.tileentity.ag;
import net.minecraft.util.s;
import org.lwjgl.input.Keyboard;

public class o extends bp {
   private final ag bAw;
   private int bqZ;
   private int bAx;
   private GuiButton boC;

   public o(ag var1) {
      this.bAw = var1;
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      Keyboard.enableRepeatEvents(true);
      this.buttonList.add(this.boC = new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120, I18n.b("gui.done")));
      this.bAw.cr(false);
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      net.minecraft.client.network.h var1 = aHu.BG();
      if (var1 != null) {
         var1.u(new v(this.bAw.AN(), this.bAw.dwN));
      }

      this.bAw.cr(true);
   }

   @Override
   public void updateScreen() {
      this.bqZ++;
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled && var1.id == 0) {
         this.bAw.Mi();
         aHu.a(null);
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 200) {
         this.bAx = this.bAx - 1 & 3;
      }

      if (var2 == 208 || var2 == 28 || var2 == 156) {
         this.bAx = this.bAx + 1 & 3;
      }

      String var3 = this.bAw.dwN[this.bAx].asc();
      if (var2 == 14 && var3.length() > 0) {
         var3 = var3.substring(0, var3.length() - 1);
      }

      if (net.minecraft.util.l.o(var1) && this.fontRendererObj.bQ(var3 + var1) <= 90) {
         var3 = var3 + var1;
      }

      this.bAw.dwN[this.bAx] = new s(var3);
      if (var2 == 1) {
         this.actionPerformed(this.boC);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, I18n.b("sign.edit"), this.width / 2, 40, 16777215);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.KH();
      GlStateManager.j((float)(this.width / 2), 0.0F, 50.0F);
      float var4 = 93.75F;
      GlStateManager.i(-93.75F, -93.75F, -93.75F);
      GlStateManager.d(180.0F, 0.0F, 1.0F, 0.0F);
      Block var5 = this.bAw.ahX();
      if (var5 == Blocks.cPF) {
         float var6 = (float)(this.bAw.zS() * 360) / 16.0F;
         GlStateManager.d(var6, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(0.0F, -1.0625F, 0.0F);
      } else {
         int var8 = this.bAw.zS();
         float var7 = 0.0F;
         if (var8 == 2) {
            var7 = 180.0F;
         }

         if (var8 == 4) {
            var7 = 90.0F;
         }

         if (var8 == 5) {
            var7 = -90.0F;
         }

         GlStateManager.d(var7, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(0.0F, -1.0625F, 0.0F);
      }

      if (this.bqZ / 6 % 2 == 0) {
         this.bAw.dwO = this.bAx;
      }

      TileEntityRendererDispatcher.cet.a(this.bAw, -0.5, -0.75, -0.5, 0.0F);
      this.bAw.dwO = -1;
      GlStateManager.KI();
      super.drawScreen(var1, var2, var3);
   }
}
