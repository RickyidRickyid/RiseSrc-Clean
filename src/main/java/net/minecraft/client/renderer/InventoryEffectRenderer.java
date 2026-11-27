package net.minecraft.client.renderer;

import hackclient.rise.AntiCrashModule;
import java.util.Collection;
import net.minecraft.client.gui.inventory.i;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.b;
import net.minecraft.potion.a;
import net.minecraft.potion.d;

public abstract class InventoryEffectRenderer extends i {
   private boolean bPx;

   public InventoryEffectRenderer(b var1) {
      super(var1);
   }

   @Override
   public void initGui() {
      super.initGui();
      this.Hq();
   }

   protected void Hq() {
      if (!aHu.bki.Wx().isEmpty()) {
         this.bzH = 160 + (this.width - this.bzE - 200) / 2;
         this.bPx = true;
      } else {
         this.bzH = (this.width - this.bzE) / 2;
         this.bPx = false;
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      super.drawScreen(var1, var2, var3);
      if (this.bPx) {
         this.KV();
      }
   }

   private void KV() {
      int var1 = this.bzH - 124;
      int var2 = this.bzI;
      short var3 = 166;
      Collection var4 = aHu.bki.Wx();
      if (!var4.isEmpty()) {
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.Km();
         int var5 = 33;
         if (var4.size() > 5) {
            var5 = 132 / (var4.size() - 1);
         }

         for (d var7 : aHu.bki.Wx()) {
            try {
               a var8 = a.djJ[var7.ajQ()];
               GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
               aHu.Cc().a(bzD);
               this.drawTexturedModalRect((float)var1, var2, 0, 166, 140, 32);
               if (var8.ajJ()) {
                  int var9 = var8.ajK();
                  this.drawTexturedModalRect((float)(var1 + 6), var2 + 7, 0 + var9 % 8 * 18, 198 + var9 / 8 * 18, 18, 18);
               }

               String var12 = I18n.b(var8.getName());
               if (var7.ajR() == 1) {
                  var12 = var12 + " " + I18n.b("enchantment.level.2");
               } else if (var7.ajR() == 2) {
                  var12 = var12 + " " + I18n.b("enchantment.level.3");
               } else if (var7.ajR() == 3) {
                  var12 = var12 + " " + I18n.b("enchantment.level.4");
               }

               this.fontRendererObj.b(var12, (double)((float)(var1 + 10 + 18)), (double)((float)(var2 + 6)), 16777215);
               String var10 = a.f(var7);
               this.fontRendererObj.b(var10, (double)((float)(var1 + 10 + 18)), (double)((float)(var2 + 6 + 10)), 8355711);
               var2 += var5;
            } catch (Exception var11) {
               var11.printStackTrace();
               if (!hackclient.rise.a.a.g().c(AntiCrashModule.class).isEnabled()) {
                  System.out.println("Potion crasher detected, exiting to prevent detection.");
                  aHu.Bv();
               }
            }
         }
      }
   }
}
