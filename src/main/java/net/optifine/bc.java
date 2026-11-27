package net.optifine;

import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.util.bq;

public class bc extends TreeSet {
   private final bq egY = new bq();
   private int dTR = Integer.MIN_VALUE;
   private int dTT = Integer.MIN_VALUE;
   private int dTU = Integer.MIN_VALUE;
   private int dTW = Integer.MIN_VALUE;
   private static final int egZ = Integer.MIN_VALUE;

   public bc(Set var1) {
      this.addAll(var1);
   }

   @Override
   public boolean contains(Object var1) {
      if (!(var1 instanceof net.minecraft.world.s var2)) {
         return false;
      } else {
         Set var3 = this.a(var2, false);
         return var3 != null && var3.contains(var2);
      }
   }

   @Override
   public boolean add(Object var1) {
      if (!(var1 instanceof net.minecraft.world.s var2)) {
         return false;
      } else if (var2 == null) {
         return false;
      } else {
         Set var3 = this.a(var2, true);
         boolean var4 = var3.add(var2);
         boolean var5 = super.add(var1);
         if (var4 != var5) {
            throw new IllegalStateException("Added: " + var4 + ", addedParent: " + var5);
         } else {
            return var5;
         }
      }
   }

   @Override
   public boolean remove(Object var1) {
      if (!(var1 instanceof net.minecraft.world.s var2)) {
         return false;
      } else {
         Set var3 = this.a(var2, false);
         if (var3 == null) {
            return false;
         } else {
            boolean var4 = var3.remove(var2);
            boolean var5 = super.remove(var2);
            if (var4 != var5) {
               throw new IllegalStateException("Added: " + var4 + ", addedParent: " + var5);
            } else {
               return var5;
            }
         }
      }
   }

   private Set a(net.minecraft.world.s var1, boolean var2) {
      if (var1 == null) {
         return null;
      } else {
         net.minecraft.util.b var3 = var1.dFS;
         int var4 = var3.xf() >> 4;
         int var5 = var3.xj() >> 4;
         return this.f(var4, var5, var2);
      }
   }

   private Set f(int var1, int var2, boolean var3) {
      long var4 = net.minecraft.world.b.aM(var1, var2);
      HashSet var6 = (HashSet)this.egY.B(var4);
      if (var6 == null && var3) {
         var6 = new HashSet();
         this.egY.a(var4, var6);
      }

      return var6;
   }

   @Override
   public Iterator iterator() {
      if (this.dTR == Integer.MIN_VALUE) {
         return super.iterator();
      } else if (this.size() <= 0) {
         return Iterators.emptyIterator();
      } else {
         int var1 = this.dTR >> 4;
         int var2 = this.dTT >> 4;
         int var3 = this.dTU >> 4;
         int var4 = this.dTW >> 4;
         ArrayList var5 = new ArrayList();

         for (int var6 = var1; var6 <= var3; var6++) {
            for (int var7 = var2; var7 <= var4; var7++) {
               Set var8 = this.f(var6, var7, false);
               if (var8 != null) {
                  var5.add(var8.iterator());
               }
            }
         }

         if (var5.size() <= 0) {
            return Iterators.emptyIterator();
         } else {
            return var5.size() == 1 ? (Iterator)var5.get(0) : Iterators.concat(var5.iterator());
         }
      }
   }

   public void I(int var1, int var2, int var3, int var4) {
      this.dTR = Math.min(var1, var3);
      this.dTT = Math.min(var2, var4);
      this.dTU = Math.max(var1, var3);
      this.dTW = Math.max(var2, var4);
   }

   public void aCt() {
      this.dTR = Integer.MIN_VALUE;
      this.dTT = Integer.MIN_VALUE;
      this.dTU = Integer.MIN_VALUE;
      this.dTW = Integer.MIN_VALUE;
   }
}
