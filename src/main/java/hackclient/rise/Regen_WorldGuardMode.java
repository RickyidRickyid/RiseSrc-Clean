package hackclient.rise;

import net.minecraft.network.Packet;

public final class Regen_WorldGuardMode extends aks<RegenModule> {
   private final NumberValue st = new NumberValue("Minimum Health", this, 15, 1, 20, 1);
   private int hV;
   private float gZ;
   private float ha;
   @EventLink
   public final dk<ej> su = var1x -> {
      if (!aHu.bki.aO || !(aHu.bki.getHealth() < this.st.xq().floatValue())) {
         this.gZ = var1x.getYaw();
         this.ha = var1x.getPitch();
         this.hV = 0;
      } else if (this.hV <= 1) {
         var1x.setPosY(var1x.getPosY() - 0.05);
         var1x.setYaw(this.gZ);
         var1x.setPitch(this.ha);
         this.hV++;
      }
   };
   @EventLink
   public final dk<Event_fj> sv = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.client.c && aHu.bki.aO && aHu.bki.getHealth() < this.st.xq().floatValue() && this.hV <= 1) {
         net.minecraft.network.play.client.c var3 = (net.minecraft.network.play.client.c)var2x;
         if (var3.agC().equals(net.minecraft.network.play.client.d.dek)) {
            var1x.cF();
            ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, true));
            ahu.n(var3);
            ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX - 0.05, aHu.bki.gY, false));
         }
      }
   };
   @EventLink
   public final dk<Event_fi> sw = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.ax && this.hV <= 1) {
         var1x.cF();
      }
   };
   @EventLink
   public final dk<Event_ep> sx = var1x -> {
      if (aHu.bki.aO && aHu.bki.getHealth() < this.st.xq().floatValue() && this.hV <= 1) {
         var1x.setSpeed(0.0);
      }
   };
   @EventLink
   public final dk<Event_ea> sy = var1x -> {
      if (aHu.bki.aO && aHu.bki.getHealth() < this.st.xq().floatValue() && this.hV <= 1) {
         var1x.setJump(false);
      }
   };

   public Regen_WorldGuardMode(String var1, RegenModule var2) {
      super(var1, var2);
   }
}
