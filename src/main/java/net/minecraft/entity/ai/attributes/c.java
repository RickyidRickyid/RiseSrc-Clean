package net.minecraft.entity.ai.attributes;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.server.management.LowerStringMap;

public abstract class c {
   protected final Map<d, e> cEa = Maps.newHashMap();
   protected final Map<String, e> cEb = new LowerStringMap<>();
   protected final Multimap<d, d> cEc = HashMultimap.create();

   public e b(d var1) {
      return this.cEa.get(var1);
   }

   public e ei(String var1) {
      return this.cEb.get(var1);
   }

   public e c(d var1) {
      if (this.cEb.containsKey(var1.Ye())) {
         throw new IllegalArgumentException("Attribute is already registered!");
      } else {
         e var2 = this.d(var1);
         this.cEb.put(var1.Ye(), var2);
         this.cEa.put(var1, var2);

         for (d var3 = var1.Yh(); var3 != null; var3 = var3.Yh()) {
            this.cEc.put(var3, var1);
         }

         return var2;
      }
   }

   protected abstract e d(d var1);

   public Collection<e> Yi() {
      return this.cEb.values();
   }

   public void b(e var1) {
   }

   public void a(Multimap<String, a> var1) {
      for (Entry var3 : var1.entries()) {
         e var4 = this.ei((String)var3.getKey());
         if (var4 != null) {
            var4.d((a)var3.getValue());
         }
      }
   }

   public void b(Multimap<String, a> var1) {
      for (Entry var3 : var1.entries()) {
         e var4 = this.ei((String)var3.getKey());
         if (var4 != null) {
            var4.d((a)var3.getValue());
            var4.c((a)var3.getValue());
         }
      }
   }
}
