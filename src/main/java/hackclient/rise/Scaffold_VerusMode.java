package hackclient.rise;

import org.lwjgl.input.Keyboard;

public class Scaffold_VerusMode extends aks<ScaffoldModule> {
   int bj;
   @EventLink(
      cH = 0
   )
   public final dk<Event_ep> ami = var0 -> {
      if (Keyboard.isKeyDown(aHu.aLB.ckP.cO())) {
         aHu.aLB.ckQ.az(false);
         aHu.bki.setSprinting(false);
      }
   };
   @EventLink(
      cH = 3
   )
   public final dk<Event_ek> amj = var1x -> {
      if (Keyboard.isKeyDown(aHu.aLB.ckP.cO()) && aHu.bki.cvO <= 20) {
         this.bj++;
         if (aHu.bki.gX % 1.0 != 0.0) {
            this.bj = 0;
         }

         if (aHu.bki.ug <= 0.0 && this.bj >= 15) {
            this.xk().ajy = this.xk().ajy.x(0.0, -1.0, 0.0);
         }
      } else {
         this.bj = 1000;
      }
   };
   @EventLink
   public final dk<Event_fj> amk = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.client.k var3
         && !var3.yY().h(new Vector3d(-1.0, -1.0, -1.0))
         && var3.getPlacedBlockDirection() == net.minecraft.util.ao.dzG.PK()) {
      }
   };

   public Scaffold_VerusMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.bj = 1000;
   }
}
