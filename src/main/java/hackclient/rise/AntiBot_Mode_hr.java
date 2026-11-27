package hackclient.rise;

import net.minecraft.entity.Entity;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class AntiBot_Mode_hr extends aks<AntiBotModule> {
   private boolean ji;
   @EventLink
   public final dk<ej> rB = var1x -> {
      if (Mouse.isButtonDown(2) || Keyboard.isKeyDown(29) && aHu.aLB.ckU.RQ()) {
         if (this.ji) {
            return;
         }

         this.ji = true;
         if (aHu.bkA.dCK == net.minecraft.util.cf.dCP) {
            r var2x = a.a.x();
            Entity var3 = aHu.bkA.dCM;
            if (var2x.a(this, var3)) {
               a.a.x().c(this, var3);
            } else {
               a.a.x().b(this, var3);
            }
         }
      } else {
         this.ji = false;
      }
   };

   public AntiBot_Mode_hr(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
   }
}
