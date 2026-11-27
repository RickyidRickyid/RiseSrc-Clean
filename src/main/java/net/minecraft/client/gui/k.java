package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;

public class k extends bp {
   private final m boR;
   net.minecraft.world.gen.j boS = net.minecraft.world.gen.j.ayZ();
   private String boT;
   private String boU;
   private String boV;
   private l boW;
   private GuiButton boX;
   private GuiButton boY;
   private GuiButton boZ;

   public k(m var1, String var2) {
      this.boR = var1;
      this.cJ(var2);
   }

   public String EN() {
      return this.boS.toString();
   }

   public void cJ(String var1) {
      this.boS = net.minecraft.world.gen.j.gL(var1);
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      this.boT = I18n.b("createWorld.customize.flat.title");
      this.boU = I18n.b("createWorld.customize.flat.tile");
      this.boV = I18n.b("createWorld.customize.flat.height");
      this.boW = new l(this);
      this.buttonList
         .add(this.boX = new GuiButton(2, this.width / 2 - 154, this.height - 52, 100, 20, I18n.b("createWorld.customize.flat.addLayer") + " (NYI)"));
      this.buttonList
         .add(this.boY = new GuiButton(3, this.width / 2 - 50, this.height - 52, 100, 20, I18n.b("createWorld.customize.flat.editLayer") + " (NYI)"));
      this.buttonList.add(this.boZ = new GuiButton(4, this.width / 2 - 155, this.height - 52, 150, 20, I18n.b("createWorld.customize.flat.removeLayer")));
      this.buttonList.add(new GuiButton(0, this.width / 2 - 155, this.height - 28, 150, 20, I18n.b("gui.done")));
      this.buttonList.add(new GuiButton(5, this.width / 2 + 5, this.height - 52, 150, 20, I18n.b("createWorld.customize.presets")));
      this.buttonList.add(new GuiButton(1, this.width / 2 + 5, this.height - 28, 150, 20, I18n.b("gui.cancel")));
      this.boX.visible = this.boY.visible = false;
      this.boS.ayY();
      this.EO();
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.boW.handleMouseInput();
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      int var2 = this.boS.ayX().size() - this.boW.bpa - 1;
      if (var1.id == 1) {
         aHu.a(this.boR);
      } else if (var1.id == 0) {
         this.boR.bpA = this.EN();
         aHu.a(this.boR);
      } else if (var1.id == 5) {
         aHu.a(new u(this));
      } else if (var1.id == 4 && this.EP()) {
         this.boS.ayX().remove(var2);
         this.boW.bpa = Math.min(this.boW.bpa, this.boS.ayX().size() - 1);
      }

      this.boS.ayY();
      this.EO();
   }

   public void EO() {
      boolean var1 = this.EP();
      this.boZ.enabled = var1;
      this.boY.enabled = var1;
      this.boY.enabled = false;
      this.boX.enabled = false;
   }

   private boolean EP() {
      return this.boW.bpa > -1 && this.boW.bpa < this.boS.ayX().size();
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.boW.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, this.boT, this.width / 2, 8, 16777215);
      int var4 = this.width / 2 - 92 - 16;
      this.drawString(this.fontRendererObj, this.boU, var4, 32, 16777215);
      this.drawString(this.fontRendererObj, this.boV, var4 + 2 + 213 - this.fontRendererObj.bQ(this.boV), 32, 16777215);
      super.drawScreen(var1, var2, var3);
   }
}
