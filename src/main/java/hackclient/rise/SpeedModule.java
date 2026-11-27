package hackclient.rise;

import lombok.Generated;

@gm(
   aliases = {"module.movement.speed.name"},
   description = "module.movement.speed.description",
   category = Category.MOVEMENT
)
public class SpeedModule extends gj {
   public final BooleanModeValue Ei = new BooleanModeValue("Mode", this)
      .add(new Speed_VanillaMode("Vanilla", this))
      .add(new Speed_StrafeMode("Strafe", this))
      .add(new Speed_WatchdogPredictionMode("Watchdog Prediction", this))
      .add(new Speed_VulcanMode("Vulcan", this))
      .add(new Speed_WatchdogMode("Watchdog", this))
      .add(new Speed_NCPMode("NCP", this))
      .add(new Speed_MiniBloxMode("MiniBlox", this))
      .add(new Speed_VerusMode("Verus", this))
      .add(new Speed_MatrixMode("Matrix", this))
      .add(new Speed_BlocksMCMode("BlocksMC", this))
      .add(new Speed_MineMenClubMode("MineMenClub", this))
      .add(new Speed_Watchdog6TickMode("Watchdog 6 Tick", this))
      .add(new Speed_KoksCraftMode("KoksCraft", this))
      .add(new Speed_LegitMode("Legit", this))
      .add(new Speed_PolarMode("Polar", this))
      .add(new Speed_TatakoMode("Tatako", this))
      .add(new Speed_GrimMode("Grim", this))
      .add(new Speed_Grim2Mode("Grim 2", this))
      .add(new Speed_OldNCPYPortMode("Old NCP Y-port", this))
      .cr("Vanilla");
   private final BooleanValue Ej = new BooleanValue("Disable on Teleport", this, false);
   private final BooleanValue Ek = new BooleanValue("Stop on Disable", this, false);
   @EventLink
   public final dk<Event_fe> El = var1 -> {
      if (this.Ej.xq()) {
         this.toggle();
      }
   };

   @Override
   public void onDisable() {
      aHu.bka.dDF = 1.0F;
      if (this.Ek.xq()) {
         ait.stop();
      }
   }

   @Generated
   public BooleanModeValue hn() {
      return this.Ei;
   }
}
