package hackclient.rise;

import java.awt.Color;

public class abr implements aeh {
   public Vector2f aoq;

   public void qu() {
      ClickGUI var1 = a.a.v();
      double var2 = (double)var1.aAW.x;
      double var4 = (double)var1.aAW.y;
      double var6 = (double)var1.aoq.x;
      double var8 = (double)var1.aoq.y;
      if (this.aoq != null) {
         RenderUtil.a(
            60,
            (double)((float)(var2 + var6 / 2.0 - (double)(this.aoq.x / 2.0F))),
            (double)((float)(var4 + var8 / 2.0 - (double)(this.aoq.y / 2.0F))),
            (double)this.aoq.x,
            (double)this.aoq.y,
            50.0,
            34.0
         );
         RenderUtil.c(
            var2 + var6 / 2.0 - (double)(this.aoq.x / 2.0F),
            var4 + var8 / 2.0 - (double)(this.aoq.y / 2.0F),
            (double)this.aoq.x,
            (double)this.aoq.y,
            9.0,
            new Color(0, 0, 0, 230)
         );
      }
   }
}
