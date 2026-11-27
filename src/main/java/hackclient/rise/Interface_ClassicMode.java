package hackclient.rise;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Interface_ClassicMode extends aks<InterfaceModule> {
   private final BooleanModeValue avE = new zd(this, "ArrayList Color Mode", this);
   private final BooleanModeValue avF = new ze(this, "ArrayList Alignment", this);
   private final BooleanValue avG = new BooleanValue("Arraylist Side Bar", this, false);
   private final BooleanValue avH = new BooleanValue("Arraylist Background", this, false);
   private final BooleanValue avI = new BooleanValue("Show Fps", this, false);
   private final BooleanValue avJ = new BooleanValue("Show Time", this, false);
   private final BooleanValue avK = new BooleanValue("Show Ping", this, false);
   private final BooleanValue avL = new BooleanValue("Show Coordinates", this, true);
   private final StringValue avM = new StringValue("Custom Client Name", this, "Rise");
   @EventLink
   public final dk<ft> avN = var1x -> {
      if (aHu != null && !aHu.aLB.bNq && aHu.bkd != null && aHu.bki != null) {
         Object var2x = a.a.d() == ahn.aQm ? gc.ku.a(18, ge.kI) : aHu.fontRendererObj;
         int var3 = 0;
         Color[] var4 = new Color[]{new Color(91, 206, 250), new Color(245, 169, 184), Color.WHITE, new Color(245, 169, 184)};
         int var5 = 0;
         this.xk().n(((agm)var2x).tZ() + 2.0F);
         this.xk().a((agm)var2x);
         this.xk().o(3.0F);
         double var6 = (double)(aHu.ka.getScaledHeight() - 10);
         String var8 = String.valueOf(Math.round(aHu.bki.gW));
         String var9 = String.valueOf(Math.round(aHu.bki.gX));
         String var10 = String.valueOf(Math.round(aHu.bki.gY));

         for (zx var12 : this.xk().mx()) {
            if (var12.awt != 0.0F) {
               boolean var13 = !var12.getTag().isEmpty() && this.xk().arm.xq();
               double var14 = var12.oc().getX();
               double var16 = var12.oc().getY();
               if (this.avF.xq().getName().equals("Left")) {
                  var16 = var12.oc().getY() + (double)((agm)var2x).tZ() + 2.0;
                  if (this.avG.xq()) {
                     var14 = (double)(3.0F + var12.awt - 8.0F);
                  } else {
                     var14 = (double)(3.0F + var12.awt - 10.0F);
                  }
               }

               Color var18;
               Color var19;
               label86: {
                  label85: {
                     var18 = var12.oh();
                     var19 = this.sj().sk();
                     String var20 = this.avE.xq().getName();
                     byte var21 = -1;
                     switch (var20.hashCode()) {
                        case -1656737386:
                           if (!var20.equals("Rainbow")) {
                              break label86;
                           }

                           boolean var24 = true;
                           break;
                        case 2181788:
                           if (!var20.equals("Fade")) {
                              break label86;
                           }

                           boolean var23 = false;
                           break label85;
                        case 81068680:
                           if (!var20.equals("Trans")) {
                              break label86;
                           }

                           var21 = 2;
                        default:
                           switch (var21) {
                              case 0:
                                 break label85;
                              case 1:
                                 break;
                              case 2:
                                 var18 = var4[var5];
                              default:
                                 break label86;
                           }
                     }

                     var19 = new Color(R(500 * var3 / 6));
                     break label86;
                  }

                  var19 = this.sj().k(new Vector2d(0.0, var12.oc().getY()));
               }

               if (this.avH.xq()) {
                  RenderUtil.d(var14 - 2.0, var16 - 2.0, (double)(var12.awv + var12.aww + 4.0F), (double)this.xk().arD, aef.su());
               }

               if (this.avG.xq()) {
                  if (this.avF.xq().getName().equals("Left")) {
                     RenderUtil.d(var14 - (double)(this.avH.xq() ? 2 : 3), var16 - 2.0, 1.0, (double)this.xk().arD, var19);
                  } else {
                     RenderUtil.d(var14 + (double)(var12.awv + var12.aww) + 2.0, var16 - 2.0, 1.0, (double)this.xk().arD, var19);
                  }
               }

               ((agm)var2x).b(var12.getDisplayName(), var14, var16, var18.getRGB());
               var3++;
               var5 = (var5 + 1) % var4.length;
               if (var13) {
                  ((agm)var2x).b(var12.ok(), var14 + (double)var12.of() + 3.0, var16, -3355444);
               }

               var12.b(var19);
            }
         }

         int var22 = this.avE.xq().getName().equals("Rainbow") ? R(1000) : this.sj().sk().getRGB();
         ((agm)var2x).b(this.nY(), 3.0, 3.0, var22);
         if (this.avL.xq()) {
            ((agm)var2x).b("X:§7 " + var8, 3.0, var6 - (double)(aHu.fontRendererObj.tZ() * 2.0F), var22);
            ((agm)var2x).b("Y:§7 " + var9, 3.0, var6 - (double)aHu.fontRendererObj.tZ(), var22);
            ((agm)var2x).b("Z:§7 " + var10, 3.0, var6, var22);
         }
      }
   };
   @EventLink
   public final dk<Event_ff> avO = var1x -> aQf.execute(() -> {
         for (zx var2x : this.xk().mx()) {
            if (var2x.awt != 0.0F) {
               Object var3 = a.a.d() == ahn.aQm ? gc.ku.a(18, ge.kI) : aHu.fontRendererObj;
               var2x.z(!var2x.getTag().isEmpty() && this.xk().arm.xq());
               String var4 = (this.xk().arn.xq() ? var2x.oi().toLowerCase() : var2x.oi()).replace(this.xk().mt().xq() ? " " : "", "");
               String var5 = (this.xk().arn.xq() ? var2x.getTag().toLowerCase() : var2x.getTag()).replace(this.xk().mt().xq() ? " " : "", "");
               var2x.t((float)((agm)var3).bQ(var4));
               var2x.u(var2x.ol() ? (float)(((agm)var3).bQ(var5) + 3) : 0.0F);
               var2x.ap(var4);
               var2x.aq(var5);
            }
         }
      });

   public Interface_ClassicMode(String var1, InterfaceModule var2) {
      super(var1, var2);
   }

   private static int R(int var0) {
      double var1 = Math.ceil((double)(System.currentTimeMillis() + (long)var0) / 10.0);
      var1 %= 360.0;
      return Color.getHSBColor((float)(var1 / 360.0), 0.6F, 1.0F).getRGB();
   }

   private String nY() {
      if (!this.avM.xq().isEmpty()) {
         Date var1 = new Date();
         SimpleDateFormat var2 = new SimpleDateFormat("h:mm a");
         String var3 = var2.format(var1);
         String var4 = this.avM.xq().charAt(0) + "§7" + this.avM.xq().substring(1);
         if (this.avJ.xq()) {
            var4 = var4 + " [§f" + var3 + "§7]";
         }

         if (this.avI.xq()) {
            var4 = var4 + " [§f" + net.minecraft.client.d.Cu() + " FPS§7]";
         }

         if (this.avK.xq()) {
            var4 = var4 + " [§f" + bl.getPing() + "ms§7]";
         }

         return var4;
      } else {
         this.avM.n("Rise");
         return null;
      }
   }
}
