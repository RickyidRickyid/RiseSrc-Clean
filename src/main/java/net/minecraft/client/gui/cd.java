package net.minecraft.client.gui;

public class cd extends bp implements net.minecraft.util.be {
   private String bvO = "";
   private String bvP = "";
   private int bqg;
   private boolean bvQ;
   private final net.optifine.ah bvR = net.optifine.ai.aBC();

   @Override
   public void cy(String var1) {
      this.cx(var1);
   }

   @Override
   public void cx(String var1) {
      this.bvO = var1;
      this.cA("Working...");
   }

   @Override
   public void cA(String var1) {
      this.bvP = var1;
      this.bv(0);
   }

   @Override
   public void bv(int var1) {
      this.bqg = var1;
   }

   @Override
   public void Ba() {
      this.bvQ = true;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      if (this.bvQ) {
         if (!aHu.Cx()) {
            aHu.a(null);
         }
      } else {
         if (this.bvR != null && aHu.bkd == null) {
            this.bvR.bG(this.width, this.height);
         } else {
            this.drawDefaultBackground();
         }

         if (this.bqg > 0) {
            this.drawCenteredString(this.fontRendererObj, this.bvO, this.width / 2, 70, 16777215);
            this.drawCenteredString(this.fontRendererObj, this.bvP + " " + this.bqg + "%", this.width / 2, 90, 16777215);
         }

         super.drawScreen(var1, var2, var3);
      }
   }
}
