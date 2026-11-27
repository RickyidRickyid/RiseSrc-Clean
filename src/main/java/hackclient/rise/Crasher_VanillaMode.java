package hackclient.rise;

public class Crasher_VanillaMode extends aks<CrasherModule> {
   private double x;
   private double y;
   private double z;
   @EventLink
   public final dk<ej> xr = var1x -> {
      this.x += 5.0;
      this.y = Math.min(this.y + 5.0, 255.0);
      this.z += 5.0;
      var1x.setPosX(this.x);
      var1x.setPosY(this.y);
      var1x.setPosZ(this.z);
   };

   public Crasher_VanillaMode(String var1, CrasherModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.x = aHu.bki.gW;
      this.y = aHu.bki.gX;
      this.z = aHu.bki.gY;
   }
}
