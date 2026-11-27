package hackclient.rise;

import java.awt.Color;
import lombok.Generated;

public class abv implements aeh {
   private final aeg aBN;
   private Vector3d aBI = new Vector3d(0.0, 0.0, 0.0);
   private final afq aBO = new afq(afr.aJK, 500L);
   private final afq aBP = new afq(afr.aJK, 500L);

   public void a(double var1, double var3, double var5, boolean var7) {
      this.aBO.tp();
      RenderUtil.c(var1, var3, var5, 17.0, 5.0, new Color(18, 21, 30));
      RenderUtil.c(var1 + 0.5, var3 + 0.5, var5 - 1.0, 16.0, 4.0, this.aBN.oh());
      RenderUtil.c(var1, var3, var5, 17.0, 5.0, new Color(25, 25, 25, (int)((1.0 - this.aBO.tp()) * 128.0)));
      this.b(gh.kV).c(() -> {
         RenderUtil.c(var1, var3, var5, 17.0, 5.0, new Color(18, 21, 30, (int)(this.aBP.tp() * 255.0)));
         RenderUtil.c(var1 + 0.5, var3 + 0.5, var5 - 1.0, 16.0, 4.0, ajd.d(this.aBN.oh(), (int)(this.aBP.tp() * 255.0)));
      });
      this.aBI = new Vector3d(var1, var3, var5);
   }

   @Generated
   public aeg qA() {
      return this.aBN;
   }

   @Generated
   public Vector3d qw() {
      return this.aBI;
   }

   @Generated
   public afq qB() {
      return this.aBO;
   }

   @Generated
   public afq qC() {
      return this.aBP;
   }

   @Generated
   public abv(aeg var1) {
      this.aBN = var1;
   }
}
