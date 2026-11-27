package net.minecraft.util;

import java.util.Random;
import net.minecraft.item.ItemStack;

public class dh extends df {
   private final ItemStack dEl;
   private float dEm;
   private boolean dEn;

   public dh(ItemStack var1, int var2) {
      super(var2);
      this.dEl = var1;
   }

   public ItemStack i(Random var1) {
      ItemStack var2 = this.dEl.aeS();
      if (this.dEm > 0.0F) {
         int var3 = (int)(this.dEm * (float)this.dEl.aef());
         int var4 = var2.aef() - var1.nextInt(var1.nextInt(var3) + 1);
         if (var4 > var3) {
            var4 = var3;
         }

         if (var4 < 1) {
            var4 = 1;
         }

         var2.gf(var4);
      }

      if (this.dEn) {
         net.minecraft.enchantment.l.a(var1, var2, 30);
      }

      return var2;
   }

   public dh bQ(float var1) {
      this.dEm = var1;
      return this;
   }

   public dh auJ() {
      this.dEn = true;
      return this;
   }
}
