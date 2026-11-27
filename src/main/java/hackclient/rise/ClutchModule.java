package hackclient.rise;

import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

@gm(
   aliases = {"module.player.clutch.name"},
   description = "module.player.clutch.description",
   category = Category.PLAYER
)
public class ClutchModule extends gj {
   private final BoundsNumberValue afq = new BoundsNumberValue("Rotation Speed", this, 5, 10, 0, 10, 1);
   private final BoundsNumberValue afr = new BoundsNumberValue("Place Delay", this, 0, 0, 0, 1, 1);
   private Vec3 aba;
   private aip afs;
   private net.minecraft.util.b abb;
   private float aft;
   private float afu;
   private int afv;
   private int afw;
   @EventLink
   public final dk<Event_ek> afx = var1 -> {
      if (aHu.bki.abP > 15 && aHu.bki.aUE > 50 && !bb.aW() && !this.e(ScaffoldModule.class).isEnabled() && aHu.aLB.ckP.RQ()) {
         if (aHu.bki.tT > 3 && !aiv.af(10.0)) {
            this.afw = 10;
         }

         if (this.afw-- >= 0) {
            bu var5 = this.d(bu.class);
            bu.setSlot(aiy.wr());
            Vec3i var2 = new Vec3i(0, 0, 0);
            if (aiv.q((double)var2.xf(), (double)(-1 + var2.xg()), (double)var2.xj()).a((World)aHu.bkd, new net.minecraft.util.b(aHu.bki).arK())) {
               this.afv++;
            } else {
               this.afv = 0;
            }

            this.aba = aiv.r((double)var2.xf(), (double)var2.xg(), (double)var2.xj());
            if (this.aba != null) {
               this.afs = aiv.e(this.aba);
               if (this.afs != null) {
                  net.minecraft.util.b var3 = new net.minecraft.util.b(this.aba.dDW, this.aba.dDX, this.aba.dDY);
                  this.abb = var3.ai(this.afs.vV().dDW, this.afs.vV().dDX, this.afs.vV().dDY);
                  if (this.abb != null && this.afs != null) {
                     this.kl();
                     if (this.aba != null && this.afs != null && this.abb != null) {
                        int var6 = aHu.bki.cLn.cMV;
                        bu var10001 = this.d(bu.class);
                        if (var6 == bu.bQ()) {
                           if (!bb.a(false, true, false, false, true)
                              && (double)this.afv > ahr.l((double)this.afr.xq().intValue(), (double)this.afr.xC().intValue())
                              && aep.a(this.afs.vU(), this.abb, true)) {
                              Vec3 var4 = aep.c(bs.fk, (double)aHu.bjS.Id()).dei;
                              net.minecraft.client.multiplayer.d var7 = aHu.bjS;
                              net.minecraft.client.entity.c var12 = aHu.bki;
                              net.minecraft.client.multiplayer.j var14 = aHu.bkd;
                              bu var10003 = this.d(bu.class);
                              if (var7.a(var12, var14, bu.bO(), this.abb, this.afs.vU(), var4)) {
                                 ahu.m(new net.minecraft.network.play.client.m());
                              }

                              aHu.bkJ = 0;
                              this.afv = 0;
                              if (!afy) {
                                 var5 = this.d(bu.class);
                                 if (bu.bO() == null) {
                                    throw new AssertionError();
                                 }
                              }

                              var5 = this.d(bu.class);
                              if (bu.bO() != null) {
                                 var5 = this.d(bu.class);
                                 if (bu.bO().dap == 0) {
                                    ItemStack[] var11 = aHu.bki.cLn.cMS;
                                    var10001 = this.d(bu.class);
                                    var11[bu.bQ()] = null;
                                 }
                              }
                           } else if (Math.random() > 0.92 && aHu.bkJ <= 0) {
                              bu var10002 = this.d(bu.class);
                              ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
                              aHu.bkJ = 0;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   };
   static final boolean afy = !ClutchModule.class.desiredAssertionStatus();

   @Override
   public void onEnable() {
      this.aft = aHu.bki.pn - 180.0F;
      this.afu = 90.0F;
      this.aba = null;
   }

   public void kl() {
      if (this.afv > 0 && !aep.a(bs.fk, this.afs.vU(), this.abb, true)) {
         this.D(0);
      }

      double var1 = this.afq.xq().doubleValue();
      double var3 = this.afq.xC().doubleValue();
      float var5 = (float)ahr.l(var1, var3);
      if (var5 != 0.0F) {
         bs.a(new Vector2f(this.aft, this.afu), (double)var5, cb.gH);
      }
   }

   public void D(int var1) {
      net.minecraft.client.entity.c var2 = aHu.bki;
      double var3 = var2.gX + (double)var2.getEyeHeight() - this.aba.dDX - 0.1 - Math.random() * 0.8;

      for (int var6 = -180 + var1; var6 <= 180; var6 += 45) {
         var2.setPosition(var2.gW, var2.gX - var3, var2.gY);
         net.minecraft.util.ce var5 = aep.c(new Vector2f(var2.pn + (float)var6, 0.0F), 4.5);
         var2.setPosition(var2.gW, var2.gX + var3, var2.gY);
         if (var5 != null && new net.minecraft.util.b(this.abb).equals(var5.dh()) && this.afs.vU() == var5.dCL) {
            Vector2f var7 = ajj.h(var5.dei);
            this.aft = var7.x;
            this.afu = var7.y;
            return;
         }
      }

      Vector2f var8 = ajj.a(new Vector3d((double)this.abb.xf(), (double)this.abb.xg(), (double)this.abb.xj()), this.afs.vU());
      this.aft = var8.x;
      this.afu = var8.y;
   }
}
