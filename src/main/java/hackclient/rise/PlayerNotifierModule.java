package hackclient.rise;

import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3i;

@gm(
   aliases = {"module.other.playernotifier.name"},
   description = "module.other.playernotifier.description",
   category = Category.PLAYER
)
public final class PlayerNotifierModule extends gj {
   private final NumberValue XX = new NumberValue("Notify Distance", this, 35, 10, 50, 1);
   private final BooleanValue XY = new BooleanValue("Notify Once", this, false);
   private Vec3i XZ = new Vec3i(0, 0, 0);
   private final String[] Ya = new String[]{"§e", "§6", "§c", "§4"};
   private final ArrayList<EntityLivingBase> Yb = new ArrayList<>();
   @EventLink
   public final dk<ej> Yc = var1 -> {
      if (aHu.bki.aUE % 25 == 0) {
         aQf.execute(() -> {
            for (EntityLivingBase var2 : aHu.bkd.dGo) {
               if (!aiv.D(var2) && !a.a.x().a((Entity)var2) && var2 != aHu.bki) {
                  int var3 = (int)var2.getDistance((double)this.XZ.xf(), (double)this.XZ.xg(), (double)this.XZ.xj());
                  if (var3 < this.XX.xq().intValue()) {
                     if (this.Yb.contains(var2) && this.XY.xq()) {
                        ChatUtil.b("Didn't display: " + var2.yH());
                     } else {
                        ChatUtil.b(this.r((double)var3) + var2.yH() + " is " + var3 + " blocks away from your bed.");
                     }

                     this.Yb.add(var2);
                  } else {
                     this.Yb.remove(var2);
                  }
               }
            }
         });
      }
   };

   @Override
   public void onEnable() {
      this.XZ = new Vec3i(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
   }

   public String r(double var1) {
      double var3 = (double)this.XX.xq().intValue();
      if (var1 < 9.0) {
         return this.Ya[this.Ya.length - 1];
      } else {
         for (String var8 : this.Ya) {
            var3 /= 2.0;
            if (var1 > var3) {
               return var8;
            }
         }

         return this.Ya[this.Ya.length - 1];
      }
   }
}
