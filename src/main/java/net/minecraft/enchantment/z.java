package net.minecraft.enchantment;

import net.minecraft.item.Item;
import net.minecraft.item.ai;
import net.minecraft.item.be;
import net.minecraft.item.cp;
import net.minecraft.item.cq;

public enum z {
   cuu,
   cuv,
   cuw,
   cux,
   cuy,
   cuz,
   cuA,
   cuB,
   cuC,
   cuD,
   cuE;

   public boolean i(Item var1) {
      if (this == cuu) {
         return true;
      } else if (this == cuD && var1.aeg()) {
         return true;
      } else if (var1 instanceof net.minecraft.item.y) {
         if (this == cuv) {
            return true;
         } else {
            net.minecraft.item.y var2 = (net.minecraft.item.y)var1;
            return var2.cYX == 0 ? this == cuz : (var2.cYX == 2 ? this == cux : (var2.cYX == 1 ? this == cuy : var2.cYX == 3 && this == cuw));
         }
      } else {
         return var1 instanceof cp ? this == cuA : (var1 instanceof cq ? this == cuB : (var1 instanceof ai ? this == cuE : var1 instanceof be && this == cuC));
      }
   }
}
