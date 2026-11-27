package hackclient.rise;

import net.minecraft.network.ak;

public class aib extends aia {
   private final net.minecraft.network.play.client.k aRf;

   public aib(net.minecraft.network.play.client.k var1) {
      super(46, net.minecraft.network.a.dbW);
      this.aRf = var1;
   }

   @Override
   public void b(ak var1) {
      var1.gr(0);
      var1.ak(this.aRf.yY());
      var1.gr(this.aRf.getPlacedBlockDirection());
      var1.writeFloat(this.aRf.dey);
      var1.writeFloat(this.aRf.dez);
      var1.writeFloat(this.aRf.deA);
      var1.writeBoolean(false);
   }

   @Override
   public void a(ak var1) {
   }
}
