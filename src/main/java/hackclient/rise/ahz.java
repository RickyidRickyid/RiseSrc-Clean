package hackclient.rise;

public final class ahz {
   public final double aQY;
   public final double aQZ;
   public final double aRa;
   public final float aRb;
   public final float aRc;

   public ahz(double var1, double var3, double var5, float var7, float var8) {
      this.aQY = var1;
      this.aQZ = var3;
      this.aRa = var5;
      this.aRb = var7;
      this.aRc = var8;
   }

   public boolean b(ahz var1) {
      return this.c(var1) && ahw.g(this.aRb, var1.aRb) && ahw.g(this.aRc, var1.aRc);
   }

   public boolean c(ahz var1) {
      return ahw.o(this.aQY, var1.aQY) && ahw.o(this.aQZ, var1.aQZ) && ahw.o(this.aRa, var1.aRa);
   }

   public net.minecraft.network.play.client.h vD() {
      return new net.minecraft.network.play.client.h(this.aQY, this.aQZ, this.aRa, this.aRb, this.aRc, false);
   }

   boolean vE() {
      return Double.isFinite(this.aQY) && Double.isFinite(this.aQZ) && Double.isFinite(this.aRa) && Float.isFinite(this.aRb) && Float.isFinite(this.aRc);
   }

   @Override
   public String toString() {
      return String.format("xyz=(%a,%a,%a) yaw=%a pitch=%a", this.aQY, this.aQZ, this.aRa, this.aRb, this.aRc);
   }
}
