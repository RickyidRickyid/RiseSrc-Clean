package net.minecraft.client.renderer.texture;

import net.minecraft.client.d;
import net.minecraft.util.bt;

public class TextureClock extends TextureAtlasSprite {
   private double ccP;
   private double ccQ;

   public TextureClock(String var1) {
      super(var1);
   }

   @Override
   public void OP() {
      if (!this.ccp.isEmpty()) {
         d var1 = d.BL();
         double var2 = 0.0;
         if (var1.bkd != null && var1.bki != null) {
            var2 = (double)var1.bkd.bT(1.0F);
            if (!var1.bkd.dGB.awI()) {
               var2 = Math.random();
            }
         }

         double var4 = var2 - this.ccP;

         while (var4 < -0.5) {
            var4++;
         }

         while (var4 >= 0.5) {
            var4--;
         }

         var4 = bt.aj(var4, -1.0, 1.0);
         this.ccQ += var4 * 0.1;
         this.ccQ *= 0.8;
         this.ccP = this.ccP + this.ccQ;
         int var6 = (int)((this.ccP + 1.0) * (double)this.ccp.size()) % this.ccp.size();

         while (var6 < 0) {
            var6 = (var6 + this.ccp.size()) % this.ccp.size();
         }

         if (var6 != this.ccw) {
            this.ccw = var6;
            TextureUtil.a(this.ccp.get(this.ccw), this.width, this.height, this.ccj, this.cck, false, false);
         }
      }
   }
}
