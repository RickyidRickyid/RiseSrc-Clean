package net.minecraft.util;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Map;

public enum as {
   dAm("explode", 0, true),
   dAn("largeexplode", 1, true),
   dAo("hugeexplosion", 2, true),
   dAp("fireworksSpark", 3, false),
   dAq("bubble", 4, false),
   dAr("splash", 5, false),
   dAs("wake", 6, false),
   dAt("suspended", 7, false),
   dAu("depthsuspend", 8, false),
   dAv("crit", 9, false),
   dAw("magicCrit", 10, false),
   dAx("smoke", 11, false),
   dAy("largesmoke", 12, false),
   dAz("spell", 13, false),
   dAA("instantSpell", 14, false),
   dAB("mobSpell", 15, false),
   dAC("mobSpellAmbient", 16, false),
   dAD("witchMagic", 17, false),
   dAE("dripWater", 18, false),
   dAF("dripLava", 19, false),
   dAG("angryVillager", 20, false),
   dAH("happyVillager", 21, false),
   dAI("townaura", 22, false),
   dAJ("note", 23, false),
   dAK("portal", 24, false),
   dAL("enchantmenttable", 25, false),
   dAM("flame", 26, false),
   dAN("lava", 27, false),
   dAO("footstep", 28, false),
   dAP("cloud", 29, false),
   dAQ("reddust", 30, false),
   dAR("snowballpoof", 31, false),
   dAS("snowshovel", 32, false),
   dAT("slime", 33, false),
   dAU("heart", 34, false),
   dAV("barrier", 35, false),
   dAW("iconcrack_", 36, false, 2),
   dAX("blockcrack_", 37, false, 1),
   dAY("blockdust_", 38, false, 1),
   dAZ("droplet", 39, false),
   dBa("take", 40, false),
   dBb("mobappearance", 41, true);

   private final String dBc;
   private final int dBd;
   private final boolean dBe;
   private final int dBf;
   private static final Map<Integer, as> dBg = Maps.newHashMap();
   private static final String[] dBh;

   private as(String var3, int var4, boolean var5, int var6) {
      this.dBc = var3;
      this.dBd = var4;
      this.dBe = var5;
      this.dBf = var6;
   }

   private as(String var3, int var4, boolean var5) {
      this(var3, var4, var5, 0);
   }

   public static String[] atI() {
      return dBh;
   }

   public String atJ() {
      return this.dBc;
   }

   public int atK() {
      return this.dBd;
   }

   public int atL() {
      return this.dBf;
   }

   public boolean atM() {
      return this.dBe;
   }

   public boolean atN() {
      return this.dBf > 0;
   }

   public static as hA(int var0) {
      return dBg.get(var0);
   }

   static {
      ArrayList var0 = Lists.newArrayList();

      for (as var4 : values()) {
         dBg.put(var4.atK(), var4);
         if (!var4.atJ().endsWith("_")) {
            var0.add(var4.atJ());
         }
      }

      dBh = var0.toArray(new String[0]);
   }
}
