package hackclient.rise;

@gm(
   aliases = {"SmoothZoom", "Smooth Zoom"},
   description = "Smooth zoom with scroll scaling & custom key",
   category = Category.RENDER
)
public final class SmoothZoomModule extends gj {
   private final BooleanModeValue keyValue = new BooleanModeValue("Zoom Key", this)
      .add(new SubMode("MC Zoom Key"))
      .add(new SubMode("C"))
      .add(new SubMode("V"))
      .add(new SubMode("X"))
      .add(new SubMode("Z"))
      .add(new SubMode("F"))
      .add(new SubMode("R"))
      .add(new SubMode("G"))
      .add(new SubMode("B"))
      .add(new SubMode("LALT"))
      .add(new SubMode("TAB"))
      .add(new SubMode("MOUSE4"))
      .add(new SubMode("MOUSE5"))
      .cr("MC Zoom Key");
   private final StringValue customKeyValue = new StringValue("Custom Key", this, "");
   private final BooleanValue smoothValue = new BooleanValue("Smooth Zoom", this, true);
   private final NumberValue speedValue = new NumberValue("Speed", this, 4.0, 0.1, 10.0, 0.1);
   private final BooleanValue wheelValue = new BooleanValue("Wheel Zoom", this, true);
   private final BooleanValue smoothMouseValue = new BooleanValue("Smooth Mouse", this, false);

   public String zoomKeyMode() {
      return this.keyValue.xq() == null ? "MC Zoom Key" : this.keyValue.xq().getName();
   }

   public String customKey() {
      String v = this.customKeyValue.xq();
      return v == null ? "" : v.trim();
   }

   public boolean smoothZoom() {
      return this.isEnabled() && this.smoothValue.xq();
   }

   public float speed() {
      return this.speedValue.xq().floatValue();
   }

   public boolean wheelZoom() {
      return this.isEnabled() && this.wheelValue.xq();
   }

   public boolean smoothMouse() {
      return this.isEnabled() && this.smoothMouseValue.xq();
   }

   @Override
   public void onDisable() {
      ModHooks.resetSmoothZoom();
   }
}
