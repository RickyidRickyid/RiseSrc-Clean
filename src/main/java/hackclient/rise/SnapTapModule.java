package hackclient.rise;

@gm(
   aliases = {"module.movement.snaptap.name", "Null Move", "SOCD", "Null Binds"},
   description = "module.movement.snaptap.description",
   category = Category.MOVEMENT
)
public class SnapTapModule extends gj {
   private boolean DY;
   private boolean DZ;
   private boolean Ea;
   private boolean Eb;
   private long Ec;
   private long Ed;
   private long Ee;
   private long Ef;
   @EventLink
   public final dk<Event_ea> Eg = var1 -> {
      boolean var2 = aHu.aLB.ckK.RQ();
      boolean var3 = aHu.aLB.ckM.RQ();
      boolean var4 = aHu.aLB.ckL.RQ();
      boolean var5 = aHu.aLB.ckN.RQ();
      long var6 = System.currentTimeMillis();
      if (var2 && !this.DY) {
         this.Ec = var6;
      }

      if (var3 && !this.DZ) {
         this.Ed = var6;
      }

      if (var4 && !this.Ea) {
         this.Ee = var6;
      }

      if (var5 && !this.Eb) {
         this.Ef = var6;
      }

      if (var2 && var3) {
         if (this.Ec != this.Ed) {
            var1.setForward(this.Ec > this.Ed ? 1.0F : -1.0F);
         } else {
            var1.setForward(0.0F);
         }
      } else if (var2) {
         var1.setForward(1.0F);
      } else if (var3) {
         var1.setForward(-1.0F);
      }

      if (var4 && var5) {
         if (this.Ee != this.Ef) {
            var1.setStrafe(this.Ee > this.Ef ? 1.0F : -1.0F);
         } else {
            var1.setStrafe(0.0F);
         }
      } else if (var4) {
         var1.setStrafe(1.0F);
      } else if (var5) {
         var1.setStrafe(-1.0F);
      }

      this.DY = var2;
      this.DZ = var3;
      this.Ea = var4;
      this.Eb = var5;
   };

   @Override
   public void onDisable() {
      this.DY = false;
      this.DZ = false;
      this.Ea = false;
      this.Eb = false;
      this.Ec = 0L;
      this.Ed = 0L;
      this.Ee = 0L;
      this.Ef = 0L;
   }
}
