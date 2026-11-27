package net.minecraft.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.lang.invoke.StringConcatFactory;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class Item {
   public static final net.minecraft.util.ci<ResourceLocation, Item> cYy = new net.minecraft.util.ci<>();
   private static final Map<Block, Item> cYz = Maps.newHashMap();
   protected static final UUID cYA = UUID.fromString("CB3F55D3-645C-4F38-A497-9C13A33DB5CF");
   private net.minecraft.creativetab.a cYB;
   protected static Random cYC = new Random();
   protected int cYD = 64;
   private int cYE;
   protected boolean cYF;
   protected boolean cYG;
   private Item cYH;
   private String cYI;
   private String aWg;

   public static int p(Item var0) {
      return var0 == null ? 0 : cYy.z(var0);
   }

   public static Item fT(int var0) {
      return cYy.hT(var0);
   }

   public static Item I(Block var0) {
      return cYz.get(var0);
   }

   public static Item ew(String var0) {
      Item var1 = cYy.w(new ResourceLocation(var0));
      if (var1 == null) {
         try {
            return fT(Integer.parseInt(var0));
         } catch (NumberFormatException var3) {
         }
      }

      return var1;
   }

   public boolean q(net.minecraft.nbt.n var1) {
      return false;
   }

   public Item fU(int var1) {
      this.cYD = var1;
      return this;
   }

   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      return false;
   }

   public float a(ItemStack var1, Block var2) {
      return 1.0F;
   }

   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      return var1;
   }

   public ItemStack b(ItemStack var1, World var2, EntityPlayer var3) {
      return var1;
   }

   public int aed() {
      return this.cYD;
   }

   public int fV(int var1) {
      return 0;
   }

   public boolean aee() {
      return this.cYG;
   }

   protected Item bN(boolean var1) {
      this.cYG = var1;
      return this;
   }

   public int aef() {
      return this.cYE;
   }

   protected Item fW(int var1) {
      this.cYE = var1;
      return this;
   }

   public boolean aeg() {
      return this.cYE > 0 && !this.cYG;
   }

   public boolean a(ItemStack var1, EntityLivingBase var2, EntityLivingBase var3) {
      return false;
   }

   public boolean a(ItemStack var1, World var2, Block var3, net.minecraft.util.b var4, EntityLivingBase var5) {
      return false;
   }

   public boolean F(Block var1) {
      return false;
   }

   public boolean a(ItemStack var1, EntityPlayer var2, EntityLivingBase var3) {
      return false;
   }

   public Item aeh() {
      this.cYF = true;
      return this;
   }

   public boolean aei() {
      return this.cYF;
   }

   public boolean aej() {
      return false;
   }

   public Item ex(String var1) {
      this.aWg = var1;
      return this;
   }

   public String an(ItemStack var1) {
      String var2 = this.ao(var1);
      return var2 == null ? "" : net.minecraft.util.cr.go(var2);
   }

   public String yo() {
      return "item." + this.aWg;
   }

   public String ao(ItemStack var1) {
      return "item." + this.aWg;
   }

   public Item q(Item var1) {
      this.cYH = var1;
      return this;
   }

   public boolean aek() {
      return true;
   }

   public Item ael() {
      return this.cYH;
   }

   public boolean aem() {
      return this.cYH != null;
   }

   public int e(ItemStack var1, int var2) {
      return 16777215;
   }

   public void a(ItemStack var1, World var2, Entity var3, int var4, boolean var5) {
   }

   public void c(ItemStack var1, World var2, EntityPlayer var3) {
   }

   public boolean aen() {
      return false;
   }

   public a ap(ItemStack var1) {
      return a.cXM;
   }

   public int aq(ItemStack var1) {
      return 0;
   }

   public void a(ItemStack var1, World var2, EntityPlayer var3, int var4) {
   }

   protected Item ey(String var1) {
      this.cYI = var1;
      return this;
   }

   public String ar(ItemStack var1) {
      return this.cYI;
   }

   public boolean as(ItemStack var1) {
      return this.ar(var1) != null;
   }

   public void a(ItemStack var1, EntityPlayer var2, List<String> var3, boolean var4) {
   }

   public String at(ItemStack var1) {
      return ("" + net.minecraft.util.cr.go(this.an(var1) + ".name")).trim();
   }

   public boolean au(ItemStack var1) {
      return var1.afd();
   }

   public c av(ItemStack var1) {
      return var1.afd() ? c.cYt : c.cYr;
   }

   public boolean aw(ItemStack var1) {
      return this.aed() == 1 && this.aeg();
   }

   protected net.minecraft.util.ce a(World var1, EntityPlayer var2, boolean var3) {
      float var4 = var2.po;
      float var5 = var2.pn;
      double var6 = var2.gW;
      double var8 = var2.gX + (double)var2.getEyeHeight();
      double var10 = var2.gY;
      Vec3 var12 = new Vec3(var6, var8, var10);
      float var13 = net.minecraft.util.bt.bB(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var14 = net.minecraft.util.bt.bx(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var15 = -net.minecraft.util.bt.bB(-var4 * (float) (Math.PI / 180.0));
      float var16 = net.minecraft.util.bt.bx(-var4 * (float) (Math.PI / 180.0));
      float var17 = var14 * var15;
      float var18 = var13 * var15;
      double var19 = 5.0;
      Vec3 var21 = var12.an((double)var17 * 5.0, (double)var16 * 5.0, (double)var18 * 5.0);
      return var1.a(var12, var21, var3, !var3, false);
   }

   public int aeo() {
      return 0;
   }

   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, 0));
   }

   public net.minecraft.creativetab.a aep() {
      return this.cYB;
   }

   public Item d(net.minecraft.creativetab.a var1) {
      this.cYB = var1;
      return this;
   }

   public boolean aeq() {
      return false;
   }

   public boolean b(ItemStack var1, ItemStack var2) {
      return false;
   }

   public Multimap<String, net.minecraft.entity.ai.attributes.a> aer() {
      return HashMultimap.create();
   }

   public static void Og() {
      a(Blocks.cOt, new bt(Blocks.cOt, Blocks.cOt, new e()).ez("stone"));
      a(Blocks.cOu, new ao(Blocks.cOu, false));
      a(Blocks.cOv, new bt(Blocks.cOv, Blocks.cOv, new n()).ez("dirt"));
      J(Blocks.cOw);
      a(Blocks.cOx, new bt(Blocks.cOx, Blocks.cOx, new o()).ez("wood"));
      a(Blocks.cOy, new bt(Blocks.cOy, Blocks.cOy, new p()).ez("sapling"));
      J(Blocks.cOz);
      a(Blocks.cOE, new bt(Blocks.cOE, Blocks.cOE, new q()).ez("sand"));
      J(Blocks.cOF);
      J(Blocks.cOG);
      J(Blocks.cOH);
      J(Blocks.cOI);
      a(Blocks.cOJ, new bt(Blocks.cOJ, Blocks.cOJ, new r()).ez("log"));
      a(Blocks.cOK, new bt(Blocks.cOK, Blocks.cOK, new s()).ez("log"));
      a(Blocks.cOL, new bm(Blocks.cOL).ez("leaves"));
      a(Blocks.cOM, new bm(Blocks.cOM).ez("leaves"));
      a(Blocks.cONN, new bt(Blocks.cONN, Blocks.cONN, new t()).ez("sponge"));
      J(Blocks.cOO);
      J(Blocks.cOP);
      J(Blocks.cOQ);
      J(Blocks.cOR);
      a(Blocks.cOS, new bt(Blocks.cOS, Blocks.cOS, new u()).ez("sandStone"));
      J(Blocks.cOT);
      J(Blocks.cOV);
      J(Blocks.cOW);
      a(Blocks.cOX, new bx(Blocks.cOX));
      J(Blocks.cOY);
      a(Blocks.cOZ, new ao(Blocks.cOZ, true).j(new String[]{"shrub", "grass", "fern"}));
      J(Blocks.cPa);
      a(Blocks.cPb, new bx(Blocks.cPb));
      a(Blocks.cPd, new am(Blocks.cPd).ez("cloth"));
      a(Blocks.cPf, new bt(Blocks.cPf, Blocks.cPf, new f()).ez("flower"));
      a(Blocks.cPg, new bt(Blocks.cPg, Blocks.cPg, new g()).ez("rose"));
      J(Blocks.cPh);
      J(Blocks.cPi);
      J(Blocks.cPj);
      J(Blocks.cPk);
      a(Blocks.cPm, new cj(Blocks.cPm, Blocks.cPm, Blocks.cPl).ez("stoneSlab"));
      J(Blocks.cPn);
      J(Blocks.cPo);
      J(Blocks.cPp);
      J(Blocks.cPq);
      J(Blocks.cPr);
      J(Blocks.cPs);
      J(Blocks.cPu);
      J(Blocks.cPv);
      J(Blocks.cPw);
      J(Blocks.cPy);
      J(Blocks.cPz);
      J(Blocks.cPA);
      J(Blocks.cPC);
      J(Blocks.cPD);
      J(Blocks.cPE);
      J(Blocks.cPM);
      J(Blocks.cPN);
      J(Blocks.cPO);
      J(Blocks.cPQ);
      J(Blocks.cPR);
      J(Blocks.cPT);
      J(Blocks.cPU);
      J(Blocks.cPX);
      J(Blocks.cPY);
      a(Blocks.cPZ, new ck(Blocks.cPZ));
      J(Blocks.cQa);
      J(Blocks.cQb);
      J(Blocks.cQc);
      J(Blocks.cQd);
      J(Blocks.cQf);
      J(Blocks.cQg);
      J(Blocks.cQh);
      J(Blocks.cQi);
      J(Blocks.cQj);
      J(Blocks.cQk);
      J(Blocks.cQl);
      J(Blocks.cQm);
      J(Blocks.cQn);
      J(Blocks.cQo);
      J(Blocks.cQp);
      J(Blocks.cQr);
      J(Blocks.cQv);
      a(Blocks.cQw, new bt(Blocks.cQw, Blocks.cQw, new h()).ez("monsterStoneEgg"));
      a(Blocks.cQx, new bt(Blocks.cQx, Blocks.cQx, new i()).ez("stonebricksmooth"));
      J(Blocks.cQy);
      J(Blocks.cQz);
      J(Blocks.cQA);
      J(Blocks.cQB);
      J(Blocks.cQC);
      a(Blocks.cQF, new ao(Blocks.cQF, false));
      J(Blocks.cQG);
      J(Blocks.cQH);
      J(Blocks.cQI);
      J(Blocks.cQJ);
      J(Blocks.cQK);
      J(Blocks.cQL);
      J(Blocks.cQM);
      J(Blocks.cQN);
      J(Blocks.cQO);
      a(Blocks.cQP, new bn(Blocks.cQP));
      J(Blocks.cQQ);
      J(Blocks.cQR);
      J(Blocks.cQS);
      J(Blocks.cQU);
      J(Blocks.cQY);
      J(Blocks.cQZ);
      J(Blocks.cRa);
      J(Blocks.cRb);
      a(Blocks.cRe, new cj(Blocks.cRe, Blocks.cRe, Blocks.cRd).ez("woodSlab"));
      J(Blocks.cRg);
      J(Blocks.cRh);
      J(Blocks.cRi);
      J(Blocks.cRj);
      J(Blocks.cRl);
      J(Blocks.cRm);
      J(Blocks.cRn);
      J(Blocks.cRo);
      J(Blocks.cRp);
      J(Blocks.cRq);
      a(Blocks.cRr, new bt(Blocks.cRr, Blocks.cRr, new j()).ez("cobbleWall"));
      J(Blocks.cRv);
      a(Blocks.cRx, new w(Blocks.cRx).ez("anvil"));
      J(Blocks.cRy);
      J(Blocks.cRz);
      J(Blocks.cRA);
      J(Blocks.cRD);
      J(Blocks.cRF);
      J(Blocks.cRG);
      J(Blocks.cRH);
      a(Blocks.cRI, new bt(Blocks.cRI, Blocks.cRI, new String[]{"default", "chiseled", "lines"}).ez("quartzBlock"));
      J(Blocks.cRJ);
      J(Blocks.cRK);
      J(Blocks.cRL);
      a(Blocks.cRM, new am(Blocks.cRM).ez("clayHardenedStained"));
      J(Blocks.cRN);
      J(Blocks.cRO);
      J(Blocks.cRP);
      a(Blocks.cRQ, new am(Blocks.cRQ).ez("woolCarpet"));
      J(Blocks.cRR);
      J(Blocks.cRS);
      J(Blocks.cRT);
      J(Blocks.cRU);
      J(Blocks.cRV);
      J(Blocks.cRW);
      a(Blocks.cRX, new aq(Blocks.cRX, Blocks.cRX, new k()).ez("doublePlant"));
      a(Blocks.cRY, new am(Blocks.cRY).ez("stainedGlass"));
      a(Blocks.cRZ, new am(Blocks.cRZ).ez("stainedGlassPane"));
      a(Blocks.cSa, new bt(Blocks.cSa, Blocks.cSa, new l()).ez("prismarine"));
      J(Blocks.cSb);
      a(Blocks.cSe, new bt(Blocks.cSe, Blocks.cSe, new m()).ez("redSandStone"));
      J(Blocks.cSf);
      a(Blocks.cSh, new cj(Blocks.cSh, Blocks.cSh, Blocks.cSg).ez("stoneSlab2"));
      a(256, "iron_shovel", new cn(v.cYL).ex("shovelIron"));
      a(257, "iron_pickaxe", new bw(v.cYL).ex("pickaxeIron"));
      a(258, "iron_axe", new ac(v.cYL).ex("hatchetIron"));
      a(259, "flint_and_steel", new bf().ex("flintAndSteel"));
      a(260, "apple", new bg(4, 0.3F, false).ex("apple"));
      a(261, "bow", new ai().ex("bow"));
      a(262, "arrow", new Item().ex("arrow").d(net.minecraft.creativetab.a.ctd));
      a(263, "coal", new an().ex("coal"));
      a(264, "diamond", new Item().ex("diamond").d(net.minecraft.creativetab.a.ctf));
      a(265, "iron_ingot", new Item().ex("ingotIron").d(net.minecraft.creativetab.a.ctf));
      a(266, "gold_ingot", new Item().ex("ingotGold").d(net.minecraft.creativetab.a.ctf));
      a(267, "iron_sword", new cp(v.cYL).ex("swordIron"));
      a(268, "wooden_sword", new cp(v.cYJ).ex("swordWood"));
      a(269, "wooden_shovel", new cn(v.cYJ).ex("shovelWood"));
      a(270, "wooden_pickaxe", new bw(v.cYJ).ex("pickaxeWood"));
      a(271, "wooden_axe", new ac(v.cYJ).ex("hatchetWood"));
      a(272, "stone_sword", new cp(v.cYK).ex("swordStone"));
      a(273, "stone_shovel", new cn(v.cYK).ex("shovelStone"));
      a(274, "stone_pickaxe", new bw(v.cYK).ex("pickaxeStone"));
      a(275, "stone_axe", new ac(v.cYK).ex("hatchetStone"));
      a(276, "diamond_sword", new cp(v.cYM).ex("swordDiamond"));
      a(277, "diamond_shovel", new cn(v.cYM).ex("shovelDiamond"));
      a(278, "diamond_pickaxe", new bw(v.cYM).ex("pickaxeDiamond"));
      a(279, "diamond_axe", new ac(v.cYM).ex("hatchetDiamond"));
      a(280, "stick", new Item().aeh().ex("stick").d(net.minecraft.creativetab.a.ctf));
      a(281, "bowl", new Item().ex("bowl").d(net.minecraft.creativetab.a.ctf));
      a(282, "mushroom_stew", new cm(6).ex("mushroomStew"));
      a(283, "golden_sword", new cp(v.cYN).ex("swordGold"));
      a(284, "golden_shovel", new cn(v.cYN).ex("shovelGold"));
      a(285, "golden_pickaxe", new bw(v.cYN).ex("pickaxeGold"));
      a(286, "golden_axe", new ac(v.cYN).ex("hatchetGold"));
      a(287, "string", new cb(Blocks.cRk).ex("string").d(net.minecraft.creativetab.a.ctf));
      a(288, "feather", new Item().ex("feather").d(net.minecraft.creativetab.a.ctf));
      a(289, "gunpowder", new Item().ex("sulphur").ey("+14&13-13").d(net.minecraft.creativetab.a.ctf));
      a(290, "wooden_hoe", new bj(v.cYJ).ex("hoeWood"));
      a(291, "stone_hoe", new bj(v.cYK).ex("hoeStone"));
      a(292, "iron_hoe", new bj(v.cYL).ex("hoeIron"));
      a(293, "diamond_hoe", new bj(v.cYM).ex("hoeDiamond"));
      a(294, "golden_hoe", new bj(v.cYN).ex("hoeGold"));
      a(295, "wheat_seeds", new ce(Blocks.cPB, Blocks.cPC).ex("seeds"));
      a(296, "wheat", new Item().ex("wheat").d(net.minecraft.creativetab.a.ctf));
      a(297, "bread", new bg(5, 0.6F, false).ex("bread"));
      a(298, "leather_helmet", new y(aa.cZb, 0, 0).ex("helmetCloth"));
      a(299, "leather_chestplate", new y(aa.cZb, 0, 1).ex("chestplateCloth"));
      a(300, "leather_leggings", new y(aa.cZb, 0, 2).ex("leggingsCloth"));
      a(301, "leather_boots", new y(aa.cZb, 0, 3).ex("bootsCloth"));
      a(302, "chainmail_helmet", new y(aa.cZc, 1, 0).ex("helmetChain"));
      a(303, "chainmail_chestplate", new y(aa.cZc, 1, 1).ex("chestplateChain"));
      a(304, "chainmail_leggings", new y(aa.cZc, 1, 2).ex("leggingsChain"));
      a(305, "chainmail_boots", new y(aa.cZc, 1, 3).ex("bootsChain"));
      a(306, "iron_helmet", new y(aa.cZd, 2, 0).ex("helmetIron"));
      a(307, "iron_chestplate", new y(aa.cZd, 2, 1).ex("chestplateIron"));
      a(308, "iron_leggings", new y(aa.cZd, 2, 2).ex("leggingsIron"));
      a(309, "iron_boots", new y(aa.cZd, 2, 3).ex("bootsIron"));
      a(310, "diamond_helmet", new y(aa.cZf, 3, 0).ex("helmetDiamond"));
      a(311, "diamond_chestplate", new y(aa.cZf, 3, 1).ex("chestplateDiamond"));
      a(312, "diamond_leggings", new y(aa.cZf, 3, 2).ex("leggingsDiamond"));
      a(313, "diamond_boots", new y(aa.cZf, 3, 3).ex("bootsDiamond"));
      a(314, "golden_helmet", new y(aa.cZe, 4, 0).ex("helmetGold"));
      a(315, "golden_chestplate", new y(aa.cZe, 4, 1).ex("chestplateGold"));
      a(316, "golden_leggings", new y(aa.cZe, 4, 2).ex("leggingsGold"));
      a(317, "golden_boots", new y(aa.cZe, 4, 3).ex("bootsGold"));
      a(318, "flint", new Item().ex("flint").d(net.minecraft.creativetab.a.ctf));
      a(319, "porkchop", new bg(3, 0.3F, true).ex("porkchopRaw"));
      a(320, "cooked_porkchop", new bg(8, 0.8F, true).ex("porkchopCooked"));
      a(321, "painting", new bi(net.minecraft.entity.item.t.class).ex("painting"));
      a(322, "golden_apple", new x(4, 1.2F, false).aeJ().a(net.minecraft.potion.a.djV.dkr, 5, 1, 1.0F).ex("appleGold"));
      a(323, "sign", new cg().ex("sign"));
      a(324, "wooden_door", new ap(Blocks.cPG).ex("doorOak"));
      Item var0 = new aj(Blocks.cOs).ex("bucket").fU(16);
      a(325, "bucket", var0);
      a(326, "water_bucket", new aj(Blocks.cOA).ex("bucketWater").q(var0));
      a(327, "lava_bucket", new aj(Blocks.cOC).ex("bucketLava").q(var0));
      a(328, "minecart", new bq(net.minecraft.entity.item.m.cFY).ex("minecart"));
      a(329, "saddle", new cc().ex("saddle"));
      a(330, "iron_door", new ap(Blocks.cPS).ex("doorIron"));
      a(331, "redstone", new ca().ex("redstone").ey("-5+6-7"));
      a(332, "snowball", new cl().ex("snowball"));
      a(333, "boat", new ag().ex("boat"));
      a(334, "leather", new Item().ex("leather").d(net.minecraft.creativetab.a.ctf));
      a(335, "milk_bucket", new ak().ex("milk").q(var0));
      a(336, "brick", new Item().ex("brick").d(net.minecraft.creativetab.a.ctf));
      a(337, "clay_ball", new Item().ex("clay").d(net.minecraft.creativetab.a.ctf));
      a(338, "reeds", new cb(Blocks.cQe).ex("reeds").d(net.minecraft.creativetab.a.ctf));
      a(339, "paper", new Item().ex("paper").d(net.minecraft.creativetab.a.csZ));
      a(340, "book", new ah().ex("book").d(net.minecraft.creativetab.a.csZ));
      a(341, "slime_ball", new Item().ex("slimeball").d(net.minecraft.creativetab.a.csZ));
      a(342, "chest_minecart", new bq(net.minecraft.entity.item.m.cFZ).ex("minecartChest"));
      a(343, "furnace_minecart", new bq(net.minecraft.entity.item.m.cGa).ex("minecartFurnace"));
      a(344, "egg", new at().ex("egg"));
      a(345, "compass", new Item().ex("compass").d(net.minecraft.creativetab.a.ctc));
      a(346, "fishing_rod", new be().ex("fishingRod"));
      a(347, "clock", new Item().ex("clock").d(net.minecraft.creativetab.a.ctc));
      a(348, "glowstone_dust", new Item().ex("yellowDust").ey("+5-6-7").d(net.minecraft.creativetab.a.ctf));
      a(349, "fish", new bc(false).ex("fish").bN(true));
      a(350, "cooked_fish", new bc(true).ex("fish").bN(true));
      a(351, "dye", new ar().ex("dyePowder"));
      a(352, "bone", new Item().ex("bone").aeh().d(net.minecraft.creativetab.a.csZ));
      a(353, "sugar", new Item().ex("sugar").ey("-0+1-2-3&4-4+13").d(net.minecraft.creativetab.a.ctf));
      a(354, "cake", new cb(Blocks.cQs).fU(1).ex("cake").d(net.minecraft.creativetab.a.ctb));
      a(355, "bed", new ae().fU(1).ex("bed"));
      a(356, "repeater", new cb(Blocks.cQt).ex("diode").d(net.minecraft.creativetab.a.csX));
      a(357, "cookie", new bg(2, 0.1F, false).ex("cookie"));
      a(358, "filled_map", new bo().ex("map"));
      a(359, "shears", new cf().ex("shears"));
      a(360, "melon", new bg(2, 0.3F, false).ex("melon"));
      a(361, "pumpkin_seeds", new ce(Blocks.cQD, Blocks.cPC).ex("seeds_pumpkin"));
      a(362, "melon_seeds", new ce(Blocks.cQE, Blocks.cPC).ex("seeds_melon"));
      a(363, "beef", new bg(3, 0.3F, true).ex("beefRaw"));
      a(364, "cooked_beef", new bg(8, 0.8F, true).ex("beefCooked"));
      a(365, "chicken", new bg(2, 0.3F, true).a(net.minecraft.potion.a.dkc.dkr, 30, 0, 0.3F).ex("chickenRaw"));
      a(366, "cooked_chicken", new bg(6, 0.6F, true).ex("chickenCooked"));
      a(367, "rotten_flesh", new bg(4, 0.1F, true).a(net.minecraft.potion.a.dkc.dkr, 30, 0, 0.8F).ex("rottenFlesh"));
      a(368, "ender_pearl", new ax().ex("enderPearl"));
      a(369, "blaze_rod", new Item().ex("blazeRod").d(net.minecraft.creativetab.a.ctf).aeh());
      a(370, "ghast_tear", new Item().ex("ghastTear").ey("+0-1-2-3&4-4+13").d(net.minecraft.creativetab.a.cte));
      a(371, "gold_nugget", new Item().ex("goldNugget").d(net.minecraft.creativetab.a.ctf));
      a(372, "nether_wart", new ce(Blocks.cQT, Blocks.cQo).ex("netherStalkSeeds").ey("+4"));
      a(373, "potion", new by().ex("potion"));
      a(374, "glass_bottle", new bh().ex("glassBottle"));
      a(375, "spider_eye", new bg(2, 0.8F, false).a(net.minecraft.potion.a.dke.dkr, 5, 0, 1.0F).ex("spiderEye").ey("-0-1+2-3&4-4+13"));
      a(376, "fermented_spider_eye", new Item().ex("fermentedSpiderEye").ey("-0+3-4+13").d(net.minecraft.creativetab.a.cte));
      a(377, "blaze_powder", new Item().ex("blazePowder").ey("+0-1-2+3&4-4+13").d(net.minecraft.creativetab.a.cte));
      a(378, "magma_cream", new Item().ex("magmaCream").ey("+0+1-2-3&4-4+13").d(net.minecraft.creativetab.a.cte));
      a(379, "brewing_stand", new cb(Blocks.cQV).ex("brewingStand").d(net.minecraft.creativetab.a.cte));
      a(380, "cauldron", new cb(Blocks.cQW).ex("cauldron").d(net.minecraft.creativetab.a.cte));
      a(381, "ender_eye", new aw().ex("eyeOfEnder"));
      a(382, "speckled_melon", new Item().ex("speckledMelon").ey("+0-1+2-3&4-4+13").d(net.minecraft.creativetab.a.cte));
      a(383, "spawn_egg", new bs().ex("monsterPlacer"));
      a(384, "experience_bottle", new ay().ex("expBottle"));
      a(385, "fire_charge", new az().ex("fireball"));
      a(386, "writable_book", new cr().ex("writingBook").d(net.minecraft.creativetab.a.csZ));
      a(387, "written_book", new as().ex("writtenBook").fU(16));
      a(388, "emerald", new Item().ex("emerald").d(net.minecraft.creativetab.a.ctf));
      a(389, "item_frame", new bi(net.minecraft.entity.item.j.class).ex("frame"));
      a(390, "flower_pot", new cb(Blocks.cRs).ex("flowerPot").d(net.minecraft.creativetab.a.csW));
      a(391, "carrot", new cd(3, 0.6F, Blocks.cRt, Blocks.cPC).ex("carrots"));
      a(392, "potato", new cd(1, 0.3F, Blocks.cRu, Blocks.cPC).ex("potato"));
      a(393, "baked_potato", new bg(5, 0.6F, false).ex("potatoBaked"));
      a(394, "poisonous_potato", new bg(2, 0.3F, false).a(net.minecraft.potion.a.dke.dkr, 5, 0, 0.6F).ex("potatoPoisonous"));
      a(395, "map", new au().ex("emptyMap"));
      a(396, "golden_carrot", new bg(6, 1.2F, false).ex("carrotGolden").ey("-0+1+2-3+13&4-4").d(net.minecraft.creativetab.a.cte));
      a(397, "skull", new ci().ex("skull"));
      a(398, "carrot_on_a_stick", new al().ex("carrotOnAStick"));
      a(399, "nether_star", new ch().ex("netherStar").d(net.minecraft.creativetab.a.ctf));
      a(400, "pumpkin_pie", new bg(8, 0.3F, false).ex("pumpkinPie").d(net.minecraft.creativetab.a.ctb));
      a(401, "fireworks", new ba().ex("fireworks"));
      a(402, "firework_charge", new bb().ex("fireworksCharge").d(net.minecraft.creativetab.a.csZ));
      a(403, "enchanted_book", new av().fU(1).ex("enchantedBook"));
      a(404, "comparator", new cb(Blocks.cRB).ex("comparator").d(net.minecraft.creativetab.a.csX));
      a(405, "netherbrick", new Item().ex("netherbrick").d(net.minecraft.creativetab.a.ctf));
      a(406, "quartz", new Item().ex("netherquartz").d(net.minecraft.creativetab.a.ctf));
      a(407, "tnt_minecart", new bq(net.minecraft.entity.item.m.cGb).ex("minecartTnt"));
      a(408, "hopper_minecart", new bq(net.minecraft.entity.item.m.cGd).ex("minecartHopper"));
      a(409, "prismarine_shard", new Item().ex("prismarineShard").d(net.minecraft.creativetab.a.ctf));
      a(410, "prismarine_crystals", new Item().ex("prismarineCrystals").d(net.minecraft.creativetab.a.ctf));
      a(411, "rabbit", new bg(3, 0.3F, true).ex("rabbitRaw"));
      a(412, "cooked_rabbit", new bg(5, 0.6F, true).ex("rabbitCooked"));
      a(413, "rabbit_stew", new cm(10).ex("rabbitStew"));
      a(414, "rabbit_foot", new Item().ex("rabbitFoot").ey("+0+1-2+3&4-4+13").d(net.minecraft.creativetab.a.cte));
      a(415, "rabbit_hide", new Item().ex("rabbitHide").d(net.minecraft.creativetab.a.ctf));
      a(416, "armor_stand", new ab().ex("armorStand").fU(16));
      a(417, "iron_horse_armor", new Item().ex("horsearmormetal").fU(1).d(net.minecraft.creativetab.a.csZ));
      a(418, "golden_horse_armor", new Item().ex("horsearmorgold").fU(1).d(net.minecraft.creativetab.a.csZ));
      a(419, "diamond_horse_armor", new Item().ex("horsearmordiamond").fU(1).d(net.minecraft.creativetab.a.csZ));
      a(420, "lead", new bl().ex("leash"));
      a(421, "name_tag", new bv().ex("nameTag"));
      a(422, "command_block_minecart", new bq(net.minecraft.entity.item.m.cGe).ex("minecartCommandBlock").d(null));
      a(423, "mutton", new bg(2, 0.3F, true).ex("muttonRaw"));
      a(424, "cooked_mutton", new bg(6, 0.8F, true).ex("muttonCooked"));
      a(425, "banner", new ad().ez("banner"));
      a(427, "spruce_door", new ap(Blocks.cPH).ex("doorSpruce"));
      a(428, "birch_door", new ap(Blocks.cPI).ex("doorBirch"));
      a(429, "jungle_door", new ap(Blocks.cPJ).ex("doorJungle"));
      a(430, "acacia_door", new ap(Blocks.cPK).ex("doorAcacia"));
      a(431, "dark_oak_door", new ap(Blocks.cPL).ex("doorDarkOak"));
      a(2256, "record_13", new bz("13").ex("record"));
      a(2257, "record_cat", new bz("cat").ex("record"));
      a(2258, "record_blocks", new bz("blocks").ex("record"));
      a(2259, "record_chirp", new bz("chirp").ex("record"));
      a(2260, "record_far", new bz("far").ex("record"));
      a(2261, "record_mall", new bz("mall").ex("record"));
      a(2262, "record_mellohi", new bz("mellohi").ex("record"));
      a(2263, "record_stal", new bz("stal").ex("record"));
      a(2264, "record_strad", new bz("strad").ex("record"));
      a(2265, "record_ward", new bz("ward").ex("record"));
      a(2266, "record_11", new bz("11").ex("record"));
      a(2267, "record_wait", new bz("wait").ex("record"));
   }

   private static void J(Block var0) {
      a(var0, new af(var0));
   }

   protected static void a(Block var0, Item var1) {
      a(Block.i(var0), Block.aVt.y(var0), var1);
      cYz.put(var0, var1);
   }

   private static void a(int var0, String var1, Item var2) {
      a(var0, new ResourceLocation(var1), var2);
   }

   private static void a(int var0, ResourceLocation var1, Item var2) {
      cYy.a(var0, var1, var2);
   }
}
