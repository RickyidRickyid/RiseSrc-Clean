package hackclient.rise;

import java.awt.Color;

public class aji implements aeh {
   private final Vector2f aTF;
   private final Vector2f aTG;
   private final float aTH;
   private final Color aTI;
   private Color aTJ;
   private Color aTK;
   public rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();
   public rip.vantage.commons.util.time.a hj = new rip.vantage.commons.util.time.a();
   public float arW;

   public aji(Vector2f var1, Color var2, Vector2f var3, float var4) {
      this.aTF = var1;
      this.aTI = var2;
      this.aTG = var3;
      this.aTH = var4;
      this.bN.aX();
      this.arW = (float)var2.getAlpha();
   }

   public aji(Vector2f var1, Vector2f var2) {
      this.aTF = var1;
      this.aTI = ajd.d(ajd.a(this.sj().sk(), this.sj().sl(), Math.random()), (int)(Math.random() * 255.0));
      this.aTG = var2;
      this.aTH = (float)(2.0 + Math.random() * 3.0);
      this.bN.aX();
      this.arW = (float)this.aTI.getAlpha();
   }

   public void cj() {
      if (this.aTJ != null && this.aTK != null) {
         RenderUtil.c((double)this.aTF.x, (double)this.aTF.y, (double)this.aTH, (double)this.aTH, (double)(this.aTH / 2.0F), this.aTJ);
      }
   }

   public void ci() {
      if (this.aTJ != null && this.aTK != null) {
         RenderUtil.c((double)this.aTF.x, (double)this.aTF.y, (double)this.aTH, (double)this.aTH, (double)(this.aTH / 2.0F), this.aTK);
      }
   }

   public void jR() {
      for (int var1 = 0; (long)var1 <= this.bN.aLy(); var1++) {
         this.aTF.setX(this.aTF.getX() + this.aTG.getX() / 10.0F);
         this.aTF.setY(this.aTF.getY() + this.aTG.getY() / 10.0F);
         this.aTG.setX(this.aTG.getX() * 0.999F);
         this.aTG.setY(this.aTG.getY() * 0.999F);
      }

      this.aTK = ajd.d(this.aTI, (int)this.arW * 3);
      this.aTJ = ajd.d(this.aTI, (int)this.arW);
      this.arW = Math.max(this.arW - (float)this.bN.aLy() / 18.0F, 0.0F);
      this.bN.aX();
   }
}
