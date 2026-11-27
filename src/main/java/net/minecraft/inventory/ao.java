package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ao extends ak {
   private final aj cXI;
   private final EntityPlayer cXJ;
   private int cXK;
   private final net.minecraft.entity.ae cXL;

   public ao(EntityPlayer var1, net.minecraft.entity.ae var2, aj var3, int var4, int var5, int var6) {
      super(var3, var4, var5, var6);
      this.cXJ = var1;
      this.cXL = var2;
      this.cXI = var3;
   }

   @Override
   public boolean H(ItemStack var1) {
      return false;
   }

   @Override
   public ItemStack cf(int var1) {
      if (this.Hv()) {
         this.cXK = this.cXK + Math.min(var1, this.lN().dap);
      }

      return super.cf(var1);
   }

   @Override
   protected void d(ItemStack var1, int var2) {
      this.cXK += var2;
      this.al(var1);
   }

   @Override
   protected void al(ItemStack var1) {
      var1.a(this.cXJ.bes, this.cXJ, this.cXK);
      this.cXK = 0;
   }

   @Override
   public void a(EntityPlayer var1, ItemStack var2) {
      this.al(var2);
      net.minecraft.village.a var3 = this.cXI.adY();
      if (var3 != null) {
         ItemStack var4 = this.cXI.fi(0);
         ItemStack var5 = this.cXI.fi(1);
         if (this.a(var3, var4, var5) || this.a(var3, var5, var4)) {
            this.cXL.a(var3);
            var1.a(net.minecraft.stats.n.dtx);
            if (var4 != null && var4.dap <= 0) {
               var4 = null;
            }

            if (var5 != null && var5.dap <= 0) {
               var5 = null;
            }

            this.cXI.g(0, var4);
            this.cXI.g(1, var5);
         }
      }
   }

   private boolean a(net.minecraft.village.a var1, ItemStack var2, ItemStack var3) {
      ItemStack var4 = var1.auK();
      ItemStack var5 = var1.auL();
      if (var2 != null && var2.bP() == var4.bP()) {
         if (var5 != null && var3 != null && var5.bP() == var3.bP()) {
            var2.dap = var2.dap - var4.dap;
            var3.dap = var3.dap - var5.dap;
            return true;
         }

         if (var5 == null && var3 == null) {
            var2.dap = var2.dap - var4.dap;
            return true;
         }
      }

      return false;
   }
}
