package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.util.AxisAlignedBB;

@gm(
   aliases = {"module.movement.noclip.name"},
   description = "module.movement.noclip.description",
   category = Category.MOVEMENT
)
public class NoClipModule extends gj {
   private final BooleanValue DK = new BooleanValue("Block", this, false);
   @EventLink
   public final dk<Event_et> DL = var0 -> {
      if (aiv.we()) {
         var0.a(null);
         if (!(var0.dg() instanceof BlockAir) && !aHu.aLB.ckP.RQ()) {
            double var1 = (double)var0.dh().xf();
            double var3 = (double)var0.dh().xg();
            double var5 = (double)var0.dh().xj();
            if (var3 < aHu.bki.gX) {
               var0.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var1, var3, var5));
            }
         }
      }
   };
   @EventLink
   public final dk<Event_el> DM = Event_dh::cF;
   @EventLink
   public final dk<Event_ek> DN = var1 -> {
      aHu.bki.cvK = true;
      if (this.DK.xq()) {
         int var2 = aiy.wr();
         if (var2 == -1 || aiv.we()) {
            return;
         }

         bu var10000 = this.d(bu.class);
         bu.setSlot(var2);
         bs.a(new Vector2f(aHu.bki.pn, 90.0F), 2.0 + Math.random(), cb.gH);
         if (bs.fk.y >= 89.0F && aHu.bkA.dCK == net.minecraft.util.cf.dCO && aHu.bki.gX == (double)aHu.bkA.dh().arJ().xg()) {
            net.minecraft.client.multiplayer.d var3 = aHu.bjS;
            net.minecraft.client.entity.c var10001 = aHu.bki;
            net.minecraft.client.multiplayer.j var10002 = aHu.bkd;
            bu var10003 = this.d(bu.class);
            var3.a(var10001, var10002, bu.bO(), aHu.bkA.dh(), aHu.bkA.dCL, aHu.bkA.dei);
            aHu.bki.swingItem();
         }
      }
   };

   @Override
   public void onDisable() {
      aHu.bki.cvK = false;
   }
}
