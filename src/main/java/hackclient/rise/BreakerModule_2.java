package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.play.server.t;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.player.breaker.name"},
   description = "module.player.breaker.description",
   category = Category.PLAYER
)
public class BreakerModule_2 extends gj {
   public final BooleanModeValue ahi = new BooleanModeValue("Mode", this).add(new SubMode("Normal")).add(new SubMode("Instant")).cr("Normal");
   public final BooleanValue ahj = new BooleanValue("Bed", this, true);
   public final BooleanValue ahk = new BooleanValue("Keep Break Progress When Out Of Range", this, true);
   public final BooleanValue ahl = new BooleanValue("Cancel velocity whilst breaking, so you don't slow down in air", this, true);
   public final BooleanValue ahm = new BooleanValue("Through Walls", this, true);
   private final BooleanValue ahn = new BooleanValue("Empty Surrounding", this, false, () -> !this.ahm.xq());
   public final BooleanValue aho = new BooleanValue("Rotate", this, true);
   public final BooleanValue ahp = new BooleanValue("Only Rotate at Start and Stop", this, true);
   public final BooleanValue ahq = new BooleanValue("Whitelist Own Bed", this, true);
   public final BooleanValue ahr = new BooleanValue("Slow Down In Air", this, true);
   private final ModeValue<cb> ahs = new ModeValue<>("Movement Correction", this);
   private Vector3d aeO;
   private Vector3d aeP;
   private Vector3d aeQ;
   private int adA;
   private boolean ji;
   private float aeS;
   private afq aeT = new afq(afr.aJz, 50L);
   @EventLink
   public final dk<Event_fu> aht = var1 -> {
      if (this.aeO != null) {
         akq var2 = new akq((int)Math.floor(this.aeO.getX()), (int)Math.floor(this.aeO.getY()), (int)Math.floor(this.aeO.getZ()));
         this.aeT.S((double)this.aeS);
         this.b(gh.kV)
            .c(
               () -> {
                  GlStateManager.KH();
                  GlStateManager.Ki();
                  GlStateManager.uk();
                  GlStateManager.KA();
                  GlStateManager.Km();
                  GL11.glDepthMask(false);
                  RenderUtil.e(this.sj().sk());
                  RenderUtil.g(
                     new AxisAlignedBB(
                        (double)var2.xf(),
                        (double)var2.xg(),
                        (double)var2.xj(),
                        (double)(var2.xf() + 1),
                        (double)var2.xg() + 1.0 * this.aeT.tp(),
                        (double)(var2.xj() + 1)
                     )
                  );
                  GlStateManager.Kz();
                  GlStateManager.Kl();
                  GlStateManager.ul();
                  GL11.glDepthMask(true);
                  GlStateManager.Kj();
                  GlStateManager.KI();
                  GlStateManager.KJ();
               }
            );
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_fi> ahu = var1 -> {
      if (this.ahl.xq() && this.aeO != null) {
         if (var1.ds() instanceof t var3 && var3.getEntityID() == aHu.bki.getEntityId()) {
            var1.cF();
            var3.dgi = 0;
            var3.dgh = 0;
            var3.dgj = 0;
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ev> ahv = var1 -> {
      this.aeS = aHu.bjS.bGV;
      ChatUtil.b("Updated Damage");
      ChatUtil.b(var1.dh());
      ChatUtil.b(this.aeO.getX() + ", " + this.aeO.getY() + ", " + this.aeO.getZ());
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> ahw = var1 -> {
      this.adA--;
      if (this.adA <= 0) {
         if (aHu.bjS.bGV == 0.0F || aHu.bjS.bGV >= 1.0F) {
            this.aeS = 0.0F;
         }

         if (this.aeO == null
            || aHu.bki.getDistance(this.aeO.getX(), this.aeO.getY(), this.aeO.getZ()) > 4.0
            || aiv.p(this.aeO.getX(), this.aeO.getY(), this.aeO.getZ()) instanceof BlockAir) {
            this.jY();
            if (this.ji) {
               aHu.aLB.ckU.az(false);
               this.ji = false;
            }

            if (this.aeO == null) {
               return;
            }
         }

         this.kg();
      }
   };
   @EventLink
   public final dk<Event_fs> ahx = var1 -> {
      if (this.aeO != null) {
         net.minecraft.util.ce var2 = this.kI();
         if (!this.e(var2)) {
            ChatUtil.b("Not Target");
         } else {
            var1.a(var2);
         }
      }
   };
   @EventLink
   public final dk<Event_fe> ahy = var1 -> {
      double var2 = aHu.bki.getDistance(var1.getPosX(), var1.getPosY(), var1.getPosZ());
      if (var2 > 40.0) {
         this.aeQ = new Vector3d(var1.getPosX(), var1.getPosY(), var1.getPosZ());
      }
   };

   public BreakerModule_2() {
      for (cb var4 : cb.values()) {
         this.ahs.add(var4);
      }

      this.ahs.p(cb.gG);
   }

   @Override
   public void onEnable() {
      this.aeO = null;
      this.aeS = 0.0F;
      this.adA = 0;
      this.ji = false;
      this.aeP = null;
   }

   @Override
   public void onDisable() {
      this.aeO = null;
      if (this.ji) {
         aHu.aLB.ckU.az(false);
         this.ji = false;
      }
   }

   public void jY() {
      if (this.aeO == null
         || aiv.p(this.aeO.x, this.aeO.y, this.aeO.z) instanceof BlockAir
         || aHu.bki.getDistance(this.aeO.x, this.aeO.y - (double)aHu.bki.getEyeHeight(), this.aeO.z) > 4.5) {
         if (this.aeP != null && !this.ahk.xq()) {
            aHu.bjS.bGV = 0.0F;
         }

         this.aeP = this.aeO;
         this.aeO = this.ka();
      }
   }

   public void jZ() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(Math.floor(this.aeO.getX()), Math.floor(this.aeO.getY()), Math.floor(this.aeO.getZ()));
      float var2 = aiv.u(var1).a(aHu.bki, aHu.bkd, var1);
      if (!this.ahp.xq() || aHu.bjS.bGV == 0.0F || (double)aHu.bjS.bGV >= (double)(1.0F - var2) - 0.001) {
         if (this.aho.xq()) {
            bs.a(this.kh(), 10.0, this.ahs.xq());
         }
      }
   }

   public Vector2f kh() {
      return ajj.d(
         new Vector3d(
            Math.floor(this.aeO.getX()) + 0.5 + (Math.random() - 0.5) / 4.0,
            Math.floor(this.aeO.getY()) + 0.1,
            Math.floor(this.aeO.getZ()) + 0.5 + (Math.random() - 0.5) / 4.0
         )
      );
   }

   public Vector3d ka() {
      if (this.aeQ != null && aHu.bki.O(this.aeQ.getX(), this.aeQ.getY(), this.aeQ.getZ()) < 1225.0 && this.ahq.xq()) {
         return null;
      } else {
         int var1 = 0;

         for (int var2 = -5; var2 <= 5; var2++) {
            for (int var3 = -5; var3 <= 5; var3++) {
               for (int var4 = -5; var4 <= 5; var4++) {
                  Block var5 = aiv.q((double)var2, (double)var3, (double)var4);
                  Vector3d var6 = new Vector3d(aHu.bki.gW + (double)var2, aHu.bki.gX + (double)var3, aHu.bki.gY + (double)var4);
                  if (var5 instanceof BlockBed) {
                     if (++var1 > 1) {
                        net.minecraft.util.ce var7 = aep.c(ajj.d(var6), 4.5);
                        if (var7 != null && !(var7.dei.x(new Vec3(aHu.bki.gW, aHu.bki.gX - (double)aHu.bki.getEyeHeight(), aHu.bki.gY)) > 4.5)) {
                           if (this.ahm.xq()) {
                              if (this.ahn.xq()) {
                                 Vector3d var18 = var6;
                                 double var9 = Double.MAX_VALUE;
                                 boolean var11 = false;

                                 for (int var12 = -4; var12 <= 4; var12++) {
                                    for (int var13 = 0; var13 <= 1; var13++) {
                                       for (int var14 = -4; var14 <= 4; var14++) {
                                          Block var15 = aiv.p(var6.getX() + (double)var12, var6.getY() + (double)var13, var6.getZ() + (double)var14);
                                          if (!(var15 instanceof BlockBed)
                                             && !var11
                                             && !(
                                                aHu.bki.getDistance(var6.getX() + (double)var12, var6.getY() + (double)var13, var6.getZ()) + (double)var14
                                                   > 4.5
                                             )
                                             && !this.a(var6.x((double)var12, (double)var13, (double)var14))
                                                .stream()
                                                .noneMatch(var0 -> var0 instanceof BlockBed)) {
                                             if (!(var15 instanceof BlockAir) && !(var15 instanceof BlockLiquid)) {
                                                if (!(
                                                   aHu.bki
                                                         .getDistance(
                                                            var6.getX() + (double)var12,
                                                            var6.getY() + (double)var13 - (double)aHu.bki.getEyeHeight(),
                                                            var6.getZ() + (double)var14
                                                         )
                                                      > 4.5
                                                )) {
                                                   double var16 = (double)var15.xZ();
                                                   if (var16 < var9) {
                                                      var9 = var16;
                                                      var18 = var6.x((double)var12, (double)var13, (double)var14);
                                                   }
                                                }
                                             } else {
                                                var11 = true;
                                             }
                                          }
                                       }
                                    }
                                 }

                                 if (!var11) {
                                    if (var18.equals(var6)) {
                                       return null;
                                    }

                                    return var18;
                                 }
                              }

                              return var6;
                           }

                           net.minecraft.util.b var8 = var7.dh();
                           if (var8.h(var6)) {
                              return var6;
                           }
                        }
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   public List<Block> a(Vector3d var1) {
      ArrayList var2 = new ArrayList();

      for (net.minecraft.util.ao var6 : net.minecraft.util.ao.values()) {
         if (var6 != net.minecraft.util.ao.dzH) {
            Vector3d var7 = var1.e(new Vector3d((double)var6.aty().xf(), (double)var6.aty().xg(), (double)var6.aty().xj()));
            var2.add(aiv.c(var7));
         }
      }

      return var2;
   }

   public void o(net.minecraft.util.b var1) {
      Event_ev var2 = new Event_ev(aHu.bki, aHu.bki.bes, var1);
      a.a.e().d(var2);
   }

   public void kg() {
      boolean var1 = this.ahr.xq();
      boolean var2 = aHu.bki.aO;
      if (!var1) {
         aHu.bki.aO = true;
      }

      label25: {
         net.minecraft.util.b var3;
         var3 = new net.minecraft.util.b(this.aeO.getX(), this.aeO.getY(), this.aeO.getZ());
         aHu.bkA = this.kI();
         aHu.bjS.bGV = this.aeS;
         String var4 = this.ahi.xq().getName();
         byte var5 = -1;
         label24:
         switch (var4.hashCode()) {
            case -1955878649:
               if (!var4.equals("Normal")) {
                  break label25;
               }

               var5 = 1;
            default:
               switch (var5) {
                  case 0:
                     break label24;
                  case 1:
                     this.o(var3);
                     this.jZ();
                     aHu.aLB.ckU.az(true);
                     this.ji = true;
                  default:
                     break label25;
               }
            case -672743999:
               if (!var4.equals("Instant")) {
                  break label25;
               }

               boolean var6 = false;
         }

         this.jZ();
         this.o(var3);
         aHu.bki.swingItem();
         hackclient.rise.ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, var3, net.minecraft.util.ao.dzH));
         aHu.bki.swingItem();
         hackclient.rise.ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.der, var3, net.minecraft.util.ao.dzH));
         this.aeO = null;
         this.adA = 20;
         aHu.bjS.d(var3, net.minecraft.util.ao.dzG);
      }

      aHu.bki.aO = var2;
   }

   private net.minecraft.util.ce kI() {
      net.minecraft.util.ce var1 = this.g(bs.fk);
      if (!this.e(var1)) {
         var1 = this.g(this.kh());
      }

      if (!this.e(var1)) {
         var1 = new net.minecraft.util.ce(
            new Vec3(this.aeO.getX() + Math.random(), this.aeO.getY() + 1.0, this.aeO.getZ() + Math.random()),
            net.minecraft.util.ao.dzH,
            new net.minecraft.util.b(this.aeO.getX(), this.aeO.getY(), this.aeO.getZ())
         );
      }

      return var1;
   }

   private boolean e(net.minecraft.util.ce var1) {
      return var1 != null && var1.dCK == net.minecraft.util.cf.dCO && var1.dh().h(new Vector3d(this.aeO.getX(), this.aeO.getY(), this.aeO.getZ()));
   }

   private net.minecraft.util.ce g(Vector2f var1) {
      Block var2 = aiv.c(this.aeO);
      AxisAlignedBB var3 = var2.a(aHu.bkd, new net.minecraft.util.b(this.aeO.getX(), this.aeO.getY(), this.aeO.getZ()), var2.yz());
      Vec3 var4 = aHu.bki.aQ(1.0F);
      Vec3 var5 = aHu.bki.t(var1.getY(), var1.getX());
      Vec3 var8 = var4.an(var5.dDW * 4.5, var5.dDX * 4.5, var5.dDY * 4.5);
      net.minecraft.util.ce var9 = var3.c(var4, var8);
      if (var9 != null) {
         var9.a(new net.minecraft.util.b(this.aeO.getX(), this.aeO.getY(), this.aeO.getZ()));
      }

      return var9;
   }
}
