package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import org.lwjgl.input.Keyboard;

public class u extends bp {
   static final List<v> bqA = Lists.newArrayList();
   private final k bqB;
   private String bqC;
   private String bqD;
   private String bqE;
   w bqF;
   private GuiButton bqG;
   cq bqH;

   public u(k var1) {
      this.bqB = var1;
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      Keyboard.enableRepeatEvents(true);
      this.bqC = I18n.b("createWorld.customize.presets.title");
      this.bqD = I18n.b("createWorld.customize.presets.share");
      this.bqE = I18n.b("createWorld.customize.presets.list");
      this.bqH = new cq(2, this.fontRendererObj, 50, 40, this.width - 100, 20);
      this.bqF = new w(this);
      this.bqH.bV(1230);
      this.bqH.bX(this.bqB.EN());
      this.buttonList.add(this.bqG = new GuiButton(0, this.width / 2 - 155, this.height - 28, 150, 20, I18n.b("createWorld.customize.presets.select")));
      this.buttonList.add(new GuiButton(1, this.width / 2 + 5, this.height - 28, 150, 20, I18n.b("gui.cancel")));
      this.Fe();
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.bqF.handleMouseInput();
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      this.bqH.mouseClicked(var1, var2, var3);
      super.mouseClicked(var1, var2, var3);
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (!this.bqH.f(var1, var2)) {
         super.keyTyped(var1, var2);
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 0 && this.Ff()) {
         this.bqB.cJ(this.bqH.getText());
         aHu.a(this.bqB);
      } else if (var1.id == 1) {
         aHu.a(this.bqB);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.bqF.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, this.bqC, this.width / 2, 8, 16777215);
      this.drawString(this.fontRendererObj, this.bqD, 50, 30, 10526880);
      this.drawString(this.fontRendererObj, this.bqE, 50, 70, 10526880);
      this.bqH.GR();
      super.drawScreen(var1, var2, var3);
   }

   @Override
   public void updateScreen() {
      this.bqH.GN();
      super.updateScreen();
   }

   public void Fe() {
      this.bqG.enabled = this.Ff();
   }

   private boolean Ff() {
      return this.bqF.bqM > -1 && this.bqF.bqM < bqA.size() || this.bqH.getText().length() > 1;
   }

   private static void a(String var0, Item var1, net.minecraft.world.biome.j var2, net.minecraft.world.gen.k... var3) {
      a(var0, var1, 0, var2, null, var3);
   }

   private static void a(String var0, Item var1, net.minecraft.world.biome.j var2, List<String> var3, net.minecraft.world.gen.k... var4) {
      a(var0, var1, 0, var2, var3, var4);
   }

   private static void a(String var0, Item var1, int var2, net.minecraft.world.biome.j var3, List<String> var4, net.minecraft.world.gen.k... var5) {
      net.minecraft.world.gen.j var6 = new net.minecraft.world.gen.j();

      for (int var7 = var5.length - 1; var7 >= 0; var7--) {
         var6.ayX().add(var5[var7]);
      }

      var6.iw(var3.dKE);
      var6.ayY();
      if (var4 != null) {
         for (String var8 : var4) {
            var6.ayW().put(var8, Maps.newHashMap());
         }
      }

      bqA.add(new v(var1, var2, var0, var6.toString()));
   }

   static {
      a(
         "Classic Flat",
         Item.I(Blocks.cOu),
         net.minecraft.world.biome.j.dJw,
         Collections.singletonList("village"),
         new net.minecraft.world.gen.k(1, Blocks.cOu),
         new net.minecraft.world.gen.k(2, Blocks.cOv),
         new net.minecraft.world.gen.k(1, Blocks.cOz)
      );
      a(
         "Tunnelers' Dream",
         Item.I(Blocks.cOt),
         net.minecraft.world.biome.j.dJy,
         Arrays.asList("biome_1", "dungeon", "decoration", "stronghold", "mineshaft"),
         new net.minecraft.world.gen.k(1, Blocks.cOu),
         new net.minecraft.world.gen.k(5, Blocks.cOv),
         new net.minecraft.world.gen.k(230, Blocks.cOt),
         new net.minecraft.world.gen.k(1, Blocks.cOz)
      );
      a(
         "Water World",
         Items.cTR,
         net.minecraft.world.biome.j.dJT,
         Arrays.asList("biome_1", "oceanmonument"),
         new net.minecraft.world.gen.k(90, Blocks.cOB),
         new net.minecraft.world.gen.k(5, Blocks.cOE),
         new net.minecraft.world.gen.k(5, Blocks.cOv),
         new net.minecraft.world.gen.k(5, Blocks.cOt),
         new net.minecraft.world.gen.k(1, Blocks.cOz)
      );
      a(
         "Overworld",
         Item.I(Blocks.cOZ),
         BlockTallGrass$EnumType.bfX.yV(),
         net.minecraft.world.biome.j.dJw,
         Arrays.asList("village", "biome_1", "decoration", "stronghold", "mineshaft", "dungeon", "lake", "lava_lake"),
         new net.minecraft.world.gen.k(1, Blocks.cOu),
         new net.minecraft.world.gen.k(3, Blocks.cOv),
         new net.minecraft.world.gen.k(59, Blocks.cOt),
         new net.minecraft.world.gen.k(1, Blocks.cOz)
      );
      a(
         "Snowy Kingdom",
         Item.I(Blocks.cPZ),
         net.minecraft.world.biome.j.dJH,
         Arrays.asList("village", "biome_1"),
         new net.minecraft.world.gen.k(1, Blocks.cPZ),
         new net.minecraft.world.gen.k(1, Blocks.cOu),
         new net.minecraft.world.gen.k(3, Blocks.cOv),
         new net.minecraft.world.gen.k(59, Blocks.cOt),
         new net.minecraft.world.gen.k(1, Blocks.cOz)
      );
      a(
         "Bottomless Pit",
         Items.cTa,
         net.minecraft.world.biome.j.dJw,
         Arrays.asList("village", "biome_1"),
         new net.minecraft.world.gen.k(1, Blocks.cOu),
         new net.minecraft.world.gen.k(3, Blocks.cOv),
         new net.minecraft.world.gen.k(2, Blocks.cOw)
      );
      a(
         "Desert",
         Item.I(Blocks.cOE),
         net.minecraft.world.biome.j.dJx,
         Arrays.asList("village", "biome_1", "decoration", "stronghold", "mineshaft", "dungeon"),
         new net.minecraft.world.gen.k(8, Blocks.cOE),
         new net.minecraft.world.gen.k(52, Blocks.cOS),
         new net.minecraft.world.gen.k(3, Blocks.cOt),
         new net.minecraft.world.gen.k(1, Blocks.cOz)
      );
      a(
         "Redstone Ready",
         Items.cTW,
         net.minecraft.world.biome.j.dJx,
         new net.minecraft.world.gen.k(52, Blocks.cOS),
         new net.minecraft.world.gen.k(3, Blocks.cOt),
         new net.minecraft.world.gen.k(1, Blocks.cOz)
      );
   }
}
