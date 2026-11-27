package net.minecraft.entity.ai;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;

public class bb extends bf {
   private int cDp;
   private final net.minecraft.entity.passive.z cDq;

   public bb(net.minecraft.entity.passive.z var1) {
      super(var1, net.minecraft.entity.passive.z.class, 3.0F, 0.02F);
      this.cDq = var1;
   }

   @Override
   public void Xs() {
      super.Xs();
      if (this.cDq.ack() && this.cDB instanceof net.minecraft.entity.passive.z && ((net.minecraft.entity.passive.z)this.cDB).acl()) {
         this.cDp = 10;
      } else {
         this.cDp = 0;
      }
   }

   @Override
   public void Xr() {
      super.Xr();
      if (this.cDp > 0) {
         this.cDp--;
         if (this.cDp == 0) {
            net.minecraft.inventory.ad var1 = this.cDq.aci();

            for (int var2 = 0; var2 < var1.Zu(); var2++) {
               ItemStack var3 = var1.fi(var2);
               ItemStack var4 = null;
               if (var3 != null) {
                  Item var5 = var3.bP();
                  if ((var5 == Items.cTj || var5 == Items.cVm || var5 == Items.cVl) && var3.dap > 3) {
                     int var12 = var3.dap / 2;
                     var3.dap -= var12;
                     var4 = new ItemStack(var5, var12, var3.yP());
                  } else if (var5 == Items.cTi && var3.dap > 5) {
                     int var6 = var3.dap / 2 / 3 * 3;
                     int var7 = var6 / 3;
                     var3.dap -= var6;
                     var4 = new ItemStack(Items.cTj, var7, 0);
                  }

                  if (var3.dap <= 0) {
                     var1.g(var2, null);
                  }
               }

               if (var4 != null) {
                  double var11 = this.cDq.gX - 0.3F + (double)this.cDq.getEyeHeight();
                  net.minecraft.entity.item.i var13 = new net.minecraft.entity.item.i(this.cDq.bes, this.cDq.gW, var11, this.cDq.gY, var4);
                  float var8 = 0.3F;
                  float var9 = this.cDq.pp;
                  float var10 = this.cDq.po;
                  var13.uf = (double)(-bt.bx(var9 / 180.0F * (float) Math.PI) * bt.bB(var10 / 180.0F * (float) Math.PI) * 0.3F);
                  var13.uh = (double)(bt.bB(var9 / 180.0F * (float) Math.PI) * bt.bB(var10 / 180.0F * (float) Math.PI) * 0.3F);
                  var13.ug = (double)(-bt.bx(var10 / 180.0F * (float) Math.PI) * 0.3F + 0.1F);
                  var13.YZ();
                  this.cDq.bes.H(var13);
                  break;
               }
            }
         }
      }
   }
}
