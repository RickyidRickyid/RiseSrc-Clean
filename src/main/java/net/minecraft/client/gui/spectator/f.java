package net.minecraft.client.gui.spectator;

import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

public class f {
   private static final b bAN = new h();
   private static final b bAO = new i(-1, true);
   private static final b bAP = new i(1, true);
   private static final b bAQ = new i(1, false);
   public static final b bAR = new g();
   private final c bAS;
   private final List<net.minecraft.client.gui.spectator.categories.a> bAT = Lists.newArrayList();
   private d bAU = new a();
   private int bAV = -1;
   int bAW;

   public f(c var1) {
      this.bAS = var1;
   }

   public b ci(int var1) {
      int var2 = var1 + this.bAW * 6;
      return this.bAW > 0 && var1 == 0
         ? bAO
         : (
            var1 == 7
               ? (var2 < this.bAU.Hz().size() ? bAP : bAQ)
               : (var1 == 8 ? bAN : (var2 >= 0 && var2 < this.bAU.Hz().size() ? (b)Objects.firstNonNull(this.bAU.Hz().get(var2), bAR) : bAR))
         );
   }

   public List<b> HD() {
      ArrayList var1 = Lists.newArrayList();

      for (int var2 = 0; var2 <= 8; var2++) {
         var1.add(this.ci(var2));
      }

      return var1;
   }

   public b HE() {
      return this.ci(this.bAV);
   }

   public d HF() {
      return this.bAU;
   }

   public void cj(int var1) {
      b var2 = this.ci(var1);
      if (var2 != bAR) {
         if (this.bAV == var1 && var2.HC()) {
            var2.b(this);
         } else {
            this.bAV = var1;
         }
      }
   }

   public void HG() {
      this.bAS.a(this);
   }

   public int HH() {
      return this.bAV;
   }

   public void a(d var1) {
      this.bAT.add(this.HI());
      this.bAU = var1;
      this.bAV = -1;
      this.bAW = 0;
   }

   public net.minecraft.client.gui.spectator.categories.a HI() {
      return new net.minecraft.client.gui.spectator.categories.a(this.bAU, this.HD(), this.bAV);
   }
}
