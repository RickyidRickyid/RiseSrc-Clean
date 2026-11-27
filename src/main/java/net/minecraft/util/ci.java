package net.minecraft.util;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.Iterator;
import java.util.Map;

public class ci<K, V> extends ck<K, V> implements bd<V> {
   protected final cg<V> dCU = new cg<>();
   protected final Map<V, K> dCV = ((BiMap)this.dCY).inverse();

   public void a(int var1, K var2, V var3) {
      this.dCU.a((V)var3, var1);
      this.b((K)var2, (V)var3);
   }

   @Override
   protected Map<K, V> DJ() {
      return HashBiMap.create();
   }

   @Override
   public V w(K var1) {
      return super.w((K)var1);
   }

   public K y(V var1) {
      return this.dCV.get(var1);
   }

   @Override
   public boolean containsKey(K var1) {
      return super.containsKey((K)var1);
   }

   public int z(V var1) {
      return this.dCU.x((V)var1);
   }

   public V hT(int var1) {
      return this.dCU.hS(var1);
   }

   @Override
   public Iterator<V> iterator() {
      return this.dCU.iterator();
   }
}
