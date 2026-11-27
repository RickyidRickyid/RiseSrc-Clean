package hackclient.rise;

import net.minecraft.network.Packet;
import org.lwjgl.input.Keyboard;

public class Scaffold_WatchdogMode extends aks<ScaffoldModule> {
   public static int bj;
   @EventLink(
      cH = 0
   )
   public final dk<Event_ep> aml = var0 -> {
      if (Keyboard.isKeyDown(aHu.aLB.ckP.cO())) {
         ;
      }
   };
   @EventLink(
      cH = 3
   )
   public final dk<Event_ek> amm = var0 -> {
      if (!Keyboard.isKeyDown(aHu.aLB.ckP.cO()) || aHu.bki.cvO > 20) {
         ;
      }
   };
   @EventLink
   public final dk<Event_fj> amn = var0 -> {
      Packet var1x = var0.ds();
      if (var1x instanceof net.minecraft.network.play.client.k) {
         ;
      }
   };

   public Scaffold_WatchdogMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      bj = 0;
   }
}
