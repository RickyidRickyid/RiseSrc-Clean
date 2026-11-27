package hackclient.rise;

import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Mouse;

public class afv implements aeh {
   public static Vector2d tF() {
      ScaledResolution var0 = aHu.ka;
      int var1 = Mouse.getX() * var0.getScaledWidth() / aHu.bjX;
      int var2 = var0.getScaledHeight() - Mouse.getY() * var0.getScaledHeight() / aHu.bjY - 1;
      return new Vector2d((double)var1, (double)var2);
   }
}
