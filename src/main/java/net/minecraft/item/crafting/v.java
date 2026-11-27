package net.minecraft.item.crafting;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.inventory.af;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class v implements d {
   private final ItemStack daY;
   private final List<ItemStack> daZ;

   public v(ItemStack var1, List<ItemStack> var2) {
      this.daY = var1;
      this.daZ = var2;
   }

   @Override
   public ItemStack afp() {
      return this.daY;
   }

   @Override
   public ItemStack[] b(af var1) {
      ItemStack[] var2 = new ItemStack[var1.Zu()];

      for (int var3 = 0; var3 < var2.length; var3++) {
         ItemStack var4 = var1.fi(var3);
         if (var4 != null && var4.bP().aem()) {
            var2[var3] = new ItemStack(var4.bP().ael());
         }
      }

      return var2;
   }

   @Override
   public boolean c(af var1, World var2) {
      ArrayList var3 = Lists.newArrayList(this.daZ);

      for (int var4 = 0; var4 < var1.getHeight(); var4++) {
         for (int var5 = 0; var5 < var1.getWidth(); var5++) {
            ItemStack var6 = var1.au(var5, var4);
            if (var6 != null) {
               boolean var7 = false;

               for (ItemStack var9 : var3) {
                  if (var6.bP() == var9.bP() && (var9.yP() == 32767 || var6.yP() == var9.yP())) {
                     var7 = true;
                     var3.remove(var9);
                     break;
                  }
               }

               if (!var7) {
                  return false;
               }
            }
         }
      }

      return var3.isEmpty();
   }

   @Override
   public ItemStack a(af var1) {
      return this.daY.aeS();
   }

   @Override
   public int afo() {
      return this.daZ.size();
   }
}
