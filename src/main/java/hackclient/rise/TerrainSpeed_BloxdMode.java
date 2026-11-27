package hackclient.rise;

import net.minecraft.block.BlockChest;
import net.minecraft.network.ak;
import net.minecraft.network.play.server.t;
import net.minecraft.util.AxisAlignedBB;

public final class TerrainSpeed_BloxdMode extends aks<TerrainSpeedModule> {
   private int Vi;
   private int Vj;
   private final BooleanValue Vk = new BooleanValue("Maximise Speed", this, true);
   private final NumberValue Vl = new NumberValue("Sneak Timer", this, 2.5, 1.6, 10, 0.1);
   private final NumberValue Vm = new NumberValue("Longjump Speed", this, 3, 0.1, 3, 0.05);
   private final NumberValue Vn = new NumberValue("Height", this, 25, 10, 50, 1);
   private double xw;
   private boolean im;
   private static final double Vo = 0.03333333333333333;
   private final rh Vp = new rh();
   private int aR = 0;
   private int Vq = 0;
   private long Vr = 0L;
   @EventLink
   public final dk<Event_ep> Vs = var1x -> {
      net.minecraft.client.entity.c var2x = aHu.bki;
      if (aHu.bki.aO && this.e(FlightModule.class).isEnabled()) {
         aHu.bki.jump();
      }

      aHu.bka.dDF = 1.5F;
      if (var2x.aO && this.Vp.VA.y < 0.0) {
         this.Vp.VA.e(0.0, 0.0, 0.0);
      }

      if (var2x.aO && var2x.ug == ait.jumpMotion()) {
         this.Vq = Math.min(this.Vq + 1, 3);
         this.Vp.Vy.a(new ri(0.0, 8.0, 0.0));
      }

      this.aR = var2x.aO ? this.aR + 1 : 0;
      if (this.aR > 5) {
         this.Vq = 0;
      }

      if (var2x.cvm) {
         this.Vp.VA.e(0.0, 8.6, 0.0);
      }

      var2x.uf = var2x.uh = 0.0;
      var2x.gX = 0.0;
      boolean var3 = System.currentTimeMillis() < this.Vr;
      double var4 = var2x.isUsingItem() ? 0.06 : 0.26 + 0.025 * (double)this.Vq;
      if (aHu.bki.a(net.minecraft.potion.a.djM)) {
         if (this.Vk.xq()) {
            var4 += 0.105 + (double)aHu.bki.b(net.minecraft.potion.a.djM).ajR() * 0.04;
         } else {
            var4 += 0.1 + (double)aHu.bki.b(net.minecraft.potion.a.djM).ajR() * 0.04;
         }
      }

      if (this.Vk.xq()) {
         var4 += 0.00698;
      }

      var1x.setSpeed(var3 ? 1.0 : var4);
      if (aHu.bki.ae == 1) {
         this.xw = this.Vm.xq().doubleValue();
      }

      var2x.ug = this.Vp.ig().y * 0.03333333333333333;
      if (aHu.bki.abP == 1) {
         ChatUtil.c(aHu.bki.ae);
      }

      if (aHu.bki.ae < 41 && this.e(LongJumpModule.class).isEnabled()) {
         aHu.bka.dDF = 1.5F;
         this.xw = this.xw - this.xw / 109.0;
         aHu.bki.ug = 0.0;
         this.Vp.VA.y = -0.1;
         this.Vp.Vy.y = -0.1;
         this.Vp.Vz.y = -0.1;
         if ((!ait.isMoving() || aHu.bki.cvm) && this.e(LongJumpModule.class).isEnabled()) {
            var1x.setSpeed(0.3);
            if (!aHu.bki.cvm) {
            }
         } else if (this.e(LongJumpModule.class).isEnabled()) {
            var1x.setSpeed(this.xw);
         }
      }

      if (aHu.bki.cvm && this.e(FlightModule.class).isEnabled()) {
         this.Vp.VA.y = (double)this.Vn.xq().intValue();
         this.Vp.Vy.y = (double)this.Vn.xq().intValue();
         this.Vp.Vz.y = (double)this.Vn.xq().intValue();
      }

      if (this.e(FlightModule.class).isEnabled() && aHu.bki.tT < 12 && this.Vq < 3 || this.e(FlightModule.class).isEnabled() && aHu.aLB.ckP.RQ()) {
         this.Vp.Vz.y = -10.0;
         this.Vp.Vy.y = -0.01;
         aHu.bka.dDF = 1.6F;
      }

      if (this.e(FlightModule.class).isEnabled() && !aHu.aLB.ckP.RQ() && aHu.bki.ug < 0.0 && aHu.bki.tT > 30) {
         this.Vp.VA.y += 0.06;
      }

      if (this.Vq < 3 && this.e(SpeedModule.class).isEnabled() && aHu.bki.tT < 12) {
         this.Vp.Vz.y = -10.0;
         this.Vp.Vy.y = -0.01;
      }

      if (aHu.bki.ae == 13 && this.e(LongJumpModule.class).isEnabled()) {
      }

      if (!aHu.aLB.ckP.RQ() || !(cy.il > -390.0) || this.e(FlightModule.class).isEnabled() && aHu.bki.tT > 30) {
         if (aHu.aLB.ckP.RQ() && aHu.bki.aUE % 5 == 0 && (!this.e(FlightModule.class).isEnabled() || aHu.bki.tT <= 30)) {
            ChatUtil.b("Your Balance has ran out");
         }
      } else {
         aHu.bka.dDF = this.Vl.xq().floatValue();
      }

      if (aHu.bki.ae < 10) {
      }
   };
   @EventLink
   public final dk<Event_ea> Vt = var0 -> {
      if (aHu.bki.ae < 41 && !ait.isMoving()) {
      }

      var0.setSneak(false);
   };
   @EventLink
   public final dk<Event_fi> Vu = var1x -> {
      if (var1x.ds() instanceof t) {
         t var2x = (t)var1x.ds();
         if (aHu.bki != null && var2x.getEntityID() == aHu.bki.getEntityId()) {
            this.Vr = System.currentTimeMillis() + 1300L;
         }
      } else if (var1x.ds() instanceof net.minecraft.network.play.server.bs) {
         net.minecraft.network.play.server.bs var4 = (net.minecraft.network.play.server.bs)var1x.ds();
         if ("bloxd:resyncphysics".equals(var4.getChannelName())) {
            ak var3 = var4.agV();
            this.Vq = 0;
            this.Vp.Vz.e(0.0, 0.0, 0.0);
            this.Vp.Vy.e(0.0, 0.0, 0.0);
            this.Vp.VA.e((double)var3.readFloat(), (double)var3.readFloat(), (double)var3.readFloat());
         }
      }
   };
   @EventLink
   public final dk<Event_fj> Vv = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.client.e var2x) {
         net.minecraft.network.play.client.e var14 = (net.minecraft.network.play.client.e)var1x.ds();
         if (!(var14 instanceof net.minecraft.network.play.client.h) && (var2x.isMoving() || !aHu.bki.aO)) {
            var1x.setCancelled(true);
            double var4 = aHu.bki.gW;
            double var6 = aHu.bki.gX;
            double var8 = aHu.bki.gY;
            float var10 = aHu.bki.pn;
            float var11 = aHu.bki.po;
            boolean var12 = aHu.bki.aO;
            net.minecraft.network.play.client.h var13 = new net.minecraft.network.play.client.h(var4, var6, var8, var10, var11, var12);
            this.im = var2x.aO;
            aHu.BG().u(var13);
         }
      }
   };
   @EventLink
   public final dk<ej> Vw = var1x -> {
      if (aHu.bki.aUE < 2) {
         aHu.BG().u(new net.minecraft.network.play.client.b("/servername Rise"));
      }

      if (aHu.bki.aO) {
      }

      if (aHu.bki.ae < 41 && this.e(LongJumpModule.class).isEnabled()) {
      }
   };
   @EventLink
   public final dk<Event_et> Vx = var0 -> {
      if (var0.dg() instanceof BlockChest) {
         double var1x = (double)var0.dh().xf();
         double var3 = (double)var0.dh().xg();
         double var5 = (double)var0.dh().xj();
         var0.a(AxisAlignedBB.h(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).ag(var1x, var3, var5));
      }

      AxisAlignedBB var7 = var0.di();
   };

   public TerrainSpeed_BloxdMode(String var1, TerrainSpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      aHu.BG().u(new net.minecraft.network.play.client.b("/servername Rise"));
   }
}
