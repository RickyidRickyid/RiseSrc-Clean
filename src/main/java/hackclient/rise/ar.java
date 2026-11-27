package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.client.gui.ScaledResolution;

public class ar extends am {
   private static DragValue bR = null;
   private static Vector2d bS;
   private static final ArrayList<gj> bT = new ArrayList<>();
   private static final afq bU = new afq(afr.aJz, 600L);
   public static final rip.vantage.commons.util.time.a bV = new rip.vantage.commons.util.time.a();
   public static final rip.vantage.commons.util.time.a bW = new rip.vantage.commons.util.time.a();
   public static ArrayList<av> bX = new ArrayList<>();
   public static av bY;
   @EventLink(
      cH = -2
   )
   public final dk<ft> bZ = var0 -> {
      try {
         ScaledResolution var1 = aHu.ka;
         int var2 = var1.getScaledWidth();
         int var3 = var1.getScaledHeight();
         boolean var4 = aHu.bkp instanceof net.minecraft.client.gui.f;
         if (!var4) {
            bR = null;
         } else {
            bV.aX();
         }

         bU.a(afr.aJz);
         bU.h(300L);
         bU.S(var4 ? 100.0 : 0.0);
         if (bU.tp() <= 0.0 && bV.T(0L)) {
            bR = null;
         }

         bT.clear();
         a.a
            .g()
            .eh()
            .stream()
            .filter(var0x -> var0x.isEnabled() && var0x.getValues().stream().anyMatch(var0xx -> var0xx instanceof DragValue))
            .forEach(bT::add);
         if (bR != null) {
            Vector2d var5 = ael.sE();
            double var6 = var5.x + bS.x;
            double var8 = var5.y + bS.y;
            bR.aws = new Vector2d(var6, var8);
            bX.clear();
            double var10 = (double)a.a.k().sj().qO();
            bX.add(new av((double)((float)var2 / 2.0F), 5.0, at.ce, true, true, true));
            bX.add(new av((double)((float)var3 / 2.0F), 5.0, at.cd, true, true, true));
            bX.add(new av((double)var3 - var10, 5.0, at.cd, false, false, true));
            bX.add(new av(var10, 5.0, at.cd, false, true, false));
            bX.add(new av((double)var2 - var10, 5.0, at.ce, false, false, true));
            bX.add(new av(var10, 5.0, at.ce, false, true, false));

            for (gj var13 : bT) {
               Optional var14 = var13.getValues().stream().filter(var0x -> var0x instanceof DragValue).findFirst();
               DragValue var15 = (DragValue)var14.get();
               if (var15 != bR) {
                  bX.add(new av(var15.atb.x + var15.aKs.x + var10, 5.0, at.ce, false, true, false));
                  bX.add(new av(var15.atb.x - var10, 5.0, at.ce, false, false, true));
                  bX.add(new av(var15.atb.y, 5.0, at.cd, false, false, true));
                  bX.add(new av(var15.atb.y + var15.aKs.y, 5.0, at.cd, false, true, false));
               }
            }

            bY = null;
            Color var27 = ajd.d(Color.WHITE, 60);

            for (av var16 : bX) {
               switch (as.cc[var16.cm.ordinal()]) {
                  case 1:
                     double var26 = Double.MAX_VALUE;
                     double var29 = -bR.aKs.y;

                     for (; var29 <= 0.0; var29 += bR.aKs.y / 2.0) {
                        if ((var29 != -bR.aKs.y / 2.0 || var16.cn) && (var29 != -bR.aKs.y || var16.cp) && (var29 != 0.0 || var16.co)) {
                           double var30 = Math.abs(bR.aws.y - (var16.ck + var29));
                           if (var30 < var16.cl && var30 < var26) {
                              var26 = var30;
                              bR.aws.y = var16.ck + var29;
                              bY = var16;
                              RenderUtil.d(0.0, bY.ck, (double)var1.getScaledWidth(), 0.5, var27);
                           }
                        }
                     }
                     break;
                  case 2:
                     double var25 = Double.MAX_VALUE;

                     for (double var17 = -bR.aKs.x; var17 <= 0.0; var17 += bR.aKs.x / 2.0) {
                        if ((var17 != -bR.aKs.x / 2.0 || var16.cn) && (var17 != -bR.aKs.x || var16.cp) && (var17 != 0.0 || var16.co)) {
                           double var19 = Math.abs(bR.aws.x - (var16.ck + var17));
                           if (var19 < var16.cl && var19 < var25) {
                              var25 = var19;
                              bR.aws.x = var16.ck + var17;
                              bY = var16;
                              RenderUtil.d(bY.ck, 0.0, 0.5, (double)var1.getScaledHeight(), var27);
                           }
                        }
                     }
               }
            }
         }

         for (gj var23 : bT) {
            Optional var7 = var23.getValues().stream().filter(var0x -> var0x instanceof DragValue).findFirst();
            DragValue var24 = (DragValue)var7.get();
            float var9 = a.a.k().sj().qO();
            var24.atb.x = Math.max((double)var9, var24.atb.x);
            var24.atb.x = Math.min((double)var2 - var24.aKs.x - (double)var9, var24.atb.x);
            var24.atb.y = Math.max((double)var9, var24.atb.y);
            var24.atb.y = Math.min((double)var3 - var24.aKs.y - (double)var9, var24.atb.y);
            var24.aws.x = Math.max((double)var9, var24.aws.x);
            var24.aws.x = Math.min((double)var2 - var24.aKs.x - (double)var9, var24.aws.x);
            var24.aws.y = Math.max((double)var9, var24.aws.y);
            var24.aws.y = Math.min((double)var3 - var24.aKs.y - (double)var9, var24.aws.y);
            var24.atb = new Vector2d(
               Math.min((double)var2 - var24.aKs.x - (double)var9, var24.aws.x), Math.min((double)var3 - var24.aKs.y - (double)var9, var24.aws.y)
            );
         }

         bW.aX();
      } catch (Exception var21) {
         var21.printStackTrace();
         System.out.println("exception");
      }
   };
   @EventLink
   public final dk<Event_ds> ca = var0 -> {
      if (var0.cN() == 0) {
         if (aHu.bkp instanceof net.minecraft.client.gui.f) {
            for (gj var2 : bT) {
               for (Value var4 : var2.getValues()) {
                  if (var4 instanceof DragValue) {
                     DragValue var5 = (DragValue)var4;
                     Vector2d var6 = var5.atb;
                     Vector2d var7 = var5.aKs;
                     float var8 = (float)var0.cL();
                     float var9 = (float)var0.cM();
                     if (!var5.aVm && agt.a(var6, var7, (double)var8, (double)var9)) {
                        bR = var5;
                        bS = new Vector2d(var6.x - (double)var8, var6.y - (double)var9);
                     }
                  }
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_du> cb = var0 -> bR = null;
}
