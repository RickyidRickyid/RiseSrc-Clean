package net.optifine.shaders;

import java.util.ArrayList;
import java.util.List;

public class v {
   private final List<s> ezl = new ArrayList<>();
   private final s ezm = this.a("", u.eze, true);

   public s a(String var1, u var2, s var3) {
      int var4 = this.ezl.size();
      s var5 = new s(var4, var1, var2, var3);
      this.ezl.add(var5);
      return var5;
   }

   private s a(String var1, u var2, boolean var3) {
      int var4 = this.ezl.size();
      s var5 = new s(var4, var1, var2, var3);
      this.ezl.add(var5);
      return var5;
   }

   public s a(String var1, s var2) {
      return this.a(var1, u.ezg, var2);
   }

   public s iE(String var1) {
      return this.a(var1, u.ezi, this.ezm);
   }

   public s iF(String var1) {
      return this.a(var1, u.ezh, this.ezm);
   }

   public s b(String var1, s var2) {
      return this.a(var1, u.ezf, var2);
   }

   public s iG(String var1) {
      return this.a(var1, u.eze, true);
   }

   public s[] R(String var1, int var2) {
      s[] var3 = new s[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         String var5 = var4 == 0 ? var1 : var1 + var4;
         var3[var4] = this.iE(var5);
      }

      return var3;
   }

   public s[] S(String var1, int var2) {
      s[] var3 = new s[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         String var5 = var4 == 0 ? var1 : var1 + var4;
         var3[var4] = this.iF(var5);
      }

      return var3;
   }

   public s aFC() {
      return this.ezm;
   }

   public int akS() {
      return this.ezl.size();
   }

   public s iH(String var1) {
      if (var1 == null) {
         return null;
      } else {
         for (int var2 = 0; var2 < this.ezl.size(); var2++) {
            s var3 = this.ezl.get(var2);
            String var4 = var3.getName();
            if (var4.equals(var1)) {
               return var3;
            }
         }

         return null;
      }
   }

   public String[] aFD() {
      String[] var1 = new String[this.ezl.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = this.ezl.get(var2).getName();
      }

      return var1;
   }

   public s[] aFE() {
      return this.ezl.toArray(new s[this.ezl.size()]);
   }

   public s[] a(s var1, s var2) {
      int var3 = var1.PK();
      int var4 = var2.PK();
      if (var3 > var4) {
         int var5 = var3;
         var3 = var4;
         var4 = var5;
      }

      s[] var7 = new s[var4 - var3 + 1];

      for (int var6 = 0; var6 < var7.length; var6++) {
         var7[var6] = this.ezl.get(var3 + var6);
      }

      return var7;
   }

   @Override
   public String toString() {
      return this.ezl.toString();
   }
}
