package net.minecraft.entity.ai.attributes;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class f implements Serializable, e {
   private final c cEd;
   private final d cEe;
   private final Map<Integer, Set<a>> cEf = Maps.newHashMap();
   private final Map<String, Set<a>> cEg = Maps.newHashMap();
   private final Map<UUID, a> cEh = Maps.newHashMap();
   private double cEi;
   private boolean bTu = true;
   private double cEj;

   public f(c var1, d var2) {
      this.cEd = var1;
      this.cEe = var2;
      this.cEi = var2.Yf();

      for (int var3 = 0; var3 < 3; var3++) {
         this.cEf.put(var3, Sets.newHashSet());
      }
   }

   @Override
   public d Yj() {
      return this.cEe;
   }

   @Override
   public double Yk() {
      return this.cEi;
   }

   @Override
   public void as(double var1) {
      if (var1 != this.Yk()) {
         this.cEi = var1;
         this.Yo();
      }
   }

   @Override
   public Collection<a> eR(int var1) {
      return this.cEf.get(var1);
   }

   @Override
   public Collection<a> Yl() {
      HashSet var1 = Sets.newHashSet();

      for (int var2 = 0; var2 < 3; var2++) {
         var1.addAll(this.eR(var2));
      }

      return var1;
   }

   @Override
   public a h(UUID var1) {
      return this.cEh.get(var1);
   }

   @Override
   public boolean b(a var1) {
      return this.cEh.get(var1.Ya()) != null;
   }

   @Override
   public void c(a var1) {
      if (this.h(var1.Ya()) != null) {
         throw new IllegalArgumentException("Modifier is already applied on this attribute!");
      } else {
         Object var2 = this.cEg.get(var1.getName());
         if (var2 == null) {
            var2 = Sets.newHashSet();
            this.cEg.put(var1.getName(), (Set<a>)var2);
         }

         this.cEf.get(var1.Yb()).add(var1);
         var2.add(var1);
         this.cEh.put(var1.Ya(), var1);
         this.Yo();
      }
   }

   protected void Yo() {
      this.bTu = true;
      this.cEd.b(this);
   }

   @Override
   public void d(a var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         Set var3 = this.cEf.get(var2);
         var3.remove(var1);
      }

      Set var4 = this.cEg.get(var1.getName());
      if (var4 != null) {
         var4.remove(var1);
         if (var4.isEmpty()) {
            this.cEg.remove(var1.getName());
         }
      }

      this.cEh.remove(var1.Ya());
      this.Yo();
   }

   @Override
   public void Ym() {
      Collection var1 = this.Yl();
      if (var1 != null) {
         for (a var3 : Lists.newArrayList(var1)) {
            this.d(var3);
         }
      }
   }

   @Override
   public double Yn() {
      if (this.bTu) {
         this.cEj = this.Yp();
         this.bTu = false;
      }

      return this.cEj;
   }

   private double Yp() {
      double var1 = this.Yk();

      for (a var4 : this.eS(0)) {
         var1 += var4.Yc();
      }

      double var7 = var1;

      for (a var6 : this.eS(1)) {
         var7 += var1 * var6.Yc();
      }

      for (a var9 : this.eS(2)) {
         var7 *= 1.0 + var9.Yc();
      }

      return this.cEe.ar(var7);
   }

   private Collection<a> eS(int var1) {
      try {
         HashSet var2 = Sets.newHashSet(this.eR(var1));

         for (d var3 = this.cEe.Yh(); var3 != null; var3 = var3.Yh()) {
            e var4 = this.cEd.b(var3);
            if (var4 != null) {
               var2.addAll(var4.eR(var1));
            }
         }

         return var2;
      } catch (Throwable var5) {
         throw var5;
      }
   }
}
