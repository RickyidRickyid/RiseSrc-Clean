package net.minecraft.util;

public class ch<K, V> extends ck<K, V> {
   private final V dCT;

   public ch(V var1) {
      this.dCT = (V)var1;
   }

   @Override
   public V w(K var1) {
      Object var2 = super.w((K)var1);
      return (V)(var2 == null ? this.dCT : var2);
   }
}
