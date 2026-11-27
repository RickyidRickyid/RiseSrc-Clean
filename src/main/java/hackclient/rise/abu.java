package hackclient.rise;

import java.awt.Color;
import lombok.Generated;

public class abu implements aeh {
   private final aef aBH;
   private Vector3d aBI = new Vector3d(0.0, 0.0, 0.0);
   private final afq aBJ = new afq(afr.aJK, 500L);
   private final afq aBK = new afq(afr.aJK, 500L);
   private final afq aBL = new afq(afr.aJK, 500L);
   private final afq aBM = new afq(afr.aJK, 500L);

   public void k(double var1, double var3) {
      int var5 = (int)this.aBL.tp();
      boolean var6 = this.aBH.equals(this.sj());
      Color var7 = var6 ? new Color(15, 19, 26, (int)this.aBL.tp()) : new Color(18, 21, 30, var5);
      double var8 = this.aBJ.tp();
      double var10 = this.aBK.tp() + var1;
      RenderUtil.c(var8, var10, var3, 50.0, 10.0, var7);
      if (this.aBH.st()) {
         RenderUtil.a(
            var8, var10, var3, 30.0, 9.0, ajd.d(this.aBH.sk(), var5), ajd.d(this.aBH.sl(), var5), ajd.d(this.aBH.sm(), var5), false, true, true, false, false
         );
      } else {
         RenderUtil.a(var8, var10, var3, 30.0, 9.0, ajd.d(this.aBH.sk(), var5), ajd.d(this.aBH.sl(), var5), false, true, true, false, false);
      }

      RenderUtil.d(var8, var10 + 30.0, var3, 10.0, var7);
      gc.ku
         .a(16, ge.kI)
         .c(this.aBH.sp(), var8 + var3 / 2.0, var10 + 37.0, var6 ? ajd.d(this.sj().sk(), var5).getRGB() : new Color(255, 255, 255, var5).getRGB());
      this.aBM.S(this.aBH.equals(this.sj()) ? 255.0 : 0.0);
      int var12 = (int)Math.min(this.aBM.tp(), (double)var5);
      if (var12 > 0 && this.v().aBg > 0.8) {
         this.b(gh.kV, 3)
            .c(
               () -> {
                  if (this.aBH.st()) {
                     RenderUtil.a(
                        var8,
                        var10,
                        var3,
                        30.0,
                        10.0,
                        ajd.d(this.aBH.sk(), var5),
                        ajd.d(this.aBH.sl(), var5),
                        ajd.d(this.aBH.sm(), var5),
                        false,
                        true,
                        true,
                        false,
                        false
                     );
                  } else {
                     RenderUtil.a(
                        var8 + 1.0, var10, var3 - 2.0, 30.0, 10.0, ajd.d(this.aBH.sk(), var12), ajd.d(this.aBH.sl(), var12), false, true, true, false, false
                     );
                  }

                  gc.ku.a(16, ge.kI).c(this.aBH.sp(), var8 + var3 / 2.0, var10 + 37.0, ajd.d(this.aBH.sk(), var12).getRGB());
               }
            );
      }

      this.aBI = new Vector3d(var8, var10, var3);
   }

   @Generated
   public aef qv() {
      return this.aBH;
   }

   @Generated
   public Vector3d qw() {
      return this.aBI;
   }

   @Generated
   public afq qx() {
      return this.aBJ;
   }

   @Generated
   public afq qy() {
      return this.aBK;
   }

   @Generated
   public afq qa() {
      return this.aBL;
   }

   @Generated
   public afq qz() {
      return this.aBM;
   }

   @Generated
   public abu(aef var1) {
      this.aBH = var1;
   }
}
