package hackclient.rise;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.util.AxisAlignedBB;

@gm(
   aliases = {"module.movement.clipper.name"},
   description = "module.movement.clipper.description",
   category = Category.MOVEMENT
)
public class ClipperModule extends gj {
   private final NumberValue Dj = new NumberValue("Clip Height", this, 5, 1, 50, 1);
   private final Set<net.minecraft.util.ao> Dk = new HashSet<>();
   private int Dl = 0;
   @EventLink
   public final dk<ft> Dm = var1 -> {
      boolean var2 = this.Dk.contains(net.minecraft.util.ao.dzH);
      boolean var3 = this.Dk.contains(net.minecraft.util.ao.dzG);
      if (var2 || var3) {
         float var4 = (float)aHu.ka.getScaledWidth() / 2.0F;
         float var5 = (float)aHu.ka.getScaledHeight() / 2.0F;
         int var6 = this.sj().sk().getRGB();
         String var7;
         String var8;
         if (var2 && var3) {
            var7 = "^ v";
            var8 = "SPACE & SHIFT";
         } else if (var2) {
            var7 = "^";
            var8 = "SPACE";
         } else {
            var7 = "v";
            var8 = "SHIFT";
         }

         int var9 = new Color(0, 0, 0, 200).getRGB();
         if (aHu.bki.cuV > 2) {
            gc.ku.a(17, ge.kG).c(var7, (double)(var4 + 1.0F), (double)(var5 - 10.0F + 1.0F), var9);
            gc.ku.a(17, ge.kG).c(var8, (double)(var4 + 1.0F), (double)(var5 + 10.0F + 1.0F), var9);
            gc.ku.a(17, ge.kG).c(var7, (double)var4, (double)(var5 - 10.0F), var6);
            gc.ku.a(17, ge.kG).c(var8, (double)var4, (double)(var5 + 10.0F), var6);
         }
      }
   };
   @EventLink
   public final dk<Event_ee> Dn = var1 -> {
      boolean var2 = this.Dk.contains(net.minecraft.util.ao.dzH);
      if (var2 && aHu.bki.tT > 2 && aHu.aLB.ckO.RS()) {
         var1.cF();
      }
   };
   @EventLink
   public final dk<ej> Do = var1 -> {
      if (this.Dl > 0) {
         this.Dl--;
      } else {
         this.Dk.clear();
         if (!this.e(FlightModule.class).isEnabled()) {
            int var2 = this.Dj.xq().intValue();

            for (net.minecraft.util.ao var6 : new net.minecraft.util.ao[]{net.minecraft.util.ao.dzH, net.minecraft.util.ao.dzG}) {
               this.a(var6, var2, var2x -> this.Dk.add(var6));
            }

            net.minecraft.util.ao var7;
            if (aHu.aLB.ckP.RS() && aHu.bki.cuV > 2) {
               var7 = net.minecraft.util.ao.dzG;
            } else {
               if (!aHu.aLB.ckO.RS() || aHu.bki.cuV <= 2) {
                  var7 = null;
                  return;
               }

               var7 = net.minecraft.util.ao.dzH;
            }

            if (this.Dk.contains(var7)) {
               this.a(var7, var2, var2x -> {
                  aHu.bki.S(aHu.bki.gW, (double)var2x.xg(), aHu.bki.gY);
                  ChatUtil.b("Clipped " + (var7 == net.minecraft.util.ao.dzH ? "up" : "down"));
                  this.Dl = 5;
               });
            }
         }
      }
   };

   private void a(net.minecraft.util.ao var1, int var2, Consumer<net.minecraft.util.b> var3) {
      if (var2 > 0) {
         boolean var4 = false;
         net.minecraft.util.b var5 = aHu.bki.yY();

         for (int var6 = 0; var6 < var2; var6++) {
            var5 = var5.x(var1);
            if (var1 == net.minecraft.util.ao.dzG && this.a(var5, 50)) {
               return;
            }

            if (var4 && this.f(var5)) {
               var3.accept(var5);
               return;
            }

            if (!this.g(var5)) {
               var4 = true;
            }
         }
      }
   }

   private boolean a(net.minecraft.util.b var1, int var2) {
      int var3 = 0;

      for (int var4 = 1; var4 <= var2; var4++) {
         net.minecraft.util.b var5 = var1.hr(var4);
         if (!aHu.bkd.aG(var5)) {
            break;
         }

         var3++;
      }

      return var3 >= var2;
   }

   private boolean f(net.minecraft.util.b var1) {
      double var2 = aHu.bki.gW;
      double var4 = aHu.bki.gY;
      double var6 = (double)var1.xg();
      AxisAlignedBB var8 = aHu.bki.Ve().ag(var2 - aHu.bki.gW, var6 - aHu.bki.gX, var4 - aHu.bki.gY);
      return aHu.bkd.a(aHu.bki, var8).isEmpty();
   }

   private boolean g(net.minecraft.util.b var1) {
      return aHu.bkd.L(var1).dg().a((net.minecraft.world.l)aHu.bkd, var1);
   }
}
