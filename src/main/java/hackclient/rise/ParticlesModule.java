package hackclient.rise;

import net.minecraft.entity.EntityLivingBase;

@gm(
   aliases = {"module.render.particles.name"},
   description = "module.render.particles.description",
   category = Category.RENDER
)
public final class ParticlesModule extends gj {
   private final NumberValue ass = new NumberValue("Multiplier", this, 1, 1, 10, 1);
   private final BooleanValue ast = new BooleanValue("Always Crit", this, true);
   private final BooleanValue asu = new BooleanValue("Always Sharpness", this, true);
   @EventLink
   public final dk<Event_er> asv = var1 -> {
      EntityLivingBase var2 = var1.dd();
      if (aHu.bki.cvA > 0.0F || this.ast.xq() || this.asu.xq()) {
         for (int var3 = 0; var3 <= this.ass.xq().intValue(); var3++) {
            if (this.ast.xq()) {
               aHu.bki.F(var2);
            }

            if (this.asu.xq()) {
               aHu.bkl.a(var2, net.minecraft.util.as.dAw);
            }
         }
      }
   };
}
