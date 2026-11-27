package net.minecraft.client.gui.inventory;

import java.util.List;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.z;
import net.minecraft.item.ItemStack;

public class a implements z {
   private final net.minecraft.client.d bzh;

   public a(net.minecraft.client.d var1) {
      this.bzh = var1;
   }

   @Override
   public void a(net.minecraft.inventory.b var1, List<ItemStack> var2) {
   }

   @Override
   public void a(net.minecraft.inventory.b var1, int var2, ItemStack var3) {
      this.bzh.bjS.a(var3, var2);
   }

   @Override
   public void a(net.minecraft.inventory.b var1, int var2, int var3) {
   }

   @Override
   public void a(net.minecraft.inventory.b var1, ab var2) {
   }
}
