package hackclient.rise;

import java.lang.reflect.Field;
import java.util.ArrayList;
import lombok.Generated;

public final class aci implements ach, aeh {
   private ClickGUI H;
   private acr aCL = new acr(new ArrayList<>(), new Vector2f(0.0F, 0.0F), this.sj().sk());
   private acr aCM = new acr(new ArrayList<>(), new Vector2f(0.0F, 0.0F), this.sj().sk());
   private float aCN = 10.0F;
   public ArrayList<abw> cj = new ArrayList<>();

   @Override
   public void aT() {
   }

   @Override
   public void b(int var1, int var2, float var3) {
      Vector2f var4 = new Vector2f(this.H.pH()).i(this.aCN, 0.0F);
      RenderUtil.c((double)var4.getX(), (double)(var4.getY() + this.aCN), (double)(this.H.aoq.x - this.aCN * 2.0F), 100.0, (double)this.H.pW(), acg.aCE.qG());
      this.aCL.b(this.sj().sk());
      this.aCL.i(new Vector2f(var4.i(this.aCN, 0.0F)));
      this.aCL.ri();
      this.aCM.b(this.sj().sl());
      this.aCM.i(new Vector2f(var4.i(this.aCN, 0.0F)));
      this.aCM.ri();
      var4 = var4.i(0.0F, 100.0F);
      var4 = var4.i(0.0F, this.aCN * 2.0F);
      RenderUtil.c(
         (double)var4.getX(),
         (double)var4.getY(),
         (double)(this.H.aoq.x - this.aCN * 2.0F),
         (double)(this.H.pI().getY() - (var4.getY() - this.H.pH().getY()) - this.aCN),
         (double)this.H.pW(),
         acg.aCE.qG()
      );
      var4 = var4.i(0.0F, this.aCN);

      for (abw var6 : this.ql()) {
         if (var6.qD() == null || var6.qD().xo() == null || !var6.qD().xo().getAsBoolean()) {
            var6.U(200);
            var6.a(new Vector2d((double)(var4.x + 1.0F + this.aCN + (float)(var6.qD().xo() == null ? 0 : 10)), (double)var4.y), var1, var2, var3);
            var4 = var4.i(0.0F, (float)var6.db());
         }
      }
   }

   @Override
   public void a(char var1, int var2) {
      for (abw var4 : this.ql()) {
         var4.b(var1, var2);
      }
   }

   @Override
   public void f(int var1, int var2, int var3) {
      for (abw var5 : this.ql()) {
         if ((var5.qD() == null || var5.qD().xo() == null || !var5.qD().xo().getAsBoolean()) && var5.e(var1, var2, var3)) {
            break;
         }
      }
   }

   @Override
   public void pr() {
      for (abw var2 : this.ql()) {
         var2.qk();
      }
   }

   @Override
   public void qJ() {
      new Vector2f(this.H.pH());
      this.aCL.qJ();
      this.aCM.qJ();
   }

   @Override
   public boolean qL() {
      return true;
   }

   @Override
   public boolean qK() {
      return this.cj.stream().noneMatch(var0 -> {
         for (Field var4 : var0.getClass().getDeclaredFields()) {
            if (var4.getType().equals(agw.class)) {
               try {
                  return ((agw)var4.get(var0)).ux();
               } catch (IllegalAccessException var5) {
               }
            }
         }

         return false;
      });
   }

   @Generated
   @Override
   public ClickGUI v() {
      return this.H;
   }

   @Generated
   public acr qM() {
      return this.aCL;
   }

   @Generated
   public acr qN() {
      return this.aCM;
   }

   @Generated
   public float qO() {
      return this.aCN;
   }

   @Generated
   public ArrayList<abw> ql() {
      return this.cj;
   }

   @Generated
   public void a(ClickGUI var1) {
      this.H = var1;
   }

   @Generated
   public void a(acr var1) {
      this.aCL = var1;
   }

   @Generated
   public void b(acr var1) {
      this.aCM = var1;
   }

   @Generated
   public void v(float var1) {
      this.aCN = var1;
   }

   @Generated
   public void a(ArrayList<abw> var1) {
      this.cj = var1;
   }
}
