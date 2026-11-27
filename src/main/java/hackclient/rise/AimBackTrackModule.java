package hackclient.rise;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;

@gm(
   aliases = {"module.ghost.aimbacktrack.name"},
   description = "module.ghost.aimbacktract.description",
   category = Category.GHOST
)
public class AimBackTrackModule extends gj {
   private final NumberValue AC = new NumberValue("Rotation Backtrack Amount", this, 1, 1, 20, 1);
   private aej<Vector2f> AD = new aej<>(1);
   private boolean py;
   private int AE;
   @EventLink
   public final dk<ej> AF = var1 -> {
      if (this.AE != this.AC.xq().intValue()) {
         this.AD = new aej<>(this.AC.xq().intValue());
         this.AE = this.AC.xq().intValue();
      }

      this.AD.add(new Vector2f(var1.getYaw(), var1.getPitch()));
      this.py = false;
   };
   @EventLink
   public final dk<Event_fj> AG = var1 -> {
      Packet var2 = var1.ds();
      if (var2 instanceof net.minecraft.network.play.client.m && aHu.bkA.dCK == net.minecraft.util.cf.dCN) {
         for (Vector2f var4 : this.AD) {
            ReachModule var5 = this.e(ReachModule.class);
            net.minecraft.util.ce var6 = aep.c(var4, var5.isEnabled() ? 3.0 + var5.BS.xq().doubleValue() : 3.0);
            if (var6.dCM != null && !this.py && var6.dCM instanceof EntityLivingBase) {
               Event_er var7 = new Event_er((EntityLivingBase)var6.dCM);
               a.a.e().d(var7);
               if (var7.isCancelled()) {
                  return;
               }

               aHu.bjS.a(aHu.bki, var6.dCM);
            }
         }
      }
   };
   @EventLink
   public final dk<Event_er> AH = var1 -> {
      if (this.py) {
         var1.cF();
      }

      this.py = true;
   };

   @Override
   public void onEnable() {
      ChatUtil.b("this is a blatant module");
   }
}
