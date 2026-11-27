package hackclient.rise;

import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.movement.targetstrafe.name"},
   description = "module.movement.targetstrafe.description",
   category = Category.MOVEMENT
)
public class TargetStrafeModule extends gj {
   private final NumberValue EO = new NumberValue("Range", this, 1, 0.2, 6, 0.1);
   private final BooleanValue EP = new BooleanValue("Hold Jump", this, true);
   private final BooleanValue EQ = new BooleanValue("Hold Jump Speed or Flight only", this, true, () -> !this.EP.xq());
   private final BooleanValue ER = new BooleanValue("Auto third person camera", this, false);
   private final BooleanValue ES = new BooleanValue("Circle", this, true);
   private final BooleanValue ET = new BooleanValue("Glow", this, false);
   private final NumberValue EU = new NumberValue("Dots", this, 1, 1, 20, 1);
   private final NumberValue EV = new NumberValue("Thickness", this, 1.5, 1, 10, 0.5);
   private final BooleanValue EW = new BooleanValue("Behind", this, false);
   private float gZ;
   private EntityLivingBase jF;
   private boolean cp;
   private boolean EX;
   private boolean dj;
   private boolean EY = false;
   @EventLink(
      cH = 1
   )
   public final dk<fh> EZ = var1 -> {
      this.EY = false;
      aHu.aLB.cln = 0;
   };
   @EventLink(
      cH = 1
   )
   public final dk<ft> Fa = var1 -> {
      if (this.jF == null) {
         if (aHu.aLB.cln == 1 && this.EY) {
            this.EY = false;
            aHu.aLB.cln = 0;
         }
      } else {
         if (this.ER.xq()) {
            aHu.aLB.cln = 1;
            this.EY = true;
         }
      }
   };
   @EventLink(
      cH = 3
   )
   public final dk<Event_ee> Fb = var1 -> {
      if (this.jF != null && this.dj) {
         var1.setYaw(this.gZ);
      }
   };
   @EventLink(
      cH = 3
   )
   public final dk<Event_ep> Fc = var1 -> {
      if (this.jF != null && this.dj) {
         var1.setYaw(this.gZ);
      }
   };
   @EventLink(
      cH = 3
   )
   public final dk<Event_ek> Fd = var1 -> {
      gj var2 = this.e(ScaffoldModule.class);
      KillAuraModule var3 = this.e(KillAuraModule.class);
      if (var2 != null && !var2.isEnabled() && var3 != null && var3.isEnabled()) {
         this.dj = true;
         gj var4 = this.e(SpeedModule.class);
         gj var5 = this.e(FlightModule.class);
         if ((!this.EP.xq() || aHu.aLB.ckO.RQ()) && (!this.EQ.xq() || var4 != null && var4.isEnabled() || var5 != null && var5.isEnabled())) {
            if (this.EP.xq() || var4 != null && var4.isEnabled() || var5 != null && var5.isEnabled()) {
               List var6 = bv.f(this.EO.xq().doubleValue() + 6.0);
               if (var6.isEmpty()) {
                  this.jF = null;
               } else {
                  if (this.ER.xq()) {
                     aHu.aLB.cln = 1;
                     this.EY = true;
                  }

                  this.jF = (EntityLivingBase)var6.get(0);
                  if (this.jF != null) {
                     boolean var7 = aHu.aLB.ckL.RQ();
                     boolean var8 = aHu.aLB.ckN.RQ();
                     if (var7 && !var8) {
                        this.cp = true;
                     } else if (var8 && !var7) {
                        this.cp = false;
                     }

                     if (this.EW.xq()) {
                        this.gZ = this.jF.pn + 180.0F;
                     } else {
                        this.gZ = ajj.z(this.jF).getX() + (float)(135 * (this.cp ? -1 : 1));
                     }

                     double var9 = this.EO.xq().doubleValue() + Math.random() / 100.0;
                     double var11 = (double)(-net.minecraft.util.bt.bx((float)Math.toRadians((double)this.gZ))) * var9 + this.jF.gW;
                     double var13 = (double)net.minecraft.util.bt.bB((float)Math.toRadians((double)this.gZ)) * var9 + this.jF.gY;
                     this.gZ = ajj.d(new Vector3d(var11, this.jF.gX, var13)).getX();
                     aHu.bki.pr = this.gZ;
                  }
               }
            } else {
               this.jF = null;
            }
         } else {
            this.jF = null;
         }
      } else {
         this.dj = false;
         this.jF = null;
      }
   };
   @EventLink(
      cH = 1
   )
   public final dk<Event_fu> Fe = var1 -> {
      if (this.ES.xq() && this.jF != null && this.dj) {
         this.j(var1.getPartialTicks());
      }
   };

   @Override
   public void onEnable() {
      this.EY = false;
   }

   private void j(float var1) {
      double var2 = ahq.m(this.jF.gW, this.jF.cvC, (double)var1) - aHu.Cr().bZe;
      double var4 = ahq.m(this.jF.gX, this.jF.cvD, (double)var1) - aHu.Cr().bZf;
      double var6 = ahq.m(this.jF.gY, this.jF.cvE, (double)var1) - aHu.Cr().bZg;
      GlStateManager.KH();
      GlStateManager.KA();
      GlStateManager.uk();
      GlStateManager.Kk();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.Kp();
      GL11.glPointSize(this.EV.xq().floatValue());
      GL11.glEnable(2832);
      GL11.glHint(3153, 4354);
      GL11.glBegin(0);
      ajd.d(this.sj().sn());
      double var8 = this.EO.xq().doubleValue();
      double var10 = Math.PI * 2;

      for (int var12 = 0; var12 < 360; var12 += this.EU.xq().intValue()) {
         double var13 = (double)var12 * var10 / 360.0;
         double var15 = var2 + Math.sin(var13) * var8;
         double var17 = var6 + Math.cos(var13) * var8;
         GL11.glVertex3d(var15, var4, var17);
      }

      GL11.glEnd();
      GL11.glDisable(2832);
      GlStateManager.Kq();
      GlStateManager.ul();
      GlStateManager.uf();
      GlStateManager.Kz();
      GlStateManager.KI();
      this.b(gh.kV).c(() -> {
         if (this.ET.xq()) {
            GlStateManager.KH();
            GlStateManager.KA();
            GlStateManager.uk();
            GlStateManager.Kk();
            GlStateManager.h(770, 771, 1, 0);
            GlStateManager.Kp();
            GL11.glPointSize(this.EV.xq().floatValue() + 2.0F);
            GL11.glEnable(2832);
            GL11.glHint(3153, 4354);
            GL11.glBegin(0);
            ajd.d(this.sj().sn());

            for (int var11 = 0; var11 < 360; var11 += this.EU.xq().intValue()) {
               double var12x = (double)var11 * var10 / 360.0;
               double var14 = var2 + Math.sin(var12x) * var8;
               double var16 = var6 + Math.cos(var12x) * var8;
               GL11.glVertex3d(var14, var4, var16);
            }

            GL11.glEnd();
            GL11.glDisable(2832);
            GlStateManager.Kq();
            GlStateManager.uf();
            GlStateManager.Kz();
            GlStateManager.KI();
         }
      });
   }
}
