package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

public class aco implements ach, aeh {
   private final ArrayList<abq> aDd = new ArrayList<>();
   private final agu aDe = new agu();

   public aco() {
      for (ahn var4 : ahn.values()) {
         this.aDd.add(new abq(var4, aho.a("language_local", var4), aho.a("language_english", var4)));
      }
   }

   @Override
   public void b(int var1, int var2, float var3) {
      this.aDe.ri();
      Vector2f var4 = this.v().pH();
      Vector2f var5 = this.v().pI();
      double var6 = this.v().pJ().aBA;
      double var10 = (double)var4.getX() + var6;
      double var12 = (double)var4.getY() + 40.0;
      double var14 = (double)var5.x - var6;
      double var16 = Math.max(0.0, (double)var5.y - 40.0);
      GL11.glPushAttrib(524288);
      ajg.ii();
      ajg.a(new ScaledResolution(aHu), var10, var12, var14, var16);

      for (int var18 = 0; var18 < this.aDd.size(); var18++) {
         this.aDd.get(var18).I((double)((var18 + 1) * 46) + this.aDe.un());
      }

      ajg.disable();
      GL11.glPopAttrib();
      RenderUtil.a((double)var4.getX() + var6, (double)var4.getY(), (double)var5.x - var6, 40.0, (double)this.v().aBj, acg.aCD.qG(), true, true, false, false);
      gc.ku
         .a(16, ge.kI)
         .d(aho.cf("ui.language.text"), (double)(var4.getX() + var5.getX() - 20.0F), (double)(var4.getY() + 20.0F), new Color(255, 255, 255, 128).getRGB());
      this.aDe.X(-2000.0);
   }

   @Override
   public void f(int var1, int var2, int var3) {
      for (abq var5 : this.aDd) {
         var5.j((double)var1, (double)var2);
      }
   }
}
