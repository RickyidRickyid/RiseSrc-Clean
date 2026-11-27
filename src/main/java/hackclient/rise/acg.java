package hackclient.rise;

import java.awt.Color;

public enum acg {
   aCD(23, 26, 33, 254),
   aCE(18, 20, 25),
   aCF(255, 255, 255),
   aCG(255, 255, 255, 220),
   aCH(255, 255, 255, 130),
   aCI(0, 0, 0, 50);

   private final Color aCJ;
   private static final acg[] aCK = qI();

   private acg(int var3, int var4, int var5, int var6) {
      this.aCJ = new Color(var3, var4, var5, var6);
   }

   private acg(int var3, int var4, int var5) {
      this.aCJ = new Color(var3, var4, var5, 255);
   }

   public Color qG() {
      return this.aCJ;
   }

   public int qH() {
      return this.aCJ.getRGB();
   }

   public Color V(int var1) {
      return new Color(var1, this.aCJ.getGreen(), this.aCJ.getBlue(), this.aCJ.getAlpha());
   }

   public Color W(int var1) {
      return new Color(this.aCJ.getRed(), var1, this.aCJ.getBlue(), this.aCJ.getAlpha());
   }

   public Color X(int var1) {
      return new Color(this.aCJ.getRed(), this.aCJ.getGreen(), var1, this.aCJ.getAlpha());
   }

   public Color Y(int var1) {
      return new Color(this.aCJ.getRed(), this.aCJ.getGreen(), this.aCJ.getBlue(), var1);
   }

   public int Z(int var1) {
      return this.Y(var1).getRGB();
   }

   private static acg[] qI() {
      return new acg[]{aCD, aCE, aCF, aCG, aCH, aCI};
   }
}
