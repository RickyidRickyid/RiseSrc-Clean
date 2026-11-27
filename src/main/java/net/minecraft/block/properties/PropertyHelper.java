package net.minecraft.block.properties;

import com.google.common.base.Objects;

public abstract class PropertyHelper<T extends Comparable<T>> implements IProperty<T> {
   private final Class<T> biF;
   private final String biG;

   protected PropertyHelper(String var1, Class<T> var2) {
      this.biF = var2;
      this.biG = var1;
   }

   @Override
   public String getName() {
      return this.biG;
   }

   @Override
   public Class<T> Ay() {
      return this.biF;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("name", this.biG).add("clazz", this.biF).add("values", this.Ax()).toString();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         PropertyHelper var2 = (PropertyHelper)var1;
         return this.biF.equals(var2.biF) && this.biG.equals(var2.biG);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return 31 * this.biF.hashCode() + this.biG.hashCode();
   }
}
