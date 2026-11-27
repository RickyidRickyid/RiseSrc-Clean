package net.minecraft.potion;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.aj;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ad;
import net.minecraft.util.ct;

public class a {
   public static final a[] djJ = new a[32];
   private static final Map<ResourceLocation, a> djK = Maps.newHashMap();
   public static final a djL = null;
   public static final a djM = new a(1, new ResourceLocation("speed"), false, 8171462)
      .fa("potion.moveSpeed")
      .av(0, 0)
      .a(aj.czI, "91AEAA56-376B-4498-935B-2F7F68070635", 0.2F, 2);
   public static final a djN = new a(2, new ResourceLocation("slowness"), true, 5926017)
      .fa("potion.moveSlowdown")
      .av(1, 0)
      .a(aj.czI, "7107DE5E-7CE8-4030-940E-514C1F160890", -0.15F, 2);
   public static final a djO = new a(3, new ResourceLocation("haste"), false, 14270531).fa("potion.digSpeed").av(2, 0).ax(1.5);
   public static final a djP = new a(4, new ResourceLocation("mining_fatigue"), true, 4866583).fa("potion.digSlowDown").av(3, 0);
   public static final a djQ = new c(5, new ResourceLocation("strength"), false, 9643043)
      .fa("potion.damageBoost")
      .av(4, 0)
      .a(aj.czJ, "648D7064-6A60-4F59-8ABE-C2C23A6DD7A9", 2.5, 2);
   public static final a djR = new e(6, new ResourceLocation("instant_health"), false, 16262179).fa("potion.heal");
   public static final a djS = new e(7, new ResourceLocation("instant_damage"), true, 4393481).fa("potion.harm");
   public static final a djT = new a(8, new ResourceLocation("jump_boost"), false, 2293580).fa("potion.jump").av(2, 1);
   public static final a djU = new a(9, new ResourceLocation("nausea"), true, 5578058).fa("potion.confusion").av(3, 1).ax(0.25);
   public static final a djV = new a(10, new ResourceLocation("regeneration"), false, 13458603).fa("potion.regeneration").av(7, 0).ax(0.25);
   public static final a djW = new a(11, new ResourceLocation("resistance"), false, 10044730).fa("potion.resistance").av(6, 1);
   public static final a djX = new a(12, new ResourceLocation("fire_resistance"), false, 14981690).fa("potion.fireResistance").av(7, 1);
   public static final a djY = new a(13, new ResourceLocation("water_breathing"), false, 3035801).fa("potion.waterBreathing").av(0, 2);
   public static final a djZ = new a(14, new ResourceLocation("invisibility"), false, 8356754).fa("potion.invisibility").av(0, 1);
   public static final a dka = new a(15, new ResourceLocation("blindness"), true, 2039587).fa("potion.blindness").av(5, 1).ax(0.25);
   public static final a dkb = new a(16, new ResourceLocation("night_vision"), false, 2039713).fa("potion.nightVision").av(4, 1);
   public static final a dkc = new a(17, new ResourceLocation("hunger"), true, 5797459).fa("potion.hunger").av(1, 1);
   public static final a dkd = new c(18, new ResourceLocation("weakness"), true, 4738376)
      .fa("potion.weakness")
      .av(5, 0)
      .a(aj.czJ, "22653B89-116E-49DC-9B6B-9971489B5BE5", 2.0, 0);
   public static final a dke = new a(19, new ResourceLocation("poison"), true, 5149489).fa("potion.poison").av(6, 0).ax(0.25);
   public static final a dkf = new a(20, new ResourceLocation("wither"), true, 3484199).fa("potion.wither").av(1, 2).ax(0.25);
   public static final a dkg = new f(21, new ResourceLocation("health_boost"), false, 16284963)
      .fa("potion.healthBoost")
      .av(2, 2)
      .a(aj.czF, "5D6F0BA2-1186-46AC-B896-C61C5CEE99CC", 4.0, 0);
   public static final a dkh = new b(22, new ResourceLocation("absorption"), false, 2445989).fa("potion.absorption").av(2, 2);
   public static final a dki = new e(23, new ResourceLocation("saturation"), false, 16262179).fa("potion.saturation");
   public static final a dkj = null;
   public static final a dkk = null;
   public static final a dkl = null;
   public static final a dkm = null;
   public static final a dkn = null;
   public static final a dko = null;
   public static final a dkp = null;
   public static final a dkq = null;
   public final int dkr;
   private final Map<net.minecraft.entity.ai.attributes.d, net.minecraft.entity.ai.attributes.a> dks = Maps.newHashMap();
   private final boolean dkt;
   private final int dku;
   private String gK = "";
   private int dkv = -1;
   private double dkw;
   private boolean dkx;

   protected a(int var1, ResourceLocation var2, boolean var3, int var4) {
      this.dkr = var1;
      djJ[var1] = this;
      djK.put(var2, this);
      this.dkt = var3;
      if (var3) {
         this.dkw = 0.5;
      } else {
         this.dkw = 1.0;
      }

      this.dku = var4;
   }

   public static a eZ(String var0) {
      return djK.get(new ResourceLocation(var0));
   }

   public static Set<ResourceLocation> ajH() {
      return djK.keySet();
   }

   protected a av(int var1, int var2) {
      this.dkv = var1 + var2 * 8;
      return this;
   }

   public int getId() {
      return this.dkr;
   }

   public void b(EntityLivingBase var1, int var2) {
      if (this.dkr == djV.dkr) {
         if (var1.getHealth() < var1.getMaxHealth()) {
            var1.P(1.0F);
         }
      } else if (this.dkr == dke.dkr) {
         if (var1.getHealth() > 1.0F) {
            var1.a(ad.dyC, 1.0F);
         }
      } else if (this.dkr == dkf.dkr) {
         var1.a(ad.dyD, 1.0F);
      } else if (this.dkr == dkc.dkr && var1 instanceof EntityPlayer) {
         ((EntityPlayer)var1).bs(0.025F * (float)(var2 + 1));
      } else if (this.dkr == dki.dkr && var1 instanceof EntityPlayer) {
         if (!var1.bes.dGM) {
            ((EntityPlayer)var1).acK().h(var2 + 1, 1.0F);
         }
      } else if ((this.dkr != djR.dkr || var1.Wy()) && (this.dkr != djS.dkr || !var1.Wy())) {
         if (this.dkr == djS.dkr && !var1.Wy() || this.dkr == djR.dkr && var1.Wy()) {
            var1.a(ad.dyC, (float)(6 << var2));
         }
      } else {
         var1.P((float)Math.max(4 << var2, 0));
      }
   }

   public void a(Entity var1, Entity var2, EntityLivingBase var3, int var4, double var5) {
      if ((this.dkr != djR.dkr || var3.Wy()) && (this.dkr != djS.dkr || !var3.Wy())) {
         if (this.dkr == djS.dkr && !var3.Wy() || this.dkr == djR.dkr && var3.Wy()) {
            int var8 = (int)(var5 * (double)(6 << var4) + 0.5);
            if (var1 == null) {
               var3.a(ad.dyC, (float)var8);
            } else {
               var3.a(ad.d(var1, var2), (float)var8);
            }
         }
      } else {
         int var7 = (int)(var5 * (double)(4 << var4) + 0.5);
         var3.P((float)var7);
      }
   }

   public boolean ajI() {
      return false;
   }

   public boolean aw(int var1, int var2) {
      if (this.dkr == djV.dkr) {
         int var5 = 50 >> var2;
         return var5 <= 0 || var1 % var5 == 0;
      } else if (this.dkr == dke.dkr) {
         int var4 = 25 >> var2;
         return var4 <= 0 || var1 % var4 == 0;
      } else if (this.dkr != dkf.dkr) {
         return this.dkr == dkc.dkr;
      } else {
         int var3 = 40 >> var2;
         return var3 <= 0 || var1 % var3 == 0;
      }
   }

   public a fa(String var1) {
      this.gK = var1;
      return this;
   }

   public String getName() {
      return this.gK;
   }

   public boolean ajJ() {
      return this.dkv >= 0;
   }

   public int ajK() {
      return this.dkv;
   }

   public boolean ajL() {
      return this.dkt;
   }

   public static String f(d var0) {
      if (var0.ajW()) {
         return "**:**";
      } else {
         int var1 = var0.getDuration();
         return ct.hU(var1);
      }
   }

   protected a ax(double var1) {
      this.dkw = var1;
      return this;
   }

   public double ajM() {
      return this.dkw;
   }

   public boolean ajN() {
      return this.dkx;
   }

   public int ajO() {
      return this.dku;
   }

   public a a(net.minecraft.entity.ai.attributes.d var1, String var2, double var3, int var5) {
      net.minecraft.entity.ai.attributes.a var6 = new net.minecraft.entity.ai.attributes.a(UUID.fromString(var2), this.getName(), var3, var5);
      this.dks.put(var1, var6);
      return this;
   }

   public Map<net.minecraft.entity.ai.attributes.d, net.minecraft.entity.ai.attributes.a> ajP() {
      return this.dks;
   }

   public void a(EntityLivingBase var1, net.minecraft.entity.ai.attributes.c var2, int var3) {
      for (Entry var5 : this.dks.entrySet()) {
         net.minecraft.entity.ai.attributes.e var6 = var2.b((net.minecraft.entity.ai.attributes.d)var5.getKey());
         if (var6 != null) {
            var6.d((net.minecraft.entity.ai.attributes.a)var5.getValue());
         }
      }
   }

   public void b(EntityLivingBase var1, net.minecraft.entity.ai.attributes.c var2, int var3) {
      for (Entry var5 : this.dks.entrySet()) {
         net.minecraft.entity.ai.attributes.e var6 = var2.b((net.minecraft.entity.ai.attributes.d)var5.getKey());
         if (var6 != null) {
            net.minecraft.entity.ai.attributes.a var7 = (net.minecraft.entity.ai.attributes.a)var5.getValue();
            var6.d(var7);
            var6.c(new net.minecraft.entity.ai.attributes.a(var7.Ya(), this.getName() + " " + var3, this.a(var3, var7), var7.Yb()));
         }
      }
   }

   public double a(int var1, net.minecraft.entity.ai.attributes.a var2) {
      return var2.Yc() * (double)(var1 + 1);
   }
}
