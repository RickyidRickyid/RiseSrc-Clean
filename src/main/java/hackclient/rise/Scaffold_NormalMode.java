package hackclient.rise;

import org.lwjgl.input.Keyboard;

public class Scaffold_NormalMode extends aks<ScaffoldModule> {
   @EventLink(
      cH = 1
   )
   public final dk<Event_ek> amh = var1x -> {
      if (Keyboard.isKeyDown(aHu.aLB.ckP.cO())) {
         this.xk().ajy = this.xk().ajy.x(0.0, -1.0, 0.0);
      }
   };

   public Scaffold_NormalMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
