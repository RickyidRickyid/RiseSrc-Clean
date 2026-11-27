package net.minecraft.entity.monster;

import java.util.Random;

public class as implements net.minecraft.entity.ab {
   public int cIC;

   public void c(Random var1) {
      int var2 = var1.nextInt(5);
      if (var2 <= 1) {
         this.cIC = net.minecraft.potion.a.djM.dkr;
      } else if (var2 <= 2) {
         this.cIC = net.minecraft.potion.a.djQ.dkr;
      } else if (var2 <= 3) {
         this.cIC = net.minecraft.potion.a.djV.dkr;
      } else if (var2 <= 4) {
         this.cIC = net.minecraft.potion.a.djZ.dkr;
      }
   }
}
