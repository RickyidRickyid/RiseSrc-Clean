package net.minecraft.scoreboard;

import net.minecraft.nbt.n;
import net.minecraft.nbt.v;
import net.minecraft.nbt.z;
import net.minecraft.util.an;
import net.minecraft.world.ah;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class j extends ah {
   private static final Logger dnx = LogManager.getLogger();
   private i dmU;
   private n dny;

   public j() {
      this("scoreboard");
   }

   public j(String var1) {
      super(var1);
   }

   public void c(i var1) {
      this.dmU = var1;
      if (this.dny != null) {
         this.a(this.dny);
      }
   }

   @Override
   public void a(n var1) {
      if (this.dmU == null) {
         this.dny = var1;
      } else {
         this.e(var1.D("Objectives", 10));
         this.f(var1.D("PlayerScores", 10));
         if (var1.C("DisplaySlots", 10)) {
            this.B(var1.eQ("DisplaySlots"));
         }

         if (var1.C("Teams", 9)) {
            this.d(var1.D("Teams", 10));
         }
      }
   }

   protected void d(v var1) {
      for (int var2 = 0; var2 < var1.afE(); var2++) {
         n var3 = var1.gi(var2);
         String var4 = var3.eN("Name");
         if (var4.length() > 16) {
            var4 = var4.substring(0, 16);
         }

         h var5 = this.dmU.ft(var4);
         String var6 = var3.eN("DisplayName");
         if (var6.length() > 32) {
            var6 = var6.substring(0, 32);
         }

         var5.fo(var6);
         if (var3.C("TeamColor", 8)) {
            var5.a(an.gh(var3.eN("TeamColor")));
         }

         var5.fp(var3.eN("Prefix"));
         var5.fq(var3.eN("Suffix"));
         if (var3.C("AllowFriendlyFire", 99)) {
            var5.cc(var3.eR("AllowFriendlyFire"));
         }

         if (var3.C("SeeFriendlyInvisibles", 99)) {
            var5.cd(var3.eR("SeeFriendlyInvisibles"));
         }

         if (var3.C("NameTagVisibility", 8)) {
            m var7 = m.fy(var3.eN("NameTagVisibility"));
            if (var7 != null) {
               var5.a(var7);
            }
         }

         if (var3.C("DeathMessageVisibility", 8)) {
            m var8 = m.fy(var3.eN("DeathMessageVisibility"));
            if (var8 != null) {
               var5.b(var8);
            }
         }

         this.a(var5, var3.D("Players", 8));
      }
   }

   protected void a(h var1, v var2) {
      for (int var3 = 0; var3 < var2.afE(); var3++) {
         this.dmU.T(var2.gm(var3), var1.alc());
      }
   }

   protected void B(n var1) {
      for (int var2 = 0; var2 < 19; var2++) {
         if (var1.C("slot_" + var2, 8)) {
            String var3 = var1.eN("slot_" + var2);
            g var4 = this.dmU.fr(var3);
            this.dmU.a(var2, var4);
         }
      }
   }

   protected void e(v var1) {
      for (int var2 = 0; var2 < var1.afE(); var2++) {
         n var3 = var1.gi(var2);
         b var4 = b.dmF.get(var3.eN("CriteriaName"));
         if (var4 != null) {
            String var5 = var3.eN("Name");
            if (var5.length() > 16) {
               var5 = var5.substring(0, 16);
            }

            g var6 = this.dmU.a(var5, var4);
            var6.ap(var3.eN("DisplayName"));
            var6.a(c.fm(var3.eN("RenderType")));
         }
      }
   }

   protected void f(v var1) {
      for (int var2 = 0; var2 < var1.afE(); var2++) {
         n var3 = var1.gi(var2);
         g var4 = this.dmU.fr(var3.eN("Objective"));
         String var5 = var3.eN("Name");
         if (var5.length() > 40) {
            var5 = var5.substring(0, 40);
         }

         d var6 = this.dmU.b(var5, var4);
         var6.gW(var3.eJ("Score"));
         if (var3.eG("Locked")) {
            var6.cb(var3.eR("Locked"));
         }
      }
   }

   @Override
   public void b(n var1) {
      if (this.dmU == null) {
         dnx.warn("Tried to save scoreboard without having a scoreboard...");
      } else {
         var1.b("Objectives", this.alt());
         var1.b("PlayerScores", this.alu());
         var1.b("Teams", this.als());
         this.C(var1);
      }
   }

   protected v als() {
      v var1 = new v();

      for (h var3 : this.dmU.alq()) {
         n var4 = new n();
         var4.R("Name", var3.alc());
         var4.R("DisplayName", var3.aiI());
         if (var3.all().ath() >= 0) {
            var4.R("TeamColor", var3.all().atk());
         }

         var4.R("Prefix", var3.ale());
         var4.R("Suffix", var3.alf());
         var4.o("AllowFriendlyFire", var3.alg());
         var4.o("SeeFriendlyInvisibles", var3.alh());
         var4.R("NameTagVisibility", var3.ali().dnH);
         var4.R("DeathMessageVisibility", var3.alj().dnH);
         v var5 = new v();

         for (String var7 : var3.ald()) {
            var5.a(new z(var7));
         }

         var4.b("Players", var5);
         var1.a(var4);
      }

      return var1;
   }

   protected void C(n var1) {
      n var2 = new n();
      boolean var3 = false;

      for (int var4 = 0; var4 < 19; var4++) {
         g var5 = this.dmU.gY(var4);
         if (var5 != null) {
            var2.R("slot_" + var4, var5.getName());
            var3 = true;
         }
      }

      if (var3) {
         var1.b("DisplaySlots", var2);
      }
   }

   protected v alt() {
      v var1 = new v();

      for (g var3 : this.dmU.alm()) {
         if (var3.alb() != null) {
            n var4 = new n();
            var4.R("Name", var3.getName());
            var4.R("CriteriaName", var3.alb().getName());
            var4.R("DisplayName", var3.getDisplayName());
            var4.R("RenderType", var3.akU().akV());
            var1.a(var4);
         }
      }

      return var1;
   }

   protected v alu() {
      v var1 = new v();

      for (d var3 : this.dmU.alo()) {
         if (var3.akZ() != null) {
            n var4 = new n();
            var4.R("Name", var3.getPlayerName());
            var4.R("Objective", var3.akZ().getName());
            var4.B("Score", var3.akY());
            var4.o("Locked", var3.Jt());
            var1.a(var4);
         }
      }

      return var1;
   }
}
