package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

public abstract class p implements ba {
   protected List<ba> dxD = Lists.newArrayList();
   private v dxE;

   @Override
   public ba n(ba var1) {
      var1.asb().b(this.asb());
      this.dxD.add(var1);
      return this;
   }

   @Override
   public List<ba> asa() {
      return this.dxD;
   }

   @Override
   public ba gc(String var1) {
      return this.n(new s(var1));
   }

   @Override
   public ba a(v var1) {
      this.dxE = var1;

      for (ba var3 : this.dxD) {
         var3.asb().b(this.asb());
      }

      return this;
   }

   @Override
   public v asb() {
      if (this.dxE == null) {
         this.dxE = new v();

         for (ba var2 : this.dxD) {
            var2.asb().b(this.dxE);
         }
      }

      return this.dxE;
   }

   @Override
   public Iterator<ba> iterator() {
      return Iterators.concat(Iterators.forArray(new p[]{this}), c(this.dxD));
   }

   @Override
   public final String asc() {
      StringBuilder var1 = new StringBuilder();

      for (ba var3 : this) {
         var1.append(var3.arV());
      }

      return var1.toString();
   }

   @Override
   public final String getFormattedText() {
      StringBuilder var1 = new StringBuilder();

      for (ba var3 : this) {
         var1.append(var3.asb().asq());
         var1.append(var3.arV());
         var1.append(an.dzx);
      }

      return var1.toString();
   }

   public static Iterator<ba> c(Iterable<ba> var0) {
      Iterator var1 = Iterators.concat(Iterators.transform(var0.iterator(), new q()));
      return Iterators.transform(var1, new r());
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof p var2) ? false : this.dxD.equals(var2.dxD) && this.asb().equals(var2.asb());
      }
   }

   @Override
   public int hashCode() {
      return 31 * this.dxE.hashCode() + this.dxD.hashCode();
   }

   @Override
   public String toString() {
      return "BaseComponent{style=" + this.dxE + ", siblings=" + this.dxD + "}";
   }
}
