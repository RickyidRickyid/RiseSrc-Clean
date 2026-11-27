package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import com.google.common.primitives.Floats;
import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;

public class p extends bp implements bg, ck {
   private final m bpE;
   protected String bpF = "Customize World Settings";
   protected String bpG = "Page 1 of 3";
   protected String bpH = "Basic Settings";
   protected String[] bpI = new String[4];
   private ba bpJ;
   private GuiButton bpK;
   private GuiButton bpL;
   private GuiButton bpM;
   private GuiButton bpN;
   private GuiButton bpO;
   private GuiButton bpP;
   private GuiButton bpQ;
   private GuiButton bpR;
   private boolean bpS = false;
   private int bpT = 0;
   private boolean bpU = false;
   private final Predicate<String> bpV = var0 -> {
      Float var1x = Floats.tryParse(var0);
      return var0.length() == 0 || var1x != null && Floats.isFinite(var1x) && var1x >= 0.0F;
   };
   private final net.minecraft.world.gen.h bpW = new net.minecraft.world.gen.h();
   private net.minecraft.world.gen.h bpX;
   private final Random bpY = new Random();

   public p(bp var1, String var2) {
      this.bpE = (m)var1;
      this.cK(var2);
   }

   @Override
   public void initGui() {
      int var1 = 0;
      int var2 = 0;
      if (this.bpJ != null) {
         var1 = this.bpJ.FU();
         var2 = this.bpJ.getAmountScrolled();
      }

      this.bpF = I18n.b("options.customizeTitle");
      this.buttonList.clear();
      this.buttonList.add(this.bpN = new GuiButton(302, 20, 5, 80, 20, I18n.b("createWorld.customize.custom.prev")));
      this.buttonList.add(this.bpO = new GuiButton(303, this.width - 100, 5, 80, 20, I18n.b("createWorld.customize.custom.next")));
      this.buttonList.add(this.bpM = new GuiButton(304, this.width / 2 - 187, this.height - 27, 90, 20, I18n.b("createWorld.customize.custom.defaults")));
      this.buttonList.add(this.bpL = new GuiButton(301, this.width / 2 - 92, this.height - 27, 90, 20, I18n.b("createWorld.customize.custom.randomize")));
      this.buttonList.add(this.bpR = new GuiButton(305, this.width / 2 + 3, this.height - 27, 90, 20, I18n.b("createWorld.customize.custom.presets")));
      this.buttonList.add(this.bpK = new GuiButton(300, this.width / 2 + 98, this.height - 27, 90, 20, I18n.b("gui.done")));
      this.bpM.enabled = this.bpS;
      this.bpP = new GuiButton(306, this.width / 2 - 55, 160, 50, 20, I18n.b("gui.yes"));
      this.bpP.visible = false;
      this.buttonList.add(this.bpP);
      this.bpQ = new GuiButton(307, this.width / 2 + 5, 160, 50, 20, I18n.b("gui.no"));
      this.bpQ.visible = false;
      this.buttonList.add(this.bpQ);
      if (this.bpT != 0) {
         this.bpP.visible = true;
         this.bpQ.visible = true;
      }

      this.EU();
      if (var1 != 0) {
         this.bpJ.bH(var1);
         this.bpJ.scrollBy(var2);
         this.EY();
      }
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.bpJ.handleMouseInput();
   }

   private void EU() {
      bf[] var1 = new bf[]{
         new bh(160, I18n.b("createWorld.customize.custom.seaLevel"), true, this, 1.0F, 255.0F, (float)this.bpX.dPt),
         new bc(148, I18n.b("createWorld.customize.custom.useCaves"), true, this.bpX.dPu),
         new bc(150, I18n.b("createWorld.customize.custom.useStrongholds"), true, this.bpX.dPx),
         new bc(151, I18n.b("createWorld.customize.custom.useVillages"), true, this.bpX.dPy),
         new bc(152, I18n.b("createWorld.customize.custom.useMineShafts"), true, this.bpX.dPz),
         new bc(153, I18n.b("createWorld.customize.custom.useTemples"), true, this.bpX.dPA),
         new bc(210, I18n.b("createWorld.customize.custom.useMonuments"), true, this.bpX.dPB),
         new bc(154, I18n.b("createWorld.customize.custom.useRavines"), true, this.bpX.dPC),
         new bc(149, I18n.b("createWorld.customize.custom.useDungeons"), true, this.bpX.dPv),
         new bh(157, I18n.b("createWorld.customize.custom.dungeonChance"), true, this, 1.0F, 100.0F, (float)this.bpX.dPw),
         new bc(155, I18n.b("createWorld.customize.custom.useWaterLakes"), true, this.bpX.dPD),
         new bh(158, I18n.b("createWorld.customize.custom.waterLakeChance"), true, this, 1.0F, 100.0F, (float)this.bpX.dPE),
         new bc(156, I18n.b("createWorld.customize.custom.useLavaLakes"), true, this.bpX.dPF),
         new bh(159, I18n.b("createWorld.customize.custom.lavaLakeChance"), true, this, 10.0F, 100.0F, (float)this.bpX.dPG),
         new bc(161, I18n.b("createWorld.customize.custom.useLavaOceans"), true, this.bpX.dPH),
         new bh(162, I18n.b("createWorld.customize.custom.fixedBiome"), true, this, -1.0F, 37.0F, (float)this.bpX.dPI),
         new bh(163, I18n.b("createWorld.customize.custom.biomeSize"), true, this, 1.0F, 8.0F, (float)this.bpX.dPJ),
         new bh(164, I18n.b("createWorld.customize.custom.riverSize"), true, this, 1.0F, 5.0F, (float)this.bpX.dPK)
      };
      bf[] var2 = new bf[]{
         new be(416, I18n.b("tile.dirt.name"), false),
         null,
         new bh(165, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dPL),
         new bh(166, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dPM),
         new bh(167, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dPN),
         new bh(168, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dPO),
         new be(417, I18n.b("tile.gravel.name"), false),
         null,
         new bh(169, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dPP),
         new bh(170, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dPQ),
         new bh(171, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dPR),
         new bh(172, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dPS),
         new be(418, I18n.b("tile.stone.granite.name"), false),
         null,
         new bh(173, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dPT),
         new bh(174, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dPU),
         new bh(175, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dPV),
         new bh(176, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dPW),
         new be(419, I18n.b("tile.stone.diorite.name"), false),
         null,
         new bh(177, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dPX),
         new bh(178, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dPY),
         new bh(179, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dPZ),
         new bh(180, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQa),
         new be(420, I18n.b("tile.stone.andesite.name"), false),
         null,
         new bh(181, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dQb),
         new bh(182, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dQc),
         new bh(183, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQd),
         new bh(184, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQe),
         new be(421, I18n.b("tile.oreCoal.name"), false),
         null,
         new bh(185, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dQf),
         new bh(186, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dQg),
         new bh(187, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQh),
         new bh(189, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQi),
         new be(422, I18n.b("tile.oreIron.name"), false),
         null,
         new bh(190, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dQj),
         new bh(191, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dQk),
         new bh(192, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQl),
         new bh(193, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQm),
         new be(423, I18n.b("tile.oreGold.name"), false),
         null,
         new bh(194, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dQn),
         new bh(195, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dQo),
         new bh(196, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQp),
         new bh(197, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQq),
         new be(424, I18n.b("tile.oreRedstone.name"), false),
         null,
         new bh(198, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dQr),
         new bh(199, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dQs),
         new bh(200, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQt),
         new bh(201, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQu),
         new be(425, I18n.b("tile.oreDiamond.name"), false),
         null,
         new bh(202, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dQv),
         new bh(203, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dQw),
         new bh(204, I18n.b("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQx),
         new bh(205, I18n.b("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, (float)this.bpX.dQy),
         new be(426, I18n.b("tile.oreLapis.name"), false),
         null,
         new bh(206, I18n.b("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, (float)this.bpX.dQz),
         new bh(207, I18n.b("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, (float)this.bpX.dQA),
         new bh(208, I18n.b("createWorld.customize.custom.center"), false, this, 0.0F, 255.0F, (float)this.bpX.dQB),
         new bh(209, I18n.b("createWorld.customize.custom.spread"), false, this, 0.0F, 255.0F, (float)this.bpX.dQC)
      };
      bf[] var3 = new bf[]{
         new bh(100, I18n.b("createWorld.customize.custom.mainNoiseScaleX"), false, this, 1.0F, 5000.0F, this.bpX.dPk),
         new bh(101, I18n.b("createWorld.customize.custom.mainNoiseScaleY"), false, this, 1.0F, 5000.0F, this.bpX.dPl),
         new bh(102, I18n.b("createWorld.customize.custom.mainNoiseScaleZ"), false, this, 1.0F, 5000.0F, this.bpX.dPm),
         new bh(103, I18n.b("createWorld.customize.custom.depthNoiseScaleX"), false, this, 1.0F, 2000.0F, this.bpX.dPh),
         new bh(104, I18n.b("createWorld.customize.custom.depthNoiseScaleZ"), false, this, 1.0F, 2000.0F, this.bpX.dPi),
         new bh(105, I18n.b("createWorld.customize.custom.depthNoiseScaleExponent"), false, this, 0.01F, 20.0F, this.bpX.dPj),
         new bh(106, I18n.b("createWorld.customize.custom.baseSize"), false, this, 1.0F, 25.0F, this.bpX.dPn),
         new bh(107, I18n.b("createWorld.customize.custom.coordinateScale"), false, this, 1.0F, 6000.0F, this.bpX.dPd),
         new bh(108, I18n.b("createWorld.customize.custom.heightScale"), false, this, 1.0F, 6000.0F, this.bpX.dPe),
         new bh(109, I18n.b("createWorld.customize.custom.stretchY"), false, this, 0.01F, 50.0F, this.bpX.dPo),
         new bh(110, I18n.b("createWorld.customize.custom.upperLimitScale"), false, this, 1.0F, 5000.0F, this.bpX.dPf),
         new bh(111, I18n.b("createWorld.customize.custom.lowerLimitScale"), false, this, 1.0F, 5000.0F, this.bpX.dPg),
         new bh(112, I18n.b("createWorld.customize.custom.biomeDepthWeight"), false, this, 1.0F, 20.0F, this.bpX.dPp),
         new bh(113, I18n.b("createWorld.customize.custom.biomeDepthOffset"), false, this, 0.0F, 20.0F, this.bpX.dQE),
         new bh(114, I18n.b("createWorld.customize.custom.biomeScaleWeight"), false, this, 1.0F, 20.0F, this.bpX.dPr),
         new bh(115, I18n.b("createWorld.customize.custom.biomeScaleOffset"), false, this, 0.0F, 20.0F, this.bpX.dPs)
      };
      bf[] var4 = new bf[]{
         new be(400, I18n.b("createWorld.customize.custom.mainNoiseScaleX") + ":", false),
         new bb(132, String.format("%5.3f", this.bpX.dPk), false, this.bpV),
         new be(401, I18n.b("createWorld.customize.custom.mainNoiseScaleY") + ":", false),
         new bb(133, String.format("%5.3f", this.bpX.dPl), false, this.bpV),
         new be(402, I18n.b("createWorld.customize.custom.mainNoiseScaleZ") + ":", false),
         new bb(134, String.format("%5.3f", this.bpX.dPm), false, this.bpV),
         new be(403, I18n.b("createWorld.customize.custom.depthNoiseScaleX") + ":", false),
         new bb(135, String.format("%5.3f", this.bpX.dPh), false, this.bpV),
         new be(404, I18n.b("createWorld.customize.custom.depthNoiseScaleZ") + ":", false),
         new bb(136, String.format("%5.3f", this.bpX.dPi), false, this.bpV),
         new be(405, I18n.b("createWorld.customize.custom.depthNoiseScaleExponent") + ":", false),
         new bb(137, String.format("%2.3f", this.bpX.dPj), false, this.bpV),
         new be(406, I18n.b("createWorld.customize.custom.baseSize") + ":", false),
         new bb(138, String.format("%2.3f", this.bpX.dPn), false, this.bpV),
         new be(407, I18n.b("createWorld.customize.custom.coordinateScale") + ":", false),
         new bb(139, String.format("%5.3f", this.bpX.dPd), false, this.bpV),
         new be(408, I18n.b("createWorld.customize.custom.heightScale") + ":", false),
         new bb(140, String.format("%5.3f", this.bpX.dPe), false, this.bpV),
         new be(409, I18n.b("createWorld.customize.custom.stretchY") + ":", false),
         new bb(141, String.format("%2.3f", this.bpX.dPo), false, this.bpV),
         new be(410, I18n.b("createWorld.customize.custom.upperLimitScale") + ":", false),
         new bb(142, String.format("%5.3f", this.bpX.dPf), false, this.bpV),
         new be(411, I18n.b("createWorld.customize.custom.lowerLimitScale") + ":", false),
         new bb(143, String.format("%5.3f", this.bpX.dPg), false, this.bpV),
         new be(412, I18n.b("createWorld.customize.custom.biomeDepthWeight") + ":", false),
         new bb(144, String.format("%2.3f", this.bpX.dPp), false, this.bpV),
         new be(413, I18n.b("createWorld.customize.custom.biomeDepthOffset") + ":", false),
         new bb(145, String.format("%2.3f", this.bpX.dQE), false, this.bpV),
         new be(414, I18n.b("createWorld.customize.custom.biomeScaleWeight") + ":", false),
         new bb(146, String.format("%2.3f", this.bpX.dPr), false, this.bpV),
         new be(415, I18n.b("createWorld.customize.custom.biomeScaleOffset") + ":", false),
         new bb(147, String.format("%2.3f", this.bpX.dPs), false, this.bpV)
      };
      this.bpJ = new ba(aHu, this.width, this.height, 32, this.height - 32, 25, this, var1, var2, var3, var4);

      for (int var5 = 0; var5 < 4; var5++) {
         this.bpI[var5] = I18n.b("createWorld.customize.custom.page" + var5);
      }

      this.EY();
   }

   public String EV() {
      return this.bpX.toString().replace("\n", "");
   }

   public void cK(String var1) {
      if (var1 != null && var1.length() != 0) {
         this.bpX = net.minecraft.world.gen.h.gK(var1);
      } else {
         this.bpX = new net.minecraft.world.gen.h();
      }
   }

   @Override
   public void d(int var1, String var2) {
      float var3 = 0.0F;

      try {
         var3 = Float.parseFloat(var2);
      } catch (NumberFormatException var5) {
      }

      float var4 = 0.0F;
      switch (var1) {
         case 132:
            var4 = this.bpX.dPk = net.minecraft.util.bt.I(var3, 1.0F, 5000.0F);
            break;
         case 133:
            var4 = this.bpX.dPl = net.minecraft.util.bt.I(var3, 1.0F, 5000.0F);
            break;
         case 134:
            var4 = this.bpX.dPm = net.minecraft.util.bt.I(var3, 1.0F, 5000.0F);
            break;
         case 135:
            var4 = this.bpX.dPh = net.minecraft.util.bt.I(var3, 1.0F, 2000.0F);
            break;
         case 136:
            var4 = this.bpX.dPi = net.minecraft.util.bt.I(var3, 1.0F, 2000.0F);
            break;
         case 137:
            var4 = this.bpX.dPj = net.minecraft.util.bt.I(var3, 0.01F, 20.0F);
            break;
         case 138:
            var4 = this.bpX.dPn = net.minecraft.util.bt.I(var3, 1.0F, 25.0F);
            break;
         case 139:
            var4 = this.bpX.dPd = net.minecraft.util.bt.I(var3, 1.0F, 6000.0F);
            break;
         case 140:
            var4 = this.bpX.dPe = net.minecraft.util.bt.I(var3, 1.0F, 6000.0F);
            break;
         case 141:
            var4 = this.bpX.dPo = net.minecraft.util.bt.I(var3, 0.01F, 50.0F);
            break;
         case 142:
            var4 = this.bpX.dPf = net.minecraft.util.bt.I(var3, 1.0F, 5000.0F);
            break;
         case 143:
            var4 = this.bpX.dPg = net.minecraft.util.bt.I(var3, 1.0F, 5000.0F);
            break;
         case 144:
            var4 = this.bpX.dPp = net.minecraft.util.bt.I(var3, 1.0F, 20.0F);
            break;
         case 145:
            var4 = this.bpX.dQE = net.minecraft.util.bt.I(var3, 0.0F, 20.0F);
            break;
         case 146:
            var4 = this.bpX.dPr = net.minecraft.util.bt.I(var3, 1.0F, 20.0F);
            break;
         case 147:
            var4 = this.bpX.dPs = net.minecraft.util.bt.I(var3, 0.0F, 20.0F);
      }

      if (var4 != var3 && var3 != 0.0F) {
         ((cq)this.bpJ.bI(var1)).bX(this.b(var1, var4));
      }

      ((cj)this.bpJ.bI(var1 - 132 + 100)).a(var4, false);
      if (!this.bpX.equals(this.bpW)) {
         this.Z(true);
      }
   }

   private void Z(boolean var1) {
      this.bpS = var1;
      this.bpM.enabled = var1;
   }

   @Override
   public String b(int var1, String var2, float var3) {
      return var2 + ": " + this.b(var1, var3);
   }

   private String b(int var1, float var2) {
      switch (var1) {
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 107:
         case 108:
         case 110:
         case 111:
         case 132:
         case 133:
         case 134:
         case 135:
         case 136:
         case 139:
         case 140:
         case 142:
         case 143:
            return String.format("%5.3f", var2);
         case 105:
         case 106:
         case 109:
         case 112:
         case 113:
         case 114:
         case 115:
         case 137:
         case 138:
         case 141:
         case 144:
         case 145:
         case 146:
         case 147:
            return String.format("%2.3f", var2);
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 159:
         case 160:
         case 161:
         default:
            return String.format("%d", (int)var2);
         case 162:
            if (var2 < 0.0F) {
               return I18n.b("gui.all");
            } else if ((int)var2 >= net.minecraft.world.biome.j.dJD.dKE) {
               net.minecraft.world.biome.j var4 = net.minecraft.world.biome.j.axS()[(int)var2 + 2];
               return var4 != null ? var4.dKn : "?";
            } else {
               net.minecraft.world.biome.j var3 = net.minecraft.world.biome.j.axS()[(int)var2];
               return var3 != null ? var3.dKn : "?";
            }
      }
   }

   @Override
   public void i(int var1, boolean var2) {
      switch (var1) {
         case 148:
            this.bpX.dPu = var2;
            break;
         case 149:
            this.bpX.dPv = var2;
            break;
         case 150:
            this.bpX.dPx = var2;
            break;
         case 151:
            this.bpX.dPy = var2;
            break;
         case 152:
            this.bpX.dPz = var2;
            break;
         case 153:
            this.bpX.dPA = var2;
            break;
         case 154:
            this.bpX.dPC = var2;
            break;
         case 155:
            this.bpX.dPD = var2;
            break;
         case 156:
            this.bpX.dPF = var2;
            break;
         case 161:
            this.bpX.dPH = var2;
            break;
         case 210:
            this.bpX.dPB = var2;
      }

      if (!this.bpX.equals(this.bpW)) {
         this.Z(true);
      }
   }

   @Override
   public void c(int var1, float var2) {
      switch (var1) {
         case 100:
            this.bpX.dPk = var2;
            break;
         case 101:
            this.bpX.dPl = var2;
            break;
         case 102:
            this.bpX.dPm = var2;
            break;
         case 103:
            this.bpX.dPh = var2;
            break;
         case 104:
            this.bpX.dPi = var2;
            break;
         case 105:
            this.bpX.dPj = var2;
            break;
         case 106:
            this.bpX.dPn = var2;
            break;
         case 107:
            this.bpX.dPd = var2;
            break;
         case 108:
            this.bpX.dPe = var2;
            break;
         case 109:
            this.bpX.dPo = var2;
            break;
         case 110:
            this.bpX.dPf = var2;
            break;
         case 111:
            this.bpX.dPg = var2;
            break;
         case 112:
            this.bpX.dPp = var2;
            break;
         case 113:
            this.bpX.dQE = var2;
            break;
         case 114:
            this.bpX.dPr = var2;
            break;
         case 115:
            this.bpX.dPs = var2;
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
         case 132:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
         case 147:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 161:
         case 188:
         default:
            break;
         case 157:
            this.bpX.dPw = (int)var2;
            break;
         case 158:
            this.bpX.dPE = (int)var2;
            break;
         case 159:
            this.bpX.dPG = (int)var2;
            break;
         case 160:
            this.bpX.dPt = (int)var2;
            break;
         case 162:
            this.bpX.dPI = (int)var2;
            break;
         case 163:
            this.bpX.dPJ = (int)var2;
            break;
         case 164:
            this.bpX.dPK = (int)var2;
            break;
         case 165:
            this.bpX.dPL = (int)var2;
            break;
         case 166:
            this.bpX.dPM = (int)var2;
            break;
         case 167:
            this.bpX.dPN = (int)var2;
            break;
         case 168:
            this.bpX.dPO = (int)var2;
            break;
         case 169:
            this.bpX.dPP = (int)var2;
            break;
         case 170:
            this.bpX.dPQ = (int)var2;
            break;
         case 171:
            this.bpX.dPR = (int)var2;
            break;
         case 172:
            this.bpX.dPS = (int)var2;
            break;
         case 173:
            this.bpX.dPT = (int)var2;
            break;
         case 174:
            this.bpX.dPU = (int)var2;
            break;
         case 175:
            this.bpX.dPV = (int)var2;
            break;
         case 176:
            this.bpX.dPW = (int)var2;
            break;
         case 177:
            this.bpX.dPX = (int)var2;
            break;
         case 178:
            this.bpX.dPY = (int)var2;
            break;
         case 179:
            this.bpX.dPZ = (int)var2;
            break;
         case 180:
            this.bpX.dQa = (int)var2;
            break;
         case 181:
            this.bpX.dQb = (int)var2;
            break;
         case 182:
            this.bpX.dQc = (int)var2;
            break;
         case 183:
            this.bpX.dQd = (int)var2;
            break;
         case 184:
            this.bpX.dQe = (int)var2;
            break;
         case 185:
            this.bpX.dQf = (int)var2;
            break;
         case 186:
            this.bpX.dQg = (int)var2;
            break;
         case 187:
            this.bpX.dQh = (int)var2;
            break;
         case 189:
            this.bpX.dQi = (int)var2;
            break;
         case 190:
            this.bpX.dQj = (int)var2;
            break;
         case 191:
            this.bpX.dQk = (int)var2;
            break;
         case 192:
            this.bpX.dQl = (int)var2;
            break;
         case 193:
            this.bpX.dQm = (int)var2;
            break;
         case 194:
            this.bpX.dQn = (int)var2;
            break;
         case 195:
            this.bpX.dQo = (int)var2;
            break;
         case 196:
            this.bpX.dQp = (int)var2;
            break;
         case 197:
            this.bpX.dQq = (int)var2;
            break;
         case 198:
            this.bpX.dQr = (int)var2;
            break;
         case 199:
            this.bpX.dQs = (int)var2;
            break;
         case 200:
            this.bpX.dQt = (int)var2;
            break;
         case 201:
            this.bpX.dQu = (int)var2;
            break;
         case 202:
            this.bpX.dQv = (int)var2;
            break;
         case 203:
            this.bpX.dQw = (int)var2;
            break;
         case 204:
            this.bpX.dQx = (int)var2;
            break;
         case 205:
            this.bpX.dQy = (int)var2;
            break;
         case 206:
            this.bpX.dQz = (int)var2;
            break;
         case 207:
            this.bpX.dQA = (int)var2;
            break;
         case 208:
            this.bpX.dQB = (int)var2;
            break;
         case 209:
            this.bpX.dQC = (int)var2;
      }

      if (var1 >= 100 && var1 < 116) {
         Gui var3 = this.bpJ.bI(var1 - 100 + 132);
         if (var3 != null) {
            ((cq)var3).bX(this.b(var1, var2));
         }
      }

      if (!this.bpX.equals(this.bpW)) {
         this.Z(true);
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         switch (var1.id) {
            case 300:
               this.bpE.bpA = this.bpX.toString();
               aHu.a(this.bpE);
               break;
            case 301:
               for (int var2 = 0; var2 < this.bpJ.getSize(); var2++) {
                  bd var3 = this.bpJ.bJ(var2);
                  if (var3.Gb() instanceof GuiButton var5) {
                     if (var5 instanceof cj) {
                        float var6 = ((cj)var5).GF() * (0.75F + this.bpY.nextFloat() * 0.5F) + (this.bpY.nextFloat() * 0.1F - 0.05F);
                        ((cj)var5).V(net.minecraft.util.bt.I(var6, 0.0F, 1.0F));
                     } else if (var5 instanceof ah) {
                        ((ah)var5).ab(this.bpY.nextBoolean());
                     }
                  }

                  if (var3.Gc() instanceof GuiButton var9) {
                     if (var9 instanceof cj) {
                        float var7 = ((cj)var9).GF() * (0.75F + this.bpY.nextFloat() * 0.5F) + (this.bpY.nextFloat() * 0.1F - 0.05F);
                        ((cj)var9).V(net.minecraft.util.bt.I(var7, 0.0F, 1.0F));
                     } else if (var9 instanceof ah) {
                        ((ah)var9).ab(this.bpY.nextBoolean());
                     }
                  }
               }

               return;
            case 302:
               this.bpJ.FX();
               this.EY();
               break;
            case 303:
               this.bpJ.FY();
               this.EY();
               break;
            case 304:
               if (this.bpS) {
                  this.bA(304);
               }
               break;
            case 305:
               aHu.a(new bu(this));
               break;
            case 306:
               this.EX();
               break;
            case 307:
               this.bpT = 0;
               this.EX();
         }
      }
   }

   private void EW() {
      this.bpX.ayT();
      this.EU();
      this.Z(false);
   }

   private void bA(int var1) {
      this.bpT = var1;
      this.aa(true);
   }

   private void EX() {
      switch (this.bpT) {
         case 300:
            this.actionPerformed((ah)this.bpJ.bI(300));
            break;
         case 304:
            this.EW();
      }

      this.bpT = 0;
      this.bpU = true;
      this.aa(false);
   }

   private void aa(boolean var1) {
      this.bpP.visible = var1;
      this.bpQ.visible = var1;
      this.bpL.enabled = !var1;
      this.bpK.enabled = !var1;
      this.bpN.enabled = !var1;
      this.bpO.enabled = !var1;
      this.bpM.enabled = this.bpS && !var1;
      this.bpR.enabled = !var1;
      this.bpJ.ad(!var1);
   }

   private void EY() {
      this.bpN.enabled = this.bpJ.FU() != 0;
      this.bpO.enabled = this.bpJ.FU() != this.bpJ.FV() - 1;
      this.bpG = I18n.b("book.pageIndicator", this.bpJ.FU() + 1, this.bpJ.FV());
      this.bpH = this.bpI[this.bpJ.FU()];
      this.bpL.enabled = this.bpJ.FU() != this.bpJ.FV() - 1;
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      super.keyTyped(var1, var2);
      if (this.bpT == 0) {
         switch (var2) {
            case 200:
               this.R(1.0F);
               break;
            case 208:
               this.R(-1.0F);
               break;
            default:
               this.bpJ.c(var1, var2);
         }
      }
   }

   private void R(float var1) {
      Gui var2 = this.bpJ.FW();
      if (var2 instanceof cq) {
         float var3 = var1;
         if (bp.isShiftKeyDown()) {
            var3 = var1 * 0.1F;
            if (bp.isCtrlKeyDown()) {
               var3 *= 0.1F;
            }
         } else if (bp.isCtrlKeyDown()) {
            var3 = var1 * 10.0F;
            if (bp.isAltKeyDown()) {
               var3 *= 10.0F;
            }
         }

         cq var4 = (cq)var2;
         Float var5 = Floats.tryParse(var4.getText());
         if (var5 != null) {
            var5 = var5 + var3;
            int var6 = var4.getId();
            String var7 = this.b(var4.getId(), var5);
            var4.bX(var7);
            this.d(var6, var7);
         }
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      if (this.bpT == 0 && !this.bpU) {
         this.bpJ.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      super.mouseReleased(var1, var2, var3);
      if (this.bpU) {
         this.bpU = false;
      } else if (this.bpT == 0) {
         this.bpJ.p(var1, var2, var3);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.bpJ.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, this.bpF, this.width / 2, 2, 16777215);
      this.drawCenteredString(this.fontRendererObj, this.bpG, this.width / 2, 12, 16777215);
      this.drawCenteredString(this.fontRendererObj, this.bpH, this.width / 2, 22, 16777215);
      super.drawScreen(var1, var2, var3);
      if (this.bpT != 0) {
         drawRect(0, 0, this.width, this.height, Integer.MIN_VALUE);
         this.drawHorizontalLine(this.width / 2 - 91, this.width / 2 + 90, 99, -2039584);
         this.drawHorizontalLine(this.width / 2 - 91, this.width / 2 + 90, 185, -6250336);
         this.drawVerticalLine(this.width / 2 - 91, 99, 185, -2039584);
         this.drawVerticalLine(this.width / 2 + 90, 99, 185, -6250336);
         GlStateManager.Km();
         GlStateManager.Ks();
         Tessellator var4 = Tessellator.LU();
         WorldRenderer var5 = var4.LV();
         aHu.Cc().a(optionsBackground);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         var5.a(7, DefaultVertexFormats.cfg);
         var5.H((double)(this.width / 2 - 90), 185.0, 0.0).s(0.0, 2.65625).s(64, 64, 64, 64).Mj();
         var5.H((double)(this.width / 2 + 90), 185.0, 0.0).s(5.625, 2.65625).s(64, 64, 64, 64).Mj();
         var5.H((double)(this.width / 2 + 90), 100.0, 0.0).s(5.625, 0.0).s(64, 64, 64, 64).Mj();
         var5.H((double)(this.width / 2 - 90), 100.0, 0.0).s(0.0, 0.0).s(64, 64, 64, 64).Mj();
         var4.qu();
         this.drawCenteredString(this.fontRendererObj, I18n.b("createWorld.customize.custom.confirmTitle"), this.width / 2, 105, 16777215);
         this.drawCenteredString(this.fontRendererObj, I18n.b("createWorld.customize.custom.confirm1"), this.width / 2, 125, 16777215);
         this.drawCenteredString(this.fontRendererObj, I18n.b("createWorld.customize.custom.confirm2"), this.width / 2, 135, 16777215);
         this.bpP.drawButton(aHu, var1, var2);
         this.bpQ.drawButton(aHu, var1, var2);
      }
   }
}
