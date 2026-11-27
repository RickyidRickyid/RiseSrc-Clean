package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class LongJump_GrimMode extends aks<LongJumpModule> {
   @EventLink
   public dk<Event_ei> NM;
   public int NJ;
   public double NE;
   public int NG;
   public int NF;
   @EventLink
   public dk<Event_fj> NO;
   public int hV;
   @EventLink
   public dk<ej> NL = this::a;
   public int NH;
   @EventLink
   public dk<Event_fi> NN;
   public int NI;
   public int NK;
   private static int Oo0o00000O00;
   private static boolean oO00O0OO0ooO;

   public void h(Event_fj var1) {
      if (var1.ds() instanceof net.minecraft.network.play.client.e && this.NJ == 1) {
         this.NJ = 0;
         var1.cF();
      }
   }

   public LongJump_GrimMode(String var1, LongJumpModule var2) {
      super(var1, var2);
      this.NM = this::a;
      this.NN = this::a;
      this.NO = this::h;
   }

   @Override
   public void onDisable() {
   }

   @Override
   public void onEnable() {
      this.NF = 0;
      this.NG = 0;
      this.NH = 0;
      this.NI = 0;
      this.NJ = 0;
      this.NK = 0;
   }

   public void a(Event_ei var1) {
      long[] var8 = new long[5];
      if (this.NF == 0) {
         aHu.bki.jump();
      }

      if (this.NF == 1) {
         this.NG = 1;
         long var9 = -8169892049788097126L;
         var8[2] = var9;
         var9 = var8[2] ^ ((long)0 << 32 ^ var8[2]) & -4294967296L;
         var8[2] = var9;

         while ((int)(var8[2] >>> 32) < -(79 + -99)) {
            ahu.n(new net.minecraft.network.play.client.e(false));
            var9 = var8[2] + 4294967296L;
            var8[2] = var9;
         }
      }

      this.NF++;
   }

   public void a(ej var1) {
      long[] var8 = new long[5];
      aHu.bka.dDF = 2.0F;
      var1.setPitch((float)((double)var1.getPitch() + (double)((float)Math.random()) * 0.1));
      if (this.NG != 0) {
         aHu.bki.ug = 0.42F;
         if (this.NH == 1) {
            this.NH = 2;
            this.NK = 0;
         } else if (this.NH == 2) {
            long var9 = 3198341660450954633L;
            var8[2] = var9;
            var9 = var8[2] ^ ((long)0 << 32 ^ var8[2]) & -4294967296L;
            var8[2] = var9;

            while ((int)(var8[2] >>> 32) < 2) {
               ahu.n(new net.minecraft.network.play.client.e(false));
               var9 = var8[2] + 4294967296L;
               var8[2] = var9;
            }

            this.NJ = 1;
            this.NH = 0;
         } else {
            aHu.bki.ug = 0.0;
            aHu.bki.uf = 0.0;
            aHu.bki.uh = 0.0;
            this.NJ = 1;
            this.NK++;
            if (this.NK > 20) {
               this.toggle();
            }
         }
      }
   }

   public void a(Event_fi var1) {
      Object[] var6 = new Object[4];
      var6[2] = var1.ds();
      if ((Packet)var6[2] instanceof t) {
         var6[1] = (t)((Packet)var6[2]);
         if (((t)var6[1]).getEntityID() == aHu.bki.getEntityId() && (double)((t)var6[1]).ahA() / 8000.0 < 0.0) {
            this.toggle();
         }
      }

      if (var1.ds() instanceof net.minecraft.network.play.server.i) {
         this.NH = 1;
      }
   }
}
