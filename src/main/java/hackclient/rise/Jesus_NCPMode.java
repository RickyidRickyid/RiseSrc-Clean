package hackclient.rise;

import net.minecraft.block.BlockLiquid;
import net.minecraft.util.AxisAlignedBB;

public class Jesus_NCPMode extends aks<JesusModule> {
   @EventLink
   public dk<Event_et> MO = Jesus_NCPMode::a;
   @EventLink
   public dk<ej> MP = Jesus_NCPMode::f;
   private static int Oo0o00000O00;
   private static boolean oO00O0OO0ooO;

   public static void a(Event_et var0) {
      long[] var9 = new long[7];
      if (var0.dg() instanceof BlockLiquid && !aHu.aLB.ckP.RQ()) {
         int var10000 = var0.dh().xf();
         long var10 = -6537782636412615007L;
         var9[3] = var10;
         var10 = var9[3] ^ ((long)var10000 ^ var9[3]) & 4294967295L;
         var9[3] = var10;
         var10000 = var0.dh().xg();
         var10 = -7594203682731250327L;
         var9[1] = var10;
         var10 = var9[1] ^ ((long)var10000 << 32 ^ var9[1]) & -4294967296L;
         var9[1] = var10;
         var10 = var9[3] ^ ((long)var0.dh().xj() << 32 ^ var9[3]) & -4294967296L;
         var9[3] = var10;
         var0.a(
            AxisAlignedBB.h(
               (double)((int)var9[3]),
               (double)((int)(var9[1] >>> 32)),
               (double)((int)(var9[3] >>> 32)),
               (double)((int)var9[3] + 1),
               (double)((int)(var9[1] >>> 32) + 1),
               (double)((int)(var9[3] >>> 32) + 1)
            )
         );
      }
   }

   public Jesus_NCPMode(String var1, JesusModule var2) {
      super(var1, var2);
   }

   public static void f(ej var0) {
      if (aHu.bki.aUE % 2 == 0 && aiv.wf()) {
         var0.setPosY(var0.getPosY() - 0.015625);
      }
   }
}
