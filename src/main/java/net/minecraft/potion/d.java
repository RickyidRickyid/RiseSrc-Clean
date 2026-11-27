package net.minecraft.potion;

import hackclient.rise.PotionExtenderModule;
import hackclient.rise.aeh;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.n;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class d implements aeh {
   private static final Logger dky = LogManager.getLogger();
   public final int dkz;
   public int cKg;
   public int dkA;
   public boolean dkB;
   public boolean dkC;
   private boolean dkD;
   private boolean dkE;

   public d(int var1, int var2) {
      this(var1, var2, 0);
   }

   public d(int var1, int var2, int var3) {
      this(var1, var2, var3, false, true);
   }

   public d(int var1, int var2, int var3, boolean var4, boolean var5) {
      this.dkz = var1;
      this.cKg = var2;
      this.dkA = var3;
      this.dkC = var4;
      this.dkE = var5;
   }

   public d(d var1) {
      this.dkz = var1.dkz;
      this.cKg = var1.cKg;
      this.dkA = var1.dkA;
      this.dkC = var1.dkC;
      this.dkE = var1.dkE;
   }

   public void g(d var1) {
      if (this.dkz != var1.dkz) {
         dky.warn("This method should only be called for matching effects!");
      }

      if (var1.dkA > this.dkA) {
         this.dkA = var1.dkA;
         this.cKg = var1.cKg;
      } else if (var1.dkA == this.dkA && this.cKg < var1.cKg) {
         this.cKg = var1.cKg;
      } else if (!var1.dkC && this.dkC) {
         this.dkC = var1.dkC;
      }

      this.dkE = var1.dkE;
   }

   public int ajQ() {
      return this.dkz;
   }

   public int getDuration() {
      return this.cKg;
   }

   public int ajR() {
      return this.dkA;
   }

   public void bW(boolean var1) {
      this.dkB = var1;
   }

   public boolean ajS() {
      return this.dkC;
   }

   public boolean ajT() {
      return this.dkE;
   }

   public boolean aa(EntityLivingBase var1) {
      if (this.cKg > 0) {
         if (this.dkz < a.djJ.length) {
            if (a.djJ[this.dkz].aw(this.cKg, this.dkA)) {
               this.ab(var1);
            }

            this.ajU();
         } else {
            this.cKg = 0;
         }
      }

      return this.cKg > 0;
   }

   private int ajU() {
      PotionExtenderModule var1 = this.e(PotionExtenderModule.class);
      return var1 != null && var1.isEnabled() && var1.DW.containsKey(this) ? this.cKg : --this.cKg;
   }

   public void ab(EntityLivingBase var1) {
      if (this.cKg > 0) {
         a.djJ[this.dkz].b(var1, this.dkA);
      }
   }

   public String ajV() {
      return a.djJ[this.dkz].getName();
   }

   @Override
   public int hashCode() {
      return this.dkz;
   }

   @Override
   public String toString() {
      String var1 = "";
      if (this.ajR() > 0) {
         var1 = this.ajV() + " x " + (this.ajR() + 1) + ", Duration: " + this.getDuration();
      } else {
         var1 = this.ajV() + ", Duration: " + this.getDuration();
      }

      if (this.dkB) {
         var1 = var1 + ", Splash: true";
      }

      if (!this.dkE) {
         var1 = var1 + ", Particles: false";
      }

      return a.djJ[this.dkz].ajN() ? "(" + var1 + ")" : var1;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof d var2)
         ? false
         : this.dkz == var2.dkz && this.dkA == var2.dkA && this.cKg == var2.cKg && this.dkB == var2.dkB && this.dkC == var2.dkC;
   }

   public n z(n var1) {
      var1.a("Id", (byte)this.ajQ());
      var1.a("Amplifier", (byte)this.ajR());
      var1.B("Duration", this.getDuration());
      var1.o("Ambient", this.ajS());
      var1.o("ShowParticles", this.ajT());
      return var1;
   }

   public static d A(n var0) {
      byte var1 = var0.eH("Id");
      if (var1 >= 0 && var1 < a.djJ.length && a.djJ[var1] != null) {
         byte var2 = var0.eH("Amplifier");
         int var3 = var0.eJ("Duration");
         boolean var4 = var0.eR("Ambient");
         boolean var5 = true;
         if (var0.C("ShowParticles", 1)) {
            var5 = var0.eR("ShowParticles");
         }

         return new d(var1, var3, var2, var4, var5);
      } else {
         return null;
      }
   }

   public void bX(boolean var1) {
      this.dkD = var1;
   }

   public boolean ajW() {
      return this.dkD;
   }
}
