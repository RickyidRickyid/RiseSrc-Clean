package hackclient.rise;

import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

public class ajg {
   public static void ii() {
      GL11.glEnable(3089);
   }

   public static void disable() {
      GL11.glDisable(3089);
   }

   public static void a(ScaledResolution var0, double var1, double var3, double var5, double var7) {
      if (var1 + var5 != var1 && var3 + var7 != var3 && !(var1 < 0.0) && !(var3 + var7 < 0.0)) {
         int var9 = var0.getScaleFactor();
         GL11.glScissor(
            (int)Math.round(var1 * (double)var9),
            (int)Math.round(((double)var0.getScaledHeight() - (var3 + var7)) * (double)var9),
            (int)Math.round(var5 * (double)var9),
            (int)Math.round(var7 * (double)var9)
         );
      }
   }
}
