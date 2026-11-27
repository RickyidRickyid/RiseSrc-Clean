package hackclient.rise;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class NoFall_WatchdogBlinkMode extends aks<NoFallModule> {
   public int amd = 0;
   public boolean KS;
   public final BooleanValue ame = new BooleanValue("Packet", this, true);
   @EventLink
   public final dk<ej> amf = var1x -> {
      if (aiv.wb() && !this.e(ScaffoldModule.class).isEnabled()) {
         if (aHu.bki.tT == 1 && aHu.bki.ug < 0.0 && aiv.wb() && !aiv.af(3.0)) {
            this.KS = true;
         }

         if (this.KS) {
            bm.a(99999, true, false, false, false, true);
            var1x.setOnGround(true);
            this.amd++;
         }

         if (this.KS && aHu.bki.aO) {
            bm.dispatch();
            this.KS = false;
            this.amd = 0;
         }

         if (this.amd <= 0 && (double)bd.cY > 2.9 && !this.e(ScaffoldModule.class).isEnabled()) {
            var1x.setPosY(var1x.getPosY() + 1.0E-13);
            ahu.m(new net.minecraft.network.play.client.k(net.minecraft.util.b.dxd, 0, new ItemStack(Items.cTR, 1), 0.5F, 0.5F, 0.5F));
            aHu.bka.dDF = 0.5F;
            ahu.m(new net.minecraft.network.play.client.e(true));
            bd.cY = 0.0F;
         }
      }
   };
   @EventLink
   public final dk<ft> amg = var1x -> {
      if (this.amd > 0) {
         aHu.fontRendererObj.c("Blinking: " + this.amd, (double)aHu.ka.getScaledWidth() / 2.0, (double)aHu.ka.getScaledHeight() / 2.0 + 20.0, -1);
      }
   };

   public NoFall_WatchdogBlinkMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }
}
