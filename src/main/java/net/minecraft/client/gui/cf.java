package net.minecraft.client.gui;

import java.util.Date;
import net.minecraft.client.resources.I18n;
import org.apache.commons.lang3.StringUtils;

class cf extends cl {
   public cf(ce var1, net.minecraft.client.d var2) {
      super(var2, var1.width, var1.height, 32, var1.height - 64, 36);
      this.bwh = var1;
   }

   @Override
   protected int getSize() {
      return this.bwh.bvX.size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      this.bwh.bvW = var1;
      boolean var5 = this.bwh.bvW >= 0 && this.bwh.bvW < this.getSize();
      this.bwh.bwe.enabled = var5;
      this.bwh.bwd.enabled = var5;
      this.bwh.bwf.enabled = var5;
      this.bwh.bwg.enabled = var5;
      if (var2 && var5) {
         this.bwh.bN(var1);
      }
   }

   @Override
   protected boolean isSelected(int var1) {
      return var1 == this.bwh.bvW;
   }

   @Override
   protected int getContentHeight() {
      return this.bwh.bvX.size() * 36;
   }

   @Override
   protected void drawBackground() {
      this.bwh.drawDefaultBackground();
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      net.minecraft.world.storage.j var7 = this.bwh.bvX.get(var1);
      String var8 = var7.getDisplayName();
      if (StringUtils.isEmpty(var8)) {
         var8 = this.bwh.bvZ + " " + (var1 + 1);
      }

      String var9 = var7.aAp();
      var9 = var9 + " (" + this.bwh.bvT.format(new Date(var7.aAe()));
      var9 = var9 + ")";
      String var10 = "";
      if (var7.aAq()) {
         var10 = this.bwh.bwa + " " + var10;
      } else {
         var10 = this.bwh.bwb[var7.aAr().axq()];
         if (var7.aAh()) {
            var10 = net.minecraft.util.an.dzf + I18n.b("gameMode.hardcore") + net.minecraft.util.an.dzx;
         }

         if (var7.aAs()) {
            var10 = var10 + ", " + I18n.b("selectWorld.cheats");
         }
      }

      this.bwh.drawString(this.bwh.fontRendererObj, var8, var2 + 2, var3 + 1, 16777215);
      this.bwh.drawString(this.bwh.fontRendererObj, var9, var2 + 2, var3 + 12, 8421504);
      this.bwh.drawString(this.bwh.fontRendererObj, var10, var2 + 2, var3 + 12 + 10, 8421504);
   }
}
