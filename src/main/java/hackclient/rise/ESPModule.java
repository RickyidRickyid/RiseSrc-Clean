package hackclient.rise;

@gm(
   aliases = {"module.render.esp.name"},
   description = "module.render.esp.description",
   category = Category.RENDER
)
public final class ESPModule extends gj {
   private final BooleanValue aqu = new BooleanValue("Glow", this, false, new ESP_Mode_yx("", this));
   private final BooleanValue aqv = new BooleanValue("Chams", this, false, new ESP_Mode_yw("", this));
   public final BooleanValue aqw = new BooleanValue("Static Color", this, false, () -> !this.aqv.xq());
   private final BooleanValue aqx = new BooleanValue("Skeletal", this, false, new ESP_Mode_yy("", this));
   public final BooleanValue aqy = new BooleanValue("White Color", this, false, () -> !this.aqx.xq());
   public final NumberValue aqz = new NumberValue("Width", this, 0.5, 0.1, 1.5, 0.1);
}
