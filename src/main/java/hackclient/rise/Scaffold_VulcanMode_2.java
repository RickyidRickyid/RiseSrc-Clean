package hackclient.rise;

import net.minecraft.item.ItemStack;

public class Scaffold_VulcanMode_2 extends aks<ScaffoldModule> {
   @EventLink
   public final dk<ej> ans = var0 -> {
      if (aHu.aLB.ckO.RQ() && aiv.ay(2) && aHu.bki.tT > 3) {
         ItemStack var1x = aHu.bki.cLn.cMS[aHu.bki.cLn.cMU];
         if (var1x != null && var1x.dap > 2) {
         }

         if (!ait.isMoving()) {
            var0.setOnGround(true);
            aHu.bki.aO = true;
            aHu.bki.ug = 0.5;
            if (aHu.bki.aUE % 2 == 0) {
               var0.setPosX(var0.getPosX() + 0.1);
            }
         }
      }
   };

   public Scaffold_VulcanMode_2(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
