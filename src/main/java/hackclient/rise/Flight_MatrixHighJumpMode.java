package hackclient.rise;

import net.minecraft.network.Packet;

public class Flight_MatrixHighJumpMode extends aks<FlightModule> {
   private final BooleanValue Hb = new BooleanValue("Self Damage", this, false);
   private final NumberValue Hc = new NumberValue("Height", this, 1.0, 0.42, 7.0, 0.1);
   private int Hd;
   private boolean He;
   private boolean Hf;
   private double Hg;
   private double Hh;
   private double Hi;
   @EventLink
   public final dk<Event_ek> Hj = var1x -> {
      if (aHu.bki.abP == 1) {
      }

      if (this.Hf) {
         aHu.bki.ug = this.Hc.xq().doubleValue();
      }

      if (aHu.bki.cxN >= 1 && aHu.bki.cxN <= 8) {
         if (aHu.bki.aO) {
            aHu.bki.jump();
         } else if (aHu.bki.ug < 0.2) {
            this.Hf = true;
         }
      }

      if (this.Hd < 4 && this.Hb.xq() && aHu.bki.aO) {
         aHu.bki.jump();
         this.Hd++;
      }
   };
   @EventLink
   public final dk<ej> Hk = var1x -> {
      if (this.Hd < 4 && this.Hb.xq()) {
         var1x.setOnGround(false);
      }
   };
   @EventLink
   public final dk<Event_fj> Hl = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.client.h && this.He) {
         this.He = false;
         aHu.bki.uf = this.Hg;
         aHu.bki.ug = this.Hh;
         aHu.bki.uh = this.Hi;
      }
   };
   @EventLink
   public final dk<Event_fi> Hm = var1x -> {
      Packet var2x = var1x.ds();
      if (this.Hf && var2x instanceof net.minecraft.network.play.server.i) {
         this.He = true;
         this.Hg = aHu.bki.uf;
         this.Hh = aHu.bki.ug;
         this.Hi = aHu.bki.uh;
         this.Hf = false;
      }
   };

   public Flight_MatrixHighJumpMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Hd = 0;
      this.Hf = false;
      this.He = false;
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
