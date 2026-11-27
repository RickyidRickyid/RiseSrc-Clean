package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ag extends ad {
   private net.minecraft.tileentity.w cXo;

   public ag() {
      super("container.enderchest", false, 27);
   }

   public void a(net.minecraft.tileentity.w var1) {
      this.cXo = var1;
   }

   public void c(net.minecraft.nbt.v var1) {
      for (int var2 = 0; var2 < this.Zu(); var2++) {
         this.g(var2, null);
      }

      for (int var5 = 0; var5 < var1.afE(); var5++) {
         net.minecraft.nbt.n var3 = var1.gi(var5);
         int var4 = var3.eH("Slot") & 255;
         if (var4 >= 0 && var4 < this.Zu()) {
            this.g(var4, ItemStack.s(var3));
         }
      }
   }

   public net.minecraft.nbt.v adW() {
      net.minecraft.nbt.v var1 = new net.minecraft.nbt.v();

      for (int var2 = 0; var2 < this.Zu(); var2++) {
         ItemStack var3 = this.fi(var2);
         if (var3 != null) {
            net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
            var4.a("Slot", (byte)var2);
            var3.t(var4);
            var1.a(var4);
         }
      }

      return var1;
   }

   @Override
   public boolean v(EntityPlayer var1) {
      return (this.cXo == null || this.cXo.I(var1)) && super.v(var1);
   }

   @Override
   public void w(EntityPlayer var1) {
      if (this.cXo != null) {
         this.cXo.arj();
      }

      super.w(var1);
   }

   @Override
   public void x(EntityPlayer var1) {
      if (this.cXo != null) {
         this.cXo.ark();
      }

      super.x(var1);
      this.cXo = null;
   }
}
