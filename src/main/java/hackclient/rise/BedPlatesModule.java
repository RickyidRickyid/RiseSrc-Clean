package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBed$EnumPartType;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.lwjgl.opengl.Display;
import org.lwjgl.util.glu.GLU;

@gm(
   aliases = {"module.render.bedplates.name", "Bed Plates"},
   description = "module.render.bedplates.description",
   category = Category.RENDER
)
public class BedPlatesModule extends gj {
   private final BooleanValue aoy = new BooleanValue("Whitelist Own Bed", this, true);
   private final BooleanValue aoz = new BooleanValue("Overlays (Bloom/Blur)", this, true);
   private final BooleanValue aoA = new BooleanValue("Minimal", this, false);
   private final BooleanValue aoB = new BooleanValue("Show Gradient", this, false);
   private final BooleanValue aoC = new BooleanValue("Show Distance", this, true);
   private final BooleanValue aoD = new BooleanValue("Distance Scale", this, true);
   private final NumberValue aoE = new NumberValue("Range", this, 200, 20, 200, 10);
   private final NumberValue aoF = new NumberValue("Refresh Ticks", this, 1, 1, 20, 1);
   private final agm aoG = gc.ku.a(15, ge.kH);
   private final agm aoH = gc.ku.a(11, ge.kJ);
   private final agm aoI = gc.ku.a(11, ge.kI);
   private final List<wt> aoJ = new ArrayList<>();
   private final List<wu> aoK = new CopyOnWriteArrayList<>();
   private int aoL = 0;
   private int aoM = -1;
   private int aoN = 0;
   private double aoO = 0.5;
   private boolean aoP;
   private double aoQ;
   private double aoR;
   private double aoS;
   private int aoT;
   private int aoU;
   private float Ku;
   private float Kv;
   private volatile boolean aoV = false;
   private long aoW = 0L;
   private static final long aoX = 5000L;
   private static final net.minecraft.util.ao[] aoY = new net.minecraft.util.ao[]{
      net.minecraft.util.ao.dzH, net.minecraft.util.ao.dzI, net.minecraft.util.ao.dzJ, net.minecraft.util.ao.dzK, net.minecraft.util.ao.dzL
   };
   @EventLink
   public final dk<ft> aoZ = var1 -> {
      if (!this.lz()) {
         this.aoJ.clear();
         this.aoK.clear();
         this.aoV = false;
      } else {
         int var2 = aHu.bki.aUE;
         if (var2 != this.aoM) {
            this.aoM = var2;
            this.aoL++;
            this.lA();
            if (this.aoL >= this.aoF.xq().intValue() || this.aoJ.isEmpty()) {
               this.aoL = 0;
               this.lC();
            }
         }

         this.lD();
      }
   };

   @Override
   public void onDisable() {
      this.aoJ.clear();
      this.aoK.clear();
      this.aoL = 0;
      this.aoM = -1;
      this.aoN = 0;
      this.aoP = false;
      this.aoV = false;
      this.aoW = 0L;
   }

   @Override
   public void onEnable() {
      this.aoJ.clear();
      this.aoK.clear();
      this.aoL = 0;
      this.aoM = -1;
      this.aoN = 0;
      this.aoP = false;
      this.aoV = false;
      this.aoW = 0L;
   }

   private boolean lz() {
      return aHu.bkd != null && aHu.bki != null;
   }

   private void lA() {
      if (this.lz()) {
         long var1 = System.currentTimeMillis();
         if (!this.aoV) {
            if (var1 - this.aoW >= 5000L) {
               this.aoW = var1;
               this.lB();
            }
         }
      }
   }

   private void lB() {
      if (this.lz()) {
         synchronized (this) {
            if (this.aoV) {
               return;
            }

            this.aoV = true;
         }

         net.minecraft.client.multiplayer.j var1 = aHu.bkd;
         if (var1 == null) {
            this.aoV = false;
         } else {
            net.minecraft.util.b var2 = new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
            int var3 = this.aoE.xq().intValue();
            int var4 = Math.min(100, Math.max(4, var3 / 2));
            double var5 = this.aoE.xq().doubleValue();
            double var7 = var5 * var5;
            double var9 = aHu.bki.gW;
            double var11 = aHu.bki.gX;
            double var13 = aHu.bki.gY;
            double var15 = (double)var2.xf() + 0.5 - var9;
            double var17 = (double)var2.xj() + 0.5 - var13;
            boolean var19 = this.aoy.xq();
            new Thread(() -> {
               try {
                  ArrayList var14 = new ArrayList();
                  net.minecraft.util.g var15x = new net.minecraft.util.g();

                  for (int var16 = -var3; var16 <= var3; var16++) {
                     int var17x = var2.xf() + var16;
                     double var18 = (double)var16 + var15;
                     double var20 = var18 * var18;

                     for (int var22 = -var3; var22 <= var3; var22++) {
                        double var23 = (double)var22 + var17;
                        double var25 = var20 + var23 * var23;
                        if (!(var25 > var7)) {
                           int var27 = var2.xj() + var22;

                           for (int var28 = -var4; var28 <= var4; var28++) {
                              int var29 = var2.xg() + var28;
                              if (var29 >= 0 && var29 <= 255) {
                                 var15x.E(var17x, var29, var27);
                                 IBlockState var30 = var1.L(var15x);
                                 Block var31 = var30.dg();
                                 if (var31 instanceof BlockBed && var30.b(BlockBed.aWA) == BlockBed$EnumPartType.aWC) {
                                    double var32 = (double)var29 + 0.5;
                                    double var34 = var32 - var11;
                                    double var36 = var25 + var34 * var34;
                                    if (!(var36 > var7)) {
                                       net.minecraft.util.b var38 = new net.minecraft.util.b(var17x, var29, var27);
                                       net.minecraft.util.ao var39 = var30.b(BlockBed.aWZ);
                                       if ((!var19 || !this.a(var38, var39)) && !a(var14, var38)) {
                                          var14.add(new wu(var38));
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  this.aoK.clear();
                  this.aoK.addAll(var14);
               } catch (Throwable var43) {
                  var43.printStackTrace();
               } finally {
                  this.aoV = false;
               }
            }, "BedPlates-AsyncBedScan").start();
         }
      }
   }

   private void lC() {
      this.aoJ.clear();
      if (this.lz() && !this.aoK.isEmpty()) {
         double var1 = this.aoE.xq().doubleValue();
         double var3 = var1 * var1;
         double var5 = aHu.bki.gW;
         double var7 = aHu.bki.gX;
         double var9 = aHu.bki.gY;
         net.minecraft.client.multiplayer.j var11 = aHu.bkd;

         for (wu var13 : this.aoK) {
            net.minecraft.util.b var14 = var13.lM();
            IBlockState var15 = var11.L(var14);
            Block var16 = var15.dg();
            if (var16 instanceof BlockBed && var15.b(BlockBed.aWA) == BlockBed$EnumPartType.aWC) {
               net.minecraft.util.ao var17 = var15.b(BlockBed.aWZ);
               if (!this.aoy.xq() || !this.a(var14, var17)) {
                  net.minecraft.util.b var18 = var14.x(var17.ato());
                  double var19 = ((double)(var14.xf() + var18.xf()) + 1.0) / 2.0;
                  double var21 = (double)var14.xg() + 0.5;
                  double var23 = ((double)(var14.xj() + var18.xj()) + 1.0) / 2.0;
                  double var25 = var19 - var5;
                  double var27 = var21 - var7;
                  double var29 = var23 - var9;
                  double var31 = var25 * var25 + var27 * var27 + var29 * var29;
                  if (var31 <= var3) {
                     wv var33 = this.a(var14, var17, var19, var21, var23);
                     if (var33 != null) {
                        Vector3d var34 = new Vector3d(var19, var21, var23);
                        this.aoJ.add(new wt(var34, var31, var33));
                     }
                  }
               }
            }
         }

         this.aoJ.sort(Comparator.comparingDouble(wt::lG));
      }
   }

   private boolean a(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      Vector3d var3 = BreakerModule.aeQ;
      if (var3 == null) {
         return false;
      } else {
         Vector3d var4 = new Vector3d((double)var1.xf() + 0.5, (double)var1.xg() + 0.5, (double)var1.xj() + 0.5);
         net.minecraft.util.b var5 = var1.x(var2.ato());
         Vector3d var6 = new Vector3d((double)var5.xf() + 0.5, (double)var5.xg() + 0.5, (double)var5.xj() + 0.5);
         double var7 = 4.5;
         return var4.g(var3) <= var7 || var6.g(var3) <= var7;
      }
   }

   private wv a(net.minecraft.util.b var1, net.minecraft.util.ao var2, double var3, double var5, double var7) {
      ItemStack var9 = null;
      double var10 = Double.MAX_VALUE;
      double var12 = 0.0;
      MapColor var14 = null;
      Vector3d var15 = null;
      int var16 = 0;
      net.minecraft.util.b var17 = var1.x(var2.ato());
      net.minecraft.util.b[] var18 = new net.minecraft.util.b[]{var1, var17};
      double var20 = aHu.bki.gW;
      double var22 = aHu.bki.gX;
      double var24 = aHu.bki.gY;
      net.minecraft.client.multiplayer.j var26 = aHu.bkd;

      for (net.minecraft.util.b var30 : var18) {
         for (net.minecraft.util.ao var34 : aoY) {
            net.minecraft.util.b var35 = var30.x(var34);
            IBlockState var36 = var26.L(var35);
            Block var37 = var36.dg();
            if (!(var37 instanceof BlockBed) && !(var37 instanceof BlockAir) && !(var37 instanceof BlockLiquid) && var37.xO().Ai()) {
               double var38 = (double)var37.b((World)var26, var35);
               if (!(var38 < 0.0)) {
                  var16++;
                  if (var38 < var10) {
                     Item var40 = var37.e(var26, var35);
                     if (var40 != null) {
                        ItemStack var41 = new ItemStack(var40, 1, var37.f(var26, var35));
                        if (var41.bP() != null) {
                           double var42 = (double)var35.xf() + 0.5;
                           double var44 = (double)var35.xg() + 0.5;
                           double var46 = (double)var35.xj() + 0.5;
                           double var48 = var42 - var20;
                           double var50 = var44 - var22;
                           double var52 = var46 - var24;
                           var9 = var41;
                           var12 = var48 * var48 + var50 * var50 + var52 * var52;
                           var14 = var37.b(var36);
                           var15 = new Vector3d(var42, var44, var46);
                           var10 = var38;
                        }
                     }
                  }
               }
            }
         }
      }

      if (var16 == 0) {
         ItemStack var55 = new ItemStack(Items.cUu, 1, 0);
         double var56 = var3 - var20;
         double var57 = var5 - var22;
         double var58 = var7 - var24;
         double var59 = var56 * var56 + var57 * var57 + var58 * var58;
         return new wv(var55, var59, MapColor.bha, new Vector3d(var3, var5, var7), false, true);
      } else if (var9 != null) {
         boolean var54 = var16 < 8;
         return new wv(var9, var12, var14, var15, var54, false);
      } else {
         return null;
      }
   }

   private void lD() {
      if (!this.aoJ.isEmpty()) {
         if (aHu.bkp == null) {
            this.aoO = Math.sin((double)System.currentTimeMillis() / 600.0) * 0.5 + 0.5;
            this.aoN++;
            boolean var1 = this.aoN >= 20;
            if (var1) {
               this.aoN = 0;
            }

            ScaledResolution var2 = aHu.ka;
            int var3 = var2.getScaleFactor();
            int var4 = Display.getHeight();
            double var5 = RenderManager.bYY;
            double var7 = RenderManager.bYZ;
            double var9 = RenderManager.bZa;
            float var11 = aHu.bki.pn;
            float var12 = aHu.bki.po;
            boolean var13 = !this.aoP
               || var5 != this.aoQ
               || var7 != this.aoR
               || var9 != this.aoS
               || var3 != this.aoT
               || var4 != this.aoU
               || var11 != this.Ku
               || var12 != this.Kv;
            if (var13) {
               this.aoP = true;
               this.aoQ = var5;
               this.aoR = var7;
               this.aoS = var9;
               this.aoT = var3;
               this.aoU = var4;
               this.Ku = var11;
               this.Kv = var12;
            }

            for (wt var15 : this.aoJ) {
               if (var1) {
                  Vector3d var16 = var15.lF();
                  net.minecraft.util.b var17 = new net.minecraft.util.b(var16.getX(), var16.getY(), var16.getZ());
                  IBlockState var18 = aHu.bkd.L(var17);
                  if (!(var18.dg() instanceof BlockBed)) {
                     var15.w(false);
                     continue;
                  }

                  var15.w(true);
               }

               if (var15.lI()) {
                  double[] var19 = var15.lJ();
                  var15.lL();
                  if (var19 == null || var13 || var15.lK() > 60) {
                     var19 = this.a(var15.lF(), var5, var7, var9, var3, var4);
                     if (var19 == null) {
                        continue;
                     }

                     var15.a(var19);
                  }

                  if (!(var19[2] < 0.0) && !(var19[2] > 1.0)) {
                     this.a(var15.lH(), var19[0], var19[1], 0);
                  }
               }
            }
         }
      }
   }

   private void a(wv var1, double var2, double var4, int var6) {
      ItemStack var7 = var1.lN();
      if (var7 != null && var7.bP() != null) {
         boolean var8 = this.aoA.xq();
         if (var8 && (var1.lS() || var1.lT())) {
            var7 = new ItemStack(Items.cUu, 1, 0);
         }

         double var9 = var1.lP();
         double var11 = 1.0;
         if (this.aoD.xq() && var9 > 10.0) {
            var11 = Math.max(0.5, 1.0 - (var9 - 10.0) / 80.0);
         }

         boolean var13 = this.aoC.xq();
         double var14 = 4.0 * var11;
         double var16 = 16.0 * var11;
         double var18 = 1.05 * var11;
         double var24 = 8.0 * var11;
         double var20;
         double var22;
         if (var8) {
            double var26 = var13 ? (double)this.aoI.bQ(var1.lU()) * var11 : 0.0;
            var20 = Math.max(var16 + var14 * 2.0, var26 + var14 * 4.0);
            var22 = var16 + var14 * 1.0;
         } else {
            double var66 = (double)this.aoG.tZ() * var11;
            double var28 = Math.max(var16, var66);
            double var30 = (double)this.aoG.bQ(var1.lO()) * var11;
            double var32 = var13 ? (double)(this.aoH.bQ("distance: ") + this.aoI.bQ(var1.lU())) * var11 : 0.0;
            double var34 = var16 + var14 * 3.0 + var30;
            var20 = Math.max(var34, var32 + var14 * 4.0);
            var22 = var28 + var14 * 1.0;
         }

         double var67 = var2 - var20 / 2.0;
         double var68 = var4 - var22 - var24 - 8.0 - (double)var6 * (var22 + var24 + 6.0);
         int var69 = this.lE();
         Color var31 = aef.su();
         Color var70 = this.a(var31, var1.lQ());
         Color var33 = this.sj().sk();
         Color var71 = new Color(
            Math.min(255, var70.getRed() + var33.getRed() / 26),
            Math.min(255, var70.getGreen() + var33.getGreen() / 26),
            Math.min(255, var70.getBlue() + var33.getBlue() / 26),
            180
         );
         Color var35 = this.sj().sk();
         Color var36 = this.sj().sl();
         Color var37 = ajd.a(var35, var36, this.aoO);
         Color var38 = ajd.a(var36, var35, this.aoO);
         ItemStack var39 = var7;
         double var46 = var20;
         double var48 = var22;
         double var56 = var11;
         Color var58 = ajd.d(acg.aCE.qG(), 105);
         String var62 = var1.lO();
         String var63 = var1.lU();
         if (this.aoz.xq()) {
            this.b(gh.kW).c(() -> {
               RenderUtil.a(var67, var68, var46, var24, (double)var69, acg.aCE.qG(), true, true, false, false);
               RenderUtil.a(var67, var68 + var24, var46, var48, (double)var69, acg.aCD.qG(), false, false, true, true);
            });
            this.b(gh.kV).c(() -> {
               RenderUtil.c(var67, var68, var46, var48 + var24, (double)(var69 + 1), this.sj().so());
               if (var13 && !var8) {
                  String var17 = "distance: ";
                  double var18x = (double)this.aoH.bQ(var17) * var56;
                  double var20x = (double)this.aoI.bQ(var63) * var56;
                  double var22x = var18x + var20x;
                  double var24x = var67 + (var46 - var22x) / 2.0;
                  double var26x = var68 + var24 / 2.0 - 1.2 * var56;
                  GlStateManager.KH();
                  GlStateManager.E(var24x, var26x, 0.0);
                  GlStateManager.D(var56, var56, var56);
                  this.aoH.a(var17, 0.0, 0.0, ajd.d(this.sj().sk(), 240).getRGB());
                  GlStateManager.KI();
               }
            });
         }

         this.b(gh.kX).c(() -> {
            int var29 = Math.max(2, var69 - 1);
            RenderUtil.a(var67, var68, var46, var24, (double)var29, var58, true, true, false, false);
            RenderUtil.a(var67, var68 + var24, var46, var48, (double)var29, var71, false, false, true, true);
            if (this.aoB.xq()) {
               double var30x = 2.5 * var56;
               RenderUtil.c(var67, var68, var46, var30x, var37, var38);
            }

            if (var13) {
               if (var8) {
                  double var42 = (double)this.aoI.bQ(var63) * var56;
                  double var32x = var67 + (var46 - var42) / 2.0;
                  double var34x = var68 + var24 / 2.0 - 1.2 * var56;
                  GlStateManager.KH();
                  GlStateManager.E(var32x, var34x, 0.0);
                  GlStateManager.D(var56, var56, var56);
                  this.aoI.a(var63, 0.0, 0.0, acg.aCF.qH());
                  GlStateManager.KI();
               } else {
                  String var43 = "distance: ";
                  double var31x = (double)this.aoH.bQ(var43) * var56;
                  double var33x = (double)this.aoI.bQ(var63) * var56;
                  double var35x = var31x + var33x;
                  double var37x = var67 + (var46 - var35x) / 2.0;
                  double var39x = var68 + var24 / 2.0 - 1.2 * var56;
                  GlStateManager.KH();
                  GlStateManager.E(var37x, var39x, 0.0);
                  GlStateManager.D(var56, var56, var56);
                  this.aoH.a(var43, 0.0, 0.0, this.sj().sn().getRGB());
                  this.aoI.a(var63, (double)((float)(var31x / var56)), 0.0, acg.aCF.qH());
                  GlStateManager.KI();
               }
            }

            double var44 = var68 + var24;
            if (var8) {
               double var45 = 16.0 * var18;
               double var47 = var67 + (var46 - var45) / 2.0;
               double var36x = var44 + (var48 - var45) / 2.0;
               GlStateManager.KH();
               GlStateManager.uk();
               GlStateManager.E(var47, var36x, 0.0);
               GlStateManager.D(var18, var18, var18);
               RenderHelper.LT();
               aHu.Cs().b(var39, 0.0, 0.0);
               RenderHelper.LR();
               GlStateManager.Km();
               GlStateManager.KI();
            } else {
               double var46x = 16.0 * var18;
               double var48x = var67 + var14;
               double var49 = var44 + (var48 - var46x) / 2.0;
               GlStateManager.KH();
               GlStateManager.uk();
               GlStateManager.E(var48x, var49, 0.0);
               GlStateManager.D(var18, var18, var18);
               RenderHelper.LT();
               aHu.Cs().b(var39, 0.0, 0.0);
               RenderHelper.LR();
               GlStateManager.Km();
               GlStateManager.KI();
               double var38x = var67 + var14 * 2.0 + var16;
               double var40 = var44 + var48 / 2.0 - ((double)this.aoG.tZ() / 2.0 - 1.5) * var56;
               GlStateManager.KH();
               GlStateManager.E(var38x, var40, 0.0);
               GlStateManager.D(var56, var56, var56);
               this.aoG.a(var62, 0.0, 0.0, -2038554);
               GlStateManager.KI();
            }
         });
      }
   }

   private double[] b(Vector3d var1) {
      return this.g(var1.getX(), var1.getY(), var1.getZ());
   }

   private double[] g(double var1, double var3, double var5) {
      ScaledResolution var7 = aHu.ka;
      int var8 = var7.getScaleFactor();
      double var9 = RenderManager.bYY;
      double var11 = RenderManager.bYZ;
      double var13 = RenderManager.bZa;
      int var15 = Display.getHeight();
      return this.a(var1, var3, var5, var9, var11, var13, var8, var15);
   }

   private double[] a(Vector3d var1, double var2, double var4, double var6, int var8, int var9) {
      return this.a(var1.getX(), var1.getY(), var1.getZ(), var2, var4, var6, var8, var9);
   }

   private double[] a(double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      double var15 = var1 - var7;
      double var17 = var3 - var9;
      double var19 = var5 - var11;
      if (GLU.gluProject((float)var15, (float)var17, (float)var19, ActiveRenderInfo.bKK, ActiveRenderInfo.bKL, ActiveRenderInfo.bKJ, ActiveRenderInfo.bKM)) {
         float var21 = ActiveRenderInfo.bKM.get(0);
         float var22 = ActiveRenderInfo.bKM.get(1);
         float var23 = ActiveRenderInfo.bKM.get(2);
         double var24 = (double)(var21 / (float)var13);
         double var26 = (double)(((float)var14 - var22) / (float)var13);
         return new double[]{var24, var26, (double)var23};
      } else {
         return null;
      }
   }

   private int lE() {
      return this.sj().pW();
   }

   private Color a(Color var1, MapColor var2) {
      if (var2 == null) {
         return var1;
      } else {
         Color var3 = new Color(var2.bhK | 0xFF000000, true);
         Color var4 = new Color(var3.getRed(), var3.getGreen(), var3.getBlue(), var1.getAlpha());
         return a(var1, var4, 0.35F);
      }
   }

   private static Color a(Color var0, Color var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = (int)((float)var0.getRed() + (float)(var1.getRed() - var0.getRed()) * var2);
      int var4 = (int)((float)var0.getGreen() + (float)(var1.getGreen() - var0.getGreen()) * var2);
      int var5 = (int)((float)var0.getBlue() + (float)(var1.getBlue() - var0.getBlue()) * var2);
      int var6 = (int)((float)var0.getAlpha() + (float)(var1.getAlpha() - var0.getAlpha()) * var2);
      return new Color(var3, var4, var5, var6);
   }

   private static boolean a(List<wu> var0, net.minecraft.util.b var1) {
      for (wu var3 : var0) {
         if (var3.lM().equals(var1)) {
            return true;
         }
      }

      return false;
   }
}
