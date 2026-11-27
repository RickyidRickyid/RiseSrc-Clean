package net.minecraft.client.renderer.texture;

import net.minecraft.client.d;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class TextureCompass extends TextureAtlasSprite {
   public double ccR;
   public double ccS;
   public static String ccT;

   public TextureCompass(String var1) {
      super(var1);
      ccT = var1;
   }

   @Override
   public void OP() {
      d var1 = d.BL();
      if (var1.bkd != null && var1.bki != null) {
         this.a(var1.bkd, var1.bki.gW, var1.bki.gY, (double)var1.bki.pn, false, false);
      } else {
         this.a(null, 0.0, 0.0, 0.0, true, false);
      }
   }

   public void a(World var1, double var2, double var4, double var6, boolean var8, boolean var9) {
      if (!this.ccp.isEmpty()) {
         double var10 = 0.0;
         if (var1 != null && !var8) {
            b var12 = var1.awq();
            double var13 = (double)var12.xf() - var2;
            double var15 = (double)var12.xj() - var4;
            var6 %= 360.0;
            var10 = -((var6 - 90.0) * Math.PI / 180.0 - Math.atan2(var15, var13));
            if (!var1.dGB.awI()) {
               var10 = Math.random() * Math.PI * 2.0;
            }
         }

         if (var9) {
            this.ccR = var10;
         } else {
            double var18 = var10 - this.ccR;

            while (var18 < -Math.PI) {
               var18 += Math.PI * 2;
            }

            while (var18 >= Math.PI) {
               var18 -= Math.PI * 2;
            }

            var18 = bt.aj(var18, -1.0, 1.0);
            this.ccS += var18 * 0.1;
            this.ccS *= 0.8;
            this.ccR = this.ccR + this.ccS;
         }

         int var20 = (int)((this.ccR / (Math.PI * 2) + 1.0) * (double)this.ccp.size()) % this.ccp.size();

         while (var20 < 0) {
            var20 = (var20 + this.ccp.size()) % this.ccp.size();
         }

         if (var20 != this.ccw) {
            this.ccw = var20;
            TextureUtil.a(this.ccp.get(this.ccw), this.width, this.height, this.ccj, this.cck, false, false);
         }
      }
   }
}
