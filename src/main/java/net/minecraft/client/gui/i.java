package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;

public class i extends cu {
   private final String boG;
   private final String boH;
   private final String boI;
   private boolean boJ = true;

   public i(cv var1, String var2, int var3, boolean var4) {
      super(var1, I18n.b(var4 ? "chat.link.confirmTrusted" : "chat.link.confirm"), var2, var3);
      this.bxp = I18n.b(var4 ? "chat.link.open" : "gui.yes");
      this.bxq = I18n.b(var4 ? "gui.cancel" : "gui.no");
      this.boH = I18n.b("chat.copy");
      this.boG = I18n.b("chat.link.warning");
      this.boI = var2;
   }

   @Override
   public void initGui() {
      super.initGui();
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 50 - 105, this.height / 6 + 96, 100, 20, this.bxp));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 50, this.height / 6 + 96, 100, 20, this.boH));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 50 + 105, this.height / 6 + 96, 100, 20, this.bxq));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 2) {
         this.EL();
      }

      this.bxl.confirmClicked(var1.id == 0, this.bxr);
   }

   public void EL() {
      setClipboardString(this.boI);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      super.drawScreen(var1, var2, var3);
      if (this.boJ) {
         this.drawCenteredString(this.fontRendererObj, this.boG, this.width / 2, 110, 16764108);
      }
   }

   public void EM() {
      this.boJ = false;
   }
}
