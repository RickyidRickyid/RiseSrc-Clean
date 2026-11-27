package hackclient.rise;

import net.minecraft.network.Packet;

public class Scaffold_NMode extends aks<ScaffoldModule> {
   private float gZ;
   private boolean dk;
   private boolean En;
   private net.minecraft.util.b Eo;
   private int Ep;
   @EventLink
   public final dk<Event_ek> amR = var1x -> {
      net.minecraft.util.bt.bN(this.gZ);
      bs.d(false);
      bs.a(new Vector2f(this.gZ, 94.0F), 10.0, cb.gH);
   };
   @EventLink
   public final dk<Event_fj> amS = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.client.e var2x
         && (var2x instanceof net.minecraft.network.play.client.g || var2x instanceof net.minecraft.network.play.client.h)
         && Math.abs(var2x.getPitch() - 90.0F) < 0.001F) {
         var2x.setPitch(94.0F);
      }
   };
   @EventLink
   public final dk<Event_fi> amT = var1x -> {
      Packet var2x = var1x.ds();
      if (aHu.bki.aUE >= this.Ep) {
         this.dk = false;
      }

      if (var2x instanceof net.minecraft.network.play.server.an var3) {
         net.minecraft.util.b var4 = var3.ahW();
         if (!var4.equals(this.Eo)) {
            this.Eo = var4;
            this.Ep = aHu.bki.aUE + 10;
         }

         if (this.En) {
            this.dk = true;
            this.En = false;
         }
      }
   };
   @EventLink
   public final dk<Event_ea> amU = var1x -> {
      if (this.dk) {
         var1x.setSneak(true);
      }

      if (this.dk) {
         var1x.setForward(0.0F);
      }
   };

   public Scaffold_NMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Ep = aHu.bki.aUE + 10;
      this.En = true;
      this.dk = true;
      bu var10002 = this.d(bu.class);
      ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
      var10002 = this.d(bu.class);
      ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
      var10002 = this.d(bu.class);
      ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
      net.minecraft.util.bt.bN(this.gZ);
      bs.d(false);
      double var3 = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
      net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
      boolean var7 = Math.abs(var3 % 90.0) <= 10.0 || Math.abs(var3 % 90.0) >= 80.0;
      double var8 = (double)Math.round(var3 / 45.0) * 45.0;
      aHu.bki.pn = (float)var8;
      ChatUtil.c(var3);
      if (var7 && var3 >= -10.0 && var3 <= 100.0 && aHu.bki.aO) {
         this.gZ = aHu.bki.pn + 43.0F;
      } else if (var7 && aHu.bki.aO) {
         this.gZ = aHu.bki.pn - 43.0F;
      } else {
         this.gZ = aHu.bki.pn;
      }
   }
}
