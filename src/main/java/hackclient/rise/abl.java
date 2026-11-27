package hackclient.rise;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import org.lwjgl.input.Mouse;

public class abl implements aeh {
   private final Category aAH;
   private final List<abn> aAI;
   private boolean aAJ = false;
   private final afq aAK = new afq(afr.aJK, 300L);
   private final afq aAL = new afq(afr.aJz, 100L);
   private double x;
   private double y;
   private double aAM;
   private double aAN = 0.8;
   private static final double aAO = 22.0;
   private static final double aAP = 34.0;
   private static final double aAQ = 1.0;
   private static final double aAR = 18.0;
   private final Map<Value<?>, Boolean> aAS = new HashMap<>();
   private NumberValue aAT = null;
   private double aAU = 0.0;
   private double aAV = 0.0;

   public abl(Category var1, List<abn> var2) {
      this.aAH = var1;
      this.aAI = var2;
   }

   public void a(double var1, double var3, double var5, int var7, int var8, float var9, double var10) {
      this.aAM = var5;
      this.aAN = var10;
      double var12 = var1;
      double var14 = var3;
      if (this.aAT != null) {
         if (Mouse.isButtonDown(0)) {
            double var16 = (double)var7 - this.aAU;
            double var18 = this.aAT.xA().doubleValue() - this.aAT.xz().doubleValue();
            double var20 = var18 / (var5 * 0.8);
            double var22 = this.aAV + var16 * var20;
            var22 = Math.max(this.aAT.xz().doubleValue(), Math.min(this.aAT.xA().doubleValue(), var22));
            int var24 = this.aAT.xB().intValue();
            if (var24 == 0) {
               var22 = (double)Math.round(var22);
            } else {
               double var25 = Math.pow(10.0, (double)var24);
               var22 = (double)Math.round(var22 * var25) / var25;
            }

            this.aAT.n(Double.valueOf(var22));
         } else {
            this.aAT = null;
         }
      }

      double var66 = 0.0;
      if (this.aAJ) {
         for (abn var19 : this.aAI) {
            var66 += 34.0 * var10;
            var66 += 1.0 * var10;
            if (var19.pu()) {
               for (Value var21 : var19.dm().getAllValues()) {
                  if (this.d(var21)) {
                     var66 += 18.0 * var10;
                     if (var21 instanceof BooleanModeValue && this.aAS.getOrDefault(var21, false)) {
                        BooleanModeValue var74 = (BooleanModeValue)var21;
                        var66 += (double)var74.xH().size() * 18.0 * var10;
                     }
                  }
               }

               var66 += 1.0 * var10;
            }
         }

         var66 += 4.0 * var10;
      }

      this.aAK.S(this.aAJ ? var66 : 0.0);
      double var69 = this.aAK.tp();
      double var71 = 22.0 + var69;
      double var75 = 22.0 * var10;
      boolean var76 = agt.c(var1, var3, var5, var75, (double)var7, (double)var8);
      this.aAL.S(var76 ? 30.0 : 0.0);
      Color var77 = this.sj().sk();
      Color var26 = new Color(
         Math.min(255, acg.aCD.qG().getRed() + var77.getRed() / 26),
         Math.min(255, acg.aCD.qG().getGreen() + var77.getGreen() / 26),
         Math.min(255, acg.aCD.qG().getBlue() + var77.getBlue() / 26),
         245
      );
      RenderUtil.a(var1, var3, var5, var75, 6.0 * var10, ajd.d(acg.aCE.qG(), 180), true, true, !this.aAJ, !this.aAJ);
      if (this.aAL.tp() > 0.0) {
         RenderUtil.a(var1, var3, var5, var75, 6.0 * var10, ajd.d(Color.WHITE, (int)this.aAL.tp()), true, true, !this.aAJ, !this.aAJ);
      }

      String var27 = aho.cf(this.aAH.getName());
      gc.ku.a((int)(16.0 * var10), ge.kJ).a(var27, (double)((float)(var1 + 8.0 * var10)), (double)((float)(var3 + 7.0 * var10)), this.sj().sn().getRGB());
      String var28 = this.aAJ ? "▲" : "▼";
      gc.ku.a((int)(12.0 * var10), ge.kI).a(var28, (double)((float)(var1 + var5 - 16.0 * var10)), (double)((float)(var3 + 7.0 * var10)), acg.aCH.qH());
      String var29 = "(" + this.aAI.size() + ")";
      gc.ku.a((int)(12.0 * var10), ge.kI).d(var29, (double)((float)(var1 + var5 - 26.0 * var10)), (double)((float)(var3 + 8.0 * var10)), acg.aCH.qH());
      if (var69 > 1.0) {
         if (this.aAJ) {
            RenderUtil.d(var1, var3 + var75 - 4.0 * var10, var5, 4.0 * var10, ajd.d(acg.aCE.qG(), 180));
         }

         RenderUtil.a(var1, var3 + var75, var5, var69, 6.0 * var10, var26, false, false, true, true);
         double var78 = var3 + var75 + 3.0 * var10;

         for (abn var33 : this.aAI) {
            double var34 = 34.0;
            if (var33.pu()) {
               for (Value var37 : var33.dm().getAllValues()) {
                  if (this.d(var37)) {
                     var34 += 18.0;
                     if (var37 instanceof BooleanModeValue && this.aAS.getOrDefault(var37, false)) {
                        BooleanModeValue var38 = (BooleanModeValue)var37;
                        var34 += (double)var38.xH().size() * 18.0;
                     }
                  }
               }

               var34 += 2.0;
            }

            if (!(var78 + var34 < var14) && !(var78 > var14 + var71)) {
               double var80 = 34.0 * var10;
               boolean var81 = agt.c(var12 + 6.0 * var10, var78, var5 - 12.0 * var10, var80 - 2.0 * var10, (double)var7, (double)var8);
               if (var81) {
                  RenderUtil.c(var12 + 6.0 * var10, var78, var5 - 12.0 * var10, var80 - 2.0 * var10, 4.0 * var10, ajd.d(Color.WHITE, 15));
               }

               if (var33.dm().isEnabled()) {
                  RenderUtil.c(var12 + 6.0 * var10, var78, 2.0 * var10, var80 - 2.0 * var10, 1.0 * var10, this.sj().sn());
               }

               double var39 = var12 + 12.0 * var10;
               double var41 = var78 + 4.0 * var10;
               gc.ku
                  .a((int)(13.0 * var10), ge.kI)
                  .a(var33.dm().getName(), (double)((float)var39), (double)((float)var41), var33.dm().isEnabled() ? this.sj().sn().getRGB() : acg.aCF.qH());
               if (!var33.pu()) {
                  String var43 = "(" + aho.cf(var33.dm().getModuleInfo().category().getName()) + ")";
                  gc.ku
                     .a((int)(10.0 * var10), ge.kI)
                     .a(
                        var43,
                        (double)((float)(var39 + (double)gc.ku.a((int)(13.0 * var10), ge.kI).bQ(var33.dm().getName()) + 4.0 * var10)),
                        (double)((float)(var41 + 1.0 * var10)),
                        acg.aCH.qH()
                     );
               }

               if (!var33.pu()) {
                  String var82 = aho.cf(var33.dm().getModuleInfo().description());
                  int var44 = (int)(9.0 * var10);
                  float var45 = (float)(var5 - 24.0 * var10);
                  String[] var46 = var82.split(" ");
                  StringBuilder var47 = new StringBuilder();
                  StringBuilder var48 = new StringBuilder();
                  float var49 = 0.0F;
                  boolean var50 = false;

                  for (String var54 : var46) {
                     float var55 = (float)gc.ku.a(var44, ge.kI).bQ(var54 + " ");
                     if (!var50 && var49 + var55 > var45 && var47.length() > 0) {
                        var50 = true;
                        var49 = 0.0F;
                     }

                     if (!var50) {
                        var47.append(var54).append(" ");
                        var49 += var55;
                     } else {
                        if (!(var49 + var55 <= var45)) {
                           break;
                        }

                        var48.append(var54).append(" ");
                        var49 += var55;
                     }
                  }

                  gc.ku.a(var44, ge.kI).a(var47.toString().trim(), (double)((float)var39), (double)((float)(var41 + 11.0 * var10)), acg.aCH.qH());
                  if (var48.length() > 0) {
                     gc.ku.a(var44, ge.kI).a(var48.toString().trim(), (double)((float)var39), (double)((float)(var41 + 19.0 * var10)), acg.aCH.qH());
                  }
               }

               var78 += var80;
               var78 += 1.0 * var10;
               if (var33.pu()) {
                  for (Value var84 : var33.dm().getAllValues()) {
                     if (this.d(var84)) {
                        double var85 = 18.0 * var10;
                        boolean var86 = agt.c(var12 + 10.0 * var10, var78, var5 - 20.0 * var10, var85, (double)var7, (double)var8);
                        if (var86) {
                           RenderUtil.c(var12 + 10.0 * var10, var78, var5 - 20.0 * var10, var85 - 2.0 * var10, 3.0 * var10, ajd.d(Color.WHITE, 10));
                        }

                        double var87 = var12 + 14.0 * var10;
                        double var88 = var78 + 4.0 * var10;
                        if (var84 instanceof BooleanValue var89) {
                           String var93 = aho.cf(var84.getName());
                           gc.ku.a((int)(12.0 * var10), ge.kI).a(var93, (double)((float)var87), (double)((float)var88), acg.aCF.qH());
                           double var97 = var12 + var5 - 28.0 * var10;
                           double var56 = var78 + 4.0 * var10;
                           RenderUtil.c(var97, var56, 12.0 * var10, 12.0 * var10, 3.0 * var10, ajd.d(acg.aCE.qG(), 150));
                           if (var89.xq()) {
                              RenderUtil.c(var97 + 2.0 * var10, var56 + 2.0 * var10, 8.0 * var10, 8.0 * var10, 2.0 * var10, this.sj().sn());
                           }
                        } else if (var84 instanceof BooleanModeValue var90) {
                           String var94 = aho.cf(var84.getName());
                           gc.ku.a((int)(12.0 * var10), ge.kI).a(var94, (double)((float)var87), (double)((float)var88), acg.aCF.qH());
                           String var98 = var90.xq().getName();
                           gc.ku
                              .a((int)(11.0 * var10), ge.kI)
                              .d(var98, (double)((float)(var12 + var5 - 18.0 * var10)), (double)((float)var88), this.sj().sn().getRGB());
                           String var101 = this.aAS.getOrDefault(var84, false) ? "▲" : "▼";
                           gc.ku.a((int)(10.0 * var10), ge.kI).a(var101, (double)((float)(var12 + var5 - 16.0 * var10)), (double)((float)var88), acg.aCH.qH());
                        } else if (var84 instanceof NumberValue var91) {
                           String var95 = aho.cf(var84.getName());
                           gc.ku.a((int)(12.0 * var10), ge.kI).a(var95, (double)((float)var87), (double)((float)var88), acg.aCF.qH());
                           double var99 = var12 + 12.0 * var10;
                           double var103 = var78 + 18.0 * var10 - 6.0 * var10;
                           double var58 = var5 - 24.0 * var10;
                           double var60 = 2.0 * var10;
                           RenderUtil.c(var99, var103, var58, var60, 1.5 * var10, ajd.d(acg.aCE.qG(), 100));
                           double var62 = (var91.xq().doubleValue() - var91.xz().doubleValue()) / (var91.xA().doubleValue() - var91.xz().doubleValue());
                           if (var62 > 0.0) {
                              RenderUtil.c(var99, var103, var58 * var62, var60, 1.5 * var10, this.sj().sn());
                           }

                           int var64 = var91.xB().intValue();
                           String var65 = String.format("%." + var64 + "f", var91.xq().doubleValue());
                           gc.ku
                              .a((int)(11.0 * var10), ge.kI)
                              .d(var65, (double)((float)(var12 + var5 - 14.0 * var10)), (double)((float)(var88 - 2.0 * var10)), acg.aCH.qH());
                        }

                        var78 += var85;
                        if (var84 instanceof BooleanModeValue && this.aAS.getOrDefault(var84, false)) {
                           BooleanModeValue var92 = (BooleanModeValue)var84;

                           for (aks var100 : var92.xH()) {
                              boolean var102 = agt.c(var12 + 16.0 * var10, var78, var5 - 32.0 * var10, var85, (double)var7, (double)var8);
                              if (var102) {
                                 RenderUtil.c(var12 + 16.0 * var10, var78, var5 - 32.0 * var10, var85 - 2.0 * var10, 3.0 * var10, ajd.d(Color.WHITE, 12));
                              }

                              boolean var104 = var92.xq() == var100;
                              if (var104) {
                                 RenderUtil.c(var12 + 16.0 * var10, var78, 2.0 * var10, var85 - 2.0 * var10, 1.0 * var10, this.sj().sn());
                              }

                              gc.ku
                                 .a((int)(11.0 * var10), ge.kI)
                                 .a(
                                    var100.getName(),
                                    (double)((float)(var12 + 22.0 * var10)),
                                    (double)((float)(var78 + 6.0 * var10)),
                                    var104 ? this.sj().sn().getRGB() : acg.aCF.qH()
                                 );
                              var78 += var85;
                           }
                        }
                     }
                  }

                  var78 += 2.0 * var10;
               }
            } else {
               var78 += var34;
               var78++;
            }
         }
      }
   }

   public void j(double var1, double var3, double var5) {
      String var7 = aho.cf(this.aAH.getName());
      gc.ku
         .a((int)(16.0 * var5), ge.kJ)
         .a(var7, (double)((float)(var1 + 8.0 * var5)), (double)((float)(var3 + 7.0 * var5)), ajd.d(this.sj().sk(), 200).getRGB());
      if (this.aAJ && this.aAK.tp() > 1.0) {
         double var8 = var3 + 22.0 * var5 + 3.0 * var5;

         for (abn var11 : this.aAI) {
            if (var11.dm().isEnabled()) {
               RenderUtil.c(var1 + 6.0 * var5, var8, 2.0 * var5, 34.0 * var5 - 2.0 * var5, 1.0 * var5, ajd.d(this.sj().sk(), 150));
               gc.ku
                  .a((int)(13.0 * var5), ge.kI)
                  .a(var11.dm().getName(), (double)((float)(var1 + 12.0 * var5)), (double)((float)(var8 + 4.0 * var5)), ajd.d(this.sj().sk(), 120).getRGB());
               if (var11.pu()) {
                  var11.ci();
               }
            }

            var8 += 34.0 * var5 + 1.0 * var5;
            if (var11.pu()) {
               for (Value var13 : var11.dm().getAllValues()) {
                  if (this.d(var13)) {
                     var8 += 18.0 * var5;
                     if (var13 instanceof BooleanModeValue && this.aAS.getOrDefault(var13, false)) {
                        BooleanModeValue var14 = (BooleanModeValue)var13;
                        var8 += (double)var14.xH().size() * 18.0 * var5;
                     }
                  }
               }

               var8 += 2.0 * var5;
            }
         }
      }
   }

   public void a(double var1, double var3, int var5, int var6, int var7) {
      double var8 = this.aAN;
      double var10 = 22.0 * var8;
      double var12 = 34.0 * var8;
      double var14 = 18.0 * var8;
      if (agt.c(var1, var3, this.aAM, var10, (double)var5, (double)var6)) {
         if (var7 == 1) {
            this.aAJ = !this.aAJ;
         }
      } else {
         if (this.aAJ && this.aAK.tp() > 1.0) {
            double var16 = var3 + var10 + 3.0 * var8;

            for (abn var19 : this.aAI) {
               if (agt.c(var1 + 6.0 * var8, var16, this.aAM - 12.0 * var8, var12, (double)var5, (double)var6)) {
                  if (var7 == 0) {
                     var19.dm().toggle();
                  } else if (var7 == 1) {
                     var19.aAJ = !var19.aAJ;
                  }

                  return;
               }

               var16 += var12 + 1.0 * var8;
               if (var19.pu()) {
                  for (Value var21 : var19.dm().getAllValues()) {
                     if (this.d(var21)) {
                        if (agt.c(var1 + 10.0 * var8, var16, this.aAM - 20.0 * var8, var14, (double)var5, (double)var6)) {
                           this.a(var21, var7);
                           return;
                        }

                        var16 += var14;
                        if (var21 instanceof BooleanModeValue && this.aAS.getOrDefault(var21, false)) {
                           BooleanModeValue var22 = (BooleanModeValue)var21;

                           for (aks var24 : var22.xH()) {
                              if (agt.c(var1 + 16.0 * var8, var16, this.aAM - 32.0 * var8, var14, (double)var5, (double)var6)) {
                                 if (var7 == 0) {
                                    var22.n(var24);
                                 }

                                 return;
                              }

                              var16 += var14;
                           }
                        }
                     }
                  }

                  var16 += 2.0 * var8;
               }
            }
         }
      }
   }

   private void a(Value<?> var1, int var2) {
      if (var1 instanceof BooleanValue && var2 == 0) {
         BooleanValue var4 = (BooleanValue)var1;
         var4.c(!var4.xq());
      } else if (var1 instanceof BooleanModeValue && var2 == 0) {
         this.aAS.put(var1, !this.aAS.getOrDefault(var1, false));
      } else if (var1 instanceof NumberValue && var2 == 0) {
         NumberValue var3 = (NumberValue)var1;
         this.aAT = var3;
         this.aAU = (double)(Mouse.getEventX() * aHu.bkp.width / aHu.bjX);
         this.aAV = var3.xq().doubleValue();
      }
   }

   private boolean d(Value<?> var1) {
      return var1.xo() != null && var1.xo().getAsBoolean() ? false : var1.xp() == null || !var1.xp().getAsBoolean();
   }

   public void pr() {
      this.aAT = null;
      if (this.aAJ) {
         for (abn var2 : this.aAI) {
            var2.qk();
         }
      }
   }

   public void a(char var1, int var2) {
      if (this.aAJ) {
         for (abn var4 : this.aAI) {
            if (var4.pu()) {
               for (abw var6 : var4.ql()) {
                  var6.b(var1, var2);
               }
            }
         }
      }
   }

   public double db() {
      return 22.0 + this.aAK.tp();
   }

   public void i(double var1, double var3) {
      this.x = var1;
      this.y = var3;
   }

   @Generated
   public Category ps() {
      return this.aAH;
   }

   @Generated
   public List<abn> pt() {
      return this.aAI;
   }

   @Generated
   public boolean pu() {
      return this.aAJ;
   }

   @Generated
   public afq pv() {
      return this.aAK;
   }

   @Generated
   public afq pw() {
      return this.aAL;
   }

   @Generated
   public double getX() {
      return this.x;
   }

   @Generated
   public double getY() {
      return this.y;
   }

   @Generated
   public double px() {
      return this.aAM;
   }

   @Generated
   public double py() {
      return this.aAN;
   }

   @Generated
   public Map<Value<?>, Boolean> pz() {
      return this.aAS;
   }

   @Generated
   public NumberValue pA() {
      return this.aAT;
   }

   @Generated
   public double pB() {
      return this.aAU;
   }

   @Generated
   public double pC() {
      return this.aAV;
   }
}
