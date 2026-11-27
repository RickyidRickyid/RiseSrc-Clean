package hackclient.rise;

import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.network.play.client.w;

@gm(
   aliases = {"module.other.nuker.name"},
   description = "module.other.nuker.description",
   category = Category.PLAYER
)
public final class NukerModule extends gj {
   private final BooleanModeValue XN = new BooleanModeValue("Mode", this).add(new SubMode("Nearby")).add(new SubMode("Teleport")).cr("Nearby");
   private final NumberValue XO = new NumberValue("Delay", this, 150, 0, 5000, 50);
   private final NumberValue XP = new NumberValue("Range", this, 4, 1, 6, 0.5);
   private final BooleanValue XQ = new BooleanValue("Rotations", this, false);
   private final BooleanValue XR = new BooleanValue("Scatter", this, false);
   private final BooleanValue XS = new BooleanValue("Swing", this, false);
   private final rip.vantage.commons.util.time.a XT = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<ej> XU = var1 -> {
      if (!be.aY()) {
         double var2 = this.XP.xq().doubleValue();
         String var4 = this.XN.xq().getName();
         byte var5 = -1;
         switch (var4.hashCode()) {
            case -1965615457:
               if (!var4.equals("Nearby")) {
                  return;
               }

               boolean var8 = false;
               break;
            case -1295557813:
               if (!var4.equals("Teleport")) {
                  return;
               }

               var5 = 1;
            default:
               switch (var5) {
                  case 0:
                     break;
                  case 1:
                     if (aHu.aLB.ckS.RQ() && this.XT.T(this.XO.xq().longValue())) {
                        net.minecraft.util.b var6 = aHu.bki.b(999.0, 1.0F).dh();
                        if (aHu.bkd.L(var6).dg() instanceof BlockAir) {
                           return;
                        }

                        if (aHu.bki.cLJ.cNb && !aHu.bki.cLJ.cNa) {
                           net.minecraft.entity.player.i var7 = aHu.bki.cLJ;
                           var7.cNa = true;
                           ahu.n(new w(var7));
                        }

                        new Thread(
                              () -> {
                                 List var5x = aii.a(
                                    new aim(var1.getPosX(), var1.getPosY(), var1.getPosZ()),
                                    new aim((double)var6.xf(), (double)var6.xg(), (double)var6.xj()),
                                    false
                                 );
                                 if (var5x != null) {
                                    for (aim var7x : (Iterable<aim>)(Object)(var5x)) {
                                       ahu.n(new net.minecraft.network.play.client.f(var7x.getX(), var7x.getY(), var7x.getZ(), false));
                                    }

                                    this.b(var2, (double)var6.xf(), (double)var6.xg(), (double)var6.xj());
                                    Collections.reverse(var5x);

                                    for (aim var9 : (Iterable<aim>)(Object)(var5x)) {
                                       ahu.n(new net.minecraft.network.play.client.f(var9.getX(), var9.getY(), var9.getZ(), false));
                                    }
                                 }
                              }
                           )
                           .start();
                        this.XT.aX();
                     }

                     return;
                  default:
                     return;
               }
         }

         if (this.XT.T(this.XO.xq().longValue())) {
            new Thread(() -> this.b(var2, var1.getPosX(), var1.getPosY(), var1.getPosZ())).start();
            this.XT.aX();
         }
      }
   };
   @EventLink
   public final dk<Event_fi> XV = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.server.c var2 && !var2.isChat() && var2.Ey().asc().equals("You can't build outside the plot!")) {
         var0.cF();
      }
   };
   @EventLink
   public final dk<fh> XW = var1 -> this.toggle();

   private void b(double var1, double var3, double var5, double var7) {
      for (double var9 = -var1; var9 < var1; var9++) {
         for (double var11 = var1; var11 > -var1; var11--) {
            for (double var13 = -var1; var13 < var1; var13++) {
               if (!this.XR.xq() || (aHu.bki.aUE % 2 == 0 ? var9 : var13) % 2.0 == 0.0) {
                  net.minecraft.util.b var15 = new net.minecraft.util.b(var3 + var9, var5 + var11, var7 + var13);
                  Block var16 = aHu.bkd.L(var15).dg();
                  if (!(var16 instanceof BlockAir)) {
                     if (this.XQ.xq()) {
                        Vector2f var17 = ajj.d(new Vector3d((double)var15.xf(), (double)var15.xg(), (double)var15.xj()));
                        ahu.n(new net.minecraft.network.play.client.g(var17.x, var17.y, false));
                     }

                     ahu.n(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, var15, net.minecraft.util.ao.dzH));
                     if (this.XS.xq()) {
                        aHu.bki.swingItem();
                     }
                  }
               }
            }
         }
      }
   }
}
