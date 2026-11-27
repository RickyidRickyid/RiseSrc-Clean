package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;

public class aca extends abw {
   private final ArrayList<Vector2d> aCs = new ArrayList<>();
   private Vector2d abq = null;

   public aca(Value<?> var1) {
      super(var1);
      this.aCs.clear();

      for (int var2 = 0; var2 <= 250; var2 += 10) {
         this.aCs.add(new Vector2d((double)var2, 45.0));
      }
   }

   @Override
   public void a(Vector2d var1, int var2, int var3, float var4) {
      this.atb = var1;
      this.atb.setX(this.atb.getX() + 2.5);
      if (this.abq != null) {
         this.abq.setY((double)var3 - var1.getY());
         this.abq.setX(Math.min(Math.max(0.0, this.abq.getX()), this.jz * 5.0));
         this.abq.setY(Math.min(Math.max(0.0, this.abq.getY()), this.jz - 7.0));
      }

      this.cj();
      this.jz = 100.0;
   }

   private void cj() {
      Color var1 = ajd.d(this.sj().sk(), this.qE());
      Color var2 = ajd.d(this.sj().sl(), this.qE());
      this.aCs.forEach(var2x -> RenderUtil.c(this.atb.getX() + var2x.getX(), this.atb.getY() + var2x.getY(), 2.5, var1));

      for (float var3 = 0.0F; var3 <= 1.0F; var3 += 0.1F) {
         var var4 = new ArrayList<>(this.aCs);
         var var5 = new ArrayList();
         var var6 = new ArrayList();

         while (var4.size() > 1) {
            for (int var7 = 0; (double)var7 < Math.ceil((double)((float)(var4.size() - 1) / 2.0F)); var7 += 2) {
               this.a(var4, var5, var6, var3, var7);
            }

            for (int var8 = var4.size() - 2; (double)var8 >= Math.ceil((double)((float)(var4.size() - 1) / 2.0F)); var8 -= 2) {
               this.a(var4, var5, var6, var3, var8);
            }

            var4.addAll(var6);
            var6.clear();
            var4.removeAll(var5);
            var5.clear();
         }

         RenderUtil.c(
            ((Vector2d)var4.get(0)).getX() + this.atb.getX(),
            ((Vector2d)var4.get(0)).getY() + this.atb.getY(),
            1.5,
            ajd.d(var2, Math.min(200, var2.getAlpha()))
         );
      }
   }

   private void a(ArrayList<Vector2d> var1, ArrayList<Vector2d> var2, ArrayList<Vector2d> var3, float var4, int var5) {
      Vector2d var6 = (Vector2d)var1.get(var5);
      Vector2d var7 = (Vector2d)var1.get(var5 + 1);
      var2.add(var6);
      var2.add(var7);
      var3.add(new Vector2d(var6.getX() + (var7.getX() - var6.getX()) * (double)var4, var6.getY() + (var7.getY() - var6.getY()) * (double)var4));
   }

   @Override
   public boolean e(int var1, int var2, int var3) {
      if (this.atb == null) {
         return false;
      } else if (!ael.e(this.atb.getX(), this.atb.getY(), 400.0, this.jz)) {
         return false;
      } else {
         var var4 = new ArrayList<>(this.aCs);
         var4.sort(
            (var3x, var4x) -> (int)(
                  tb.acq.a(var3x.getX() + this.atb.getX() - (double)var1, var3x.getY() + this.atb.getY() - (double)var2)
                     - tb.acq.a(var4x.getX() + this.atb.getX() - (double)var1, var4x.getY() + this.atb.getY() - (double)var2)
               )
         );
         this.abq = (Vector2d)var4.stream().findFirst().get();
         return true;
      }
   }

   @Override
   public void qk() {
      this.abq = null;
   }

   @Override
   public void ci() {
      this.cj();
   }

   @Override
   public void b(char var1, int var2) {
      if (this.atb != null) {
         ;
      }
   }
}
