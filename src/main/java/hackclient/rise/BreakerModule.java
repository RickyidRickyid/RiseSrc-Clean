package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.player.breaker.name"},
   description = "module.player.breaker.description",
   category = Category.PLAYER
)
public class BreakerModule extends gj {
   public final BooleanModeValue aew = new BooleanModeValue("Mode", this).add(new SubMode("Normal")).add(new SubMode("Instant")).cr("Normal");
   public final NumberValue aex = new NumberValue("Range", this, 4.5, 1, 6, 0.1);
   public final BooleanValue aey = new BooleanValue("Bed", this, true);
   public final BooleanValue aez = new BooleanValue("Keep Break Progress When Out Of Range", this, true);
   public final BooleanValue aeA = new BooleanValue("Cancel velocity whilst breaking, so you don't slow down in air", this, true);
   public final BooleanValue aeB = new BooleanValue("Delay Velocity Until Bed Broken", this, false);
   public final BooleanValue aeC = new BooleanValue("Through Walls", this, true);
   private final BooleanValue aeD = new BooleanValue("Empty Surrounding", this, false, () -> !this.aeC.xq());
   private final BooleanValue aeE = new BooleanValue("Show Best Stand Position", this, false, () -> this.aeC.xq());
   private final BooleanValue aeF = new BooleanValue("Heypixel", this, false, () -> !this.aeC.xq() || !this.aeD.xq());
   private final BooleanValue aeG = new BooleanValue("Watchdog Ground Spoof", this, false);
   public final BooleanValue aeH = new BooleanValue("Attack While Breaking", this, true);
   private final BooleanValue aeI = new BooleanValue("Show Breaker Percentage", this, true);
   public final BooleanValue aeJ = new BooleanValue("Rotate", this, true);
   public final BooleanValue aeK = new BooleanValue("Only Rotate at Start and Stop", this, true);
   public final BooleanValue aeL = new BooleanValue("Whitelist Own Bed", this, true);
   public final BooleanValue aeM = new BooleanValue("Slow Down In Air", this, true);
   private final ModeValue<cb> aeN = new ModeValue<>("Movement Correction", this);
   public static Vector3d aeO;
   public static Vector3d aeP;
   public static Vector3d aeQ;
   private int adA;
   public static boolean iq;
   public static boolean ir;
   public static boolean aeR = false;
   private int dm;
   private boolean ji;
   private float aeS;
   public static boolean tv;
   private afq aeT = new afq(afr.aJz, 50L);
   private net.minecraft.util.b aeU;
   private Vec3 aeV;
   private int aeW;
   private int aeX;
   private final ArrayList<Packet<?>> aeY = new ArrayList<>();
   private net.minecraft.util.b aeZ;
   private Vec3 afa;
   private net.minecraft.util.b afb;
   private boolean afc = false;
   @EventLink
   public final dk<Event_fu> afd = var1 -> {
      if (aeO != null) {
         if (a.a.g().c(FastBreakModule.class).isEnabled() && this.aeI.xq()) {
            ci.a((float)(1.21 * (double)this.aeS + (Double)a.a.g().c(FastBreakModule.class).afA.xq() / 100.0));
         } else if (this.aeI.xq()) {
            ci.a((float)(1.21 * (double)this.aeS));
         }

         akq var2 = new akq((int)Math.floor(aeO.getX()), (int)Math.floor(aeO.getY()), (int)Math.floor(aeO.getZ()));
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
   @EventLink
   public final dk<Event_fu> afe = var1 -> {
      net.minecraft.util.b var2 = this.aeU;
      if (var2 != null) {
         AxisAlignedBB var3 = new AxisAlignedBB(var2, var2.C(1, 1, 1));
         this.a(var3, this.sj().sk());
         this.b(gh.kV).c(() -> this.a(var3, this.sj().sk()));
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_fi> aff = var1 -> {
      Packet var2 = var1.ds();
      if (!tv) {
         if (this.aeB.xq()) {
            if (var2 instanceof t var3) {
               if (var3.getEntityID() == aHu.bki.getEntityId() && aeR) {
                  this.afc = true;
                  this.aeY.add(var2);
                  var1.cF();
               }
            } else if (var2 instanceof net.minecraft.network.play.server.bc && this.afc) {
               ChatUtil.b(aHu.bki.aUE);
               this.aeY.add(var2);
               var1.cF();
            }
         }

         if (aeO != null && this.aeA.xq()) {
            if (var2 instanceof t var7 && var7.getEntityID() == aHu.bki.getEntityId()) {
               var1.cF();
            }

            if (var2 instanceof net.minecraft.network.play.server.an var8) {
               net.minecraft.util.b var4x = var8.ahW();
               IBlockState var5 = var8.zG();
               if (aeO != null && var4x.xf() == (int)aeO.getX() && var4x.xg() == (int)aeO.getY() && var4x.xj() == (int)aeO.getZ() && var5.dg() == Blocks.cOs) {
                  aeO = null;
                  Vector3d var6 = this.ka();
                  if (var6 == null) {
                     aeR = false;
                  }
               }
            }
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_fj> afg = var1 -> {
      Packet var2 = var1.ds();
      if (var2 instanceof net.minecraft.network.play.client.i var3) {
         if (var3.agI() == net.minecraft.network.play.client.j.dep) {
            this.afb = var3.yY();
         } else if (var3.agI() == net.minecraft.network.play.client.j.deq || var3.agI() == net.minecraft.network.play.client.j.der) {
            this.afb = null;
         }
      }

      if (var2 instanceof net.minecraft.network.play.client.i && aeO != null && this.aeG.xq()) {
         net.minecraft.network.play.client.i var4x = (net.minecraft.network.play.client.i)var2;
         if (var4x.agI() == net.minecraft.network.play.client.j.dep || var4x.agI() == net.minecraft.network.play.client.j.der) {
            iq = true;
            this.dm = aHu.bki.aUE;
         }
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<ej> afh = var0 -> {
      if (aHu.bjS.bGV != 0.0F) {
      }

      if (iq) {
         bm.blink();
         var0.setOnGround(true);
      }

      if (aHu.bki.aO && iq) {
         bm.dispatch();
         iq = false;
      }
   };
   @EventLink
   public final dk<Event_ep> afi = var0 -> {
      if (iq && aHu.bki.aO) {
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ev> afj = var1 -> this.aeS = aHu.bjS.bGV;
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> afk = var1 -> {
      this.kd();
      if (this.aeB.xq() && !aeR && this.afc) {
         tv = true;
         this.aeY.forEach(ahu::q);
         this.aeY.clear();
         this.afc = false;
         tv = false;
         ChatUtil.b(aHu.bki.aUE);
      }

      this.adA--;
      if (this.adA <= 0) {
         this.kc();
         if (aeO == null || this.a(aHu.bki.aQ(1.0F), this.kj()) > this.kk() || aiv.p(aeO.getX(), aeO.getY(), aeO.getZ()) instanceof BlockAir) {
            this.jY();
            if (this.ji) {
               aHu.aLB.ckU.az(false);
               this.ji = false;
            }

            if (aeO == null) {
               return;
            }
         }

         this.kg();
      }
   };
   @EventLink
   public final dk<Event_fs> afl = var1 -> {
      if (aeO != null) {
         net.minecraft.util.b var2 = this.kj();
         Vec3 var3 = aHu.bki.aQ(1.0F);
         Vector2f var4x = this.aeJ.xq() ? this.kh() : new Vector2f(aHu.bki.pn, aHu.bki.po);
         double var5 = this.ki();
         if (this.a(var3, var2) > var5) {
            if (!this.aez.xq() || !aHu.bjS.bGY || !var2.equals(this.afb)) {
               var1.a(null);
               return;
            }

            float var7 = aiv.u(var2).a(aHu.bki, aHu.bkd, var2);
            aHu.bjS.bGV = Math.min(aHu.bjS.bGV, 1.0F - var7 - 0.001F);
            var5 = this.kk() + 1.0;
         }

         Vec3 var10 = aHu.bki.t(var4x.getY(), var4x.getX());
         Vec3 var8 = var3.an(var10.dDW * var5, var10.dDX * var5, var10.dDY * var5);
         net.minecraft.util.ce var9 = aiv.u(var2).a(aHu.bkd, var2, var3, var8);
         var1.a(var9);
      }
   };
   @EventLink
   public final dk<Event_fe> afm = var0 -> {
      double var1 = aHu.bki.getDistance(var0.getPosX(), var0.getPosY(), var0.getPosZ());
      if (var1 > 40.0) {
         aeQ = new Vector3d(var0.getPosX(), var0.getPosY(), var0.getPosZ());
      }
   };

   public BreakerModule() {
      for (cb var4 : cb.values()) {
         this.aeN.add(var4);
      }

      this.aeN.p(cb.gG);
   }

   @Override
   public void onEnable() {
      aeO = null;
      this.aeS = 0.0F;
      this.adA = 0;
      this.aeU = null;
      this.aeV = null;
      aeR = false;
      this.aeY.clear();
      this.aeY.forEach(ahu::q);
      this.afc = false;
   }

   @Override
   public void onDisable() {
      aeO = null;
      iq = false;
      aeR = false;
      this.aeU = null;
      this.aeV = null;
      if (!this.aeY.isEmpty()) {
         this.aeY.forEach(ahu::q);
         this.aeY.clear();
      }

      this.afc = false;
      if (this.ji) {
         aHu.aLB.ckU.az(false);
         this.ji = false;
      }
   }

   private void a(AxisAlignedBB var1, Color var2) {
      double var3 = aHu.Cr().bZe;
      double var5 = aHu.Cr().bZf;
      double var7 = aHu.Cr().bZg;
      GlStateManager.KH();
      GlStateManager.Ki();
      GlStateManager.uk();
      GlStateManager.KA();
      GlStateManager.Km();
      GlStateManager.Kp();
      GL11.glDepthMask(false);
      GL11.glLineWidth(1.5F);
      RenderUtil.e(var2);
      RenderGlobal.j(var1.af(0.002, 0.002, 0.002).ag(-var3, -var5, -var7));
      GL11.glDepthMask(true);
      GlStateManager.Kq();
      GlStateManager.Kz();
      GlStateManager.Kl();
      GlStateManager.ul();
      GlStateManager.Kj();
      GlStateManager.KI();
      GlStateManager.KJ();
   }

   public void jY() {
      if (aeO == null || aiv.p(aeO.x, aeO.y, aeO.z) instanceof BlockAir || this.a(aHu.bki.aQ(1.0F), this.kj()) > this.kk()) {
         if (aeP != null && !this.aez.xq()) {
            aHu.bjS.bGV = 0.0F;
         }

         aeP = aeO;
         Vector3d var1 = this.ka();
         if (var1 != null) {
            aeR = true;
         } else {
            aeR = false;
         }

         aeO = var1;
      }
   }

   public void jZ() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(aeO.getX(), aeO.getY(), aeO.getZ());
      float var2 = aiv.u(var1).a(aHu.bki, aHu.bkd, var1);
      if (!this.aeK.xq() || aHu.bjS.bGV == 0.0F || !((double)aHu.bjS.bGV <= (double)(1.0F - var2) - 0.001)) {
         if (this.aeJ.xq()) {
            bs.a(this.kh(), 10.0, this.aeN.xq());
         }
      }
   }

   public Vector3d ka() {
      if (aeQ != null && aHu.bki.O(aeQ.getX(), aeQ.getY(), aeQ.getZ()) < 1225.0 && this.aeL.xq()) {
         return null;
      } else if (!this.aeC.xq()) {
         return this.kb();
      } else {
         int var1 = 0;

         for (int var2 = -5; var2 <= 5; var2++) {
            for (int var3 = -5; var3 <= 5; var3++) {
               for (int var4 = -5; var4 <= 5; var4++) {
                  Block var5 = aiv.q((double)var2, (double)var3, (double)var4);
                  Vector3d var6 = new Vector3d(aHu.bki.gW + (double)var2, aHu.bki.gX + (double)var3, aHu.bki.gY + (double)var4);
                  if (var5 instanceof BlockBed) {
                     if (++var1 > 1) {
                        net.minecraft.util.ce var7 = aep.c(ajj.d(var6), (double)this.aex.xq().floatValue());
                        if (var7 != null
                           && !(this.a(aHu.bki.aQ(1.0F), new net.minecraft.util.b(var6.getX(), var6.getY(), var6.getZ())) > this.aex.xq().doubleValue())) {
                           if (this.aeD.xq()) {
                              Vector3d var8 = var6;
                              double var9 = Double.MAX_VALUE;
                              boolean var11 = false;
                              int var12 = this.aeF.xq() ? 0 : 4;
                              int var13 = this.aeF.xq() ? 1 : 0;

                              for (int var14 = -var12; var14 <= var12; var14++) {
                                 for (int var15 = var13; var15 <= 1; var15++) {
                                    for (int var16 = -var12; var16 <= var12; var16++) {
                                       Block var17 = aiv.p(var6.getX() + (double)var14, var6.getY() + (double)var15, var6.getZ() + (double)var16);
                                       if (!(var17 instanceof BlockBed)
                                          && !var11
                                          && !(
                                             aHu.bki.getDistance(var6.getX() + (double)var14, var6.getY() + (double)var15, var6.getZ()) + (double)var16 > 46.0
                                          )
                                          && !this.a(var6.x((double)var14, (double)var15, (double)var16)).stream().noneMatch(var0 -> var0 instanceof BlockBed)) {
                                          if (!(var17 instanceof BlockAir) && !(var17 instanceof BlockLiquid)) {
                                             if (!(
                                                this.a(
                                                      aHu.bki.aQ(1.0F),
                                                      new net.minecraft.util.b(
                                                         var6.getX() + (double)var14, var6.getY() + (double)var15, var6.getZ() + (double)var16
                                                      )
                                                   )
                                                   > this.aex.xq().doubleValue()
                                             )) {
                                                double var18 = (double)var17.xZ();
                                                if (var18 < var9) {
                                                   var9 = var18;
                                                   var8 = var6.x((double)var14, (double)var15, (double)var16);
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
                                 if (var8.equals(var6)) {
                                    return null;
                                 }

                                 return var8;
                              }
                           }

                           return var6;
                        }
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   private Vector3d kb() {
      tp var1 = this.a(aHu.bki.aQ(1.0F), this.kf());
      if (var1 == null) {
         return null;
      } else {
         net.minecraft.util.b var2 = var1.afo.get(0);
         return new Vector3d((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5);
      }
   }

   private tp a(Vec3 var1, List<net.minecraft.util.b> var2) {
      tp var3 = null;

      for (tp var5 : this.b(var1, var2)) {
         if (var3 == null || var5.afp < var3.afp) {
            var3 = var5;
         }
      }

      return var3;
   }

   private List<tp> b(Vec3 var1, List<net.minecraft.util.b> var2) {
      var var3 = new ArrayList();

      for (net.minecraft.util.b var5 : var2) {
         for (Vec3 var9 : this.n(var5)) {
            tp var10 = this.a(var1, var5, var9);
            if (var10 != null) {
               var3.add(var10);
            }
         }
      }

      return var3;
   }

   private tp a(Vec3 var1, net.minecraft.util.b var2, Vec3 var3) {
      double var4 = this.aex.xq().doubleValue();
      var var6 = new ArrayList();
      double var7 = 0.0;

      for (net.minecraft.util.b var10 : this.b(var1, var3)) {
         if (this.a(var1, var10) > var4) {
            return null;
         }

         if (var10.equals(var2)) {
            var6.add(var2);
            return new tp(var2, var6, var7);
         }

         if (!this.m(var10)) {
            Block var11 = aiv.u(var10);
            if (var11 instanceof BlockBed || var11.b((World)aHu.bkd, var10) < 0.0F) {
               return null;
            }

            var6.add(var10);
            var7 += (double)(1.0F / Math.max(var11.a(aHu.bki, aHu.bkd, var10), 1.0E-4F));
         }
      }

      return null;
   }

   private List<net.minecraft.util.b> b(Vec3 var1, Vec3 var2) {
      var var3 = new ArrayList();
      int var4 = net.minecraft.util.bt.aI(var1.dDW);
      int var5 = net.minecraft.util.bt.aI(var1.dDX);
      int var6 = net.minecraft.util.bt.aI(var1.dDY);
      int var7 = net.minecraft.util.bt.aI(var2.dDW);
      int var8 = net.minecraft.util.bt.aI(var2.dDX);
      int var9 = net.minecraft.util.bt.aI(var2.dDY);
      double var10 = var2.dDW - var1.dDW;
      double var12 = var2.dDX - var1.dDX;
      double var14 = var2.dDY - var1.dDY;
      int var16 = var10 > 0.0 ? 1 : (var10 < 0.0 ? -1 : 0);
      int var17 = var12 > 0.0 ? 1 : (var12 < 0.0 ? -1 : 0);
      int var18 = var14 > 0.0 ? 1 : (var14 < 0.0 ? -1 : 0);
      double var19 = var16 == 0 ? Double.MAX_VALUE : 1.0 / Math.abs(var10);
      double var21 = var17 == 0 ? Double.MAX_VALUE : 1.0 / Math.abs(var12);
      double var23 = var18 == 0 ? Double.MAX_VALUE : 1.0 / Math.abs(var14);
      double var25 = var16 == 0 ? Double.MAX_VALUE : (var16 > 0 ? (double)(var4 + 1) - var1.dDW : var1.dDW - (double)var4) / Math.abs(var10);
      double var27 = var17 == 0 ? Double.MAX_VALUE : (var17 > 0 ? (double)(var5 + 1) - var1.dDX : var1.dDX - (double)var5) / Math.abs(var12);
      double var29 = var18 == 0 ? Double.MAX_VALUE : (var18 > 0 ? (double)(var6 + 1) - var1.dDY : var1.dDY - (double)var6) / Math.abs(var14);
      var3.add(new net.minecraft.util.b(var4, var5, var6));

      for (; (var4 != var7 || var5 != var8 || var6 != var9) && var3.size() < 64; var3.add(new net.minecraft.util.b(var4, var5, var6))) {
         if (var25 <= var27 && var25 <= var29) {
            var4 += var16;
            var25 += var19;
         } else if (var27 <= var29) {
            var5 += var17;
            var27 += var21;
         } else {
            var6 += var18;
            var29 += var23;
         }
      }

      return var3;
   }

   private void kc() {
      if (aeO != null && !this.aeC.xq()) {
         Vec3 var1 = new Vec3(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
         if (this.aeV != null && !(this.aeV.y(var1) < 0.25) && aHu.bki.aUE - this.aeX >= 5) {
            this.aeV = var1;
            this.aeX = aHu.bki.aUE;
            net.minecraft.util.b var2 = new net.minecraft.util.b(aeO.getX(), aeO.getY(), aeO.getZ());
            tp var3 = null;
            tp var4 = null;

            for (tp var6 : this.b(aHu.bki.aQ(1.0F), this.kf())) {
               if (var4 == null || var6.afp < var4.afp) {
                  var4 = var6;
               }

               if (var6.afo.get(0).equals(var2) && (var3 == null || var6.afp < var3.afp)) {
                  var3 = var6;
               }
            }

            if (var4 != null && !var4.afo.get(0).equals(var2)) {
               if (var3 != null) {
                  double var7 = (double)(aHu.bjS.bGV / Math.max(aiv.u(var2).a(aHu.bki, aHu.bkd, var2), 1.0E-4F));
                  if (var4.afp >= (var3.afp - var7) * 0.9) {
                     return;
                  }
               }

               aHu.bjS.bGV = 0.0F;
               this.aeS = 0.0F;
               if (this.ji) {
                  aHu.aLB.ckU.az(false);
                  this.ji = false;
               }

               aeO = null;
            }
         } else {
            if (this.aeV == null) {
               this.aeV = var1;
            }
         }
      } else {
         this.aeV = null;
      }
   }

   private void kd() {
      if (this.aeE.xq() && !this.aeC.xq()) {
         if (aHu.bki.aUE - this.aeW >= 10) {
            this.aeW = aHu.bki.aUE;
            this.aeU = this.ke();
         }
      } else {
         this.aeU = null;
      }
   }

   private net.minecraft.util.b ke() {
      double var1 = this.aex.xq().doubleValue();
      int var3 = (int)Math.ceil(var1) + 1;
      var var4 = this.kf();
      if (var4.isEmpty()) {
         return null;
      } else {
         net.minecraft.util.b var5 = (net.minecraft.util.b)var4.get(0);
         net.minecraft.util.b var6 = null;
         double var7 = 0.0;
         double var9 = 0.0;

         for (int var11 = -var3; var11 <= var3; var11++) {
            for (int var12 = -2; var12 <= 2; var12++) {
               for (int var13 = -var3; var13 <= var3; var13++) {
                  net.minecraft.util.b var14 = var5.C(var11, var12, var13);
                  Vec3 var15 = new Vec3((double)var14.xf() + 0.5, (double)((float)var14.xg() + aHu.bki.getEyeHeight()), (double)var14.xj() + 0.5);
                  boolean var16 = false;

                  for (net.minecraft.util.b var18 : var4) {
                     if (this.a(var15, var18) <= var1) {
                        var16 = true;
                        break;
                     }
                  }

                  if (var16 && this.l(var14)) {
                     tp var20 = this.a(var15, var4);
                     if (var20 != null) {
                        double var21 = aHu.bki.O((double)var14.xf() + 0.5, (double)var14.xg(), (double)var14.xj() + 0.5);
                        if (var6 == null || var20.afp < var7 - 0.001 || Math.abs(var20.afp - var7) <= 0.001 && var21 < var9) {
                           var6 = var14;
                           var7 = var20.afp;
                           var9 = var21;
                        }
                     }
                  }
               }
            }
         }

         return var6;
      }
   }

   private boolean l(net.minecraft.util.b var1) {
      return this.m(var1) && this.m(var1.arJ()) && aiv.u(var1.arK()).a(aHu.bkd, var1.arK(), aHu.bkd.L(var1.arK())) != null;
   }

   private boolean m(net.minecraft.util.b var1) {
      return aiv.u(var1).a(aHu.bkd, var1, aHu.bkd.L(var1)) == null;
   }

   private double a(Vec3 var1, net.minecraft.util.b var2) {
      double var3 = Math.max((double)var2.xf() - var1.dDW, Math.max(0.0, var1.dDW - (double)(var2.xf() + 1)));
      double var5 = Math.max((double)var2.xg() - var1.dDX, Math.max(0.0, var1.dDX - (double)(var2.xg() + 1)));
      double var7 = Math.max((double)var2.xj() - var1.dDY, Math.max(0.0, var1.dDY - (double)(var2.xj() + 1)));
      return Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
   }

   private List<net.minecraft.util.b> kf() {
      var var1 = new ArrayList();

      for (int var2 = -5; var2 <= 5; var2++) {
         for (int var3 = -5; var3 <= 5; var3++) {
            for (int var4 = -5; var4 <= 5; var4++) {
               if (aiv.q((double)var2, (double)var3, (double)var4) instanceof BlockBed) {
                  var1.add(new net.minecraft.util.b(aHu.bki.gW + (double)var2, aHu.bki.gX + (double)var3, aHu.bki.gY + (double)var4));
               }
            }
         }
      }

      return var1;
   }

   private Vec3[] n(net.minecraft.util.b var1) {
      return new Vec3[]{
         new Vec3((double)var1.xf() + 0.5, (double)var1.xg() + 0.5, (double)var1.xj() + 0.5),
         new Vec3((double)var1.xf() + 0.1, (double)var1.xg() + 0.1, (double)var1.xj() + 0.1),
         new Vec3((double)var1.xf() + 0.9, (double)var1.xg() + 0.1, (double)var1.xj() + 0.9),
         new Vec3((double)var1.xf() + 0.1, (double)var1.xg() + 0.5, (double)var1.xj() + 0.9),
         new Vec3((double)var1.xf() + 0.9, (double)var1.xg() + 0.5, (double)var1.xj() + 0.1)
      };
   }

   public List<Block> a(Vector3d var1) {
      var var2 = new ArrayList();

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
      boolean var1 = this.aeM.xq();
      boolean var2 = aHu.bki.aO;
      if (!var1) {
         aHu.bki.aO = true;
      }

      label28: {
         net.minecraft.util.b var3;
         var3 = new net.minecraft.util.b(aeO.getX(), aeO.getY(), aeO.getZ());
         String var4 = this.aew.xq().getName();
         byte var5 = -1;
         label27:
         switch (var4.hashCode()) {
            case -1955878649:
               if (!var4.equals("Normal")) {
                  break label28;
               }

               var5 = 1;
            default:
               switch (var5) {
                  case 0:
                     break label27;
                  case 1:
                     this.o(var3);
                     this.jZ();
                     aHu.aLB.ckU.az(true);
                     this.ji = true;
                  default:
                     break label28;
               }
            case -672743999:
               if (!var4.equals("Instant")) {
                  break label28;
               }

               boolean var6 = false;
         }

         if (!(this.a(aHu.bki.aQ(1.0F), var3) > this.ki())) {
            this.jZ();
            this.o(var3);
            aHu.bki.swingItem();
            ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, var3, net.minecraft.util.ao.dzH));
            aHu.bki.swingItem();
            ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.der, var3, net.minecraft.util.ao.dzH));
            aeO = null;
            this.adA = 20;
            aHu.bjS.d(var3, net.minecraft.util.ao.dzG);
         }
      }

      aHu.bki.aO = var2;
   }

   public Vector2f kh() {
      Vec3 var1 = this.p(new net.minecraft.util.b(aeO.getX(), aeO.getY(), aeO.getZ()));
      return ajj.d(new Vector3d(var1.dDW, var1.dDX, var1.dDY));
   }

   private Vec3 p(net.minecraft.util.b var1) {
      if (this.afa == null || !var1.equals(this.aeZ)) {
         AxisAlignedBB var2 = aiv.u(var1).c((World)aHu.bkd, var1);
         if (var2 == null) {
            var2 = new AxisAlignedBB(var1, var1.C(1, 1, 1));
         }

         this.aeZ = var1;
         this.afa = new Vec3(
            (var2.dwX + var2.dxa) / 2.0 + (Math.random() - 0.5) * (var2.dxa - var2.dwX) * 0.4,
            (var2.dwY + var2.dxb) / 2.0 + (Math.random() - 0.5) * (var2.dxb - var2.dwY) * 0.4,
            (var2.dwZ + var2.dxc) / 2.0 + (Math.random() - 0.5) * (var2.dxc - var2.dwZ) * 0.4
         );
      }

      return this.afa;
   }

   private double ki() {
      return this.aex.xq().doubleValue() - aHu.bki.getDistance(aHu.bki.cvC, aHu.bki.cvD, aHu.bki.cvE);
   }

   private net.minecraft.util.b kj() {
      return new net.minecraft.util.b(aeO.getX(), aeO.getY(), aeO.getZ());
   }

   private double kk() {
      return this.aez.xq() ? this.aex.xq().doubleValue() + 2.5 : this.aex.xq().doubleValue();
   }
}
