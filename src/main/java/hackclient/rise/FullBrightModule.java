package hackclient.rise;

@gm(
   aliases = {"module.render.fullbright.name"},
   description = "module.render.fullbright.description",
   category = Category.RENDER
)
public final class FullBrightModule extends gj {
   private final BooleanModeValue aqS = new BooleanModeValue("Mode", this)
      .add(new FullBright_GammaMode("Gamma", this))
      .add(new FullBright_EffectMode("Effect", this))
      .cr("Gamma");
}
