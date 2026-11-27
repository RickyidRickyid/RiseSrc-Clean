package net.minecraft.client.settings;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.bj;

public class d implements Comparable<d> {
   private static final List<d> cpr = Lists.newArrayList();
   private static final bj<d> cps = new bj<>();
   private static final Set<String> cpt = Sets.newHashSet();
   private final String cpu;
   private final int cpv;
   private final String cpw;
   private int je;
   private boolean Yk;
   public int cpx;

   public static void ea(int var0) {
      if (var0 != 0) {
         d var1 = cps.hE(var0);
         if (var1 != null) {
            var1.cpx++;
         }
      }
   }

   public static void k(int var0, boolean var1) {
      if (var0 != 0) {
         d var2 = cps.hE(var0);
         if (var2 != null) {
            var2.Yk = var1;
         }
      }
   }

   public static void RN() {
      for (d var1 : cpr) {
         var1.RT();
      }
   }

   public static void RO() {
      cps.DK();

      for (d var1 : cpr) {
         cps.c(var1.je, var1);
      }
   }

   public static Set<String> RP() {
      return cpt;
   }

   public d(String var1, int var2, String var3) {
      this.cpu = var1;
      this.je = var2;
      this.cpv = var2;
      this.cpw = var3;
      cpr.add(this);
      cps.c(var2, this);
      cpt.add(var3);
   }

   public boolean RQ() {
      return this.Yk;
   }

   public String RR() {
      return this.cpw;
   }

   public boolean RS() {
      if (this.cpx == 0) {
         return false;
      } else {
         this.cpx--;
         return true;
      }
   }

   public void az(boolean var1) {
      this.Yk = var1;
   }

   private void RT() {
      this.cpx = 0;
      this.Yk = false;
   }

   public String RU() {
      return this.cpu;
   }

   public int RV() {
      return this.cpv;
   }

   public int cO() {
      return this.je;
   }

   public void eb(int var1) {
      this.je = var1;
   }

   public int b(d var1) {
      int var2 = I18n.b(this.cpw).compareTo(I18n.b(var1.cpw));
      if (var2 == 0) {
         var2 = I18n.b(this.cpu).compareTo(I18n.b(var1.cpu));
      }

      return var2;
   }
}
