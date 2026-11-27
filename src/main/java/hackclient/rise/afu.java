package hackclient.rise;

public class afu {
   public Vector2d atb;
   public Vector2d aws;
   public Vector2d aKs;
   public Vector2d bS = new Vector2d(0.0, 0.0);
   public boolean dragging = false;
   public rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();

   public afu(Vector2d var1, Vector2d var2) {
      this.atb = this.aws = var1;
      this.aKs = var2;
   }

   public void al(int var1) {
      Vector2d var2 = afv.tF();
      if (agt.a(this.atb, this.aKs, var2.x, var2.y) && var1 == 0) {
         this.dragging = true;
         this.bS.x = this.aws.x - var2.x;
         this.bS.y = this.aws.y - var2.y;
      }
   }

   public void cj() {
      Vector2d var1 = afv.tF();
      if (this.dragging) {
         if (this.aws == null) {
            this.aws = new Vector2d(0.0, 0.0);
         }

         this.aws.x = var1.x + this.bS.x;
         this.aws.y = var1.y + this.bS.y;
      }

      if (this.aws != null) {
         if (Math.abs(this.atb.x - this.aws.x) > 1.0 || Math.abs(this.atb.y - this.aws.y) > 1.0) {
            for (int var2 = 0; (long)var2 <= this.bN.aLy(); var2++) {
               this.atb.x = (this.atb.x * 38.0 + this.aws.x) / 39.0;
               this.atb.y = (this.atb.y * 38.0 + this.aws.y) / 39.0;
            }
         }

         this.bN.aX();
      }
   }

   public void qp() {
      this.dragging = false;
   }
}
