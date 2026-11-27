package hackclient.rise;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.lwjgl.input.Keyboard;

public final class CommandPalette extends net.minecraft.client.gui.bp {
   private static final double aDz = -0.5;
   private static final double aDA = 28.0;
   private static final double aDB = 2.0;
   private static final long aDC = 3000L;
   private static final agm aDD = gc.ku.a(17, ge.kH);
   private static final agm aDE = gc.ku.a(13, ge.kI);
   private static final agm aDF = gc.ku.a(12, ge.kI);
   private final net.minecraft.client.gui.bp aDG;
   private final agw aDH;
   private final ahg aDI = new ahg();
   private final agu aDJ = new agu();
   private final afq aDK = new afq(afr.aJB, 1L);
   private final rip.vantage.commons.util.time.a aDL = new rip.vantage.commons.util.time.a();
   private final List<adb> aDM = new ArrayList<>();
   private List<adb> aDN = new ArrayList<>();
   private final Map<String, adk> aDO = new HashMap<>();
   private List<adi> aDP = new ArrayList<>();
   private boolean aDQ;
   private boolean aDR;
   private adj aDS;
   private double aDT;
   private double aDU;
   private double aDV;
   private double aDW;
   private double aDX = 36.0;
   private double aDY;
   private double aDZ;
   private double aEa;
   private double aEb;
   private String aEc = "";
   private int aEd;
   private String statusMessage = "";
   private Color statusColor = new Color(255, 90, 90);
   private String aEe;
   private String aEf;
   private String aEg;
   private boolean aEh;
   private String aEi;
   private boolean aEj;
   private boolean aEk;
   private boolean aEl = true;
   private long aEm;
   private long aEn;
   @EventLink
   public final dk<ft> aEo = var1x -> {
      if (aHu.bkp == this) {
         double var2 = 10.0;

         try {
            InterfaceModule var4 = this.e(InterfaceModule.class);
            if (var4 != null && var4.arp.xq()) {
               Color var5 = ajd.d(aef.su(), 255);
               this.b(gh.kW).c(() -> RenderUtil.c(this.aDT, this.aDU, this.aDV, this.aDW, var2, var5));
               this.b(gh.kV).c(() -> RenderUtil.c(this.aDT, this.aDU, this.aDV, this.aDW, var2 + 2.0, this.sj().so()));
            }
         } catch (Throwable var6) {
         }
      }
   };

   public CommandPalette(net.minecraft.client.gui.bp var1) {
      this.aDG = var1;
      this.aDH = new agw(new Vector2d(0.0, 0.0), gc.ku.a(20, ge.kI), Color.WHITE, agv.aMv, aho.cf("ui.command.palette.placeholder"), 400.0F);
      this.aDH.J(true);
      this.aDH.bX(".");
      this.aDH.ar(1);
      this.aDK.V(0.0);
      this.aDK.T(0.0);
      a.a.i().aQ().forEach(var1x -> this.aDM.add(new adb(var1x)));
      this.aDN = new ArrayList<>(this.aDM);
      this.rP();
      a.a.e().b(this);
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.aDH.J(true);
      this.aDH.ar(this.aDH.getText().length());
      this.statusMessage = "";
      this.aDL.aX();

      try {
         aft.ts().tB();
      } catch (Throwable var1) {
      }
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      a.a.e().c(this);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      double var4 = this.ru();
      this.rD();
      this.rF();
      this.M(var4);
      this.rv();
      this.N(var4);
      this.O(var4);
      this.P(var4);
      this.a(var1, var2, var4);
      this.Q(var4);
      super.drawScreen(var1, var2, var3);
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (!this.ab(var2)) {
         if (ahh.isEnabled() && this.aDI.a(this.aDH, var1, var2)) {
            this.rw();
         } else {
            switch (var2) {
               case 1:
                  aHu.a(this.aDG);
                  return;
               case 15:
                  if (this.aDQ) {
                     this.rN();
                  } else {
                     this.ry();
                  }

                  return;
               case 28:
                  if (!this.aDQ) {
                     String var3 = this.aDH.getText();
                     if (var3 == null) {
                        var3 = "";
                     }

                     String var4 = this.aS(var3);
                     if (!var4.isEmpty() && !var4.contains(" ")) {
                        String var5 = null;
                        int var6 = this.rG();
                        int var7 = this.rH();
                        if (var6 != -1 && this.aEd == var6) {
                           String var12 = this.aEf == null ? "" : this.aEf;
                           String var15 = this.aS(var12);
                           String[] var17 = var15.trim().isEmpty() ? new String[0] : var15.trim().split("\\s+");
                           if (var17.length > 0) {
                              var5 = var17[0];
                           }
                        } else if (var7 != -1 && this.aEd == var7) {
                           String var11 = this.aEe == null ? "" : this.aEe;
                           String var14 = this.aS(var11);
                           String[] var10 = var14.trim().isEmpty() ? new String[0] : var14.trim().split("\\s+");
                           if (var10.length > 0) {
                              var5 = var10[0];
                           }
                        } else if (!this.aDN.isEmpty()) {
                           int var8 = this.ag(this.aEd);
                           if (var8 >= 0 && var8 < this.aDN.size()) {
                              adb var9 = this.aDN.get(var8);
                              var5 = var9.aEy;
                           }
                        }

                        if (var5 != null && !var5.isEmpty()) {
                           String var13 = var3.trim();
                           boolean var16 = var3.endsWith(" ");
                           boolean var18 = (var13.equals("." + var5) || var13.equals("/" + var5)) && var16;
                           if (var18) {
                              this.rz();
                           } else {
                              this.ry();
                           }
                        } else {
                           this.ry();
                        }

                        return;
                     }
                  }

                  if (this.aDQ && this.rt()) {
                     this.rN();
                     return;
                  } else if (this.aDH.getText().trim().isEmpty()) {
                     this.ry();
                     return;
                  } else {
                     this.rz();
                     return;
                  }
               case 200:
                  this.aa(-1);
                  return;
               case 208:
                  this.aa(1);
                  return;
               default:
                  this.aDH.b(var1, var2);
                  this.rw();
            }
         }
      }
   }

   private boolean rt() {
      if (this.aDQ && !this.aDP.isEmpty()) {
         String var1 = this.aDH.getText();
         if (var1 == null) {
            var1 = "";
         }

         char var2 = this.aP(var1);
         String var3 = var2 != 0 && var1.startsWith(String.valueOf(var2)) ? var1.substring(1) : var1;
         String var4 = var3.trim();
         if (var4.isEmpty()) {
            return false;
         } else {
            String[] var5 = var4.split("\\s+");
            if (var5.length == 0) {
               return false;
            } else {
               int var6 = Math.max(0, Math.min(this.aEd, this.aDP.size() - 1));
               adi var7 = this.aDP.get(var6);
               int var8 = var7.aER;
               if (var8 + 1 >= var5.length) {
                  return true;
               } else {
                  String var9 = var5[var8 + 1];
                  String var10 = var7.aEQ;
                  return !var9.equals(var10);
               }
            }
         }
      } else {
         return false;
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      if (!this.ac(var3)) {
         if (var3 == 0 && !ael.a(this.aDT, this.aDU, this.aDV, this.aDW, var1, var2)) {
            aHu.a(this.aDG);
         } else {
            this.aDH.d(var1, var2, var3);
            if (var3 == 0) {
               int var4 = this.j(var1, var2);
               if (var4 != -1) {
                  this.aEd = var4;
                  if (this.aDQ) {
                     this.rN();
                  } else if (net.minecraft.client.gui.bp.isShiftKeyDown()) {
                     int var5 = this.rG();
                     int var6 = this.rH();
                     if (var5 != -1 && var4 == var5) {
                        this.rJ();
                     } else if (var6 != -1 && var4 == var6) {
                        this.rM();
                     } else {
                        int var7 = this.ag(var4);
                        if (var7 >= 0 && var7 < this.aDN.size()) {
                           this.a(this.aDN.get(var7));
                        }
                     }
                  } else {
                     this.ry();
                  }
               }
            }

            super.mouseClicked(var1, var2, var3);
         }
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   private double ru() {
      this.aDK.S(1.0);
      return Math.min(1.0, this.aDK.tp());
   }

   private void M(double var1) {
      this.aDV = (double)Math.min(this.width - 80, 500);
      int var3 = Math.max(1, this.rC());
      double var4 = Math.max(28.0, (double)var3 * 30.0 - 2.0);
      double var6 = Math.min((double)(this.height - 80), Math.max(300.0, (double)this.height * 0.6));
      double var8 = 200.0;
      double var10 = this.aDX + -1.0 + 14.0 + var4 + 10.0;
      var10 = Math.max(var8, Math.min(var6, var10));
      if (this.aDW == 0.0) {
         this.aDW = var10;
      } else {
         double var12 = 1.0;
         this.aDW = this.aDW + (var10 - this.aDW) * var12;
      }

      this.aDT = ((double)this.width - this.aDV) / 2.0;
      double var15 = ((double)this.height - var6) / 2.0;
      this.aDU = var15 + (1.0 - var1) * 12.0;
      this.aDY = this.aDT + -0.5;
      this.aEa = this.aDV - -1.0;
      this.aDZ = this.aDU + -0.5 + this.aDX + 10.0;
      this.aEb = this.aDW - (this.aDX + -1.0 + 14.0);
   }

   private void N(double var1) {
      double var3 = 10.0;
      Color var5 = ajd.d(Color.BLACK, (int)(43.0 * var1));
      RenderUtil.c(this.aDT - 3.0, this.aDU - 3.0, this.aDV + 6.0, this.aDW + 6.0, var3 + 2.0, var5);
      Color var6 = ajd.d(aef.su(), 115);
      RenderUtil.c(this.aDT, this.aDU, this.aDV, this.aDW, var3, var6);
      Color var7 = ajd.d(this.sj().sk(), (int)(65.0 * var1));
      Color var8 = ajd.d(this.sj().sl(), (int)(40.0 * var1));
      RenderUtil.a(this.aDT, this.aDU, this.aDV, this.aDW, var3, 1.0, var7, var8);
   }

   private void O(double var1) {
      double var3 = this.aDT + -0.5;
      double var5 = this.aDU + -0.5;
      double var7 = this.aDV - -1.0;
      this.aDH.z((float)(var7 - 24.0));
      this.aDH.i(new Vector2d(var3 + 12.0, var5 + (this.aDX - (double)this.aDH.ed().tZ()) / 2.0 + 1.5));
      this.aDH.b(ajd.d(Color.WHITE, (int)(255.0 * var1)));
      this.aDH.J(true);
      String var9 = this.aDH.aMA;
      if (ahh.isEnabled() && this.aDI.uL()) {
         String var10 = this.aDI.uX();
         if (var10 != null && !var10.isEmpty()) {
            this.aDH.aMA = "";
         }
      }

      this.aDH.qu();
      this.aDH.aMA = var9;
      this.l(var3 + 12.0, var5 + (this.aDX - (double)this.aDH.ed().tZ()) / 2.0 + 1.5, var1);
      if (ahh.isEnabled() && this.aDI.uL()) {
         String var31 = this.aDI.uX();
         var var11 = this.aDI.uY();
         if (var31 != null && !var31.isEmpty()) {
            float var12 = this.aDH.uu();
            float var13 = this.aDH.uv();
            int var14 = ajd.d(Color.WHITE, (int)(215.0 * var1)).getRGB();
            aDD.a(var31, (double)var12, (double)var13, var14);
            RenderUtil.d((double)var12, (double)(var13 + aDD.tZ() + 1.0F), (double)aDD.bQ(var31), 1.0, ajd.d(Color.WHITE, (int)(160.0 * var1)));
            if (var11 != null && !var11.isEmpty()) {
               StringBuilder var15 = new StringBuilder();
               int var16 = Math.min(9, var11.size());
               int var17 = this.aDI.uW();

               for (int var18 = 0; var18 < var16; var18++) {
                  if (var18 > 0) {
                     var15.append("  ");
                  }

                  String var19 = var18 + 1 + "." + (String)var11.get(var18);
                  if (var18 == var17) {
                     var15.append('[').append(var19).append(']');
                  } else {
                     var15.append(var19);
                  }
               }

               var15.append(this.aDI.vc());
               String var32 = var15.toString();
               double var33 = 6.0;
               double var21 = (double)aDD.bQ(var32) + var33 * 2.0;
               double var23 = (double)aDD.tZ() + var33 * 2.0;
               double var25 = (double)(var12 - 2.0F);
               double var27 = (double)(var13 + aDD.tZ() + 6.0F);
               double var29 = 8.0;
               this.b(gh.kV).c(() -> RenderUtil.c(var25, var27, var21, var23, var29 + 2.0, this.sj().so()));
               RenderUtil.c(var25, var27, var21, var23, var29, ajd.d(aef.su(), 190));
               aDD.a(var32, var25 + var33, var27 + var33, ajd.d(Color.WHITE, 230).getRGB());
            }
         }
      }
   }

   private void l(double var1, double var3, double var5) {
      if (ahh.isEnabled() && this.aDI.uL()) {
         String var7 = this.aDI.uX();
         if (var7 != null && !var7.isEmpty()) {
            return;
         }
      }

      String var18 = this.aDH.getText();
      if (var18 != null && !var18.isEmpty()) {
         String var8 = null;
         if (this.aDQ && !this.aDP.isEmpty()) {
            this.aEd = Math.max(0, Math.min(this.aEd, this.aDP.size() - 1));
            adi var19 = this.aDP.get(this.aEd);
            String var21 = this.aS(var18);
            String[] var26 = var21.trim().isEmpty() ? new String[0] : var21.split("\\s+");
            int var29 = var19.aER + 1;
            boolean var31 = var26.length > var29;
            String var32 = var31 ? var26[var29] : null;
            if (var32 != null && !var32.isEmpty()) {
               String var33 = var19.aEQ;
               if (var33.toLowerCase(Locale.ROOT).startsWith(var32.toLowerCase(Locale.ROOT)) && !var32.equalsIgnoreCase(var33)) {
                  var8 = var33.substring(var32.length());
               }
            } else {
               boolean var15 = var26.length <= var29;
               boolean var16 = var18.endsWith(" ");
               String var17 = var19.aEQ;
               var8 = (var15 && !var16 ? " " : "") + var17;
            }
         } else if (!this.aDN.isEmpty()) {
            int var9 = this.rG();
            int var10 = this.rH();
            if (var9 == -1 || this.aEd != var9 || this.aEf == null || !var18.startsWith(".") && !var18.startsWith("/")) {
               if (var10 == -1 || this.aEd != var10 || this.aEe == null || !var18.startsWith(".") && !var18.startsWith("/")) {
                  int var24 = this.ag(this.aEd);
                  var24 = Math.max(0, Math.min(var24, this.aDN.size() - 1));
                  adb var28 = this.aDN.get(var24);
                  String var13 = this.aS(var18);
                  String var14 = var28.aEy;
                  if ((var18.startsWith(".") || var18.startsWith("/"))
                     && var14.toLowerCase(Locale.ROOT).startsWith(var13.toLowerCase(Locale.ROOT))
                     && !var13.equalsIgnoreCase(var14)) {
                     var8 = var14.substring(var13.length());
                  }
               } else {
                  String var23 = var18.length() > 0 ? var18.substring(1) : "";
                  String var27 = this.aEe.trim();
                  if (var27.startsWith(".") || var27.startsWith("/")) {
                     var27 = var27.substring(1);
                  }

                  if (var27.toLowerCase(Locale.ROOT).startsWith(var23.toLowerCase(Locale.ROOT)) && !var23.equalsIgnoreCase(var27)) {
                     var8 = var27.substring(Math.min(var23.length(), var27.length()));
                  }
               }
            } else {
               String var11 = var18.length() > 0 ? var18.substring(1) : "";
               String var12 = this.aEf.trim();
               if (var12.startsWith(".") || var12.startsWith("/")) {
                  var12 = var12.substring(1);
               }

               if (var12.toLowerCase(Locale.ROOT).startsWith(var11.toLowerCase(Locale.ROOT)) && !var11.equalsIgnoreCase(var12)) {
                  var8 = var12.substring(Math.min(var11.length(), var12.length()));
               }
            }
         }

         if (var8 != null && !var8.isEmpty()) {
            agm var20 = this.aDH.ed();
            double var22 = var1 + (double)var20.bQ(var18);
            int var30 = ajd.d(Color.WHITE, (int)(120.0 * var5)).getRGB();
            var20.a(var8, var22, var3, var30);
         }
      }
   }

   private void P(double var1) {
      int var3 = ajd.d(Color.WHITE, (int)(155.0 * var1)).getRGB();
      String var5 = this.aS(this.aDH.getText());
      String[] var6 = var5.isEmpty() ? new String[0] : var5.split("\\s+");
      String var4;
      if (var6.length >= 2) {
         if (this.aDQ) {
            var4 = aho.cf("ui.command.palette.hint.arguments");
         } else {
            var4 = aho.cf("ui.command.palette.hint.commands");
         }
      } else if (this.aDQ) {
         var4 = aho.cf("ui.command.palette.hint.arguments");
      } else {
         var4 = aho.cf("ui.command.palette.hint.commands");
      }

      double var7 = this.aDT + -0.5 + 8.0;
      double var9 = this.aDU + -0.5 + this.aDX + 3.0;
      aDF.a(var4, var7, var9, var3);
   }

   private void a(int var1, int var2, double var3) {
      RenderUtil.c(this.aDY, this.aDZ, this.aEa, this.aEb, 8.0, ajd.d(Color.BLACK, (int)(45.0 * var3)));
      double var5 = this.aDY + 6.0;
      double var7 = this.aEa - 12.0;
      double var9 = this.aEb - 8.0;
      int var11 = this.rC();
      double var12 = Math.max(0.0, (double)var11 * 30.0 - 2.0);
      double var14 = Math.max(0.0, var12 - var9);
      this.aDJ.X(-var14);
      this.aDJ.ri();
      RenderUtil.g(this.aDY, this.aDZ, this.aEa, this.aEb);
      double var16 = this.aDZ + 5.0 + this.aDJ.un();
      int var18 = this.j(var1, var2);

      for (int var19 = 0; var19 < var11; var19++) {
         double var20 = var16 + (double)var19 * 30.0;
         double var22 = var20 + 28.0;
         if (!(var22 < this.aDZ) && !(var20 > this.aDZ + this.aEb)) {
            boolean var24 = var19 == this.aEd;
            boolean var25 = var19 == var18;
            double var26 = 1.0;
            if (var11 > 1) {
               double var28 = (double)var19 / (double)(var11 - 1);
               var26 = 1.0 - var28 * 0.35;
            }

            int var35 = var24 ? 95 : (var25 ? 60 : 38);
            var35 = (int)((double)var35 * var26);
            RenderUtil.c(var5, var20, var7, 28.0, 6.0, ajd.d(Color.WHITE, (int)((double)var35 * var3)));
            if (this.aDQ) {
               adi var29 = this.aDP.get(var19);
               this.a(var29, var5 + 8.0, var20 + 5.0, var7 - 16.0, var3);
            } else {
               int var37 = this.rG();
               int var30 = this.rH();
               if (var37 != -1 && var19 == var37) {
                  Color var38 = ajd.d(this.sj().sk(), (int)(85.0 * var3));
                  Color var39 = ajd.d(this.sj().sl(), (int)(55.0 * var3));
                  RenderUtil.a(var5, var20, var7, 28.0, 6.0, 1.0, var38, var39);
                  this.a(this.aEf, this.aEg, var5 + 8.0, var20 + 5.0, var7 - 16.0, var3);
               } else if (var30 != -1 && var19 == var30) {
                  this.a(this.aEe, var5 + 8.0, var20 + 5.0, var7 - 16.0, var3);
               } else {
                  int var31 = this.ag(var19);
                  if (var31 >= 0 && var31 < this.aDN.size()) {
                     adb var32 = this.aDN.get(var31);
                     this.a(var32, var5 + 8.0, var20 + 5.0, var7 - 16.0, var3);
                  }
               }
            }
         }
      }

      if (var11 == 0) {
         agm var33 = gc.ku.a(15, ge.kI);
         String var34 = this.rO();
         var33.c(var34, this.aDY + this.aEa / 2.0, this.aDZ + this.aEb / 2.0 - (double)var33.tZ() / 2.0, ajd.d(Color.WHITE, (int)(180.0 * var3)).getRGB());
      }

      RenderUtil.wK();
      this.aDJ.a(new Vector2d(this.aDY + this.aEa - 4.0, this.aDZ + 6.0), this.aEb - 12.0);
   }

   private void a(adb var1, double var2, double var4, double var6, double var8) {
      double var10 = var4 + (28.0 - (double)aDD.tZ()) / 2.0;
      int var12 = ajd.d(Color.WHITE, (int)(255.0 * var8)).getRGB();
      String var13 = "." + var1.aEy;
      aDD.a(var13, var2, var10, var12);
      double var14 = var2 + (double)aDD.bQ(var13) + 10.0;
      double var16 = var10 + (double)aDD.tZ() - (double)aDE.tZ() - 1.0;
      StringBuilder var18 = new StringBuilder();
      if (var1.aEA != null && !var1.aEA.isEmpty()) {
         var18.append(var1.aEA);
      }

      if (var1.aEC != null && !var1.aEC.isEmpty()) {
         if (var18.length() > 0) {
            var18.append("  ");
         }

         var18.append(var1.aEC);
      }

      if (var18.length() > 0) {
         int var19 = ajd.d(Color.WHITE, (int)(205.0 * var8)).getRGB();
         aDE.a(var18.toString(), var14, var16, var19);
         var14 += (double)aDE.bQ(var18.toString());
      }

      if (!var1.aED.isEmpty()) {
         if (var18.length() > 0) {
            var14 += (double)aDE.bQ("  ");
         }

         int var20 = ajd.d(Color.WHITE, (int)(155.0 * var8)).getRGB();
         aDE.a(var1.aED, var14, var16, var20);
      }
   }

   private void a(adi var1, double var2, double var4, double var6, double var8) {
      double var10 = var4 + (28.0 - (double)aDD.tZ()) / 2.0;
      int var12 = ajd.d(Color.WHITE, (int)(250.0 * var8)).getRGB();
      String var13 = var1.aEN;
      aDD.a(var13, var2, var10, var12);
      double var14 = var2 + (double)aDD.bQ(var13) + 10.0;
      double var16 = var10 + (double)aDD.tZ() - (double)aDE.tZ();
      if (!var1.aEO.isEmpty()) {
         int var18 = ajd.d(Color.WHITE, (int)(220.0 * var8)).getRGB();
         aDE.a(var1.aEO, var14, var16, var18);
         var14 += (double)aDE.bQ(var1.aEO);
      }

      if (!var1.aEP.isEmpty()) {
         if (!var1.aEO.isEmpty()) {
            var14 += (double)aDE.bQ("  ");
         }

         int var19 = ajd.d(Color.WHITE, (int)(155.0 * var8)).getRGB();
         aDE.a(var1.aEP, var14, var16, var19);
      }
   }

   private void Q(double var1) {
      if (!this.statusMessage.isEmpty() && !this.aDL.T(3000L)) {
         double var3 = 1.0 - (double)this.aDL.aLy() / 3000.0;
         var3 = Math.max(0.0, Math.min(1.0, var3));
         int var5 = (int)((double)this.statusColor.getAlpha() * var3);
         agm var6 = gc.ku.a(13, ge.kH);
         var6.a(this.statusMessage, this.aDT + -0.5, this.aDU + this.aDW - -0.5 - (double)var6.tZ() + 4.0, ajd.d(this.statusColor, var5).getRGB());
      }
   }

   private void rv() {
      String var1 = this.aDH.getText();
      if (var1 == null) {
         var1 = "";
      }

      if (!var1.equals(this.aEc)) {
         this.aEc = var1;
         String var2 = this.aS(var1);
         String var3 = var2.toLowerCase(Locale.ROOT);
         var var4 = new ArrayList<adb>();
         if (var3.isEmpty()) {
            var4.addAll(this.aDM);
            var4.sort((var0, var1x) -> {
               long var2x = aR(var0.aEy);
               long var4x = aR(var1x.aEy);
               return var2x != var4x ? Long.compare(var4x, var2x) : var0.aEy.compareToIgnoreCase(var1x.aEy);
            });
         } else {
            for (adb var6 : this.aDM) {
               double var7 = var6.aU(var3);
               if (var7 > 0.0) {
                  var6.aEE = var7;
                  var4.add(var6);
               }
            }

            var4.sort((var0, var1x) -> {
               int var2x = Double.compare(var1x.aEE, var0.aEE);
               if (var2x != 0) {
                  return var2x;
               } else {
                  long var3x = aR(var0.aEy);
                  long var5 = aR(var1x.aEy);
                  return var3x != var5 ? Long.compare(var5, var3x) : var0.aEy.compareToIgnoreCase(var1x.aEy);
               }
            });
         }

         this.aDN = var4;
         this.aK(var2);
         this.rB();
      }
   }

   private void rw() {
      this.aEc = null;
      this.rv();
   }

   private void aa(int var1) {
      int var2 = this.rC();
      if (var2 != 0) {
         this.aEd = Math.max(0, Math.min(var2 - 1, this.aEd + var1));
         this.rx();
      }
   }

   private void rx() {
      if (this.rC() != 0) {
         double var1 = this.aDZ + 6.0;
         double var3 = this.aDZ + this.aEb - 6.0;
         double var5 = this.aDZ + 6.0 + this.aDJ.un() + (double)this.aEd * 30.0;
         double var7 = var5 + 28.0;
         if (var5 < var1) {
            this.aDJ.W(Math.min(0.0, this.aDJ.um() + (var1 - var5)));
         } else if (var7 > var3) {
            this.aDJ.W(Math.max(this.aDJ.uo(), this.aDJ.um() - (var7 - var3)));
         }
      }
   }

   private void ry() {
      if (!this.aDQ) {
         int var1 = this.rG();
         int var2 = this.rH();
         if (var1 != -1 && this.aEd == var1) {
            this.rI();
         } else if (var2 != -1 && this.aEd == var2) {
            this.rL();
         } else if (!this.aDN.isEmpty()) {
            int var3 = this.ag(this.aEd);
            if (var3 >= 0 && var3 < this.aDN.size()) {
               adb var4 = this.aDN.get(var3);
               String var5 = "." + var4.aEy + " ";
               this.aDH.bX(var5);
               this.aDH.ar(var5.length());
               this.rw();
            }
         }
      }
   }

   private void rz() {
      String var1 = this.aDH.getText().trim();
      if (!var1.isEmpty()) {
         u var2 = a.a.i().a(var1, false);
         if (var2 == u.bs) {
            aHu.a(this.aDG);
         } else if (var2 == u.bt) {
            this.a(aho.cf("command.unknown"), new Color(255, 90, 90));
         }
      }
   }

   private boolean ab(int var1) {
      p var2 = this.rA();
      if (var2 == null) {
         return false;
      } else if (var1 == 0) {
         return false;
      } else {
         int var3 = var1 == 1 ? 0 : var1;
         this.a(var2, var3);
         return true;
      }
   }

   private boolean ac(int var1) {
      p var2 = this.rA();
      if (var2 == null) {
         return false;
      } else {
         this.a(var2, var1 - 100);
         return true;
      }
   }

   private void a(p var1, int var2) {
      String[] var3 = var1.getAliases();
      if (var3 != null && var3.length != 0) {
         String var4 = var3[0].replace(" ", "");
         String var5 = ".bind " + var4 + " " + BindCommand.c(var2);
         u var6 = a.a.i().a(var5, false);
         if (var6 == u.bs) {
            aHu.a(this.aDG);
         } else if (var6 == u.bt) {
            this.a(aho.cf("command.unknown"), new Color(255, 90, 90));
         }
      } else {
         this.a(aho.cf("command.bind.invalidmodule"), new Color(255, 90, 90));
      }
   }

   private p rA() {
      if (!this.aDR || this.aDS == null) {
         return null;
      } else if (!this.aT(this.aDS.rU())) {
         return null;
      } else {
         String[] var1 = this.aDS.rV();
         if (var1.length == 0) {
            return null;
         } else {
            String var2 = var1[0] == null ? "" : var1[0].trim();
            if (var2.isEmpty()) {
               return null;
            } else {
               if (var1.length >= 2) {
                  String var3 = var1[1] == null ? "" : var1[1].trim();
                  if (!var3.isEmpty()) {
                     return null;
                  }
               }

               return a.a.t().a(var2);
            }
         }
      }
   }

   private void a(adb var1) {
      String var2 = "." + var1.aEy;
      u var3 = a.a.i().a(var2, false);
      if (var3 == u.bs) {
         aHu.a(this.aDG);
      } else {
         this.a(aho.cf("command.unknown"), new Color(255, 90, 90));
      }
   }

   private void aK(String var1) {
      this.aDP = Collections.emptyList();
      this.aDQ = false;
      this.aDR = false;
      this.aDS = null;
      String var2 = this.aDH.getText();
      if (var2 == null) {
         var2 = "";
      }

      if (var2.isEmpty()) {
         this.rB();
      } else {
         String var3 = var2;
         char var4 = this.aP(var2);
         if (var4 != 0 && var2.startsWith(String.valueOf(var4))) {
            var3 = var2.substring(1);
         }

         boolean var5 = var3.endsWith(" ");
         String var6 = var3.trim();
         if (var6.isEmpty()) {
            this.rB();
         } else {
            String[] var7 = var6.split("\\s+");
            if (var7.length == 0) {
               this.rB();
            } else {
               String var8 = var7[0];
               adk var9 = this.aDO.get(var8.toLowerCase(Locale.ROOT));
               if (var9 == null) {
                  this.rB();
               } else {
                  var var10 = new ArrayList<String>();
                  if (var7.length == 1) {
                     var10.add(var7[0].length() == var6.length() ? "" : var6.substring(var7[0].length()).trim());
                  } else {
                     var10.addAll(Arrays.asList(var7).subList(1, var7.length));
                     if (var5) {
                        var10.add("");
                     }
                  }

                  String[] var11 = var10.toArray(new String[0]);
                  adj var12 = new adj(var8, var11, var6);
                  this.aDR = true;
                  this.aDS = var12;

                  try {
                     var9.a(var12);
                  } catch (Throwable var14) {
                  }

                  var var13 = var9.b(var12);
                  this.aDP = var13 == null ? Collections.emptyList() : var13;
                  this.aDQ = !this.aDP.isEmpty();
                  this.rB();
               }
            }
         }
      }
   }

   private void rB() {
      int var1 = this.rC();
      if (var1 <= 0) {
         this.aEd = 0;
         this.aDJ.W(0.0);
      } else {
         this.aEd = Math.max(0, Math.min(this.aEd, var1 - 1));
      }
   }

   private int rC() {
      if (this.aDQ) {
         return this.aDP.size();
      } else {
         int var1 = 0;
         if (this.aEf != null) {
            var1++;
         }

         if (this.aEh && this.aEe != null) {
            var1++;
         }

         return this.aDN.size() + var1;
      }
   }

   private void rD() {
      if (!this.aDQ) {
         String var1 = this.aS(this.aDH.getText());
         boolean var2 = var1 == null || var1.isEmpty();
         if (!var2) {
            if (this.aEl && this.aEk && !this.aEj && this.aEi != null) {
               try {
                  aft.ts().bJ(this.aEi);
               } catch (Throwable var25) {
               }
            }

            this.aEk = false;
            this.aEj = false;
            this.aEl = false;
            this.aEm = 0L;
            this.aEf = null;
            this.aEg = null;
            this.aEi = null;
         } else {
            this.aEl = true;

            try {
               aft var3 = aft.ts();
               long var4 = System.currentTimeMillis();
               long var6 = var3.tz();
               boolean var8 = var6 > 0L && var4 - var6 <= 60000L;
               if (this.aEk && this.aEf != null && this.aEi != null && !this.aEj && !var8 && var4 - this.aEn < 1000L) {
                  return;
               }

               this.aEf = null;
               this.aEg = null;
               this.aEi = null;
               if (var8) {
                  String var11 = this.aM(var3.tA());
                  String var12 = "serverJoin.configLoad" + (var11 == null ? "" : ":" + var11.toLowerCase(Locale.ROOT));
                  String var13 = var3.tw();
                  long var14 = var3.ty();
                  boolean var16 = var11 != null && var13 != null && var11.equalsIgnoreCase(var13) && var14 > 0L && var14 >= var6;
                  if (!var16 && var3.bG(var12)) {
                     this.aEi = var12;
                     String var33 = this.aL("config");
                     this.aEf = var11 == null ? var33 + " load " : var33 + " load " + var11;
                     this.aEg = "ui.command.palette.suggested.reason.serverJoin";
                     var3.bH(var12);
                     this.aEk = true;
                     this.aEn = var4;
                     return;
                  }
               }

               boolean var28 = var3.c("cmd:bind", 30000L);
               boolean var29 = var3.c("cmd:toggle", 30000L);
               boolean var30 = var3.c("cmd:module", 30000L);
               boolean var31 = var3.c("cmd:friend", 30000L);
               String var15 = var3.tw();
               String var32 = var3.tx();
               long var17 = var3.ty();
               if (var15 != null
                  && !var15.trim().isEmpty()
                  && var32 != null
                  && !var32.trim().isEmpty()
                  && !"latest".equalsIgnoreCase(var15.trim())
                  && (var17 <= 0L || System.currentTimeMillis() - var17 >= 7500L)) {
                  String var19 = a(agg.b(false, false));
                  boolean var20 = var19 != null && !var19.equals(var32);
                  if (var20) {
                     if (this.aEm == 0L) {
                        this.aEm = System.currentTimeMillis();
                     }
                  } else {
                     this.aEm = 0L;
                  }

                  if (var20) {
                     String var21 = "config.save.dirty:" + var15.trim().toLowerCase(Locale.ROOT);
                     if (var3.bG(var21)) {
                        this.aEi = var21;
                        this.aEf = this.aL("config") + " save " + var15.trim();
                        this.aEg = "ui.command.palette.suggested.reason.dirtyConfig";
                        var3.bH(var21);
                        this.aEk = true;
                        this.aEn = var4;
                        return;
                     }
                  }
               }

               try {
                  long var34 = var3.tC();
                  int var46 = var3.tD();
                  if (var34 >= 180000L
                     && var46 >= 6
                     && var15 != null
                     && !var15.trim().isEmpty()
                     && var32 != null
                     && !var32.trim().isEmpty()
                     && !"latest".equalsIgnoreCase(var15.trim())) {
                     String var22 = a(agg.b(false, false));
                     boolean var23 = var22 != null && !var22.equals(var32);
                     if (var23) {
                        String var24 = "config.save.big:" + var15.trim().toLowerCase(Locale.ROOT);
                        if (var3.bG(var24)) {
                           this.aEi = var24;
                           this.aEf = this.aL("config") + " save " + var15.trim();
                           this.aEg = "ui.command.palette.suggested.reason.dirtyConfig";
                           var3.bH(var24);
                           this.aEk = true;
                           this.aEn = var4;
                           return;
                        }
                     }
                  }
               } catch (Throwable var26) {
               }

               if (var28) {
                  for (acw var47 : this.ad(6)) {
                     String var51 = "bind.unbound:" + var47.aEq;
                     if (var3.bG(var51)) {
                        this.aEi = var51;
                        this.aEf = this.aL("bind") + " " + var47.aEp;
                        this.aEg = "ui.command.palette.suggested.reason.bindUnboundFrequent";
                        var3.bH(var51);
                        this.aEk = true;
                        this.aEn = var4;
                        return;
                     }
                  }
               }

               if (var29) {
                  for (ade var48 : this.ae(6)) {
                     String var52 = "toggle.recent:" + var48.aEI;
                     if (var3.bG(var52)) {
                        this.aEi = var52;
                        this.aEf = this.aL("toggle") + " " + var48.aEH;
                        this.aEg = "ui.command.palette.suggested.reason.toggleRecent";
                        var3.bH(var52);
                        this.aEk = true;
                        this.aEn = var4;
                        return;
                     }
                  }
               }

               if (var30) {
                  for (ade var49 : this.af(6)) {
                     String var53 = "module.recent:" + var49.aEI;
                     if (var3.bG(var53)) {
                        this.aEi = var53;
                        this.aEf = this.aL("module") + " " + var49.aEH;
                        this.aEg = "ui.command.palette.suggested.reason.moduleRecent";
                        var3.bH(var53);
                        this.aEk = true;
                        this.aEn = var4;
                        return;
                     }
                  }
               }

               if (var31) {
                  String var38 = "friend.recent";
                  if (var3.bG(var38)) {
                     this.aEi = var38;
                     this.aEf = this.aL("friend") + " ";
                     this.aEg = "ui.command.palette.suggested.reason.friendRecent";
                     var3.bH(var38);
                     this.aEk = true;
                     this.aEn = var4;
                     return;
                  }
               }

               if (var3.c("cmd:config", 30000L)) {
                  String var39 = this.rE();
                  if (var39 != null && (var17 == 0L || System.currentTimeMillis() - var17 > 120000L)) {
                     String var44 = "config.load.mostUsed";
                     if (var3.bG(var44)) {
                        this.aEi = var44;
                        String var50 = this.aL("config");
                        this.aEf = var50 + var39.substring(".config".length());
                        this.aEg = "ui.command.palette.suggested.reason.mostUsedConfig";
                        var3.bH(var44);
                        this.aEk = true;
                        this.aEn = var4;
                        return;
                     }
                  }
               }

               String var40 = this.rK();
               if (var40 != null && !var40.isEmpty()) {
                  String var45 = "cmd.mostUsed";
                  if (var3.bG(var45)) {
                     this.aEi = var45;
                     this.aEf = "." + var40;
                     this.aEg = "ui.command.palette.suggested.reason.mostUsed";
                     var3.bH(var45);
                     this.aEk = true;
                     this.aEn = var4;
                  }
               }

               if (this.aEf == null) {
                  if (var40 != null && !var40.isEmpty()) {
                     this.aEi = "cmd.mostUsed";
                     this.aEf = "." + var40;
                     this.aEg = "ui.command.palette.suggested.reason.mostUsed";
                     this.aEk = true;
                     this.aEn = var4;
                  } else if (!this.aDN.isEmpty()) {
                     this.aEi = "cmd.topResult";
                     this.aEf = "." + this.aDN.get(0).aEy;
                     this.aEg = "ui.command.palette.suggested.reason.mostUsed";
                     this.aEk = true;
                     this.aEn = var4;
                  }
               }
            } catch (Throwable var27) {
               this.aEf = null;
               this.aEg = null;
               this.aEi = null;
            }
         }
      }
   }

   private String aL(String var1) {
      try {
         if (var1 != null && !var1.isEmpty()) {
            Command var2 = a.a.i().b(var1);
            if (var2 == null) {
               return "." + var1;
            } else {
               String[] var3 = var2.getExpressions();
               String var4 = aft.ts().a(var1, var3);
               if (var4 == null || var4.trim().isEmpty()) {
                  var4 = var1;
               }

               return "." + var4.trim();
            }
         } else {
            return ".";
         }
      } catch (Throwable var5) {
         return "." + (var1 == null ? "" : var1);
      }
   }

   private String aM(String var1) {
      try {
         String var2 = var1 == null ? "" : var1.trim().toLowerCase(Locale.ROOT);
         if (var2.isEmpty()) {
            return null;
         } else {
            int var3 = var2.indexOf(58);
            if (var3 > 0) {
               var2 = var2.substring(0, var3);
            }

            if (var2.isEmpty()) {
               return null;
            } else {
               String[] var4 = this.aN(var2);
               if (var4.length == 0) {
                  return null;
               } else {
                  String var5 = null;
                  int var6 = -1;
                  long var7 = -1L;

                  for (agg var10 : a.a.p()) {
                     if (var10 != null && var10.getName() != null) {
                        String var11 = var10.getName().trim();
                        if (!var11.isEmpty() && !"latest".equalsIgnoreCase(var11)) {
                           String var12 = var11.toLowerCase(Locale.ROOT);
                           String[] var13 = this.aN(var12);
                           if (var13.length != 0) {
                              int var14 = this.a(var4, var13, var12);
                              if (var14 >= 2) {
                                 long var15 = aft.ts().bA("config.load:" + var12);
                                 if (var15 > var7 || var15 == var7 && var14 > var6) {
                                    var7 = var15;
                                    var6 = var14;
                                    var5 = var11;
                                 }
                              }
                           }
                        }
                     }
                  }

                  return var5;
               }
            }
         }
      } catch (Throwable var17) {
         return null;
      }
   }

   private String[] aN(String var1) {
      if (var1 == null) {
         return new String[0];
      } else {
         String var2 = var1.replace("https://", "").replace("http://", "").replace("www.", "");
         var2 = var2.replaceAll("[^a-z0-9]+", " ");
         var2 = var2.trim();
         if (var2.isEmpty()) {
            return new String[0];
         } else {
            String[] var3 = var2.split("\\s+");
            var var4 = new ArrayList<String>();

            for (String var8 : var3) {
               if (var8 != null
                  && var8.length() >= 3
                  && !var8.equals("play")
                  && !var8.equals("mc")
                  && !var8.equals("server")
                  && !var8.equals("net")
                  && !var8.equals("com")
                  && !var8.equals("org")) {
                  var4.add(var8);
               }
            }

            return var4.toArray(new String[0]);
         }
      }
   }

   private int a(String[] var1, String[] var2, String var3) {
      byte var4 = 0;

      for (String var8 : var1) {
         for (String var12 : var2) {
            if (var8.equals(var12)) {
               var4 += 3;
               break;
            }

            if (var12.startsWith(var8) || var8.startsWith(var12)) {
               var4 += 2;
               break;
            }
         }

         if (var3.contains(var8)) {
            var4 += 2;
         }
      }

      return var4;
   }

   private List<acw> ad(int var1) {
      try {
         if (var1 <= 0) {
            return Collections.emptyList();
         } else {
            aft var2 = aft.ts();
            var var3 = new ArrayList<acw>();

            for (gj var5 : a.a.g().eh()) {
               if (var5 != null && var5.getKey() == 0 && !(var5 instanceof InterfaceModule)) {
                  String var6 = null;
                  String var7 = null;
                  long var8 = 0L;
                  var var10 = new ArrayList<String>();

                  try {
                     String[] var11 = var5.getAliases();
                     if (var11 != null) {
                        for (String var15 : var11) {
                           if (var15 != null) {
                              String var16 = var15.replace(" ", "").trim();
                              if (!var16.isEmpty()) {
                                 var10.add(var16);
                              }
                           }
                        }
                     }
                  } catch (Throwable var19) {
                  }

                  String var21 = var5.getName();
                  if (var21 != null) {
                     String var22 = var21.replace(" ", "").trim();
                     if (!var22.isEmpty()) {
                        var10.add(var22);
                     }
                  }

                  var var23 = new HashSet();
                  var var24 = new ArrayList();

                  for (String var27 : (Iterable<String>)(Object)(var10)) {
                     String var29 = var27.toLowerCase(Locale.ROOT);
                     if (var23.add(var29)) {
                        var24.add(var27);
                     }
                  }

                  for (String var28 : (Iterable<String>)(Object)(var24)) {
                     String var30 = var28.toLowerCase(Locale.ROOT);
                     long var17 = 0L;
                     var17 += var2.bA("bind.target:" + var30) * 3L;
                     var17 += var2.bA("arg:toggle:0:" + var30) * 2L;
                     var17 += var2.bA("arg:bind:0:" + var30);
                     if (var17 > var8) {
                        var8 = var17;
                        var6 = var28;
                        var7 = var30;
                     }
                  }

                  if (var6 != null && var7 != null && var8 > 0L) {
                     var3.add(new acw(var6, var7, var8));
                  }
               }
            }

            var3.sort((var0, var1x) -> Long.compare(var1x.aEr, var0.aEr));
            return var3.size() > var1 ? new ArrayList<>(var3.subList(0, var1)) : var3;
         }
      } catch (Throwable var20) {
         return Collections.emptyList();
      }
   }

   private List<ade> ae(int var1) {
      return this.a("arg:toggle:0:", 2L, 1L, var1, true);
   }

   private List<ade> af(int var1) {
      return this.a("arg:module:0:", 1L, 0L, var1, false);
   }

   private List<ade> a(String var1, long var2, long var4, int var6, boolean var7) {
      try {
         if (var6 <= 0) {
            return Collections.emptyList();
         } else {
            aft var8 = aft.ts();
            var var9 = new ArrayList<ade>();

            for (gj var11 : a.a.g().eh()) {
               if (var11 != null && !(var11 instanceof InterfaceModule)) {
                  var var12 = this.m(var11);
                  if (!var12.isEmpty()) {
                     String var13 = null;
                     String var14 = null;
                     long var15 = 0L;
                     long var17 = 0L;

                     for (String var20 : var12) {
                        String var21 = var20.toLowerCase(Locale.ROOT);
                        long var22 = var8.bA(var1 + var21);
                        long var24 = var4 > 0L ? var8.bA("arg:toggle:0:" + var21) : 0L;
                        long var26 = var22 * var2 + var24 * var4;
                        var17 += var26;
                        if (var26 > var15) {
                           var15 = var26;
                           var13 = var20;
                           var14 = var21;
                        }
                     }

                     if (var13 != null && var14 != null && var17 > 0L) {
                        var9.add(new ade(var13, var14, var17, var11.isEnabled()));
                     }
                  }
               }
            }

            var9.sort((var1x, var2x) -> {
               if (var7 && var1x.aEK != var2x.aEK) {
                  return var1x.aEK ? 1 : -1;
               } else {
                  return Long.compare(var2x.aEJ, var1x.aEJ);
               }
            });
            return var9.size() > var6 ? new ArrayList<>(var9.subList(0, var6)) : var9;
         }
      } catch (Throwable var28) {
         return Collections.emptyList();
      }
   }

   private List<String> m(gj var1) {
      var var2 = new ArrayList();

      try {
         String[] var3 = var1.getAliases();
         if (var3 != null) {
            for (String var7 : var3) {
               if (var7 != null) {
                  String var8 = var7.replace(" ", "").trim();
                  if (!var8.isEmpty()) {
                     var2.add(var8);
                  }
               }
            }
         }
      } catch (Throwable var9) {
      }

      String var10 = var1.getName();
      if (var10 != null) {
         String var11 = var10.replace(" ", "").trim();
         if (!var11.isEmpty()) {
            var2.add(var11);
         }
      }

      var var12 = new HashSet();
      var var13 = new ArrayList();

      for (String var15 : (Iterable<String>)(Object)(var2)) {
         String var16 = var15.toLowerCase(Locale.ROOT);
         if (var12.add(var16)) {
            var13.add(var15);
         }
      }

      return var13;
   }

   private String rE() {
      try {
         aft var1 = aft.ts();
         var var2 = var1.j("config.load:", 8);
         if (var2 == null || var2.isEmpty()) {
            return null;
         }

         for (String var4 : var2) {
            String var5 = this.r(var4, "config.load:");
            if (var5 != null && !var5.isEmpty() && !"latest".equalsIgnoreCase(var5)) {
               for (agg var7 : a.a.p()) {
                  if (var7 != null && var7.getName() != null && !"latest".equalsIgnoreCase(var7.getName()) && var7.getName().equalsIgnoreCase(var5)) {
                     return ".config load " + var7.getName();
                  }
               }

               return ".config load " + var5;
            }
         }
      } catch (Throwable var8) {
      }

      return null;
   }

   private String r(String var1, String var2) {
      if (var1 == null || var2 == null) {
         return null;
      } else {
         return !var1.startsWith(var2) ? null : var1.substring(var2.length());
      }
   }

   private static String a(JsonObject var0) {
      try {
         if (var0 == null) {
            return null;
         } else {
            JsonObject var1 = var0.deepCopy();
            var1.remove("Metadata");
            var1.remove("theme");
            String var2 = a.a.A().toJson(var1);
            return aO(var2);
         }
      } catch (Throwable var3) {
         return null;
      }
   }

   private static String aO(String var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            MessageDigest var1 = MessageDigest.getInstance("SHA-256");
            byte[] var2 = var1.digest(var0.getBytes(StandardCharsets.UTF_8));
            StringBuilder var3 = new StringBuilder(var2.length * 2);

            for (byte var7 : var2) {
               var3.append(String.format("%02x", var7));
            }

            return var3.toString();
         } catch (Throwable var8) {
            return null;
         }
      }
   }

   private void rF() {
      if (this.aDQ) {
         this.aEh = false;
      } else {
         String var1 = this.aS(this.aDH.getText());
         if (var1 != null && !var1.isEmpty()) {
            this.aEh = false;
         } else {
            try {
               String var2 = aft.ts().tv();
               if (var2 == null) {
                  this.aEh = false;
                  return;
               }

               var2 = var2.trim();
               if (var2.isEmpty()) {
                  this.aEh = false;
                  return;
               }

               String var3 = this.aS(var2).toLowerCase(Locale.ROOT).trim();
               String[] var4 = var3.isEmpty() ? new String[0] : var3.split("\\s+");
               if (var4.length >= 3 && "load".equalsIgnoreCase(var4[1]) && "latest".equalsIgnoreCase(var4[2])) {
                  try {
                     Command var5 = a.a.i().b("config");
                     if (var5 != null) {
                        String var6 = var4[0];

                        for (String var10 : var5.getExpressions()) {
                           if (var10 != null && var10.trim().equalsIgnoreCase(var6)) {
                              this.aEh = false;
                              return;
                           }
                        }
                     }
                  } catch (Throwable var11) {
                  }
               }

               if (!var2.startsWith(".") && !var2.startsWith("/")) {
                  var2 = "." + var2;
               }

               this.aEe = var2;
               this.aEh = true;
            } catch (Throwable var12) {
               this.aEh = false;
            }
         }
      }
   }

   private int rG() {
      if (this.aDQ) {
         return -1;
      } else {
         return this.aEf == null ? -1 : 0;
      }
   }

   private int rH() {
      if (this.aDQ) {
         return -1;
      } else if (this.aEh && this.aEe != null) {
         int var1 = this.rG();
         if (var1 != -1) {
            return 1;
         } else {
            return this.aDN.isEmpty() ? 0 : 1;
         }
      } else {
         return -1;
      }
   }

   private int ag(int var1) {
      int var2 = this.rG();
      if (var2 != -1 && var1 == var2) {
         return -1;
      } else {
         int var3 = this.rH();
         if (var3 == -1) {
            return var1;
         } else if (var1 == var3) {
            return -1;
         } else {
            int var4 = 0;
            if (var2 != -1 && var1 > var2) {
               var4++;
            }

            if (var3 != -1 && var1 > var3) {
               var4++;
            }

            return var1 - var4;
         }
      }
   }

   private void rI() {
      if (this.aEf != null) {
         if (this.aEi != null) {
            try {
               aft.ts().bI(this.aEi);
            } catch (Throwable var2) {
            }
         }

         this.aEj = true;
         String var1 = this.aEf;
         if (!var1.endsWith(" ")) {
            var1 = var1 + " ";
         }

         this.aDH.bX(var1);
         this.aDH.ar(var1.length());
         this.rw();
      }
   }

   private void rJ() {
      if (this.aEf != null) {
         if (this.aEi != null) {
            try {
               aft.ts().bI(this.aEi);
            } catch (Throwable var2) {
            }
         }

         this.aEj = true;
         u var1 = a.a.i().a(this.aEf, false);
         if (var1 == u.bs) {
            aHu.a(this.aDG);
         } else {
            this.a(aho.cf("command.unknown"), new Color(255, 90, 90));
         }
      }
   }

   private void a(String var1, String var2, double var3, double var5, double var7, double var9) {
      if (var1 != null) {
         double var11 = var5 + (28.0 - (double)aDD.tZ()) / 2.0;
         int var13 = ajd.d(Color.WHITE, (int)(255.0 * var9)).getRGB();
         String var14 = aho.cf("ui.command.palette.suggested.meta");
         int var15 = ajd.d(Color.WHITE, (int)(175.0 * var9)).getRGB();
         double var16 = (double)aDE.bQ(var14);
         double var18 = var3 + Math.max(0.0, var7 - var16);
         double var20 = var11 + (double)aDD.tZ() - (double)aDE.tZ() - 1.0;
         aDE.a(var14, var18, var20, var15);
         String var22 = var2 == null ? "" : aho.cf(var2);
         if (var2 != null && var2.equals(var22)) {
            var22 = "";
         }

         double var23 = Math.max(0.0, var7 - var16 - 10.0);
         String var25 = this.a(aDD, var1, var23);
         aDD.a(var25, var3, var11, var13);
         if (!var22.isEmpty()) {
            double var26 = var3 + (double)aDD.bQ(var25) + 10.0;
            double var28 = Math.max(0.0, var18 - var26 - 10.0);
            String var30 = this.a(aDE, var22, var28);
            int var31 = ajd.d(Color.WHITE, (int)(160.0 * var9)).getRGB();
            aDE.a(var30, var26, var20, var31);
         }
      }
   }

   private String rK() {
      try {
         String var1 = null;
         long var2 = 0L;

         for (adb var5 : this.aDM) {
            if (var5 != null && var5.aEy != null) {
               long var6 = aR(var5.aEy);
               if (var6 > var2) {
                  var2 = var6;
                  var1 = var5.aEy;
               }
            }
         }

         return var1;
      } catch (Throwable var8) {
         return null;
      }
   }

   private void rL() {
      if (this.aEe != null) {
         String var1 = this.aEe;
         if (!var1.endsWith(" ")) {
            var1 = var1 + " ";
         }

         this.aDH.bX(var1);
         this.aDH.ar(var1.length());
         this.rw();
      }
   }

   private void rM() {
      if (this.aEe != null) {
         u var1 = a.a.i().a(this.aEe, false);
         if (var1 == u.bs) {
            aHu.a(this.aDG);
         } else {
            this.a(aho.cf("command.unknown"), new Color(255, 90, 90));
         }
      }
   }

   private void a(String var1, double var2, double var4, double var6, double var8) {
      if (var1 != null) {
         double var10 = var4 + (28.0 - (double)aDD.tZ()) / 2.0;
         int var12 = ajd.d(Color.WHITE, (int)(255.0 * var8)).getRGB();
         String var13 = aho.cf("ui.command.palette.previous.meta");
         int var14 = ajd.d(Color.WHITE, (int)(165.0 * var8)).getRGB();
         double var15 = (double)aDE.bQ(var13);
         double var17 = var2 + Math.max(0.0, var6 - var15);
         double var19 = var10 + (double)aDD.tZ() - (double)aDE.tZ() - 1.0;
         aDE.a(var13, var17, var19, var14);
         double var21 = Math.max(0.0, var6 - var15 - 10.0);
         String var23 = this.a(aDD, var1, var21);
         aDD.a(var23, var2, var10, var12);
      }
   }

   private String a(agm var1, String var2, double var3) {
      if (var2 == null) {
         return "";
      } else if (var3 <= 0.0) {
         return "";
      } else if ((double)var1.bQ(var2) <= var3) {
         return var2;
      } else {
         String var5 = "…";
         if ((double)var1.bQ(var5) > var3) {
            return "";
         } else {
            int var6 = 0;
            int var7 = var2.length();

            while (var6 < var7) {
               int var8 = var6 + var7 + 1 >>> 1;
               String var9 = var2.substring(0, var8) + var5;
               if ((double)var1.bQ(var9) <= var3) {
                  var6 = var8;
               } else {
                  var7 = var8 - 1;
               }
            }

            return var2.substring(0, var6) + var5;
         }
      }
   }

   private void rN() {
      if (this.aDQ && !this.aDP.isEmpty()) {
         this.aEd = Math.max(0, Math.min(this.aEd, this.aDP.size() - 1));
         this.a(this.aDP.get(this.aEd));
      }
   }

   private void a(adi var1) {
      if (var1 != null) {
         this.a(var1.aER, var1.aEQ, var1.aES);
      }
   }

   private void a(int var1, String var2, boolean var3) {
      String var4 = this.aDH.getText();
      if (var4 == null) {
         var4 = "";
      }

      char var5 = this.aP(var4);
      String var6 = this.aS(var4);
      if (!var6.isEmpty()) {
         var var7 = new ArrayList<>(Arrays.asList(var6.split("\\s+")));

         while (var7.size() <= var1 + 1) {
            var7.add("");
         }

         var7.set(var1 + 1, var2);
         var var8 = new ArrayList();

         for (String var10 : var7) {
            if (var10 != null && !var10.isEmpty()) {
               var8.add(var10);
            }
         }

         String var11 = String.join(" ", var8);
         if (var5 != 0) {
            var11 = var5 + var11;
         }

         if (var3) {
            var11 = var11 + " ";
         }

         this.aDH.bX(var11);
         this.aDH.ar(var11.length());
         this.rw();
      }
   }

   private char aP(String var1) {
      if (var1 == null) {
         return '\u0000';
      } else {
         String var2 = var1.trim();
         if (var2.startsWith(".")) {
            return '.';
         } else {
            return (char)(var2.startsWith("/") ? '/' : '\u0000');
         }
      }
   }

   private void a(String var1, Color var2) {
      this.statusMessage = var1;
      this.statusColor = var2;
      this.aDL.aX();
   }

   static String aQ(String var0) {
      if (var0 == null) {
         return "";
      } else {
         String var1 = var0.trim();
         if (var1.isEmpty()) {
            return "";
         } else {
            try {
               Command var2 = a.a.i().b(var1);
               if (var2 != null) {
                  String[] var3 = var2.getExpressions();
                  if (var3 != null && var3.length > 0 && var3[0] != null && !var3[0].trim().isEmpty()) {
                     return var3[0].trim().toLowerCase(Locale.ROOT);
                  }
               }
            } catch (Throwable var4) {
            }

            return var1.toLowerCase(Locale.ROOT);
         }
      }
   }

   private static long aR(String var0) {
      return var0 != null && !var0.trim().isEmpty() ? aft.ts().bA("cmd:" + var0.trim().toLowerCase(Locale.ROOT)) : 0L;
   }

   static long b(String var0, int var1, String var2) {
      if (var0 == null || var0.isEmpty()) {
         return 0L;
      } else if (var1 < 0) {
         return 0L;
      } else if (var2 == null) {
         return 0L;
      } else {
         String var3 = var2.trim();
         if (var3.isEmpty()) {
            return 0L;
         } else {
            String var4 = var0.toLowerCase(Locale.ROOT);
            String var5 = var3.toLowerCase(Locale.ROOT);
            return aft.ts().bA("arg:" + var4 + ":" + var1 + ":" + var5);
         }
      }
   }

   private int j(int var1, int var2) {
      if (!ael.a(this.aDY, this.aDZ, this.aEa, this.aEb, var1, var2)) {
         return -1;
      } else {
         int var3 = this.rC();
         if (var3 == 0) {
            return -1;
         } else {
            double var4 = this.aDZ + 6.0 + this.aDJ.un();

            for (int var6 = 0; var6 < var3; var6++) {
               double var7 = var4 + (double)var6 * 30.0;
               if ((double)var2 >= var7 && (double)var2 <= var7 + 28.0) {
                  return var6;
               }
            }

            return -1;
         }
      }
   }

   private String aS(String var1) {
      if (var1 == null) {
         return "";
      } else {
         String var2 = var1.trim();
         if (var2.startsWith(".") || var2.startsWith("/")) {
            var2 = var2.substring(1);
         }

         return var2;
      }
   }

   private String rO() {
      if (this.aDR && this.aDS != null) {
         String var1 = this.aDS.rU().toLowerCase(Locale.ROOT);
         String[] var2 = this.aDS.rV();
         if ((var1.equals("spotify") || var1.equals("music")) && var2.length >= 1 && !var2[0].isEmpty()) {
            return "Paste in the respective ID from the API dashboard";
         } else if ((var1.equals("bind") || var1.equals("binds") || var1.equals("keybind") || var1.equals("b")) && this.rA() != null) {
            return "In game, press any key or mouse button to bind, or Escape for NONE";
         } else {
            return (var1.equals("clip") || var1.equals("vclip") || var1.equals("hclip")) && var2.length >= 1 && !var2[0].isEmpty()
               ? "Type a number distance and press, Enter to clip"
               : aho.cf("ui.command.palette.empty");
         }
      } else {
         return aho.cf("ui.command.palette.empty");
      }
   }

   private void rP() {
      acx var1 = new acx();
      this.a(var1, "bind", "binds", "keybind", "b");
      ada var2 = new ada();
      this.a(var2, "config", "configs", "cfg", "settings", "c");
      adc var3 = new adc();
      this.a(var3, "friend", "setfriend", "f");
      adl var4 = new adl();
      this.a(var4, "target", "settarget");
      adm var5 = new adm();
      this.a(var5, "toggle", "t");
      adg var6 = new adg();
      this.a(var6, "script", "scripts", "js");
      adh var7 = new adh();
      this.a(var7, "spotify", "music");
      add var8 = new add();
      this.a(var8, "insults", "killinsults", "insult");
      acz var9 = new acz();
      this.a(var9, "clip", "vclip", "hclip");
      adf var10 = new adf();
      this.a(var10, "module", "modules");
   }

   private void a(adk var1, String... var2) {
      for (String var6 : var2) {
         this.aDO.put(var6.toLowerCase(Locale.ROOT), var1);
      }
   }

   private boolean aT(String var1) {
      if (var1 == null) {
         return false;
      } else {
         String var2 = var1.trim().toLowerCase(Locale.ROOT);
         return var2.equals("bind") || var2.equals("binds") || var2.equals("keybind") || var2.equals("b");
      }
   }
}
