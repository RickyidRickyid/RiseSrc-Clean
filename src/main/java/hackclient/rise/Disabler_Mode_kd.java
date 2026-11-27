package hackclient.rise;

import net.minecraft.util.AxisAlignedBB;

public class Disabler_Mode_kd extends aks<DisablerModule> {
   private boolean yp;
   private boolean yq;
   @EventLink
   public final dk<Event_fe> yr = var1x -> {
      if (this.yq) {
         var1x.setCancelled(true);
         this.yq = false;
         ChatUtil.b("Turn off disabler module once this message shows up");
      }
   };
   @EventLink
   private final dk<ej> ys = var1x -> {
      AxisAlignedBB var2x = aHu.bki.Ve().ag(0.0, 1.0, 0.0);
      if (this.yp) {
         aHu.bki.ug += 0.025;
      }

      if (aHu.bkd.a(aHu.bki, var2x).isEmpty() && !this.yp) {
         this.yp = true;
         aHu.bki.jump();
         ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX - 0.1, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
         this.yq = true;
      }
   };

   public Disabler_Mode_kd(String var1, DisablerModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.yp = false;
      this.yq = false;
   }
}
