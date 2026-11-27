package hackclient.rise;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.render.animations.name"},
   description = "module.render.animations.description",
   category = Category.RENDER
)
public final class AnimationsModule extends gj {
   private final BooleanModeValue anT = new BooleanModeValue("Block Animation", this)
      .add(new SubMode("None"))
      .add(new SubMode("1.7"))
      .add(new SubMode("1.7 Accurate"))
      .add(new SubMode("Sunny"))
      .add(new SubMode("Lucid"))
      .add(new SubMode("Astro"))
      .add(new SubMode("Smooth"))
      .add(new SubMode("Spin"))
      .add(new SubMode("Leaked"))
      .add(new SubMode("Old"))
      .add(new SubMode("Exhibition"))
      .add(new SubMode("Exhibition Old"))
      .add(new SubMode("Exhibition New"))
      .add(new SubMode("Swong"))
      .add(new SubMode("Stella"))
      .add(new SubMode("Flup"))
      .add(new SubMode("Noov"))
      .add(new SubMode("Komorebi"))
      .add(new SubMode("Rhys"))
      .add(new SubMode("Swing"))
      .add(new SubMode("?"))
      .add(new SubMode("Stab"))
      .add(new SubMode("Beta"))
      .add(new SubMode("Dortware"))
      .add(new SubMode("Avatar"))
      .add(new SubMode("Tap"))
      .add(new SubMode("XIV"))
      .cr("None");
   public final BooleanModeValue anU = new BooleanModeValue("Swing Animation", this)
      .add(new SubMode("None"))
      .add(new SubMode("Punch"))
      .add(new SubMode("Shove"))
      .add(new SubMode("Smooth"))
      .add(new SubMode("1.9+"))
      .cr("None");
   private final BooleanValue anV = new BooleanValue("Update Position Only When Blocking", this, true);
   public final NumberValue anW = new NumberValue("Swing Speed", this, 1, -200, 50, 1);
   private final NumberValue anX = new NumberValue("X", this, 0.0F, -2.0F, 2.0F, 0.05F);
   private final NumberValue anY = new NumberValue("Y", this, 0.0F, -2.0F, 2.0F, 0.05F);
   private final NumberValue anZ = new NumberValue("Z", this, 0.0F, -2.0F, 2.0F, 0.05F);
   private final NumberValue aoa = new NumberValue("Scale", this, 1, 0.1, 2, 0.1);
   private final BooleanValue aob = new BooleanValue("Always Show", this, false);
   @EventLink
   public final dk<Event_fx> aoc = var1 -> {
      if (!(var1.dI().bP() instanceof net.minecraft.item.bo)) {
         if (!this.anV.xq()) {
            GlStateManager.j(this.anX.xq().floatValue(), this.anY.xq().floatValue(), this.anZ.xq().floatValue());
         }

         double var2 = 0.0;
         Number var4 = this.aoa.xq();
         double var5 = var4.doubleValue();
         net.minecraft.item.a var7 = var1.dF();
         ItemRenderer var8 = aHu.Ct();
         float var9 = this.aob.xq() && var1.dc() ? 0.0F : var1.dG();
         float var10 = var1.dH();
         float var11 = net.minecraft.util.bt.bx(net.minecraft.util.bt.bK(var10) * (float)abs.aKp);
         if (var1.dc() && var7 == net.minecraft.item.a.cXP) {
            if (this.anV.xq()) {
               GlStateManager.j(this.anX.xq().floatValue(), this.anY.xq().floatValue(), this.anZ.xq().floatValue());
            }

            label301: {
               label300: {
                  label299: {
                     label298: {
                        label297: {
                           label296: {
                              label295: {
                                 label294: {
                                    label293: {
                                       label292: {
                                          label291: {
                                             label290: {
                                                label289: {
                                                   label288: {
                                                      label287: {
                                                         label286: {
                                                            label285: {
                                                               label284: {
                                                                  label283: {
                                                                     label282: {
                                                                        label281: {
                                                                           label280: {
                                                                              label279: {
                                                                                 label278: {
                                                                                    label277: {
                                                                                       label319: {
                                                                                          String var23 = this.anT.xq().getName();
                                                                                          byte var28 = -1;
                                                                                          label275:
                                                                                          switch (var23.hashCode()) {
                                                                                             case -2022880414:
                                                                                                if (!var23.equals("Leaked")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 13;
                                                                                                break label288;
                                                                                             case -1814666802:
                                                                                                if (!var23.equals("Smooth")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 10;
                                                                                                break label291;
                                                                                             case -1808503203:
                                                                                                if (!var23.equals("Stella")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 19;
                                                                                                break label282;
                                                                                             case -1135075377:
                                                                                                if (!var23.equals("Exhibition New")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 17;
                                                                                                break label284;
                                                                                             case -1135074218:
                                                                                                if (!var23.equals("Exhibition Old")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 16;
                                                                                                break label285;
                                                                                             case -1019669830:
                                                                                                if (!var23.equals("1.7 Accurate")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 2;
                                                                                                break label298;
                                                                                             case -352259601:
                                                                                                if (!var23.equals("Exhibition")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 15;
                                                                                                break label286;
                                                                                             case 63:
                                                                                                if (!var23.equals("?")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 25;
                                                                                                break label319;
                                                                                             case 48570:
                                                                                                if (!var23.equals("1.7")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                boolean var46 = true;
                                                                                                break label299;
                                                                                             case 79367:
                                                                                                if (!var23.equals("Old")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 14;
                                                                                                break label287;
                                                                                             case 83843:
                                                                                                if (!var23.equals("Tap")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 6;
                                                                                                break label294;
                                                                                             case 86917:
                                                                                                if (!var23.equals("XIV")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 8;
                                                                                                break label293;
                                                                                             case 2066960:
                                                                                                if (!var23.equals("Beta")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 7;
                                                                                                break;
                                                                                             case 2192897:
                                                                                                if (!var23.equals("Flup")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 20;
                                                                                                break label281;
                                                                                             case 2433880:
                                                                                                if (!var23.equals("None")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                boolean var40 = false;
                                                                                                break label300;
                                                                                             case 2433928:
                                                                                                if (!var23.equals("Noov")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 21;
                                                                                                break label280;
                                                                                             case 2546672:
                                                                                                if (!var23.equals("Rhys")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 23;
                                                                                                break label278;
                                                                                             case 2583650:
                                                                                                if (!var23.equals("Spin")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 12;
                                                                                                break label289;
                                                                                             case 2587234:
                                                                                                if (!var23.equals("Stab")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 11;
                                                                                                break label290;
                                                                                             case 63569951:
                                                                                                if (!var23.equals("Astro")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 5;
                                                                                                break label295;
                                                                                             case 73771637:
                                                                                                if (!var23.equals("Lucid")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 4;
                                                                                                break label296;
                                                                                             case 80247031:
                                                                                                if (!var23.equals("Sunny")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 3;
                                                                                                break label297;
                                                                                             case 80301790:
                                                                                                if (!var23.equals("Swing")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 24;
                                                                                                break label277;
                                                                                             case 80307556:
                                                                                                if (!var23.equals("Swong")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 18;
                                                                                                break label283;
                                                                                             case 522034400:
                                                                                                if (!var23.equals("Komorebi")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 22;
                                                                                                break label279;
                                                                                             case 1355172906:
                                                                                                if (!var23.equals("Dortware")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 26;
                                                                                             default:
                                                                                                switch (var28) {
                                                                                                   case 0:
                                                                                                      break label300;
                                                                                                   case 1:
                                                                                                      break label299;
                                                                                                   case 2:
                                                                                                      break label298;
                                                                                                   case 3:
                                                                                                      break label297;
                                                                                                   case 4:
                                                                                                      break label296;
                                                                                                   case 5:
                                                                                                      break label295;
                                                                                                   case 6:
                                                                                                      break label294;
                                                                                                   case 7:
                                                                                                      break label275;
                                                                                                   case 8:
                                                                                                      break label293;
                                                                                                   case 9:
                                                                                                      break label292;
                                                                                                   case 10:
                                                                                                      break label291;
                                                                                                   case 11:
                                                                                                      break label290;
                                                                                                   case 12:
                                                                                                      break label289;
                                                                                                   case 13:
                                                                                                      break label288;
                                                                                                   case 14:
                                                                                                      break label287;
                                                                                                   case 15:
                                                                                                      break label286;
                                                                                                   case 16:
                                                                                                      break label285;
                                                                                                   case 17:
                                                                                                      break label284;
                                                                                                   case 18:
                                                                                                      break label283;
                                                                                                   case 19:
                                                                                                      break label282;
                                                                                                   case 20:
                                                                                                      break label281;
                                                                                                   case 21:
                                                                                                      break label280;
                                                                                                   case 22:
                                                                                                      break label279;
                                                                                                   case 23:
                                                                                                      break label278;
                                                                                                   case 24:
                                                                                                      break label277;
                                                                                                   case 25:
                                                                                                      break label319;
                                                                                                   case 26:
                                                                                                      float var20 = net.minecraft.util.bt.bx(
                                                                                                         (float)((double)(var10 * var10) * Math.PI - 3.0)
                                                                                                      );
                                                                                                      float var21 = net.minecraft.util.bt.bx(
                                                                                                         (float)(
                                                                                                            (double)net.minecraft.util.bt.bK(var10) * Math.PI
                                                                                                         )
                                                                                                      );
                                                                                                      var8.n(var9, 1.0F);
                                                                                                      GlStateManager.d(-var21 * 10.0F, 0.0F, 15.0F, 200.0F);
                                                                                                      GlStateManager.d(
                                                                                                         -var21 * 10.0F, 300.0F, var21 / 2.0F, 1.0F
                                                                                                      );
                                                                                                      var8.KX();
                                                                                                      GL11.glTranslated(2.4, 0.3, 0.5);
                                                                                                      GL11.glTranslatef(-2.1F, -0.2F, 0.1F);
                                                                                                      GlStateManager.d(var20 * 13.0F, -10.0F, -1.4F, -10.0F);
                                                                                                   default:
                                                                                                      break label301;
                                                                                                }
                                                                                             case 1972874617:
                                                                                                if (!var23.equals("Avatar")) {
                                                                                                   break label301;
                                                                                                }

                                                                                                var28 = 9;
                                                                                                break label292;
                                                                                          }

                                                                                          GL11.glTranslatef(0.0F, 0.3F, 0.0F);
                                                                                          float var15 = net.minecraft.util.bt.bx(
                                                                                             var10 * var10 * (float) Math.PI
                                                                                          );
                                                                                          var8.n(var8.bPF * 0.5F, 0.0F);
                                                                                          GlStateManager.D(var5, var5, var5);
                                                                                          GlStateManager.d(-var15 * 55.0F / 2.0F, -8.0F, -0.0F, 9.0F);
                                                                                          GlStateManager.d(-var15 * 45.0F, 1.0F, var15 / 2.0F, -0.0F);
                                                                                          var8.KX();
                                                                                          GL11.glTranslated(1.2, 0.3, 0.5);
                                                                                          GL11.glTranslatef(-1.0F, aHu.bki.isSneaking() ? -0.1F : -0.2F, 0.2F);
                                                                                          break label301;
                                                                                       }

                                                                                       var8.n(var9, var10);
                                                                                       GlStateManager.D(var5, var5, var5);
                                                                                       GL11.glTranslatef(-0.35F, 0.1F, 0.0F);
                                                                                       GL11.glTranslatef(-0.05F, -0.1F, 0.1F);
                                                                                       var8.KX();
                                                                                       break label301;
                                                                                    }

                                                                                    var8.n(var9, var10);
                                                                                    GlStateManager.D(var5, var5, var5);
                                                                                    var8.KX();
                                                                                    GlStateManager.j(-0.3F, -0.1F, -0.0F);
                                                                                    break label301;
                                                                                 }

                                                                                 GlStateManager.j(0.41F, -0.25F, -0.5555557F);
                                                                                 GlStateManager.j(0.0F, 0.0F, 0.0F);
                                                                                 GlStateManager.d(35.0F, 0.0F, 1.5F, 0.0F);
                                                                                 float var56 = net.minecraft.util.bt.bx(var10 * var10 / 64.0F * (float)abs.aKp);
                                                                                 GlStateManager.d(var56 * -5.0F, 0.0F, 0.0F, 0.0F);
                                                                                 GlStateManager.d(var11 * -12.0F, 0.0F, 0.0F, 1.0F);
                                                                                 GlStateManager.d(var11 * -65.0F, 1.0F, 0.0F, 0.0F);
                                                                                 GlStateManager.D(var5, var5, var5);
                                                                                 var8.KX();
                                                                                 break label301;
                                                                              }

                                                                              var8.n(-0.25F, 1.0F + var11 / 10.0F);
                                                                              GlStateManager.D(var5, var5, var5);
                                                                              GL11.glRotated((double)(-var11 * 25.0F), 1.0, 0.0, 0.0);
                                                                              var8.KX();
                                                                              break label301;
                                                                           }

                                                                           var8.n(var9 / 1.5F, 0.0F);
                                                                           GlStateManager.D(var5, var5, var5);
                                                                           var8.KX();
                                                                           GlStateManager.j(-0.05F, 0.3F, 0.3F);
                                                                           GlStateManager.d(-var11 * 140.0F, 8.0F, 0.0F, 8.0F);
                                                                           GlStateManager.d(var11 * abs.aKq, 8.0F, 0.0F, 8.0F);
                                                                           break label301;
                                                                        }

                                                                        GlStateManager.j(0.0F, 0.1F, -0.05F);
                                                                        var8.n(var9, 0.0F);
                                                                        GlStateManager.D(var5, var5, var5);
                                                                        var8.KX();
                                                                        GlStateManager.j(-0.05F, 0.2F, 0.0F);
                                                                        GlStateManager.d(-var11 * 70.0F / 2.0F, -8.0F, -0.0F, 9.0F);
                                                                        GlStateManager.d(-var11 * 70.0F, 1.0F, -0.4F, -0.0F);
                                                                        break label301;
                                                                     }

                                                                     var8.n(var9, var10);
                                                                     GlStateManager.D(var5, var5, var5);
                                                                     GlStateManager.j(-0.5F, 0.4F, -0.2F);
                                                                     GlStateManager.d(30.0F, 0.0F, 1.0F, 0.0F);
                                                                     GlStateManager.d(-70.0F, 1.0F, 0.0F, 0.0F);
                                                                     GlStateManager.d(40.0F, 0.0F, 1.0F, 0.0F);
                                                                     break label301;
                                                                  }

                                                                  GlStateManager.j(0.0F, 0.1F, -0.05F);
                                                                  var8.n(var9 / 2.0F, var10);
                                                                  GlStateManager.D(var5, var5, var5);
                                                                  GlStateManager.d(var11 * 30.0F, -var11, -0.0F, 9.0F);
                                                                  GlStateManager.d(var11 * 40.0F, 1.0F, -var11, -0.0F);
                                                                  var8.KX();
                                                                  break label301;
                                                               }

                                                               GlStateManager.j(0.0F, -0.04F, -0.01F);
                                                               var8.n(var9 / 2.0F, 0.0F);
                                                               GlStateManager.D(var5, var5, var5);
                                                               GlStateManager.j(0.0F, 0.3F, -0.0F);
                                                               GlStateManager.d(-var11 * 30.0F, 1.0F, 0.0F, 2.0F);
                                                               GlStateManager.d(-var11 * 44.0F, 1.5F, var11 / 1.2F, 0.0F);
                                                               var8.KX();
                                                               break label301;
                                                            }

                                                            GlStateManager.j(0.0F, -0.05F, 0.0F);
                                                            GlStateManager.j(-0.04F, 0.13F, 0.0F);
                                                            var8.n(var9 / 2.5F, 0.0F);
                                                            GlStateManager.D(var5, var5, var5);
                                                            GlStateManager.d(-var11 * 40.0F / 2.0F, var11 / 2.0F, 1.0F, 4.0F);
                                                            GlStateManager.d(-var11 * 30.0F, 1.0F, var11 / 3.0F, -0.0F);
                                                            var8.KX();
                                                            break label301;
                                                         }

                                                         GlStateManager.j(0.0F, -0.05F, -0.0F);
                                                         var8.n(var9 / 2.0F, 0.0F);
                                                         GlStateManager.D(var5, var5, var5);
                                                         GlStateManager.j(0.0F, 0.3F, -0.0F);
                                                         GlStateManager.d(-var11 * 31.0F, 1.0F, 0.0F, 2.0F);
                                                         GlStateManager.d(-var11 * 33.0F, 1.5F, var11 / 1.1F, 0.0F);
                                                         var8.KX();
                                                         break label301;
                                                      }

                                                      GlStateManager.j(0.0F, 0.1F, 0.0F);
                                                      var8.n(var9 / 2.0F - 0.2F, var10);
                                                      GlStateManager.D(var5, var5, var5);
                                                      var8.KX();
                                                      break label301;
                                                   }

                                                   GlStateManager.j(0.0F, -0.03F, -0.13F);
                                                   var8.n(var9 / 3.0F, 0.0F);
                                                   GlStateManager.D(var5, var5, var5);
                                                   GlStateManager.j(0.0F, 0.1F, 0.0F);
                                                   var8.KX();
                                                   GlStateManager.d(var11 * 20.0F / 2.0F, 0.0F, 1.0F, 1.5F);
                                                   GlStateManager.d(-var11 * 200.0F / 4.0F, 1.0F, 0.9F, 0.0F);
                                                   break label301;
                                                }

                                                var8.n(var9, 0.0F);
                                                GlStateManager.D(var5, var5, var5);
                                                GlStateManager.j(0.0F, 0.2F, -1.0F);
                                                GlStateManager.d(-59.0F, -1.0F, 0.0F, 3.0F);
                                                GlStateManager.d((float)(-(System.currentTimeMillis() / 2L % 360L)), 1.0F, 0.0F, 0.0F);
                                                GlStateManager.d(60.0F, 0.0F, 1.0F, 0.0F);
                                                break label301;
                                             }

                                             float var55 = net.minecraft.util.bt.bx(net.minecraft.util.bt.bK(var10) * (float)abs.aKp);
                                             GlStateManager.E(0.6F, 0.3F, -0.6F + (double)(-var55) * 0.7);
                                             GlStateManager.d(6090.0F, 0.0F, 0.0F, 0.1F);
                                             GlStateManager.d(6085.0F, 0.0F, 0.1F, 0.0F);
                                             GlStateManager.d(6110.0F, 0.1F, 0.0F, 0.0F);
                                             var8.n(0.0F, 0.0F);
                                             GlStateManager.D(var5, var5, var5);
                                             var8.KX();
                                             break label301;
                                          }

                                          var8.n(var9, 0.0F);
                                          GlStateManager.D(var5, var5, var5);
                                          float var57 = -var11 * 2.0F;
                                          GlStateManager.j(0.0F, var57 / 10.0F + 0.1F, 0.0F);
                                          GlStateManager.d(var57 * 10.0F, 0.0F, 1.0F, 0.0F);
                                          GlStateManager.d(250.0F, 0.2F, 1.0F, -0.6F);
                                          GlStateManager.d(-10.0F, 1.0F, 0.5F, 1.0F);
                                          GlStateManager.d(-var57 * 20.0F, 1.0F, 0.5F, 1.0F);
                                          break label301;
                                       }

                                       GlStateManager.j(0.56F, -0.52F, -0.71999997F);
                                       GlStateManager.d(45.0F, 0.0F, 1.0F, 0.0F);
                                       float var18 = net.minecraft.util.bt.bx(var10 * var10 * (float) Math.PI);
                                       float var19 = net.minecraft.util.bt.bx(net.minecraft.util.bt.bK(var10) * (float) Math.PI);
                                       GlStateManager.d(var18 * -20.0F, 0.0F, 1.0F, 0.0F);
                                       GlStateManager.d(var19 * -20.0F, 0.0F, 0.0F, 1.0F);
                                       GlStateManager.d(var19 * -40.0F, 1.0F, 0.0F, 0.0F);
                                       var8.n(-0.1F, -0.1F);
                                       GlStateManager.i(0.4F, 0.4F, 0.4F);
                                       GlStateManager.D(var5, var5, var5);
                                       var8.KX();
                                       break label301;
                                    }

                                    GL11.glTranslatef(0.0F, 0.0F, 0.0F);
                                    var8.n(var9, var10);
                                    GlStateManager.D(var5, var5, var5);
                                    var8.KX();
                                    float var16 = net.minecraft.util.bt.bx(var10 * var10 * (float) Math.PI);
                                    float var17 = net.minecraft.util.bt.bx(net.minecraft.util.bt.bK(var10) * (float) Math.PI);
                                    GlStateManager.d(-var16 * 20.0F, 0.0F, 1.0F, 0.0F);
                                    GlStateManager.d(-var17 * 20.0F, 0.0F, 0.0F, 1.0F);
                                    GlStateManager.d(-var17 * 80.0F, 1.0F, 0.0F, 0.0F);
                                    break label301;
                                 }

                                 GL11.glTranslatef(0.0F, 0.3F, 0.0F);
                                 float var14 = var10 * 0.8F - var10 * var10 * 0.8F;
                                 GlStateManager.D(var5, var5, var5);
                                 GlStateManager.j(0.56F, -0.52F, -0.71999997F);
                                 GlStateManager.d(45.0F, 0.0F, 1.0F, 0.0F);
                                 GlStateManager.d(var14 * -90.0F, 0.0F, 1.0F, 0.0F);
                                 GlStateManager.i(0.37F, 0.37F, 0.37F);
                                 var8.KX();
                                 break label301;
                              }

                              GlStateManager.j(0.0F, 0.03F, -0.05F);
                              var8.n(var9 / 2.0F, var10);
                              GlStateManager.D(var5, var5, var5);
                              GlStateManager.d(var11 * 30.0F / 2.0F, -var11, -0.0F, 9.0F);
                              GlStateManager.d(var11 * 40.0F, 1.0F, -var11 / 2.0F, -0.0F);
                              var8.KX();
                              break label301;
                           }

                           var8.n(var9 - 0.1F, var10);
                           GlStateManager.D(var5, var5, var5);
                           var8.KX();
                           break label301;
                        }

                        var2 = var5 * 0.99;
                        GlStateManager.j(0.05F, -0.05F, -0.12F);
                        var8.n(var9 + 0.15F, var10);
                        GlStateManager.D(var2, var2, var2);
                        var8.KX();
                        GlStateManager.j(-0.5F, 0.2F, 0.0F);
                        break label301;
                     }

                     var8.n(var9, var10);
                     GlStateManager.D(var5, var5, var5);
                     var8.KX();
                     var8.KY();
                     break label301;
                  }

                  var8.n(var9, var10);
                  GlStateManager.D(var5, var5, var5);
                  var8.KX();
                  break label301;
               }

               var8.n(var9, 0.0F);
               GlStateManager.D(var5, var5, var5);
               var8.KX();
            }

            var1.cF();
         } else if (!var1.dc()) {
            label163: {
               label162: {
                  label161: {
                     label160: {
                        String var12 = this.anU.xq().getName();
                        byte var13 = -1;
                        label159:
                        switch (var12.hashCode()) {
                           case -1814666802:
                              if (!var12.equals("Smooth")) {
                                 break label163;
                              }

                              var13 = 4;
                           default:
                              switch (var13) {
                                 case 0:
                                    break label159;
                                 case 1:
                                    break label160;
                                 case 2:
                                    break label161;
                                 case 3:
                                    break label162;
                                 case 4:
                                    var8.n(var9, var10);
                                    var8.ax(var9);
                                    if (!this.anV.xq()) {
                                       GlStateManager.D(var5, var5, var5);
                                    }
                                 default:
                                    break label163;
                              }
                           case 1505775:
                              if (!var12.equals("1.9+")) {
                                 break label163;
                              }

                              var13 = 2;
                              break label161;
                           case 2433880:
                              if (!var12.equals("None")) {
                                 break label163;
                              }

                              boolean var26 = false;
                              break;
                           case 77476110:
                              if (!var12.equals("Punch")) {
                                 break label163;
                              }

                              boolean var25 = true;
                              break label160;
                           case 79860937:
                              if (!var12.equals("Shove")) {
                                 break label163;
                              }

                              var13 = 3;
                              break label162;
                        }

                        var8.ax(var10);
                        var8.n(var9, var10);
                        if (!this.anV.xq()) {
                           GlStateManager.D(var5, var5, var5);
                        }
                        break label163;
                     }

                     var8.n(var9, var10);
                     var8.ax(var10);
                     if (!this.anV.xq()) {
                        GlStateManager.D(var5, var5, var5);
                     }
                     break label163;
                  }

                  var8.ax(var10);
                  var8.n(var9, var10);
                  if (!this.anV.xq()) {
                     GlStateManager.D(var5, var5, var5);
                  }
                  break label163;
               }

               var8.n(var9, var9);
               var8.ax(var10);
               if (!this.anV.xq()) {
                  GlStateManager.D(var5, var5, var5);
               }
            }

            var1.cF();
         }
      }
   };
   @EventLink
   public final dk<Event_ga> aod = var1 -> {
      int var2 = var1.dM();
      TerrainSpeedModule var3 = this.e(TerrainSpeedModule.class);
      if (var3.isEnabled() && "Bloxd".equals(var3.Fg.xq().getName())) {
         var2 = (int)((float)var2 * 1.5F);
      }

      var2 = (int)((float)var2 * (-this.anW.xq().floatValue() / 100.0F + 1.0F));
      var1.m(var2);
   };
}
