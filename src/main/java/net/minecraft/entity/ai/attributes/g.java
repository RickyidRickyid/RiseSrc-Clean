package net.minecraft.entity.ai.attributes;

import net.minecraft.util.bt;

public class g extends b {
   private final double cEk;
   private final double cEl;
   private String description;

   public g(d var1, String var2, double var3, double var5, double var7) {
      super(var1, var2, var3);
      this.cEk = var5;
      this.cEl = var7;
      if (var5 > var7) {
         throw new IllegalArgumentException("Minimum value cannot be bigger than maximum value!");
      } else if (var3 < var5) {
         throw new IllegalArgumentException("Default value cannot be lower than minimum value!");
      } else if (var3 > var7) {
         throw new IllegalArgumentException("Default value cannot be bigger than maximum value!");
      }
   }

   public g ej(String var1) {
      this.description = var1;
      return this;
   }

   public String getDescription() {
      return this.description;
   }

   @Override
   public double ar(double var1) {
      return bt.aj(var1, this.cEk, this.cEl);
   }
}
