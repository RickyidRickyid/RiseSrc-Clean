package net.minecraft.entity.ai.attributes;

import com.google.common.collect.Sets;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.management.LowerStringMap;

public class h extends c implements Serializable {
   private final Set<e> cEm = Sets.newHashSet();
   protected final Map<String, e> cEn = new LowerStringMap<>();

   public f e(d var1) {
      return (f)super.b(var1);
   }

   public f ek(String var1) {
      e var2 = super.ei(var1);
      if (var2 == null) {
         var2 = this.cEn.get(var1);
      }

      return (f)var2;
   }

   @Override
   public e c(d var1) {
      e var2 = super.c(var1);
      if (var1 instanceof g && ((g)var1).getDescription() != null) {
         this.cEn.put(((g)var1).getDescription(), var2);
      }

      return var2;
   }

   @Override
   protected e d(d var1) {
      return new f(this, var1);
   }

   @Override
   public void b(e var1) {
      if (var1.Yj().Yg()) {
         this.cEm.add(var1);
      }

      for (d var3 : this.cEc.get(var1.Yj())) {
         f var4 = this.e(var3);
         if (var4 != null) {
            var4.Yo();
         }
      }
   }

   public Set<e> Yq() {
      return this.cEm;
   }

   public Collection<e> Yr() {
      HashSet var1 = Sets.newHashSet();

      for (e var3 : this.Yi()) {
         if (var3.Yj().Yg()) {
            var1.add(var3);
         }
      }

      return var1;
   }
}
