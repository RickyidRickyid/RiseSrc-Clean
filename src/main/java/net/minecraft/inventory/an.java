package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;

public class an extends ak {
   private final EntityPlayer cXG;
   private int cXH;

   public an(EntityPlayer var1, ab var2, int var3, int var4, int var5) {
      super(var2, var3, var4, var5);
      this.cXG = var1;
   }

   @Override
   public boolean H(ItemStack var1) {
      return false;
   }

   @Override
   public ItemStack cf(int var1) {
      if (this.Hv()) {
         this.cXH = this.cXH + Math.min(var1, this.lN().dap);
      }

      return super.cf(var1);
   }

   @Override
   public void a(EntityPlayer var1, ItemStack var2) {
      this.al(var2);
      super.a(var1, var2);
   }

   @Override
   protected void d(ItemStack var1, int var2) {
      this.cXH += var2;
      this.al(var1);
   }

   @Override
   protected void al(ItemStack var1) {
      var1.a(this.cXG.bes, this.cXG, this.cXH);
      if (!this.cXG.bes.dGM) {
         int var2 = this.cXH;
         float var3 = net.minecraft.item.crafting.c.afm().aN(var1);
         if (var3 == 0.0F) {
            var2 = 0;
         } else if (var3 < 1.0F) {
            int var4 = bt.bL((float)var2 * var3);
            if (var4 < bt.bM((float)var2 * var3) && Math.random() < (double)((float)var2 * var3 - (float)var4)) {
               var4++;
            }

            var2 = var4;
         }

         while (var2 > 0) {
            int var5 = net.minecraft.entity.item.w.fl(var2);
            var2 -= var5;
            this.cXG.bes.H(new net.minecraft.entity.item.w(this.cXG.bes, this.cXG.gW, this.cXG.gX + 0.5, this.cXG.gY + 0.5, var5));
         }
      }

      this.cXH = 0;
      if (var1.bP() == Items.cSD) {
         this.cXG.a(net.minecraft.stats.b.drZ);
      }

      if (var1.bP() == Items.cUp) {
         this.cXG.a(net.minecraft.stats.b.dse);
      }
   }
}
