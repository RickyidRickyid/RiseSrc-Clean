package net.minecraft.util;

import org.apache.commons.lang3.Validate;

public class cj<K, V> extends ci<K, V> {
   private final K dCW;
   private V aUZ;

   public cj(K var1) {
      this.dCW = (K)var1;
   }

   @Override
   public void a(int var1, K var2, V var3) {
      if (this.dCW.equals(var2)) {
         this.aUZ = (V)var3;
      }

      super.a(var1, (K)var2, (V)var3);
   }

   public void auj() {
      Validate.notNull(this.dCW);
   }

   @Override
   public V w(K var1) {
      Object var2 = super.w((K)var1);
      return (V)(var2 == null ? this.aUZ : var2);
   }

   @Override
   public V hT(int var1) {
      Object var2 = super.hT(var1);
      return (V)(var2 == null ? this.aUZ : var2);
   }
}
