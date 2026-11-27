package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

public class bu extends bp {
   static final List<bv> bvf = Lists.newArrayList();
   bw bvg;
   private GuiButton bvh;
   cq bvi;
   private final p bvj;
   protected String bvk = "Customize World Presets";
   private String bvl;
   private String bvm;

   public bu(p var1) {
      this.bvj = var1;
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      Keyboard.enableRepeatEvents(true);
      this.bvk = I18n.b("createWorld.customize.custom.presets.title");
      this.bvl = I18n.b("createWorld.customize.presets.share");
      this.bvm = I18n.b("createWorld.customize.presets.list");
      this.bvi = new cq(2, this.fontRendererObj, 50, 40, this.width - 100, 20);
      this.bvg = new bw(this);
      this.bvi.bV(2000);
      this.bvi.bX(this.bvj.EV());
      this.buttonList.add(this.bvh = new GuiButton(0, this.width / 2 - 102, this.height - 27, 100, 20, I18n.b("createWorld.customize.presets.select")));
      this.buttonList.add(new GuiButton(1, this.width / 2 + 3, this.height - 27, 100, 20, I18n.b("gui.cancel")));
      this.Gr();
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.bvg.handleMouseInput();
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      this.bvi.mouseClicked(var1, var2, var3);
      super.mouseClicked(var1, var2, var3);
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (!this.bvi.f(var1, var2)) {
         super.keyTyped(var1, var2);
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      switch (var1.id) {
         case 0:
            this.bvj.cK(this.bvi.getText());
            aHu.a(this.bvj);
            break;
         case 1:
            aHu.a(this.bvj);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.bvg.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, this.bvk, this.width / 2, 8, 16777215);
      this.drawString(this.fontRendererObj, this.bvl, 50, 30, 10526880);
      this.drawString(this.fontRendererObj, this.bvm, 50, 70, 10526880);
      this.bvi.GR();
      super.drawScreen(var1, var2, var3);
   }

   @Override
   public void updateScreen() {
      this.bvi.GN();
      super.updateScreen();
   }

   public void Gr() {
      this.bvh.enabled = this.Gs();
   }

   private boolean Gs() {
      return this.bvg.bvq > -1 && this.bvg.bvq < bvf.size() || this.bvi.getText().length() > 1;
   }

   static {
      net.minecraft.world.gen.h var0 = net.minecraft.world.gen.h.gK(
         "{ \"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":5000.0, \"mainNoiseScaleY\":1000.0, \"mainNoiseScaleZ\":5000.0, \"baseSize\":8.5, \"stretchY\":8.0, \"biomeDepthWeight\":2.0, \"biomeDepthOffset\":0.5, \"biomeScaleWeight\":2.0, \"biomeScaleOffset\":0.375, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":255 }"
      );
      ResourceLocation var1 = new ResourceLocation("textures/gui/presets/water.png");
      bvf.add(new bv(I18n.b("createWorld.customize.custom.preset.waterWorld"), var1, var0));
      var0 = net.minecraft.world.gen.h.gK(
         "{\"coordinateScale\":3000.0, \"heightScale\":6000.0, \"upperLimitScale\":250.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":80.0, \"mainNoiseScaleY\":160.0, \"mainNoiseScaleZ\":80.0, \"baseSize\":8.5, \"stretchY\":10.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":63 }"
      );
      var1 = new ResourceLocation("textures/gui/presets/isles.png");
      bvf.add(new bv(I18n.b("createWorld.customize.custom.preset.isleLand"), var1, var0));
      var0 = net.minecraft.world.gen.h.gK(
         "{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":5000.0, \"mainNoiseScaleY\":1000.0, \"mainNoiseScaleZ\":5000.0, \"baseSize\":8.5, \"stretchY\":5.0, \"biomeDepthWeight\":2.0, \"biomeDepthOffset\":1.0, \"biomeScaleWeight\":4.0, \"biomeScaleOffset\":1.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":63 }"
      );
      var1 = new ResourceLocation("textures/gui/presets/delight.png");
      bvf.add(new bv(I18n.b("createWorld.customize.custom.preset.caveDelight"), var1, var0));
      var0 = net.minecraft.world.gen.h.gK(
         "{\"coordinateScale\":738.41864, \"heightScale\":157.69133, \"upperLimitScale\":801.4267, \"lowerLimitScale\":1254.1643, \"depthNoiseScaleX\":374.93652, \"depthNoiseScaleZ\":288.65228, \"depthNoiseScaleExponent\":1.2092624, \"mainNoiseScaleX\":1355.9908, \"mainNoiseScaleY\":745.5343, \"mainNoiseScaleZ\":1183.464, \"baseSize\":1.8758626, \"stretchY\":1.7137525, \"biomeDepthWeight\":1.7553768, \"biomeDepthOffset\":3.4701107, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":2.535211, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":63 }"
      );
      var1 = new ResourceLocation("textures/gui/presets/madness.png");
      bvf.add(new bv(I18n.b("createWorld.customize.custom.preset.mountains"), var1, var0));
      var0 = net.minecraft.world.gen.h.gK(
         "{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":1000.0, \"mainNoiseScaleY\":3000.0, \"mainNoiseScaleZ\":1000.0, \"baseSize\":8.5, \"stretchY\":10.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":20 }"
      );
      var1 = new ResourceLocation("textures/gui/presets/drought.png");
      bvf.add(new bv(I18n.b("createWorld.customize.custom.preset.drought"), var1, var0));
      var0 = net.minecraft.world.gen.h.gK(
         "{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":2.0, \"lowerLimitScale\":64.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":80.0, \"mainNoiseScaleY\":160.0, \"mainNoiseScaleZ\":80.0, \"baseSize\":8.5, \"stretchY\":12.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":6 }"
      );
      var1 = new ResourceLocation("textures/gui/presets/chaos.png");
      bvf.add(new bv(I18n.b("createWorld.customize.custom.preset.caveChaos"), var1, var0));
      var0 = net.minecraft.world.gen.h.gK(
         "{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":80.0, \"mainNoiseScaleY\":160.0, \"mainNoiseScaleZ\":80.0, \"baseSize\":8.5, \"stretchY\":12.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":true, \"seaLevel\":40 }"
      );
      var1 = new ResourceLocation("textures/gui/presets/luck.png");
      bvf.add(new bv(I18n.b("createWorld.customize.custom.preset.goodLuck"), var1, var0));
   }
}
