package hackclient.rise;

@gm(
   aliases = {"module.other.antiafk.name"},
   description = "module.other.antiafk.description",
   category = Category.MOVEMENT
)
public final class AntiAFKModule extends gj {
   private int VR;
   @EventLink
   public final dk<ej> VS = var1 -> {
      net.minecraft.client.settings.a var2 = aHu.aLB;
      if (var2.ckO.RS() || var2.ckN.RS() || var2.ckK.RS() || var2.ckL.RS() || var2.ckM.RS()) {
         this.VR = 0;
      }

      this.VR++;
      if (this.VR >= 200) {
         if (aHu.bki.aUE % 5 == 0) {
            aHu.aLB.ckN.az(false);
            aHu.aLB.ckL.az(false);
            aHu.aLB.ckO.az(false);
         }

         if (aHu.bki.aUE % 20 == 0) {
            if (aHu.bki.aUE % 40 == 0) {
               aHu.aLB.ckN.az(true);
            } else {
               aHu.aLB.ckL.az(true);
            }
         }

         if (aHu.bki.aUE % 100 == 0) {
            aHu.aLB.ckO.az(true);
         }
      }
   };
}
