package net.minecraft.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ac;
import net.minecraft.nbt.n;
import net.minecraft.util.ad;

public class c extends Entity {
   public final ac cEI;
   public final String cEJ;

   public c(ac var1, String var2, float var3, float var4) {
      super(var1.df());
      this.p(var3, var4);
      this.cEI = var1;
      this.cEJ = var2;
   }

   @Override
   protected void Jm() {
   }

   @Override
   protected void e(n var1) {
   }

   @Override
   protected void d(n var1) {
   }

   @Override
   public boolean UA() {
      return true;
   }

   @Override
   public boolean a(ad var1, float var2) {
      return !this.a(var1) && this.cEI.a(this, var1, var2);
   }

   @Override
   public boolean X(Entity var1) {
      return this == var1 || this.cEI == var1;
   }
}
