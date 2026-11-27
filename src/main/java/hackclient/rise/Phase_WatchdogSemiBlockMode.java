package hackclient.rise;

import net.minecraft.block.BlockAir;

public class Phase_WatchdogSemiBlockMode extends aks<PhaseModule> {
   private final NumberValue Rl = new NumberValue("Amount", this, 1, 0.1, 1.5, 0.1);
   private final NumberValue Rm = new NumberValue("Timer", this, 0.1, 0.1, 1, 0.1);
   private final BooleanValue Rn = new BooleanValue("Packet", this, false);
   private boolean Ro;
   private boolean QH;
   private double Rp;
   private double Rq;
   @EventLink
   public final dk<ej> Rr = var1x -> {
      this.QH = false;
      double var2x = Math.toRadians((double)aHu.bki.pn);
      double var4 = Math.sin(var2x);
      double var6 = Math.cos(var2x);
      if (aHu.bki.cvm) {
         aHu.bki.setPosition(aHu.bki.gW - var4 * 0.01, aHu.bki.gX, aHu.bki.gY + var6 * 0.01);
         this.QH = true;
      } else if (this.Ro && aiv.we()) {
         aHu.bka.dDF = this.Rm.xq().floatValue();
         if (!this.Rn.xq()) {
            aHu.bki.setPosition(aHu.bki.gW - var4 * this.Rl.xq().doubleValue(), aHu.bki.gX, aHu.bki.gY + var6 * this.Rl.xq().doubleValue());
         } else {
            ahu.n(
               new net.minecraft.network.play.client.f(
                  aHu.bki.gW - var4 * this.Rl.xq().doubleValue(), aHu.bki.gX, aHu.bki.gY + var6 * this.Rl.xq().doubleValue(), false
               )
            );
         }

         this.QH = true;
      }
   };
   @EventLink
   public final dk<Event_ep> Rs = var1x -> {
      if (this.Ro && aiv.we()) {
         ait.stop();
      }
   };
   @EventLink
   public final dk<Event_el> Rt = Event_dh::cF;
   @EventLink
   public final dk<Event_et> Ru = var1x -> {
      if (var1x.dg() instanceof BlockAir && this.QH) {
         double var10000 = (double)var1x.dh().xf();
         double var4 = (double)var1x.dh().xg();
         var10000 = (double)var1x.dh().xj();
         if (var4 < aHu.bki.gX) {
         }
      }
   };
   @EventLink
   private final dk<Event_fa> Rv = var1x -> {
      if (this.Ro && aiv.we()) {
      }
   };
   @EventLink
   private final dk<Event_fi> Rw = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.i) {
         net.minecraft.network.play.server.i var2x = (net.minecraft.network.play.server.i)var1x.ds();
         double var3 = var2x.getX();
         double var5 = var2x.getZ();
         double var7 = Math.abs(var3 - this.Rp);
         double var9 = Math.abs(var5 - this.Rq);
         this.Rp = var3;
         this.Rq = var5;
         if (var7 <= 0.001 && var9 <= 0.001) {
            this.Ro = true;
         } else {
            this.Ro = false;
         }
      }
   };

   public Phase_WatchdogSemiBlockMode(String var1, PhaseModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      ChatUtil.b("try to jump around a bit before phasing if its the start of a game");
   }

   @Override
   public void onDisable() {
      this.Ro = false;
   }
}
