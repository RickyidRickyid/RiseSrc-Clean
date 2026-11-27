package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;

@gm(
   aliases = {"module.render.killeffect.name"},
   description = "module.render.killeffect.description",
   category = Category.RENDER
)
public final class KillEffectModule extends gj {
   private final BooleanValue ase = new BooleanValue("Lightning", this, true);
   private final BooleanValue asf = new BooleanValue("Blood Explosion", this, true);
   private final BooleanValue asg = new BooleanValue("Explosion", this, true);
   private EntityLivingBase jF;
   @EventLink
   public final dk<ej> ash = var1 -> {
      if (this.jF != null && !aHu.bkd.dGi.contains(this.jF)) {
         if (this.ase.xq()) {
            net.minecraft.entity.effect.a var2 = new net.minecraft.entity.effect.a(aHu.bkd, this.jF.gW, this.jF.gX, this.jF.gY);
            aHu.bkd.a((int)(-Math.random() * 100000.0), var2);
            String var3 = "ambient.weather.thunder";
            String var4 = "random.explode";
            akg.a(var3, 10000.0F, 0.95F);
            akg.a(var4, 2.0F, 0.57F);
         }

         if (this.asg.xq()) {
            for (int var11 = 0; var11 <= 8; var11++) {
               aHu.bkl.a(this.jF, net.minecraft.util.as.dAM);
            }

            akg.cq("item.fireCharge.use");
         }

         if (this.asf.xq()) {
            double var12 = this.jF.gX;
            double var13 = this.jF.gX + (double)this.jF.height + 0.4;
            double var6 = 0.4;

            for (int var8 = 0; var8 < 100; var8++) {
               for (double var9 = var12; var9 <= var13; var9 += var6) {
                  aHu.bkd.a(net.minecraft.util.as.dAX, this.jF.gW, var9, this.jF.gY, 0.0, 0.0, 0.0, new int[]{Block.a(Blocks.cRF.yz())});
               }
            }

            for (double var14 = var12; var14 <= var13; var14 += var6) {
               akg.cq("dig.stone");
            }
         }

         this.jF = null;
      }
   };
   @EventLink
   public final dk<Event_er> asi = var1 -> {
      EntityLivingBase var2 = var1.dd();
      if (var2 instanceof EntityLivingBase) {
         this.jF = var2;
      }
   };
}
