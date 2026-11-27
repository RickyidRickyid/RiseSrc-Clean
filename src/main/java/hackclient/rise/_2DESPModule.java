package hackclient.rise;

import java.awt.Color;
import java.util.List;
import javax.vecmath.Vector4d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;

@gm(
   aliases = {"module.render.2desp.name"},
   description = "module.render.projectionesp.description",
   category = Category.RENDER
)
public class _2DESPModule extends gj {
   private final BooleanModeValue asw = new BooleanModeValue("Box", this)
      .add(new SubMode("Normal"))
      .add(new SubMode("CS"))
      .add(new SubMode("None"))
      .cr("Normal");
   private final BooleanModeValue asx = new BooleanModeValue("Health Bar Mode", this)
      .add(new SubMode("Health"))
      .add(new SubMode("Standard"))
      .add(new SubMode("Gradient"))
      .add(new SubMode("None"))
      .cr("Health");
   private final BooleanValue asy = new BooleanValue("Armor Bar", this, false);
   private final BooleanValue asz = new BooleanValue("Targets", this, false);
   private final BooleanValue asA = new BooleanValue("Player", this, true, () -> !this.asz.xq());
   private final BooleanValue asB = new BooleanValue("Invisibles", this, false, () -> !this.asz.xq());
   private final BooleanValue asC = new BooleanValue("Animals", this, false, () -> !this.asz.xq());
   private final BooleanValue asD = new BooleanValue("Mobs", this, false, () -> !this.asz.xq());
   private final BooleanValue asE = new BooleanValue("Player Teammates", this, true, () -> !this.asz.xq());
   private final BooleanValue asF = new BooleanValue("Glow", this, false);
   @EventLink
   public final dk<ft> asG = var1 -> {
      var var2 = bv.b(this.asA.xq(), this.asB.xq(), this.asC.xq(), this.asD.xq(), this.asE.xq(), true);
      if (aHu.aLB.cln != 0) {
         var2.add(aHu.bki);
      }

      for (EntityLivingBase var4 : var2) {
         if (aHu.Cr() != null && RenderUtil.y(var4) && !var4.cvw && !var4.isInvisible()) {
            Vector4d var5 = cj.e(var4);
            if (var5 != null) {
               double var6;
               double var8;
               double var10;
               double var12;
               double var14;
               double var16;
               Vector2d var18;
               label91: {
                  Color var20;
                  Color var21;
                  Color var22;
                  label90: {
                     var6 = var5.x;
                     var8 = var5.y;
                     var10 = var5.z;
                     var12 = var5.w;
                     var14 = var10 - var6;
                     var16 = var12 - var8;
                     var18 = new Vector2d(0.0, 0.0);
                     Vector2d var19 = new Vector2d(0.0, 500.0);
                     var20 = this.sj().k(var18);
                     var21 = this.sj().k(var19);
                     var22 = Color.BLACK;
                     String var23 = this.asw.xq().getName();
                     byte var24 = -1;
                     switch (var23.hashCode()) {
                        case -1955878649:
                           if (!var23.equals("Normal")) {
                              break label91;
                           }

                           boolean var35 = false;
                           break label90;
                        case 2160:
                           if (!var23.equals("CS")) {
                              break label91;
                           }

                           boolean var34 = true;
                           break;
                        case 2433880:
                           if (!var23.equals("None")) {
                              break label91;
                           }

                           var24 = 2;
                        default:
                           switch (var24) {
                              case 0:
                                 break label90;
                              case 1:
                                 break;
                              case 2:
                              default:
                                 break label91;
                           }
                     }

                     float var25 = (float)(var14 / 4.0);
                     float var26 = (float)(var16 / 4.0);
                     RenderUtil.d(var6 - 0.5, var8 + 1.0, 1.5, (double)var26, var22);
                     RenderUtil.d(var6 - 0.5, var12 - (double)var26 - 0.5, 1.5, (double)var26, var22);
                     RenderUtil.d(var6 - 0.5, var8 - 0.5, (double)(var25 + 1.0F), 1.5, var22);
                     RenderUtil.d(var10 - (double)var25 - 0.5, var8 - 0.5, (double)(var25 + 1.5F), 1.5, var22);
                     RenderUtil.d(var10 - 0.5, var8 + 1.0, 1.5, (double)var26, var22);
                     RenderUtil.d(var10 - 0.5, var12 - (double)var26 - 0.5, 1.5, (double)var26, var22);
                     RenderUtil.d(var6 - 0.5, var12 - 0.5, (double)(var25 + 1.0F), 1.5, var22);
                     RenderUtil.d(var10 - (double)var25 - 0.5, var12 - 0.5, (double)(var25 + 1.5F), 1.5, var22);
                     RenderUtil.d(var6, var8 + 0.5, 0.5, (double)var26, var21);
                     RenderUtil.d(var6, var12 - (double)var26, 0.5, (double)var26, var21);
                     RenderUtil.d(var6, var8, (double)var25, 0.5, var21);
                     RenderUtil.d(var10 - (double)var25, var8, (double)var25, 0.5, var21);
                     RenderUtil.d(var10, var8, 0.5, (double)(var26 + 0.5F), var21);
                     RenderUtil.d(var10, var12 - (double)var26, 0.5, (double)(var26 + 0.5F), var21);
                     RenderUtil.d(var6, var12, (double)var25, 0.5, var21);
                     RenderUtil.d(var10 - (double)var25, var12, (double)var25, 0.5, var21);
                     this.b(gh.kV).c(() -> {
                        GlStateManager.KH();
                        if (this.asF.xq()) {
                           RenderUtil.d(var6, var8 + 0.5, 0.5, (double)var26, var21);
                           RenderUtil.d(var6, var12 - (double)var26, 0.5, (double)var26, var21);
                           RenderUtil.d(var6, var8, (double)var25, 0.5, var21);
                           RenderUtil.d(var10 - (double)var25, var8, (double)var25, 0.5, var21);
                           RenderUtil.d(var10, var8, 0.5, (double)(var26 + 0.5F), var21);
                           RenderUtil.d(var10, var12 - (double)var26, 0.5, (double)(var26 + 0.5F), var21);
                           RenderUtil.d(var6, var12, (double)var25, 0.5, var21);
                           RenderUtil.d(var10 - (double)var25, var12, (double)var25, 0.5, var21);
                        }

                        GlStateManager.KI();
                     });
                     break label91;
                  }

                  RenderUtil.d(var6 - 0.5, var8 + 1.0, 1.5, var16 - 1.5, var22);
                  RenderUtil.d(var6 - 0.5, var8 - 0.5, var14 + 1.5, 1.5, var22);
                  RenderUtil.d(var10 - 0.5, var8 + 1.0, 1.5, var16, var22);
                  RenderUtil.d(var6 - 0.5, var12 - 0.5, var14, 1.5, var22);
                  RenderUtil.c(var6, var8 + 0.5, 0.5, var16 - 0.5, var20, var21);
                  RenderUtil.c(var6, var8, var14, 0.5, var20, var21);
                  RenderUtil.c(var10, var8, 0.5, var16, var20, var21);
                  RenderUtil.c(var6, var12, var14 + 0.5, 0.5, var20, var21);
                  this.b(gh.kV).c(() -> {
                     GlStateManager.KH();
                     if (this.asF.xq()) {
                        RenderUtil.c(var6, var8 + 0.5, 0.5, var16 - 0.5, var20, var21);
                        RenderUtil.c(var6, var8, var14, 0.5, var20, var21);
                        RenderUtil.c(var10, var8, 0.5, var16, var20, var21);
                        RenderUtil.c(var6, var12, var14 + 0.5, 0.5, var20, var21);
                     }

                     GlStateManager.KI();
                  });
               }

               if (var4 instanceof EntityLivingBase) {
                  HealthBypassModule var36 = this.e(HealthBypassModule.class);
                  float var37 = var36 != null && var36.isEnabled() ? HealthBypassModule.B(var4) : var4.getHealth();
                  label69:
                  if (!this.asx.xq().getName().equals("None")) {
                     double var28;
                     label67: {
                        Color var38 = new Color(0, 0, 0, 180);
                        RenderUtil.d(var6 - 2.5, var8 - 0.5, 1.5, var16 + 1.5, var38);
                        float var27 = net.minecraft.util.bt.I(var37 / var4.getMaxHealth(), 0.0F, 1.0F);
                        var28 = (var12 - var8 - 2.0) * (double)(1.0F - var27);
                        String var30 = this.asx.xq().getName();
                        byte var31 = -1;
                        label66:
                        switch (var30.hashCode()) {
                           case -2137395588:
                              if (!var30.equals("Health")) {
                                 break label69;
                              }

                              boolean var41 = false;
                              break label67;
                           case 154295120:
                              if (!var30.equals("Gradient")) {
                                 break label69;
                              }

                              var31 = 2;
                           default:
                              switch (var31) {
                                 case 0:
                                    break label67;
                                 case 1:
                                    break label66;
                                 case 2:
                                    Color var33 = new Color(ajd.a(this.sj().sk(), this.sj().sl(), (double)var27).getRGB());
                                    RenderUtil.a(var6 - 2.0, var8 + var28, 0.5, var12 - var8 - var28 + 0.5, var33, this.sj().sl());
                                    this.b(gh.kV).c(() -> {
                                       if (this.asF.xq()) {
                                          GlStateManager.KH();
                                          RenderUtil.a(var6 - 2.0, var8 + var28, 2.0, var12 - var8 - var28 + 0.5, var33, this.sj().sl());
                                          GlStateManager.KI();
                                       }
                                    });
                                 default:
                                    break label69;
                              }
                           case 1377272541:
                              if (!var30.equals("Standard")) {
                                 break label69;
                              }

                              boolean var40 = true;
                        }

                        RenderUtil.d(var6 - 2.0, var8 + var28, 0.5, var12 - var8 - var28 + 0.5, this.sj().k(var18));
                        this.b(gh.kV).c(() -> {
                           if (this.asF.xq()) {
                              GlStateManager.KH();
                              RenderUtil.d(var6 - 2.0, var8 + var28, 2.0, var12 - var8 - var28 + 0.5, this.sj().k(var18));
                              GlStateManager.KI();
                           }
                        });
                        break label69;
                     }

                     int var32 = Color.HSBtoRGB(var37 / var4.getMaxHealth() / 3.0F, 1.0F, 1.0F);
                     RenderUtil.d(var6 - 2.0, var8 + var28, 0.5, var12 - var8 - var28 + 0.5, new Color(var32));
                     this.b(gh.kV).c(() -> {
                        if (this.asF.xq()) {
                           GlStateManager.KH();
                           RenderUtil.d(var6 - 2.0, var8 + var28, 2.0, var12 - var8 - var28 + 0.5, new Color(var32));
                           GlStateManager.KI();
                        }
                     });
                  }

                  if (this.asy.xq()) {
                     float var39 = (float)var4.WC() / 20.0F;
                     if (var39 > 0.0F) {
                        RenderUtil.d(var6 - 0.5, var12 + 1.5, var10 - var6 + 1.5, 1.5, new Color(0, 0, 0, 180));
                        RenderUtil.c(
                           var6, var12 + 2.0, (var14 + 0.5) * (double)var39, 0.5, this.sj().sk(), ajd.a(this.sj().sk(), this.sj().sl(), (double)var39)
                        );
                        this.b(gh.kV)
                           .c(
                              () -> {
                                 if (this.asF.xq()) {
                                    GlStateManager.KH();
                                    RenderUtil.d(var6 - 0.5, var12 + 1.5, var10 - var6 + 1.5, 1.5, new Color(0, 0, 0, 180));
                                    RenderUtil.c(
                                       var6,
                                       var12 + 2.0,
                                       (var14 + 2.0) * (double)var39,
                                       0.5,
                                       this.sj().sk(),
                                       ajd.a(this.sj().sk(), this.sj().sl(), (double)var39)
                                    );
                                    GlStateManager.KI();
                                 }
                              }
                           );
                     }
                  }
               }
            }
         }
      }
   };
}
