package hackclient.rise;

import org.lwjgl.input.Mouse;

public class ael implements aeh {
   public static boolean a(double var0, double var2, double var4, double var6, int var8, int var9) {
      return (double)var8 >= var0 && (double)var8 < var0 + var4 && (double)var9 >= var2 && (double)var9 < var2 + var6;
   }

   public static boolean e(double var0, double var2, double var4, double var6) {
      Vector2d var8 = sE();
      return var8.x >= var0 && var8.x < var0 + var4 && var8.y >= var2 && var8.y < var2 + var6;
   }

   public static Vector2d sE() {
      int var0 = aHu.ka.getScaledWidth();
      int var1 = aHu.ka.getScaledHeight();
      int var2 = Mouse.getX() * var0 / aHu.bjX;
      int var3 = var1 - Mouse.getY() * var1 / aHu.bjY - 1;
      return new Vector2d((double)var2, (double)var3);
   }
}
