package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class Velocity_MatrixMode extends aks<VelocityModule> {
   private static int[] _obf_30;
   @EventLink(
      cH = 0
   )
   public dk<Event_fi> uM = this::c;
   @EventLink
   public dk<Event_fe> uO;
   @EventLink
   public dk<Event_ep> uN = this::b;
   private static int Oo0o00000O00;
   private static boolean oO00O0OO0ooO;

   public void b(Event_ep var1) {
      if (!ait.isMoving() && aHu.bki.ae == 1) {
         aHu.bki.uf *= -0.1;
         aHu.bki.uh *= -0.1;
      } else if (aHu.bki.ae == 1 && !this.e(SpeedModule.class).isEnabled()) {
         ait.strafe();
      }

      if (aHu.bki.ae < 6 && this.e(SpeedModule.class).isEnabled()) {
         ait.strafe();
      } else if (aHu.bki.ae > 1 && !this.e(SpeedModule.class).isEnabled() && aHu.bki.ae < 15 && !this.e(FlightModule.class).isEnabled()) {
         aHu.bki.ug -= 0.00348;
      }

      if (aHu.bki.ae < 10 && aHu.bki.ae > (_obf_30[27] - 7) * -1108378657 - 27 && !this.e(FlightModule.class).isEnabled()) {
      }
   }

   private static void o0Oo000O0oO() {
      _obf_30 = new int[31];
      _obf_30[7] = -1;
      _obf_30[6] = -654471207;
      _obf_30[26] = -87;
      _obf_30[27] = 875;
      _obf_30[11] = 11;
      _obf_30[18] = -799063683;
      _obf_30[12] = 21;
      _obf_30[21] = 53;
      _obf_30[17] = 15;
      _obf_30[19] = 77;
      _obf_30[22] = -1;
      _obf_30[29] = -1108378657;
      _obf_30[30] = 27;
      _obf_30[25] = 1;
      _obf_30[4] = -249;
      _obf_30[8] = 201356288;
      _obf_30[14] = 15;
      _obf_30[5] = -39;
      _obf_30[24] = 31;
      _obf_30[15] = 17;
      _obf_30[0] = -106;
      _obf_30[1] = -1;
      _obf_30[28] = 7;
      _obf_30[3] = -107;
      _obf_30[2] = -1;
      _obf_30[16] = -3253;
      _obf_30[20] = -37;
      _obf_30[9] = 31;
      _obf_30[23] = 194;
      _obf_30[10] = 1;
      _obf_30[13] = 29;
   }

   public void c(Event_fi var1) {
      Object[] var5 = new Object[]{null, var1.ds(), null};
      if ((Packet)var5[1] instanceof t) {
         var5[0] = (t)((Packet)var5[1]);
         if (((t)var5[0]).getEntityID() == aHu.bki.getEntityId()) {
            aHu.bki.ug = (double)((t)var5[0]).ahA() / 8000.0;
            if (!this.e(SpeedModule.class).isEnabled() && ait.isMoving()) {
               var1.cF();
            }

            return;
         }

         var1.e((t)var5[0]);
      }
   }

   public static void a(Event_fe var0) {
      if (var0.getPosY() < aHu.bki.gX - 2.0) {
      }
   }

   static {
      o0Oo000O0oO();
   }

   public Velocity_MatrixMode(String var1, VelocityModule var2) {
      super(var1, var2);
      this.uO = Velocity_MatrixMode::a;
   }
}
