package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;

public class AntiVoid_VulcanMode extends aks<AntiVoidModule> {
   private final NumberValue akQ = new NumberValue("Distance", this, 2.6, 0, 10, 0.1);
   private boolean zb;
   private boolean akR;
   private FlightModule zk = null;
   private SpeedModule uU = null;
   private LongJumpModule akS = null;
   private boolean akT = false;
   private int zl;
   @EventLink
   public final dk<ej> akU = var1x -> {
      if (this.zk == null) {
         this.zk = this.e(FlightModule.class);
      }

      if (this.uU == null) {
         this.uU = this.e(SpeedModule.class);
      }

      if (this.akS == null) {
         this.akS = this.e(LongJumpModule.class);
      }

      if (aHu.bki.cvA > this.akQ.xq().floatValue() && !aiv.wb()) {
         this.akR = true;
      }

      if (this.zk.isEnabled() || this.akS.isEnabled()) {
         this.akR = false;
      }

      if (this.uU.isEnabled() && this.akR) {
         this.akT = true;
         this.uU.toggle();
      }

      if (!this.akR && !this.uU.isEnabled() && this.akT) {
         this.uU.toggle();
         this.akT = false;
      }
   };
   @EventLink
   public final dk<Event_et> akV = var1x -> {
      if (var1x.dg() instanceof BlockAir && !aHu.bki.isSneaking() && this.akR) {
         double var2x = (double)var1x.dh().xf();
         double var4 = (double)var1x.dh().xg();
         double var6 = (double)var1x.dh().xj();
         if (var4 < aHu.bki.gX) {
            var1x.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var2x, var4, var6));
         }
      }

      if ((!(var1x.dg() instanceof BlockAir) || aHu.bki.isSneaking()) && this.akR && !aHu.bki.cvm) {
         this.akR = false;
      }
   };
   @EventLink
   public final dk<Event_ep> akW = var1x -> {
      if (this.akR) {
         ait.strafe(0.1);
         if (aHu.bki.aUE % 2 != 1 && aHu.bki.cyp == 0.0F) {
            ait.strafe(0.0);
            var1x.setForward(-1.0F);
         } else {
            var1x.setForward(1.0F);
         }
      }
   };
   @EventLink
   public final dk<Event_fi> akX = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.i) {
         this.akR = false;
      }
   };
   @EventLink
   public final dk<fh> akY = var1x -> this.akR = false;
   @EventLink
   public final dk<Event_ee> akZ = var1x -> {
      if (this.akR) {
         var1x.setJumpMotion(0.0F);
      }
   };

   public AntiVoid_VulcanMode(String var1, AntiVoidModule var2) {
      super(var1, var2);
   }
}
