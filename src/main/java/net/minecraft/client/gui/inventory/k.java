package net.minecraft.client.gui.inventory;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ak;
import net.minecraft.item.ItemStack;

class k extends net.minecraft.inventory.b {
   public List<ItemStack> bAq = Lists.newArrayList();

   public k(EntityPlayer var1) {
      net.minecraft.entity.player.g var2 = var1.cLn;

      for (int var3 = 0; var3 < 5; var3++) {
         for (int var4 = 0; var4 < 9; var4++) {
            this.c(new ak(j.bAg, var3 * 9 + var4, 9 + var4 * 18, 18 + var3 * 18));
         }
      }

      for (int var5 = 0; var5 < 9; var5++) {
         this.c(new ak(var2, var5, 9 + var5 * 18, 112));
      }

      this.W(0.0F);
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return true;
   }

   public void W(float var1) {
      int var2 = (this.bAq.size() + 9 - 1) / 9 - 5;
      int var3 = (int)((double)(var1 * (float)var2) + 0.5);
      if (var3 < 0) {
         var3 = 0;
      }

      for (int var4 = 0; var4 < 5; var4++) {
         for (int var5 = 0; var5 < 9; var5++) {
            int var6 = var5 + (var4 + var3) * 9;
            if (var6 >= 0 && var6 < this.bAq.size()) {
               j.bAg.g(var5 + var4 * 9, this.bAq.get(var6));
            } else {
               j.bAg.g(var5 + var4 * 9, null);
            }
         }
      }
   }

   public boolean Hu() {
      return this.bAq.size() > 45;
   }

   @Override
   protected void a(int var1, int var2, boolean var3, EntityPlayer var4) {
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      if (var2 >= this.cWa.size() - 9 && var2 < this.cWa.size()) {
         ak var3 = this.cWa.get(var2);
         if (var3 != null && var3.Hv()) {
            var3.I(null);
         }
      }

      return null;
   }

   @Override
   public boolean a(ItemStack var1, ak var2) {
      return var2.cXC > 90;
   }

   @Override
   public boolean b(ak var1) {
      return var1.cXz instanceof net.minecraft.entity.player.g || var1.cXC > 90 && var1.cXB <= 162;
   }
}
