package hackclient.rise;

import org.lwjgl.input.Keyboard;

public class Sneak_HoldMode extends aks<SneakModule> {
   @EventLink
   public final dk<ej> Ry = var0 -> aHu.aLB.ckP.az(true);

   public Sneak_HoldMode(String var1, SneakModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.aLB.ckP.az(Keyboard.isKeyDown(aHu.aLB.ckP.cO()));
   }
}
