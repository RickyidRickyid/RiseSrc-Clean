package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;

public class Interface_ModernMode extends aks<InterfaceModule> {
   private final agm avP = gc.ku.a(36, ge.kH);
   private final agm avQ = gc.ku.a(20, ge.kI);
   private final agm avR = gc.ku.a(18, ge.kH);
   private final agm avS = gc.ku.a(18, ge.kI);
   agm kA = gc.ku.a(18, ge.kI);
   private final rip.vantage.commons.util.time.a avT = new rip.vantage.commons.util.time.a();
   private final BooleanModeValue avU = new zr(this, "ArrayList Color Mode", this);
   private final BooleanModeValue avV = new zs(this, "ArrayList Font", this);
   private final StringValue avW = new StringValue("Custom Installed Font", this, "Arial", () -> !this.avV.xq().getName().equals("Custom"));
   private final BooleanModeValue avX = new zt(this, "Shader Effect", this);
   private final BooleanValue avY = new BooleanValue("Drop Shadow", this, true);
   private final BooleanValue avZ = new BooleanValue("Sidebar", this, true);
   private final BooleanValue awa = new BooleanValue("Particles on Kill", this, true);
   private final BooleanModeValue awb = new zu(this, "BackGround", this);
   private final StringValue awc = new StringValue("Custom Client Name", this, "");
   private boolean awd;
   private boolean awe;
   private boolean awf;
   private String awg;
   private float awh;
   private float awi;
   private Color awj = new Color(0);
   private final rip.vantage.commons.util.time.a awk = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<ft> awl = var1x -> {
      if (aHu != null && !aHu.aLB.bNq && aHu.bkd != null && aHu.bki != null) {
         boolean var2x = this.kA == gc.kv.dO();
         this.xk().n(this.kA.tZ() + (float)(var2x ? 2 : 0));
         this.xk().a(this.kA);
         this.xk().o(10.0F);
         float var3 = (float)var1x.dz().getScaledWidth();
         float var4 = (float)var1x.dz().getScaledHeight() - this.kA.tZ() - 1.0F;
         double var5 = var2x ? 3.5 : 2.0;
         if (this.awd || this.awe) {
            this.b(gh.kV)
               .c(
                  () -> {
                     for (zx var7 : this.xk().mx()) {
                        if (var7.awt != 0.0F) {
                           double var8x = var7.oc().getX();
                           double var10x = var7.oc().getY();
                           Color var12x = var7.oh();
                           if (this.awf) {
                              if (!var2x) {
                                 RenderUtil.d(
                                    var8x - var5,
                                    var10x - 3.0,
                                    (double)(var7.awv + var7.aww + 3.0F) + var5,
                                    (double)this.xk().arD,
                                    this.awd ? ajd.d(var12x, 255) : this.sj().so()
                                 );
                              } else {
                                 RenderUtil.d(
                                    var8x - var5 + 0.5,
                                    var10x - 3.0,
                                    (double)(var7.awv + var7.aww + 3.0F) + var5,
                                    (double)this.xk().arD,
                                    this.awd ? ajd.d(var12x, 255) : this.sj().so()
                                 );
                              }
                           } else if (this.awd) {
                              this.a(var7, var8x + 0.5, var10x, var12x.getRGB());
                           } else if (this.awe) {
                              this.kA.a(var7.getDisplayName(), var8x, var10x, Color.BLACK.getRGB());
                              if (var7.ol()) {
                                 this.kA.a(var7.ok(), var8x + (double)var7.of() + 3.0, var10x, Color.BLACK.getRGB());
                              }
                           }

                           if (this.avZ.xq()) {
                              RenderUtil.c(var8x + (double)var7.of() + (double)var7.og() + 2.0, var10x - 1.5, 2.0, 9.0, 1.0, var12x);
                           }
                        }
                     }

                     if (this.avV.xq().getName().equals("Minecraft")) {
                        float var28x = 16.0F / (float)RiseFontRenderer.aLi;
                        GlStateManager.KH();
                        GlStateManager.i(var28x, var28x, var28x);
                        aHu.fontRendererObj.b(a.b, (double)(6.0F / var28x), (double)(6.0F / var28x), this.sj().sk().getRGB());
                        GlStateManager.KI();
                     } else {
                        ajd.a(this.avP, a.b, 6.0, 6.0, true);
                        this.avR.b("", 39.0, 6.0, ajd.d(Color.WHITE, 170).getRGB());
                     }

                     if (!this.awc.xq().isEmpty()) {
                        this.avR.a(this.awc.xq(), (double)(6 + this.avP.bQ(a.b) + 2), 6.0, this.sj().sl().getRGB());
                     }

                     agm var29x = gc.ku.a(18, ge.kH);
                     agm var30x = gc.ku.a(18, ge.kJ);
                     String var31x = "6.9.95";
                     String var9x = rip.vantage.network.core.a.aLC().bX();
                     String var32x = "User:";
                     float var11x = (float)var29x.bQ("Version:      ");
                     float var33x = (float)var30x.bQ(var31x);
                     float var13x = (float)this.avQ.bQ(var32x);
                     float var14x = (float)this.avQ.bQ(var9x);
                     float var15x = var3 - (var11x + var33x + var13x + var14x) - 6.0F;
                     this.avS.b("Version:      ", (double)var15x, (double)var4, -3355444);
                     var30x.b(var31x, (double)(var15x + var11x), (double)var4, -3355444);
                     float var16x = var15x + var11x + var33x + 5.0F;
                     this.avS.b(var32x, (double)var16x, (double)var4, -3355444);
                     this.avR.b(var9x, (double)(var16x + var13x), (double)var4, -3355444);
                     this.avS.b("XYZ:", 5.0, (double)var4, -3355444);
                     this.avR.b(this.awg, (double)(5.0F + this.awi), (double)var4, -3355444);
                     gc.ku.a(16, ge.kH);
                     agm var18 = gc.ku.a(16, ge.kJ);
                     var var19x = aHu.bki.Wx();
                     if (!var19x.isEmpty()) {
                        agm var20x = this.avS;
                        var var21x = new ArrayList<String[]>();

                        for (net.minecraft.potion.d var23 : var19x) {
                           if (var23.getDuration() <= 24000) {
                              String var24x = this.S(var23.ajR() + 1);
                              String var25x = I18n.b(var23.ajV()) + " " + var24x;
                              String var26x = net.minecraft.potion.a.f(var23);
                              var21x.add(new String[]{var25x, var26x});
                           }
                        }

                        var21x.sort(
                           (var1xxx, var2xxx) -> Float.compare(
                                 (float)(var18.bQ(var2xxx[0]) + var18.bQ(" " + var2xxx[1])), (float)(var18.bQ(var1xxx[0]) + var18.bQ(" " + var1xxx[1]))
                              )
                        );

                        for (int var34x = 0; var34x < var21x.size(); var34x++) {
                           String var35x = ((String[])var21x.get(var34x))[0];
                           String var36x = ((String[])var21x.get(var34x))[1];
                           float var37x = (float)(var18.bQ(var35x) + var20x.bQ(" " + var36x));
                           float var38x = var3 - var37x - 5.0F;
                           float var27x = var4 - (var20x.tZ() + 5.0F) * (float)(var34x + 1);
                           var18.b(var35x, (double)var38x, (double)var27x, -3355444);
                           var18.b(" " + var36x, (double)(var38x + (float)var18.bQ(var35x)), (double)var27x, -3355444);
                        }
                     }
                  }
               );
         }

         for (zx var8 : this.xk().mx()) {
            if (var8.awt != 0.0F) {
               double var9 = var8.oc().getX();
               double var11 = var8.oc().getY();
               Color var13 = var8.oh();
               if (this.awf) {
                  Consumer<Color> var14 = var9x -> {
                     if (!var2x) {
                        RenderUtil.d(var9 - var5, var11 - 3.0, (double)(var8.awv + var8.aww + 3.0F) + var5, (double)this.xk().arD, var9x);
                     } else {
                        RenderUtil.d(var9 - var5 + 0.5, var11 - 3.0, (double)(var8.awv + var8.aww + 3.0F) + var5, (double)this.xk().arD, var9x);
                     }
                  };
                  this.b(gh.kW).c(() -> var14.accept(Color.BLACK));
                  this.b(gh.kX, 1).c(() -> {
                     this.sj();
                     var14.accept(aef.su());
                  });
               }

               this.b(gh.kX, 1).c(() -> this.a(var8, var9, var11 - 0.5, var13.getRGB()));
               if (this.avZ.xq()) {
                  RenderUtil.c(var9 + (double)var8.of() + (double)var8.og() + 2.0, var11 - 1.5, 2.0, 9.0, 1.0, var13);
               }
            }
         }

         if (this.awg != null) {
            if (!this.avT.T(2000L)) {
               this.b(gh.kV).c(ch::cj);
            }

            String var32 = rip.vantage.network.core.a.aLC().bX();
            String var33 = "User:";
            String var34 = "6.9.95";
            agm var10 = gc.ku.a(18, ge.kH);
            agm var35 = gc.ku.a(18, ge.kJ);
            float var12 = (float)var10.bQ("Version:      ");
            float var36 = (float)var35.bQ(var34);
            float var37 = (float)this.avQ.bQ(var33);
            float var15 = (float)this.avQ.bQ(var32);
            float var16 = var3 - (var12 + var36 + var37 + var15) - 6.0F;
            this.avS.b("Version:      ", (double)var16, (double)var4, -3355444);
            var35.b(var34, (double)(var16 + var12), (double)var4, -3355444);
            float var17 = var16 + var12 + var36 + 5.0F;
            this.avS.b(var33, (double)var17, (double)var4, -3355444);
            this.avR.b(var32, (double)(var17 + var37), (double)var4, -3355444);
            this.awh = var37 + var15;
            this.avS.b("XYZ:", 5.0, (double)var4, -3355444);
            this.avR.b(this.awg, (double)(5.0F + this.awi), (double)var4, -3355444);
            gc.ku.a(16, ge.kH);
            agm var19 = gc.ku.a(16, ge.kJ);
            var var20 = aHu.bki.Wx();
            if (!var20.isEmpty()) {
               agm var21 = this.avS;
               var var22 = new ArrayList<String[]>();

               for (net.minecraft.potion.d var24 : var20) {
                  if (var24.getDuration() <= 24000) {
                     String var25 = this.S(var24.ajR() + 1);
                     String var26 = I18n.b(var24.ajV()) + " " + var25;
                     String var27 = net.minecraft.potion.a.f(var24);
                     var22.add(new String[]{var26, var27});
                  }
               }

               var22.sort(
                  (var1xx, var2xx) -> Float.compare(
                        (float)(var19.bQ(var2xx[0]) + var19.bQ(" " + var2xx[1])), (float)(var19.bQ(var1xx[0]) + var19.bQ(" " + var1xx[1]))
                     )
               );
               float var39 = 10.0F;
               float var40 = -3.7F;
               float var41 = 9.0F;

               for (int var42 = 0; var42 < var22.size(); var42++) {
                  String var43 = ((String[])var22.get(var42))[0];
                  String var28 = ((String[])var22.get(var42))[1];
                  net.minecraft.potion.d var29 = var20.stream().filter(var2xx -> {
                     String var3x = this.S(var2xx.ajR() + 1);
                     return I18n.b(var2xx.ajV()).equals(var43.replace(" " + var3x, ""));
                  }).findFirst().orElse(null);
                  if (var29 != null) {
                     float var30 = var3 - (float)var19.bQ(var43) - (float)var21.bQ(" " + var28) - var39 - var41 - 5.0F;
                     float var31 = var4 - (var21.tZ() + 5.0F) * (float)(var42 + 1);
                     this.a(var29.ajQ(), var30 + 4.0F, var31 + var40, 13.0F);
                     var19.b(var43, (double)(var30 + var39 + var41), (double)var31, -3355444);
                     var19.b(" " + var28, (double)(var30 + var39 + var41 + (float)var19.bQ(var43)), (double)var31, -3355444);
                  }
               }
            }

            if (this.avV.xq().getName().equals("Minecraft")) {
               float var38 = 16.0F / (float)RiseFontRenderer.aLi;
               GlStateManager.KH();
               GlStateManager.i(var38, var38, var38);
               aHu.fontRendererObj.b(a.b, (double)(6.0F / var38), (double)(6.0F / var38), this.sj().sk().getRGB());
               GlStateManager.KI();
            } else {
               ajd.a(this.avP, a.b, 6.0, 6.0, true);
               this.avR.b("", 39.0, 6.0, ajd.d(Color.WHITE, 170).getRGB());
            }

            this.avR.b("", 39.0, 6.0, ajd.d(Color.WHITE, 170).getRGB());
            if (!this.awc.xq().isEmpty()) {
               this.avR.a(this.awc.xq(), (double)(6 + this.avP.bQ(a.b) + 2), 6.0, this.sj().sl().getRGB());
            }

            if (this.awk.T(7500L)) {
               this.avT.aX();
               this.awk.aX();
            }
         }
      }
   };
   @EventLink
   public final dk<AttackEvent> awm = var1x -> {
      if (!this.avT.T(2000L) && this.awa.xq()) {
         for (int var2x = 0; var2x <= 10; var2x++) {
            ch.a(new aji(new Vector2f(0.0F, 0.0F), new Vector2f((float)Math.random(), (float)Math.random())));
         }
      }

      this.avT.aX();
   };
   @EventLink
   public final dk<Event_ff> awn = var1x -> {
      if (aHu.bki != null && aHu.BG().bIo) {
         try {
            if (this.avV.xq().getName().equals("Custom") && this.kA != gc.ky.o(18)) {
               this.kA = gc.ky.o(18);
            }
         } catch (Exception var2x) {
         }

         aQf.execute(() -> {
            label106: {
               label105: {
                  this.awd = this.avX.xq().getName().equals("Glow");
                  this.awe = this.avX.xq().getName().equals("Shadow");
                  this.awh = (float)(this.avQ.bQ("riseclient.com") + 2);
                  this.awg = (int)Math.floor(aHu.bki.gW) + ", " + (int)Math.floor(aHu.bki.gX) + ", " + (int)Math.floor(aHu.bki.gY);
                  this.awi = (float)(this.avR.bQ("XYZ:") + 2);
                  this.awj = this.sj().sk();
                  this.awf = this.awb.xq().getName().equals("Normal");
                  String var1xx = this.avV.xq().getName();
                  byte var2xx = -1;
                  switch (var1xx.hashCode()) {
                     case -1595926131:
                        if (!var1xx.equals("Minecraft")) {
                           break label106;
                        }

                        boolean var12 = true;
                        break label105;
                     case 1243966778:
                        if (!var1xx.equals("Apple UI")) {
                           break label106;
                        }

                        boolean var11 = false;
                        break;
                     case 2029746065:
                        if (!var1xx.equals("Custom")) {
                           break label106;
                        }

                        var2xx = 2;
                     default:
                        switch (var2xx) {
                           case 0:
                              break;
                           case 1:
                              break label105;
                           case 2:
                              String var5 = this.avW.xq();
                              if (Math.random() > 0.95) {
                                 var var6 = gc.dP().stream().filter(var1xxx -> am(var1xxx).toLowerCase().contains(am(var5).toLowerCase())).findFirst();
                                 if (var6.isPresent() && !gc.ky.getName().equals(var6.get())) {
                                    gc.ky.setName((String)var6.get());
                                    gc.ky.dQ().clear();
                                 }
                              }
                           default:
                              break label106;
                        }
                  }

                  agm var3 = gc.ku.a(18, ge.kI);
                  if (!this.kA.equals(var3)) {
                     this.kA = var3;
                  }
                  break label106;
               }

               agm var4 = gc.kv.dO();
               if (!this.kA.equals(var4)) {
                  this.kA = var4;
               }
            }

            for (zx var13 : this.xk().mx()) {
               if (var13.awt != 0.0F) {
                  String var14;
                  String var15;
                  Color var16;
                  label78: {
                     var13.z(!var13.getTag().isEmpty() && this.xk().arm.xq());
                     var14 = (this.xk().arn.xq() ? var13.oi().toLowerCase() : var13.oi()).replace(this.xk().mt().xq() ? " " : "", "");
                     var15 = (this.xk().arn.xq() ? var13.getTag().toLowerCase() : var13.getTag()).replace(this.xk().mt().xq() ? " " : "", "");
                     var16 = this.sj().sk();
                     String var17 = this.avU.xq().getName();
                     byte var7 = -1;
                     label77:
                     switch (var17.hashCode()) {
                        case 2181788:
                           if (!var17.equals("Fade")) {
                              break label78;
                           }

                           var7 = 1;
                        default:
                           switch (var7) {
                              case 0:
                                 break label77;
                              case 1:
                                 var16 = this.sj().k(new Vector2d(0.0, var13.oc().getY()));
                              default:
                                 break label78;
                           }
                        case 1805704165:
                           if (!var17.equals("Breathe")) {
                              break label78;
                           }

                           boolean var18 = false;
                     }

                     double var8 = this.sj().l(new Vector2d(0.0, 0.0));
                     var16 = ajd.a(var16, this.sj().sl(), var8);
                  }

                  var13.b(var16);
                  var13.t((float)this.kA.bQ(var14));
                  var13.u(var13.ol() ? (float)(this.kA.bQ(var15) + 3) : 0.0F);
                  var13.ap(var14);
                  var13.aq(var15);
               }
            }
         });
      }
   };

   public Interface_ModernMode(String var1, InterfaceModule var2) {
      super(var1, var2);
   }

   private String S(int var1) {
      if (var1 < 1) {
         return String.valueOf(var1);
      } else {
         if (var1 > 255) {
            var1 = 255;
         }

         StringBuilder var2 = new StringBuilder();
         int[] var3 = new int[]{100, 90, 50, 40, 10, 9, 5, 4, 1};

         String[] var4;
         for (var4 = new String[]{"C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"}; var1 >= 100; var1 -= 100) {
            var2.append("C");
         }

         for (int var5 = 0; var5 < var3.length; var5++) {
            while (var1 >= var3[var5]) {
               var2.append(var4[var5]);
               var1 -= var3[var5];
            }
         }

         return var2.toString();
      }
   }

   private void a(int var1, float var2, float var3, float var4) {
      net.minecraft.potion.a var5 = net.minecraft.potion.a.djJ[var1];
      if (var5 != null && var5.ajJ()) {
         ResourceLocation var6 = net.minecraft.client.gui.inventory.i.bzD;
         int var7 = var5.ajK();
         int var8 = var7 % 8 * 18;
         int var9 = 198 + var7 / 8 * 19;
         RenderUtil.a(var6, var2, var3, var8, var9, 18, 18, 256, 256, var4, var4);
      }
   }

   public static String am(String var0) {
      return var0.replaceAll("[^a-zA-Z]", "");
   }

   private void a(zx var1, double var2, double var4, int var6) {
      if (this.avY.xq()) {
         this.kA.b(var1.getDisplayName(), var2, var4, var6);
         if (var1.ol()) {
            this.kA.b(var1.ok(), var2 + (double)var1.of() + 3.0, var4, -3355444);
         }
      } else {
         this.kA.a(var1.getDisplayName(), var2, var4, var6);
         if (var1.ol()) {
            this.kA.a(var1.ok(), var2 + (double)var1.of() + 3.0, var4, -3355444);
         }
      }
   }
}
