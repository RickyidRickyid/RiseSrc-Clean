package net.minecraft.util;

import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ck<K, V> implements bf<K, V> {
   private static final Logger dCX = LogManager.getLogger();
   protected final Map<K, V> dCY = this.DJ();

   protected Map<K, V> DJ() {
      return Maps.newHashMap();
   }

   @Override
   public V w(K var1) {
      return this.dCY.get(var1);
   }

   @Override
   public void b(K var1, V var2) {
      Validate.notNull(var1);
      Validate.notNull(var2);
      if (this.dCY.containsKey(var1)) {
         dCX.debug("Adding duplicate key '" + var1 + "' to registry");
      }

      this.dCY.put((K)var1, (V)var2);
   }

   public Set<K> auk() {
      return Collections.unmodifiableSet(this.dCY.keySet());
   }

   public boolean containsKey(K var1) {
      return this.dCY.containsKey(var1);
   }

   @Override
   public Iterator<V> iterator() {
      return this.dCY.values().iterator();
   }
}
