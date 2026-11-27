package net.optifine.util;

import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Properties;
import java.util.Set;

public class af extends Properties {
   private final Set<Object> eQE = new LinkedHashSet<>();

   @Override
   public synchronized Object put(Object var1, Object var2) {
      this.eQE.add(var1);
      return super.put(var1, var2);
   }

   @Override
   public Set<Object> keySet() {
      Set var1 = super.keySet();
      this.eQE.retainAll(var1);
      return Collections.unmodifiableSet(this.eQE);
   }

   @Override
   public synchronized Enumeration<Object> keys() {
      return Collections.enumeration(this.keySet());
   }
}
