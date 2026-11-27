package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.combat.lagbreak.name", "Lag Range", "Fake Lag"},
   description = "module.combat.lagbreak.description",
   category = Category.COMBAT
)
public class LagBreakModule extends gj {
   public int pu;
   public int pv;
   private static final int pw = 6;
   private net.minecraft.client.entity.b px;
   private boolean py;
   private int pz;
   private int pA;
   private int pB;
   private float pC;
   private float pD;
   private float pE;
   private final NumberValue pF = new NumberValue("Max Lag Ticks", this, 9, 1, 40, 1);
   private final NumberValue pG = new NumberValue("Range", this, 10, 8, 15, 0.1);
   private final NumberValue pH = new NumberValue("Minimum Range", this, 0, 0, 3, 0.1);
   private final BooleanModeValue pI = new BooleanModeValue("Visual Mode", this)
      .add(new SubMode("Percentage"))
      .add(new SubMode("Circle"))
      .add(new SubMode("Text"))
      .cr("Percentage");
   private final NumberValue pJ = new NumberValue("Circle Radius", this, 16, 8, 40, 1, () -> !this.go());
   private final NumberValue pK = new NumberValue("Circle Thickness", this, 1.5, 0.5, 5, 0.1, () -> !this.go());
   private final BooleanValue pL = new BooleanValue("Dispatch On Attack", this, true);
   private final BooleanValue pM = new BooleanValue("Dispatch On Hurtime", this, false);
   @EventLink
   public final dk<Event_ek> pN = var1 -> {
      if (aHu.aLB.ckS.RQ()) {
         this.gn();
      } else {
         if (this.pv > 0) {
            bm.blink();
         }

         if (this.pv > 0 || this.pA > 0) {
            float var2 = this.gq();
            if (this.pI.xq().getName().equals("Percentage")) {
               ci.a(var2, 0.75F, false, true, 10);
            } else if (this.go()) {
               this.g(var2);
            }
         }
      }
   };
   @EventLink
   public final dk<ej> pO = var1 -> {
      if (aHu.aLB.ckS.RQ()) {
         this.gn();
      } else if (aHu.bki != null && aHu.bkd != null) {
         this.pv = aHu.bki.aUE - this.pz - 1;
         if (this.pv > 0 && this.pA > 0) {
            this.pA = 0;
            this.pC = 0.0F;
            this.pB = 0;
            ci.cl();
         }

         EntityLivingBase var2 = this.k(this.pG.xq().doubleValue());
         boolean var3 = var2 != null && aiv.v(var2) <= 3.0 + ait.speed() / 2.0;
         boolean var4 = var2 != null && aiv.v(var2) <= 5.0 && this.a(var2, 12.0F, 20.0F);
         int var5 = var2 != null ? (int)ahr.l(9.0, 16.0) : (int)ahr.l(10.0, 18.0);
         boolean var6 = false;
         if (this.pv >= this.pF.xq().intValue()
            || this.e(ScaffoldModule.class).isEnabled()
            || aHu.aLB.ckS.RQ()
            || !ait.isMoving()
            || var2 == null
            || aiv.v(var2) > this.pG.xq().doubleValue()
            || Velocity_WatchdogPredictionMode.dj
            || aHu.bki.abP < 2) {
            var6 = true;
         }

         if (!this.pL.xq()) {
            if (!var6 && var3) {
               var6 = true;
            }

            if (!var6 && this.pv >= var5 && !var4) {
               var6 = true;
            }
         }

         if (var6) {
            this.gm();
         }

         if (var2 != null && aiv.v(var2) < this.pH.xq().doubleValue()) {
            this.gm();
         }

         if (aHu.bki.ae < 2 && this.pM.xq()) {
            this.gm();
         }

         if (this.py) {
            this.gm();
            this.py = false;
         }
      }
   };
   @EventLink(
      cH = 1
   )
   public final dk<Event_fj> pP = var1 -> {
      if (this.pL.xq() && this.pv > 0 && aHu.bki != null) {
         Packet var2 = var1.ds();
         if (var2 instanceof net.minecraft.network.play.client.c
            && ((net.minecraft.network.play.client.c)var2).agC() == net.minecraft.network.play.client.d.dek) {
            this.py = true;
         }
      }
   };
   @EventLink
   public final dk<fh> pQ = var1 -> {
      this.gk();
      this.pA = 0;
      this.pB = 0;
      this.pC = 0.0F;
      if (aHu.bki != null) {
         this.pz = aHu.bki.aUE;
      }
   };
   @EventLink
   public final dk<ft> pR = var1 -> {
      if (aHu.aLB.ckS.RQ()) {
         this.gn();
      } else {
         if (this.pv > 0 || this.pA > 0) {
            label42: {
               float var2;
               label41: {
                  var2 = this.gq();
                  String var3 = this.pI.xq().getName();
                  byte var5 = -1;
                  label40:
                  switch (var3.hashCode()) {
                     case 2603341:
                        if (!var3.equals("Text")) {
                           break label42;
                        }

                        var5 = 2;
                     default:
                        switch (var5) {
                           case 0:
                              break label41;
                           case 1:
                              break label40;
                           case 2:
                              this.gr();
                           default:
                              break label42;
                        }
                     case 1071632058:
                        if (!var3.equals("Percentage")) {
                           break label42;
                        }

                        boolean var7 = false;
                        break label41;
                     case 2018617584:
                        if (!var3.equals("Circle")) {
                           break label42;
                        }

                        boolean var6 = true;
                  }

                  this.a(var1, var2);
                  break label42;
               }

               ci.a(var2, 0.75F, false, true, 10);
            }

            if (this.pA > 0 && aHu.bki != null && this.pB != aHu.bki.aUE) {
               this.pB = aHu.bki.aUE;
               this.pA--;
            }
         }
      }
   };

   @Override
   public void onEnable() {
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13) && bi.dx != null && bi.dx.contains("hypixel")) {
      }

      this.gk();
      this.pA = 0;
      this.pB = 0;
      this.pC = 0.0F;
      this.pD = this.pJ.xq().floatValue();
      this.pE = this.pD;
      if (aHu.bki != null) {
         this.pz = aHu.bki.aUE;
      }
   }

   @Override
   public void onDisable() {
      this.gl();
      bm.dispatch();
   }

   public boolean bd() {
      return this.pv > 0;
   }

   private void gk() {
      if (aHu.bki != null) {
         ;
      }
   }

   private void gl() {
      if (this.px != null) {
         a.a.x().c(this, this.px);
         aHu.bkd.co(this.px.getEntityId());
         this.px = null;
      }
   }

   private void gm() {
      if (this.pv > 0) {
         this.pC = this.gp();
         this.pA = 6;
         this.pB = 0;
      }

      bm.dispatch();
      bm.disable();
      if (aHu.bki != null) {
         this.pz = aHu.bki.aUE;
      }

      this.pv = 0;
      this.gl();
   }

   private void gn() {
      if (this.pv > 0) {
         bm.dispatch();
         bm.disable();
      }

      this.pA = 0;
      this.pC = 0.0F;
      this.pB = 0;
      this.pv = 0;
      this.py = false;
      if (aHu.bki != null) {
         this.pz = aHu.bki.aUE;
      }

      ci.stop();
   }

   private boolean go() {
      return this.pI.xq().getName().equals("Circle");
   }

   private float gp() {
      int var1 = Math.max(1, this.pF.xq().intValue() - 1);
      return net.minecraft.util.bt.I((float)this.pv / (float)var1, 0.0F, 1.0F);
   }

   private float gq() {
      if (this.pA <= 0) {
         return this.pv > 0 ? this.gp() : 0.0F;
      } else {
         float var1 = 1.0F - (float)(this.pA - 1) / 6.0F;
         float var2 = 1.0F - (float)Math.pow((double)(1.0F - var1), 3.0);
         return net.minecraft.util.bt.I(this.pC + (1.0F - this.pC) * var2, 0.0F, 1.0F);
      }
   }

   private void gr() {
      float var1 = (float)aHu.ka.getScaledWidth() / 2.0F;
      float var2 = (float)aHu.ka.getScaledHeight() / 2.0F;
      int var3 = this.sj().sk().getRGB();
      int var4 = new Color(0, 0, 0, 200).getRGB();
      gc.ku.a(17, ge.kG).c("Blinking: " + this.pv, (double)(var1 + 1.0F), (double)(var2 + 10.0F + 1.0F), var4);
      gc.ku.a(17, ge.kG).c("Blinking: " + this.pv, (double)var1, (double)(var2 + 10.0F), var3);
   }

   private void a(ft var1, float var2) {
      int var3 = var1.dz().getScaledWidth();
      int var4 = var1.dz().getScaledHeight();
      float var5 = (float)var3 / 2.0F;
      float var6 = (float)var4 / 2.0F;
      float var7 = ahr.e(this.pE, this.pD, aHu.bka.caw);
      double var8 = 360.0 * (double)var2;
      double var10 = 270.0 + var8;
      GL11.glPushMatrix();
      GL11.glDisable(3553);
      GL11.glEnable(2848);
      GlStateManager.uk();
      GlStateManager.h(770, 771, 1, 0);
      GL11.glLineWidth(this.pK.xq().floatValue());
      this.a(var5, var6, var7, 270.0, var10, this.sj().sk(), 1.0F);
      GlStateManager.ul();
      GL11.glDisable(2848);
      GL11.glEnable(3553);
      GL11.glPopMatrix();
      GlStateManager.KJ();
   }

   private void g(float var1) {
      float var2 = this.pJ.xq().floatValue() + var1 * 5.0F;
      this.pE = this.pD;
      this.pD = ahr.e(this.pD, var2, 0.35F);
   }

   private void a(float var1, float var2, float var3, double var4, double var6, Color var8, float var9) {
      GL11.glBegin(3);
      GL11.glColor4f((float)var8.getRed() / 255.0F, (float)var8.getGreen() / 255.0F, (float)var8.getBlue() / 255.0F, var9);
      double var10 = var4 <= var6 ? 0.75 : -0.75;

      for (double var12 = var4; var10 > 0.0 ? var12 <= var6 : var12 >= var6; var12 += var10) {
         double var14 = Math.toRadians(var12);
         float var16 = var1 + (float)(Math.cos(var14) * (double)var3);
         float var17 = var2 + (float)(Math.sin(var14) * (double)var3);
         GL11.glVertex2f(var16, var17);
      }

      double var18 = Math.toRadians(var6);
      GL11.glVertex2f(var1 + (float)(Math.cos(var18) * (double)var3), var2 + (float)(Math.sin(var18) * (double)var3));
      GL11.glEnd();
   }

   private EntityLivingBase k(double var1) {
      try {
         var var3 = bv.f(var1);
         if (var3 != null && !var3.isEmpty()) {
            var3.sort(Comparator.comparingDouble(var0 -> aiv.v(var0)));
            return (EntityLivingBase)var3.get(0);
         } else {
            return null;
         }
      } catch (Throwable var4) {
         return null;
      }
   }

   private boolean a(EntityLivingBase var1, float var2, float var3) {
      double var4 = aHu.bki.gW - var1.gW;
      double var6 = aHu.bki.gY - var1.gY;
      double var8 = aHu.bki.gX + (double)aHu.bki.getEyeHeight() - (var1.gX + (double)var1.getEyeHeight());
      double var10 = Math.sqrt(var4 * var4 + var6 * var6);
      float var12 = (float)(Math.toDegrees(Math.atan2(var6, var4)) - 90.0);
      float var13 = (float)(-Math.toDegrees(Math.atan2(var8, var10)));
      float var14 = Math.abs(net.minecraft.util.bt.bN(var1.pn - var12));
      float var15 = Math.abs(net.minecraft.util.bt.bN(var1.po - var13));
      return var14 <= var2 && var15 <= var3;
   }
}
