package hackclient.rise;

import net.minecraft.network.Packet;

@gm(
   aliases = {"module.movement.stuck.name", "stasis"},
   description = "module.movement.stuck.description",
   category = Category.MOVEMENT
)
public class StuckModule extends gj {
   private Vector3d EE;
   private final BooleanValue EF = new BooleanValue("Rotate", this, false);
   private final BooleanValue EG = new BooleanValue("Test", this, false);
   private final NumberValue EH = new NumberValue("Pulse Ticks", this, 0, 0, 30, 1);
   private boolean EI;
   private int EJ;
   private int EK;
   @EventLink
   public final dk<Event_ei> EL = var1 -> {
      if (this.EI) {
         ait.stop();
         aHu.bki.ug = 0.0;
      }
   };
   @EventLink
   public final dk<Event_ff> EM = var1 -> {
      int var2 = this.EH.xq().intValue();
      if (var2 <= 0) {
         if (!this.EI) {
            this.ho();
         }

         this.EJ = 0;
         this.EK = 0;
      } else if (this.EI) {
         if (++this.EJ >= var2) {
            this.hp();
            this.EJ = 0;
            this.EK = 1;
         }
      } else {
         if (this.EK > 0 && --this.EK <= 0) {
            this.ho();
         }
      }
   };
   @EventLink
   public final dk<Event_fj> EN = var1 -> {
      Packet var2 = var1.ds();
      if (this.EG.xq()
         && this.EI
         && (
            var2 instanceof net.minecraft.network.play.client.c
               || var2 instanceof net.minecraft.network.play.client.i
               || var2 instanceof net.minecraft.network.play.client.k
         )) {
         this.hq();
      }

      if (this.EI && var2 instanceof net.minecraft.network.play.client.e) {
         if (!this.EF.xq()) {
            var1.cF();
            return;
         }

         if (!(var2 instanceof net.minecraft.network.play.client.g)) {
            var1.cF();
         }
      }
   };

   @Override
   public void onEnable() {
      this.EI = false;
      this.EJ = 0;
      this.EK = 0;
      this.ho();
   }

   @Override
   public void onDisable() {
      this.EJ = 0;
      this.EK = 0;
      this.hp();
   }

   private void ho() {
      if (!this.EI) {
         this.EE = new Vector3d(aHu.bki.uf, aHu.bki.ug, aHu.bki.uh);
         this.EI = true;
      }
   }

   private void hp() {
      if (this.EI) {
         if (this.EE != null) {
            aHu.bki.uf = this.EE.x;
            aHu.bki.ug = this.EE.y;
            aHu.bki.uh = this.EE.z;
         }

         this.EI = false;
      }
   }

   private void hq() {
      this.hp();
      this.EJ = 0;
      this.EK = 1;
   }
}
