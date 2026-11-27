package hackclient.rise;

import lombok.Generated;

public abstract class abw implements aeh {
   public double jz = 14.0;
   public Vector2d atb;
   public Value<?> aBQ;
   public int aBR = 255;

   public abw(Value<?> var1) {
      this.aBQ = var1;
   }

   public abstract void a(Vector2d var1, int var2, int var3, float var4);

   public abstract boolean e(int var1, int var2, int var3);

   public abstract void qk();

   public abstract void ci();

   public abstract void b(char var1, int var2);

   @Generated
   public double db() {
      return this.jz;
   }

   @Generated
   public Vector2d oc() {
      return this.atb;
   }

   @Generated
   public Value<?> qD() {
      return this.aBQ;
   }

   @Generated
   public int qE() {
      return this.aBR;
   }

   @Generated
   public void U(int var1) {
      this.aBR = var1;
   }
}
