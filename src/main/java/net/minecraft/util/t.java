package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class t extends p {
   private final String dxF;
   private final Object[] dxG;
   private final Object dxH = new Object();
   private long dxI = -1L;
   List<ba> csK = Lists.newArrayList();
   public static final Pattern dxJ = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");

   public t(String var1, Object... var2) {
      this.dxF = var1;
      this.dxG = var2;

      for (Object var6 : var2) {
         if (var6 instanceof ba) {
            ((ba)var6).asb().b(this.asb());
         }
      }
   }

   synchronized void uK() {
      synchronized (this.dxH) {
         long var2 = cr.aut();
         if (var2 == this.dxI) {
            return;
         }

         this.dxI = var2;
         this.csK.clear();
      }

      try {
         this.gd(cr.go(this.dxF));
      } catch (u var6) {
         this.csK.clear();

         try {
            this.gd(cr.gp(this.dxF));
         } catch (u var5) {
            throw var6;
         }
      }
   }

   protected void gd(String var1) {
      boolean var2 = false;
      Matcher var3 = dxJ.matcher(var1);
      int var4 = 0;
      int var5 = 0;

      try {
         while (var3.find(var5)) {
            int var7 = var3.start();
            int var6 = var3.end();
            if (var7 > var5) {
               s var8 = new s(String.format(var1.substring(var5, var7)));
               var8.asb().b(this.asb());
               this.csK.add(var8);
            }

            String var14 = var3.group(2);
            String var9 = var1.substring(var7, var6);
            if ("%".equals(var14) && "%%".equals(var9)) {
               s var15 = new s("%");
               var15.asb().b(this.asb());
               this.csK.add(var15);
            } else {
               if (!"s".equals(var14)) {
                  throw new u(this, "Unsupported format: '" + var9 + "'");
               }

               String var10 = var3.group(1);
               int var11 = var10 != null ? Integer.parseInt(var10) - 1 : var4++;
               if (var11 < this.dxG.length) {
                  this.csK.add(this.hw(var11));
               }
            }

            var5 = var6;
         }

         if (var5 < var1.length()) {
            s var13 = new s(String.format(var1.substring(var5)));
            var13.asb().b(this.asb());
            this.csK.add(var13);
         }
      } catch (IllegalFormatException var12) {
         throw new u(this, var12);
      }
   }

   private ba hw(int var1) {
      if (var1 >= this.dxG.length) {
         throw new u(this, var1);
      } else {
         Object var2 = this.dxG[var1];
         Object var3;
         if (var2 instanceof ba) {
            var3 = (ba)var2;
         } else {
            var3 = new s(var2 == null ? "null" : var2.toString());
            ((ba)var3).asb().b(this.asb());
         }

         return (ba)var3;
      }
   }

   @Override
   public ba a(v var1) {
      super.a(var1);

      for (Object var5 : this.dxG) {
         if (var5 instanceof ba) {
            ((ba)var5).asb().b(this.asb());
         }
      }

      if (this.dxI > -1L) {
         for (ba var7 : this.csK) {
            var7.asb().b(var1);
         }
      }

      return this;
   }

   @Override
   public Iterator<ba> iterator() {
      this.uK();
      return Iterators.concat(c(this.csK), c(this.dxD));
   }

   @Override
   public String arV() {
      this.uK();
      StringBuilder var1 = new StringBuilder();

      for (ba var3 : this.csK) {
         var1.append(var3.arV());
      }

      return var1.toString();
   }

   public t asf() {
      Object[] var1 = new Object[this.dxG.length];

      for (int var2 = 0; var2 < this.dxG.length; var2++) {
         if (this.dxG[var2] instanceof ba) {
            var1[var2] = ((ba)this.dxG[var2]).arX();
         } else {
            var1[var2] = this.dxG[var2];
         }
      }

      t var5 = new t(this.dxF, var1);
      var5.a(this.asb().ass());

      for (ba var4 : this.asa()) {
         var5.n(var4.arX());
      }

      return var5;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof t var2) ? false : Arrays.equals(this.dxG, var2.dxG) && this.dxF.equals(var2.dxF) && super.equals(var1);
      }
   }

   @Override
   public int hashCode() {
      int var1 = super.hashCode();
      var1 = 31 * var1 + this.dxF.hashCode();
      return 31 * var1 + Arrays.hashCode(this.dxG);
   }

   @Override
   public String toString() {
      return "TranslatableComponent{key='" + this.dxF + "', args=" + Arrays.toString(this.dxG) + ", siblings=" + this.dxD + ", style=" + this.asb() + "}";
   }

   public String Ty() {
      return this.dxF;
   }

   public Object[] asg() {
      return this.dxG;
   }
}
