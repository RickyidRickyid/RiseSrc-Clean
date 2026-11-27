package hackclient.rise;

import java.util.HashMap;

@gm(
   aliases = {"module.movement.potionextender.name"},
   description = "module.movement.potionextender.description",
   category = Category.MOVEMENT
)
public class PotionExtenderModule extends gj {
   private final NumberValue DV = new NumberValue("Extend Duration", this, 10, 1, 60, 1);
   public final HashMap<net.minecraft.potion.d, rip.vantage.commons.util.time.a> DW = new HashMap<>();
   @EventLink
   public final dk<ej> DX = var1 -> {
      for (net.minecraft.potion.d var3 : aHu.bki.Wx()) {
         if (this.DW.containsKey(var3)) {
            rip.vantage.commons.util.time.a var4 = this.DW.get(var3);
            if (var4.T(this.DV.xq().longValue() * 1000L)) {
               aHu.bki.eL(var3.ajQ());
               this.DW.remove(var3);
            }
         } else if (var3.cKg == 1) {
            rip.vantage.commons.util.time.a var5 = new rip.vantage.commons.util.time.a();
            var5.aX();
            this.DW.put(var3, var5);
         }
      }
   };
}
