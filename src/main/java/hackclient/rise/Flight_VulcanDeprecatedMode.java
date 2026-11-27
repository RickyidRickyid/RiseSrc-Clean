package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.util.AxisAlignedBB;

public class Flight_VulcanDeprecatedMode extends aks<FlightModule> {
   private final NumberValue HJ = new NumberValue("Speed", this, 1, 1, 10, 0.1);
   private Vector3d HK;
   private boolean HL;
   private int HM;
   @EventLink
   public final dk<Event_ep> HN = var1x -> {
      if (this.HM > 0 && !this.HL) {
         this.HM--;
         aHu.bka.dDF = this.HJ.xq().floatValue();
      }
   };
   @EventLink
   public final dk<Event_et> HO = var0 -> {
      if (var0.dg() instanceof BlockAir && !aHu.bki.isSneaking()) {
         double var1x = (double)var0.dh().xf();
         double var3 = (double)var0.dh().xg();
         double var5 = (double)var0.dh().xj();
         if (var3 < aHu.bki.gX) {
            var0.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var1x, var3, var5));
         }
      }
   };
   @EventLink
   public final dk<Event_fe> HP = var1x -> {
      Vector3d var2x = new Vector3d(var1x.getPosX(), var1x.getPosY(), var1x.getPosZ());
      if (this.HK == null) {
         this.HK = var2x;
         var1x.cF();
         this.HM += 2;
      } else if (!this.HK.equals(var2x)) {
         this.xk().toggle();
      } else {
         var1x.cF();
         this.HM += 2;
      }
   };
   @EventLink
   public final dk<Event_dx> HQ = var1x -> {
      if (var1x.cO() == this.xk().getKey() && !this.HL) {
         var1x.cF();
         aHu.bki.jump();
         this.HL = true;
      }
   };

   public Flight_VulcanDeprecatedMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.HK = null;
      this.HL = false;
      this.HM = 0;
   }
}
