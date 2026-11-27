package net.minecraft.stats;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.t;

public class n {
   protected static Map<String, f> dsR = Maps.newHashMap();
   public static List<f> dsS = Lists.newArrayList();
   public static List<f> dsT = Lists.newArrayList();
   public static List<l> dsU = Lists.newArrayList();
   public static List<l> dsV = Lists.newArrayList();
   public static f dsW = new k("stat.leaveGame", new t("stat.leaveGame")).aqe().aqd();
   public static f dsX = new k("stat.playOneMinute", new t("stat.playOneMinute"), f.dsM).aqe().aqd();
   public static f dsY = new k("stat.timeSinceDeath", new t("stat.timeSinceDeath"), f.dsM).aqe().aqd();
   public static f dsZ = new k("stat.walkOneCm", new t("stat.walkOneCm"), f.dsN).aqe().aqd();
   public static f dta = new k("stat.crouchOneCm", new t("stat.crouchOneCm"), f.dsN).aqe().aqd();
   public static f dtb = new k("stat.sprintOneCm", new t("stat.sprintOneCm"), f.dsN).aqe().aqd();
   public static f dtc = new k("stat.swimOneCm", new t("stat.swimOneCm"), f.dsN).aqe().aqd();
   public static f dtd = new k("stat.fallOneCm", new t("stat.fallOneCm"), f.dsN).aqe().aqd();
   public static f dte = new k("stat.climbOneCm", new t("stat.climbOneCm"), f.dsN).aqe().aqd();
   public static f dtf = new k("stat.flyOneCm", new t("stat.flyOneCm"), f.dsN).aqe().aqd();
   public static f dtg = new k("stat.diveOneCm", new t("stat.diveOneCm"), f.dsN).aqe().aqd();
   public static f dth = new k("stat.minecartOneCm", new t("stat.minecartOneCm"), f.dsN).aqe().aqd();
   public static f dti = new k("stat.boatOneCm", new t("stat.boatOneCm"), f.dsN).aqe().aqd();
   public static f dtj = new k("stat.pigOneCm", new t("stat.pigOneCm"), f.dsN).aqe().aqd();
   public static f dtk = new k("stat.horseOneCm", new t("stat.horseOneCm"), f.dsN).aqe().aqd();
   public static f dtl = new k("stat.jump", new t("stat.jump")).aqe().aqd();
   public static f dtm = new k("stat.drop", new t("stat.drop")).aqe().aqd();
   public static f dtn = new k("stat.damageDealt", new t("stat.damageDealt"), f.dsO).aqd();
   public static f dto = new k("stat.damageTaken", new t("stat.damageTaken"), f.dsO).aqd();
   public static f dtp = new k("stat.deaths", new t("stat.deaths")).aqd();
   public static f dtq = new k("stat.mobKills", new t("stat.mobKills")).aqd();
   public static f dtr = new k("stat.animalsBred", new t("stat.animalsBred")).aqd();
   public static f dts = new k("stat.playerKills", new t("stat.playerKills")).aqd();
   public static f dtt = new k("stat.fishCaught", new t("stat.fishCaught")).aqd();
   public static f dtu = new k("stat.junkFished", new t("stat.junkFished")).aqd();
   public static f dtv = new k("stat.treasureFished", new t("stat.treasureFished")).aqd();
   public static f dtw = new k("stat.talkedToVillager", new t("stat.talkedToVillager")).aqd();
   public static f dtx = new k("stat.tradedWithVillager", new t("stat.tradedWithVillager")).aqd();
   public static f dty = new k("stat.cakeSlicesEaten", new t("stat.cakeSlicesEaten")).aqd();
   public static f dtz = new k("stat.cauldronFilled", new t("stat.cauldronFilled")).aqd();
   public static f dtA = new k("stat.cauldronUsed", new t("stat.cauldronUsed")).aqd();
   public static f dtB = new k("stat.armorCleaned", new t("stat.armorCleaned")).aqd();
   public static f dtC = new k("stat.bannerCleaned", new t("stat.bannerCleaned")).aqd();
   public static f dtD = new k("stat.brewingstandInteraction", new t("stat.brewingstandInteraction")).aqd();
   public static f dtE = new k("stat.beaconInteraction", new t("stat.beaconInteraction")).aqd();
   public static f dtF = new k("stat.dropperInspected", new t("stat.dropperInspected")).aqd();
   public static f dtG = new k("stat.hopperInspected", new t("stat.hopperInspected")).aqd();
   public static f dtH = new k("stat.dispenserInspected", new t("stat.dispenserInspected")).aqd();
   public static f dtI = new k("stat.noteblockPlayed", new t("stat.noteblockPlayed")).aqd();
   public static f dtJ = new k("stat.noteblockTuned", new t("stat.noteblockTuned")).aqd();
   public static f dtK = new k("stat.flowerPotted", new t("stat.flowerPotted")).aqd();
   public static f dtL = new k("stat.trappedChestTriggered", new t("stat.trappedChestTriggered")).aqd();
   public static f dtM = new k("stat.enderchestOpened", new t("stat.enderchestOpened")).aqd();
   public static f dtN = new k("stat.itemEnchanted", new t("stat.itemEnchanted")).aqd();
   public static f dtO = new k("stat.recordPlayed", new t("stat.recordPlayed")).aqd();
   public static f dtP = new k("stat.furnaceInteraction", new t("stat.furnaceInteraction")).aqd();
   public static f dtQ = new k("stat.craftingTableInteraction", new t("stat.workbenchInteraction")).aqd();
   public static f dtR = new k("stat.chestOpened", new t("stat.chestOpened")).aqd();
   public static final f[] dtS = new f[4096];
   public static final f[] dtT = new f[32000];
   public static final f[] dtU = new f[32000];
   public static final f[] dtV = new f[32000];

   public static void init() {
      aqk();
      aql();
      aqm();
      aqj();
      b.init();
      net.minecraft.entity.n.VA();
   }

   private static void aqj() {
      HashSet var0 = Sets.newHashSet();

      for (net.minecraft.item.crafting.d var2 : net.minecraft.item.crafting.a.afk().afl()) {
         if (var2.afp() != null) {
            var0.add(var2.afp().bP());
         }
      }

      for (ItemStack var7 : net.minecraft.item.crafting.c.afm().afn().values()) {
         var0.add(var7.bP());
      }

      for (Item var8 : var0) {
         if (var8 != null) {
            int var3 = Item.p(var8);
            String var4 = s(var8);
            if (var4 != null) {
               dtT[var3] = new l("stat.craftItem.", var4, new t("stat.craftItem", new ItemStack(var8).Ey()), var8).aqd();
            }
         }
      }

      a(dtT);
   }

   private static void aqk() {
      for (Block var1 : Block.aVt) {
         Item var2 = Item.I(var1);
         if (var2 != null) {
            int var3 = Block.i(var1);
            String var4 = s(var2);
            if (var4 != null && var1.yp()) {
               dtS[var3] = new l("stat.mineBlock.", var4, new t("stat.mineBlock", new ItemStack(var1).Ey()), var2).aqd();
               dsV.add((l)dtS[var3]);
            }
         }
      }

      a(dtS);
   }

   private static void aql() {
      for (Item var1 : Item.cYy) {
         if (var1 != null) {
            int var2 = Item.p(var1);
            String var3 = s(var1);
            if (var3 != null) {
               dtU[var2] = new l("stat.useItem.", var3, new t("stat.useItem", new ItemStack(var1).Ey()), var1).aqd();
               if (!(var1 instanceof af)) {
                  dsU.add((l)dtU[var2]);
               }
            }
         }
      }

      a(dtU);
   }

   private static void aqm() {
      for (Item var1 : Item.cYy) {
         if (var1 != null) {
            int var2 = Item.p(var1);
            String var3 = s(var1);
            if (var3 != null && var1.aeg()) {
               dtV[var2] = new l("stat.breakItem.", var3, new t("stat.breakItem", new ItemStack(var1).Ey()), var1).aqd();
            }
         }
      }

      a(dtV);
   }

   private static String s(Item var0) {
      ResourceLocation var1 = Item.cYy.y(var0);
      return var1 != null ? var1.toString().replace(':', '.') : null;
   }

   private static void a(f[] var0) {
      a(var0, Blocks.cOB, Blocks.cOA);
      a(var0, Blocks.cOD, Blocks.cOC);
      a(var0, Blocks.cQr, Blocks.cQm);
      a(var0, Blocks.cPE, Blocks.cPD);
      a(var0, Blocks.cPV, Blocks.cPU);
      a(var0, Blocks.cQu, Blocks.cQt);
      a(var0, Blocks.cRC, Blocks.cRB);
      a(var0, Blocks.cPX, Blocks.cPW);
      a(var0, Blocks.cRc, Blocks.cRb);
      a(var0, Blocks.cPl, Blocks.cPm);
      a(var0, Blocks.cRd, Blocks.cRe);
      a(var0, Blocks.cSg, Blocks.cSh);
      a(var0, Blocks.cOu, Blocks.cOv);
      a(var0, Blocks.cPC, Blocks.cOv);
   }

   private static void a(f[] var0, Block var1, Block var2) {
      int var3 = Block.i(var1);
      int var4 = Block.i(var2);
      if (var0[var3] != null && var0[var4] == null) {
         var0[var4] = var0[var3];
      } else {
         dsS.remove(var0[var3]);
         dsV.remove(var0[var3]);
         dsT.remove(var0[var3]);
         var0[var3] = var0[var4];
      }
   }

   public static f a(net.minecraft.entity.o var0) {
      String var1 = net.minecraft.entity.n.eF(var0.cxb);
      return var1 == null ? null : new f("stat.killEntity." + var1, new t("stat.entityKill", new t("entity." + var1 + ".name"))).aqd();
   }

   public static f b(net.minecraft.entity.o var0) {
      String var1 = net.minecraft.entity.n.eF(var0.cxb);
      return var1 == null ? null : new f("stat.entityKilledBy." + var1, new t("stat.entityKilledBy", new t("entity." + var1 + ".name"))).aqd();
   }

   public static f fW(String var0) {
      return dsR.get(var0);
   }
}
