package net.minecraft.item.crafting;

import net.minecraft.init.Items;
import net.minecraft.inventory.af;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class r extends u {
   public r() {
      super(
         3,
         3,
         new ItemStack[]{
            new ItemStack(Items.cUe),
            new ItemStack(Items.cUe),
            new ItemStack(Items.cUe),
            new ItemStack(Items.cUe),
            new ItemStack(Items.cUx, 0, 32767),
            new ItemStack(Items.cUe),
            new ItemStack(Items.cUe),
            new ItemStack(Items.cUe),
            new ItemStack(Items.cUe)
         },
         new ItemStack(Items.cVp, 0, 0)
      );
   }

   @Override
   public boolean c(af var1, World var2) {
      if (!super.c(var1, var2)) {
         return false;
      } else {
         ItemStack var3 = null;

         for (int var4 = 0; var4 < var1.Zu() && var3 == null; var4++) {
            ItemStack var5 = var1.fi(var4);
            if (var5 != null && var5.bP() == Items.cUx) {
               var3 = var5;
            }
         }

         if (var3 == null) {
            return false;
         } else {
            net.minecraft.world.storage.f var6 = Items.cUx.a(var3, var2);
            return var6 != null && var6.dWA < 4;
         }
      }
   }

   @Override
   public ItemStack a(af var1) {
      ItemStack var2 = null;

      for (int var3 = 0; var3 < var1.Zu() && var2 == null; var3++) {
         ItemStack var4 = var1.fi(var3);
         if (var4 != null && var4.bP() == Items.cUx) {
            var2 = var4;
         }
      }

      var2 = var2.aeS();
      var2.dap = 1;
      if (var2.aeW() == null) {
         var2.u(new net.minecraft.nbt.n());
      }

      var2.aeW().o("map_is_scaling", true);
      return var2;
   }
}
