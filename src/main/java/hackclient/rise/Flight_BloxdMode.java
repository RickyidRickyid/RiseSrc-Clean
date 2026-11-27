package hackclient.rise;

import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class Flight_BloxdMode extends aks<FlightModule> {
   @EventLink
   private final dk<Event_fe> Fs = var0 -> {
   };
   @EventLink
   private final dk<ej> Ft = var1x -> {
      if (!bb.a(true, true, true, true, true) && !this.e(ScaffoldModule.class).isEnabled()) {
         Random var2x = new Random();
         float var3 = var2x.nextFloat();
         float var4 = var2x.nextFloat();
         ahu.m(
            new net.minecraft.network.play.client.k(
               new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY), net.minecraft.util.ao.dzH.PK(), new ItemStack(Items.cTR), var3, 1.0F, var4
            )
         );
      }
   };

   public Flight_BloxdMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      ChatUtil.b("Collide with a block to fly and remember to collide into a wall in Bedwars to avoid fall damage when landing, press shift to fall faster");
   }
}
