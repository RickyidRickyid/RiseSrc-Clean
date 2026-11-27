package net.minecraft.stats;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import net.minecraft.util.an;
import net.minecraft.util.ba;
import net.minecraft.util.bc;
import net.minecraft.util.s;

public class f {
   public final String dsD;
   private final ba dsE;
   public boolean dsF;
   private final d dsG;
   private final net.minecraft.scoreboard.b dsH;
   private Class<? extends bc> dsI;
   static final NumberFormat dsJ = NumberFormat.getIntegerInstance(Locale.US);
   public static d dsK = new g();
   static final DecimalFormat dsL = new DecimalFormat("########0.00");
   public static d dsM = new h();
   public static d dsN = new i();
   public static d dsO = new j();

   public f(String var1, ba var2, d var3) {
      this.dsD = var1;
      this.dsE = var2;
      this.dsG = var3;
      this.dsH = new e(this);
      net.minecraft.scoreboard.b.dmF.put(this.dsH.getName(), this.dsH);
   }

   public f(String var1, ba var2) {
      this(var1, var2, dsK);
   }

   public f aqe() {
      this.dsF = true;
      return this;
   }

   public f aqd() {
      if (n.dsR.containsKey(this.dsD)) {
         throw new RuntimeException("Duplicate stat id: \"" + n.dsR.get(this.dsD).dsE + "\" and \"" + this.dsE + "\" at id " + this.dsD);
      } else {
         n.dsS.add(this);
         n.dsR.put(this.dsD, this);
         return this;
      }
   }

   public boolean aqa() {
      return false;
   }

   public String hj(int var1) {
      return this.dsG.hj(var1);
   }

   public ba aqb() {
      ba var1 = this.dsE.arX();
      var1.asb().b(an.dzi);
      var1.asb().a(new net.minecraft.event.c(net.minecraft.event.d.cOl, new s(this.dsD)));
      return var1;
   }

   public ba aqf() {
      ba var1 = this.aqb();
      ba var2 = new s("[").n(var1).gc("]");
      var2.a(var1.asb());
      return var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         f var2 = (f)var1;
         return this.dsD.equals(var2.dsD);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.dsD.hashCode();
   }

   @Override
   public String toString() {
      return "Stat{id="
         + this.dsD
         + ", nameId="
         + this.dsE
         + ", awardLocallyOnly="
         + this.dsF
         + ", formatter="
         + this.dsG
         + ", objectiveCriteria="
         + this.dsH
         + "}";
   }

   public net.minecraft.scoreboard.b aqg() {
      return this.dsH;
   }

   public Class<? extends bc> aqh() {
      return this.dsI;
   }

   public f n(Class<? extends bc> var1) {
      this.dsI = var1;
      return this;
   }
}
