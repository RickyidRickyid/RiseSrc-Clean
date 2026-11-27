package net.minecraft.client.renderer.texture;

public class Stitcher$Holder implements Comparable<Stitcher$Holder> {
   private final TextureAtlasSprite ccd;
   private final int cce;
   private final int ccf;
   private final int ccg;
   private boolean cch;
   private float cci = 1.0F;

   public Stitcher$Holder(TextureAtlasSprite var1, int var2) {
      this.ccd = var1;
      this.cce = var1.OI();
      this.ccf = var1.OJ();
      this.ccg = var2;
      this.cch = Stitcher.af(this.ccf, var2) > Stitcher.af(this.cce, var2);
   }

   public TextureAtlasSprite OD() {
      return this.ccd;
   }

   public int getWidth() {
      return this.cch ? Stitcher.af((int)((float)this.ccf * this.cci), this.ccg) : Stitcher.af((int)((float)this.cce * this.cci), this.ccg);
   }

   public int getHeight() {
      return this.cch ? Stitcher.af((int)((float)this.cce * this.cci), this.ccg) : Stitcher.af((int)((float)this.ccf * this.cci), this.ccg);
   }

   public void jZ() {
      this.cch = !this.cch;
   }

   public boolean OE() {
      return this.cch;
   }

   public void dC(int var1) {
      if (this.cce > var1 && this.ccf > var1) {
         this.cci = (float)var1 / (float)Math.min(this.cce, this.ccf);
      }
   }

   @Override
   public String toString() {
      return "Holder{width=" + this.cce + ", height=" + this.ccf + "}";
   }

   public int c(Stitcher$Holder var1) {
      int var2;
      if (this.getHeight() == var1.getHeight()) {
         if (this.getWidth() == var1.getWidth()) {
            if (this.ccd.OO() == null) {
               return var1.ccd.OO() == null ? 0 : -1;
            }

            return this.ccd.OO().compareTo(var1.ccd.OO());
         }

         var2 = this.getWidth() < var1.getWidth() ? 1 : -1;
      } else {
         var2 = this.getHeight() < var1.getHeight() ? 1 : -1;
      }

      return var2;
   }
}
