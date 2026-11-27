package hackclient.rise;

public class Jesus_VulcanGravityMode extends aks<JesusModule> {
   private boolean MJ = true;
   private boolean gD = true;
   private int MK = 0;
   private double gX = 50.0;
   @EventLink
   public final dk<ej> ML = var1x -> {
      if (!aHu.aLB.ckO.RS() && aHu.bki.isInWater() && this.MJ && aHu.bki.gX % 1.0 != 0.0 && aHu.bki.gX * 2.0 % 1.0 != 0.0) {
         aHu.bki.setPosition(aHu.bki.gW, aHu.bki.gX - 0.85, aHu.bki.gY);
         this.MJ = false;
      }

      if (aHu.bki.isInWater() && !aHu.aLB.ckO.RQ() && aHu.bki.gX % 1.0 != 0.0 && aHu.bki.gX * 2.0 % 1.0 != 0.0) {
         ait.strafe(0.34 - Math.random() / 1000.0);
         aHu.bki.ug = 0.0;
      }

      if (this.MJ) {
         this.gX = aHu.bki.gX - 1.6;
      }

      if (aHu.bki.isInWater()) {
         this.MK = 0;
      }

      if (this.MK < 20) {
         ait.strafe();
      }

      this.MK++;
      if (!aHu.aLB.ckO.RQ() && !aHu.aLB.ckO.RS()) {
         this.gD = false;
      } else {
         this.gD = true;
      }

      if (this.gD && aHu.bki.isInWater() && !aHu.aLB.ckO.RQ() && !aHu.aLB.ckO.RS()) {
         aHu.bki.setPosition(aHu.bki.gW, this.gX, aHu.bki.gY);
      }

      if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.isInWater() && !aHu.aLB.ckO.RQ()) {
         ait.strafe(0.05 * (double)(1 + aHu.bki.b(net.minecraft.potion.a.djM).ajR()) + 0.34 - Math.random() / 1000.0);
      }

      if (!aHu.aLB.ckO.RQ() && aHu.bki.isInWater() && aHu.bki.gX % 1.0 != 0.0 && aHu.bki.gX * 2.0 % 1.0 != 0.0) {
         aHu.bki.setPosition(aHu.bki.gW, this.gX, aHu.bki.gY);
      }

      if (aHu.aLB.ckO.RQ() && aHu.bki.isInWater()) {
         aHu.bki.ug = 0.6;
         ait.strafe(0.1);
      }

      if (aHu.bki.isInWater() && !aHu.aLB.ckO.RQ() && !aHu.aLB.ckO.RS() && aHu.bki.gX % 1.0 != 0.0 && aHu.bki.gX * 2.0 % 1.0 != 0.0) {
         aHu.bki.setPosition(aHu.bki.gW, this.gX - 0.2, aHu.bki.gY);
      }

      if (!aHu.bki.isInWater() && !this.MJ && aHu.bki.gX % 1.0 != 0.0 && aHu.bki.gX * 2.0 % 1.0 != 0.0) {
         this.MJ = true;
      }
   };

   public Jesus_VulcanGravityMode(String var1, JesusModule var2) {
      super(var1, var2);
   }
}
