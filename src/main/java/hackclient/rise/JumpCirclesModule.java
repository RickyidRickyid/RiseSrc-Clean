package hackclient.rise;

import java.awt.Color;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"Jump Circles"},
   description = "Draws circles around the player when they jump",
   category = Category.RENDER
)
public final class JumpCirclesModule extends gj {
   private final Queue<xv> arL = new ConcurrentLinkedQueue<>();
   private final afq arM = new afq(afr.aJF, 300L);
   private boolean arN = false;
   private static final float arO = 0.004F;
   private static final int arP = 2;
   private static final float arQ = 2.0F;
   private static final float arR = 4.0F;
   @EventLink
   private final dk<Event_eh> arS = var1 -> {
      if (aHu.bki.aO && this.arN) {
         double var2 = ahr.n(aHu.bki.aTq, aHu.bki.gW, (double)aHu.bka.caw);
         double var4 = ahr.n(aHu.bki.aTr, aHu.bki.gX, (double)aHu.bka.caw);
         double var6 = ahr.n(aHu.bki.aTs, aHu.bki.gY, (double)aHu.bka.caw);
         this.arL.add(new xv(new Vec3(var2, var4, var6), 0.0, 255.0F));
         this.arN = false;
      } else if (!aHu.bki.aO) {
         this.arN = true;
      }

      for (xv var3 : this.arL) {
         if (var3.arW > 0.0F) {
            return;
         }

         this.arL.clear();
      }
   };
   @EventLink
   private final dk<Event_fu> arT = this::i;

   @Override
   public void onDisable() {
      if (!this.arL.isEmpty()) {
         this.arL.clear();
      }
   }

   private void i(Event_fu var1) {
      for (xv var3 : this.arL) {
         Vec3 var4 = var3.mM();
         double var10000 = var4.dDX;
         aHu.Cr();
         double var5 = var10000 - RenderManager.bYZ;
         var3.A(0.004F);
         if (var3.mN() <= 2.0) {
            this.mK();
            this.arM.S((double)(var3.arW = var3.arW - (float)(var3.mN() / 4.0)));
            if (var3.mO() > 0.0F) {
               var3.p(var3.arW = var3.arW - (float)(var3.mN() / 4.0));
            }

            this.a(var3, var4, var5);
            this.mL();
         } else {
            this.arL.remove();
         }
      }
   }

   private void mK() {
      GL11.glPushMatrix();
      GL11.glDisable(2929);
      GL11.glDisable(3553);
      GL11.glDisable(3008);
      GL11.glEnable(2848);
      GlStateManager.uk();
      GlStateManager.R(770, 771);
   }

   private void a(xv var1, Vec3 var2, double var3) {
      GL11.glLineWidth(2.0F);
      GL11.glBegin(2);

      for (int var5 = 0; var5 <= 360; var5++) {
         Color var6 = this.e(InterfaceModule.class).sj().k(new Vector2d((double)var5, (double)var5));
         double[] var7 = this.c(var2.dDW, var2.dDY, (double)var5, var1.arV);
         double var10000 = var7[0];
         aHu.Cr();
         double var8 = var10000 - RenderManager.bYY;
         var10000 = var7[1];
         aHu.Cr();
         double var10 = var10000 - RenderManager.bZa;
         GL11.glColor4f((float)var6.getRed() / 255.0F, (float)var6.getGreen() / 255.0F, (float)var6.getBlue() / 255.0F, var1.mO() / 255.0F);
         GL11.glVertex3d(var8, var3, var10);
      }

      GL11.glEnd();
      GL11.glPopMatrix();
   }

   private void mL() {
      GlStateManager.ul();
      GL11.glDisable(2848);
      GL11.glEnable(3008);
      GL11.glEnable(3553);
      GL11.glEnable(2929);
   }

   public double[] c(double var1, double var3, double var5, double var7) {
      var5 = net.minecraft.util.bt.aM(var5);
      double var9 = var5 * Math.PI / 180.0;
      double var11 = var1 - Math.sin(var9) * var7;
      double var13 = var3 + Math.cos(var9) * var7;
      return new double[]{var11, var13};
   }
}
