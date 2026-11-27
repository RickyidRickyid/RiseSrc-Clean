package hackclient.rise;

import java.awt.Color;
import lombok.Generated;
import org.lwjgl.input.Keyboard;

public class zy implements aeh {
   private InterfaceModule aps;
   private final Vector2f awC;
   private final Vector2f awD;
   private final String awE;
   private final net.minecraft.client.settings.d awF;
   private final afq awG = new afq(afr.aJz, 200L);

   public zy(Vector2f var1, String var2, net.minecraft.client.settings.d var3) {
      this(new Vector2f(22.0F, 22.0F), var1, var2, var3);
   }

   public zy(Vector2f var1, net.minecraft.client.settings.d var2) {
      this(var1, Keyboard.getKeyName(var2.cO()), var2);
   }

   public void c(Vector2d var1) {
      var1 = new Vector2d(var1.getX() + (double)this.awD.getX(), var1.getY() + (double)this.awD.getY());
      if (this.aps == null) {
         this.aps = this.e(InterfaceModule.class);
      }

      double var2 = this.aps != null ? this.aps.mp() : 4.0;
      double var10000 = var1.getX();
      double var10001 = var1.getY();
      double var10002 = (double)this.awC.getX();
      double var10003 = (double)this.awC.getY();
      this.sj();
      RenderUtil.c(var10000, var10001, var10002, var10003, var2, ajd.d(aef.su(), (int)this.awG.tp()));
      this.om();
      Vector2d var4 = new Vector2d((double)gc.ku.a(20, ge.kI).bQ(this.awE), (double)gc.ku.a(20, ge.kI).tZ());
      Vector2d var5 = new Vector2d(
         var1.getX() + (double)(this.awC.getX() * 0.5F) - (double)((float)gc.ku.a(20, ge.kI).bQ(this.awE) * 0.5F),
         var1.getY() + ((double)this.awC.getY() - var4.getY()) / 2.0 + 3.0
      );
      gc.ku.a(20, ge.kI).b(this.awE, var5.getX(), var5.getY(), this.sj().sk().getRGB());
   }

   public void e(Vector2d var1) {
      if (this.aps == null) {
         this.aps = this.e(InterfaceModule.class);
      }

      double var2 = this.aps != null ? this.aps.mp() : 4.0;
      RenderUtil.c(
         var1.x + (double)this.awD.x + 0.5, var1.y + (double)this.awD.y + 0.5, (double)(this.awC.x - 1.0F), (double)(this.awC.y - 1.0F), var2, this.sj().so()
      );
   }

   public void d(Vector2d var1) {
      if (this.aps == null) {
         this.aps = this.e(InterfaceModule.class);
      }

      double var2 = this.aps != null ? this.aps.mp() : 4.0;
      RenderUtil.c(var1.x + (double)this.awD.x, var1.y + (double)this.awD.y, (double)this.awC.x, (double)this.awC.y, var2, Color.BLACK);
   }

   public void om() {
      this.sj();
      int var1 = aef.su().getAlpha();
      this.awG.S(this.awF.RQ() ? (double)Math.min((float)var1 * 1.4F, 150.0F) : (double)var1);
   }

   @Generated
   public zy(Vector2f var1, Vector2f var2, String var3, net.minecraft.client.settings.d var4) {
      this.awC = var1;
      this.awD = var2;
      this.awE = var3;
      this.awF = var4;
   }
}
