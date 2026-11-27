package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class Flight_WatchdogPredictionMode extends aks<FlightModule> {
   @EventLink
   public dk<Event_fj> FP;
   @EventLink
   public dk<Event_fe> FM = this::b;
   public boolean yq;
   @EventLink
   public dk<Event_ei> FN = this::a;
   @EventLink
   public dk<Event_fi> FO = this::a;
   @EventLink
   public dk<ej> ys = this::e;
   @EventLink
   public dk<Event_fe> FQ;
   private static int[] _obf_37;
   private static int Oo0o00000O00;
   private static boolean oO00O0OO0ooO;

   private static void o0Oo000O0oO() {
      _obf_37 = new int[60];
      _obf_37[26] = 23;
      _obf_37[23] = -757936370;
      _obf_37[6] = 21;
      _obf_37[58] = 95;
      _obf_37[0] = -2147483593;
      _obf_37[46] = -67;
      _obf_37[14] = -9;
      _obf_37[30] = 11;
      _obf_37[40] = -107;
      _obf_37[27] = 9;
      _obf_37[36] = 100;
      _obf_37[37] = 45;
      _obf_37[43] = 4;
      _obf_37[56] = 121;
      _obf_37[12] = -39;
      _obf_37[54] = 27;
      _obf_37[32] = 3;
      _obf_37[15] = -105;
      _obf_37[47] = 59;
      _obf_37[38] = -87;
      _obf_37[4] = -81;
      _obf_37[24] = -1;
      _obf_37[41] = 27;
      _obf_37[57] = -587732366;
      _obf_37[52] = 19;
      _obf_37[35] = -25;
      _obf_37[39] = -1806294657;
      _obf_37[59] = 69;
      _obf_37[2] = 1;
      _obf_37[8] = 246;
      _obf_37[18] = 23;
      _obf_37[5] = -81;
      _obf_37[49] = 9;
      _obf_37[1] = 31;
      _obf_37[10] = 121;
      _obf_37[7] = 11;
      _obf_37[21] = 29;
      _obf_37[29] = 1952257696;
      _obf_37[55] = 5;
      _obf_37[20] = -69;
      _obf_37[33] = 11;
      _obf_37[44] = -1;
      _obf_37[31] = 1205604855;
      _obf_37[28] = -1;
      _obf_37[25] = -17;
      _obf_37[42] = -17;
      _obf_37[45] = 8388801;
      _obf_37[48] = 69;
      _obf_37[17] = 9;
      _obf_37[16] = -838042041;
      _obf_37[22] = 3;
      _obf_37[11] = -136;
      _obf_37[51] = 1998848;
      _obf_37[3] = 111;
      _obf_37[9] = -125;
      _obf_37[53] = 13;
      _obf_37[50] = 23;
      _obf_37[13] = -1;
      _obf_37[34] = -1;
      _obf_37[19] = 123;
   }

   public void b(Event_fe var1) {
      this.yq = this.yq;
   }

   public void e(ej var1) {
      Object[] var17 = new Object[15];
      long[] var18 = new long[15];
      if (aHu.bki.aUE % 2 == 0 && this.yq) {
         long var19 = Double.doubleToRawLongBits(ait.direction());
         var18[13] = var19;
         var19 = Double.doubleToRawLongBits((double)(-net.minecraft.util.bt.bx((float)Double.longBitsToDouble(var18[13])) * 100.0F));
         var18[8] = var19;
         var19 = Double.doubleToRawLongBits((double)(net.minecraft.util.bt.bB((float)Double.longBitsToDouble(var18[13])) * 100.0F));
         var18[9] = var19;
         var1.setPosY(var1.getPosY() + 100.0);
         var17[1] = net.minecraft.client.d.BL().bkd;
         int var10000 = net.minecraft.client.d.BL().bkd.Ia();
         var19 = -1785307540710666817L;
         var18[4] = var19;
         var19 = var18[4] ^ ((long)var10000 << 32 ^ var18[4]) & -4294967296L;
         var18[4] = var19;
      }

      var17[13] = net.minecraft.client.d.BL().bkd;
      int var27 = net.minecraft.client.d.BL().bkd.Ia();
      long var25 = 6700284535918856809L;
      var18[10] = var25;
      var25 = var18[10] ^ ((long)var27 << 32 ^ var18[10]) & -4294967296L;
      var18[10] = var25;
   }

   @Override
   public void onDisable() {
      this.yq = false;
      aHu.bki.cLJ.cNa = false;
   }

   public static void f(Event_fj var0) {
      Object[] var4 = new Object[]{null, var0.ds(), null};
      if ((Packet)var4[1] instanceof net.minecraft.network.play.client.f) {
         var4[0] = (net.minecraft.network.play.client.f)((Packet)var4[1]);
      }
   }

   public void a(Event_fi var1) {
      Object[] var15 = new Object[13];
      long[] var16 = new long[13];
      var15[2] = var1.ds();
      if ((Packet)var15[2] instanceof t) {
         var15[10] = (t)((Packet)var15[2]);
         if (((t)var15[10]).getEntityID() == aHu.bki.getEntityId()) {
         }
      }

      var15[2] = var1.ds();
      if ((Packet)var15[2] instanceof net.minecraft.network.play.server.a) {
         var15[10] = (net.minecraft.network.play.server.a)((Packet)var15[2]);
      }

      var15[10] = var1.ds();
      if ((Packet)var15[10] instanceof net.minecraft.network.play.server.i && this.yq) {
         var15[2] = (net.minecraft.network.play.server.i)((Packet)var15[10]);
         long var17 = Double.doubleToRawLongBits(((net.minecraft.network.play.server.i)var15[2]).getX());
         var16[11] = var17;
         var17 = Double.doubleToRawLongBits(((net.minecraft.network.play.server.i)var15[2]).getY());
         var16[12] = var17;
         var17 = Double.doubleToRawLongBits(((net.minecraft.network.play.server.i)var15[2]).getZ());
         var16[7] = var17;
         var17 = (long)Float.floatToRawIntBits(((net.minecraft.network.play.server.i)var15[2]).getYaw());
         var16[0] = var17;
         var17 = (long)Float.floatToRawIntBits(((net.minecraft.network.play.server.i)var15[2]).getPitch());
         var16[1] = var17;
      }
   }

   public Flight_WatchdogPredictionMode(String var1, FlightModule var2) {
      super(var1, var2);
      this.FP = Flight_WatchdogPredictionMode::f;
      this.FQ = Flight_WatchdogPredictionMode::f;
   }

   public static void f(Event_fe var0) {
   }

   public void a(Event_ei var1) {
      if (aHu.bki.abP == 1) {
      }

      if (aHu.bki.aO) {
      }

      if (aHu.bki.tT == 5) {
         this.yq = true;
      }

      if (!aHu.bki.aO && aHu.bki.abP != ((3 | 1998848 << _obf_37[53]) >>> 27 | (3 | 1998848 << _obf_37[53]) << 5) - 121) {
         aHu.bki.aTt = 0.1F;
      }

      if (aHu.bki.ug < 0.0 && aHu.bki.tT > 11) {
      }

      if (this.yq) {
      }
   }

   @Override
   public void onEnable() {
      ChatUtil.c(aHu.bki.tT);
      if (aHu.bki.aO) {
         aHu.bki.jump();
      }

      this.yq = false;
   }

   static {
      o0Oo000O0oO();
   }
}
