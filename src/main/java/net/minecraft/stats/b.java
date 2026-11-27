package net.minecraft.stats;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bm;

public class b {
   public static int drP;
   public static int drQ;
   public static int drR;
   public static int drS;
   public static List<a> drT = Lists.newArrayList();
   public static a drU = new a("achievement.openInventory", "openInventory", 0, 0, Items.cUf, null).apX().apZ();
   public static a drV = new a("achievement.mineWood", "mineWood", 2, 1, Blocks.cOJ, drU).apZ();
   public static a drW = new a("achievement.buildWorkBench", "buildWorkBench", 4, -1, Blocks.cPA, drV).apZ();
   public static a drX = new a("achievement.buildPickaxe", "buildPickaxe", 4, 2, Items.cSI, drW).apZ();
   public static a drY = new a("achievement.buildFurnace", "buildFurnace", 3, 4, Blocks.cPD, drX).apZ();
   public static a drZ = new a("achievement.acquireIron", "acquireIron", 1, 4, Items.cSD, drY).apZ();
   public static a dsa = new a("achievement.buildHoe", "buildHoe", 2, -3, Items.cTc, drW).apZ();
   public static a dsb = new a("achievement.makeBread", "makeBread", -1, -3, Items.cTj, dsa).apZ();
   public static a dsc = new a("achievement.bakeCake", "bakeCake", 0, -5, Items.cUt, dsa).apZ();
   public static a dsd = new a("achievement.buildBetterPickaxe", "buildBetterPickaxe", 6, 2, Items.cSM, drX).apZ();
   public static a dse = new a("achievement.cookFish", "cookFish", 2, 6, Items.cUp, drY).apZ();
   public static a dsf = new a("achievement.onARail", "onARail", 2, 3, Blocks.cPN, drZ).apY().apZ();
   public static a dsg = new a("achievement.buildSword", "buildSword", 6, -1, Items.cSG, drW).apZ();
   public static a dsh = new a("achievement.killEnemy", "killEnemy", 8, -1, Items.cUr, dsg).apZ();
   public static a dsi = new a("achievement.killCow", "killCow", 7, -3, Items.cTZ, dsg).apZ();
   public static a dsj = new a("achievement.flyPig", "flyPig", 9, -3, Items.cTU, dsi).apY().apZ();
   public static a dsk = new a("achievement.snipeSkeleton", "snipeSkeleton", 7, 0, Items.cSz, dsh).apY().apZ();
   public static a dsl = new a("achievement.diamonds", "diamonds", -1, 5, Blocks.cPy, drZ).apZ();
   public static a dsm = new a("achievement.diamondsToYou", "diamondsToYou", -1, 2, Items.cSC, dsl).apZ();
   public static a dsn = new a("achievement.portal", "portal", -1, 7, Blocks.cPr, dsl).apZ();
   public static a dso = new a("achievement.ghast", "ghast", -4, 8, Items.cUQ, dsn).apY().apZ();
   public static a dsp = new a("achievement.blazeRod", "blazeRod", 0, 9, Items.cUP, dsn).apZ();
   public static a dsq = new a("achievement.potion", "potion", 2, 8, Items.cUT, dsp).apZ();
   public static a dsr = new a("achievement.theEnd", "theEnd", 3, 10, Items.cVb, dsp).apY().apZ();
   public static a dss = new a("achievement.theEnd2", "theEnd2", 4, 13, Blocks.cRa, dsr).apY().apZ();
   public static a dst = new a("achievement.enchantments", "enchantments", -4, 4, Blocks.cQU, dsl).apZ();
   public static a dsu = new a("achievement.overkill", "overkill", -4, 1, Items.cSO, dst).apY().apZ();
   public static a dsv = new a("achievement.bookcase", "bookcase", -3, 6, Blocks.cPp, dst).apZ();
   public static a dsw = new a("achievement.breedCow", "breedCow", 7, -5, Items.cTi, dsi).apZ();
   public static a dsx = new a("achievement.spawnWither", "spawnWither", 7, 12, new ItemStack(Items.cVr, 1, 1), dss).apZ();
   public static a dsy = new a("achievement.killWither", "killWither", 7, 10, Items.cVt, dsx).apZ();
   public static a dsz = new a("achievement.fullBeacon", "fullBeacon", 7, 8, Blocks.cRq, dsy).apY().apZ();
   public static a dsA = new a("achievement.exploreAllBiomes", "exploreAllBiomes", 4, 8, Items.cTz, dsr).m(bm.class).apY().apZ();
   public static a dsB = new a("achievement.overpowered", "overpowered", 6, 4, new ItemStack(Items.cTI, 1, 1), dsd).apY().apZ();

   public static void init() {
   }
}
