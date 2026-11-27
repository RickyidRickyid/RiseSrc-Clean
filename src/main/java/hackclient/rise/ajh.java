package hackclient.rise;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class ajh implements aeh {
   private static void b(net.minecraft.client.shader.a var0) {
      GL30.glDeleteRenderbuffers(var0.cpF);
      int var1 = GL30.glGenRenderbuffers();
      GL30.glBindRenderbuffer(36161, var1);
      GL30.glRenderbufferStorage(36161, 34041, aHu.bjX, aHu.bjY);
      GL30.glFramebufferRenderbuffer(36160, 36128, 36161, var1);
      GL30.glFramebufferRenderbuffer(36160, 36096, 36161, var1);
   }

   public static void c(net.minecraft.client.shader.a var0) {
      if (var0 != null && var0.cpF > -1) {
         b(var0);
         var0.cpF = -1;
      }
   }

   public static void wL() {
      d(aHu.Bi());
   }

   public static void d(net.minecraft.client.shader.a var0) {
      var0.aA(false);
      c(var0);
      GL11.glClear(1280);
      GL11.glEnable(2960);
   }

   public static void wM() {
      GL11.glStencilFunc(519, 1, 1);
      GL11.glStencilOp(7681, 7681, 7681);
      GL11.glColorMask(false, false, false, false);
   }

   public static void aD(int var0) {
      GL11.glColorMask(true, true, true, true);
      GL11.glStencilFunc(514, var0, 1);
      GL11.glStencilOp(7680, 7680, 7680);
   }

   public static void wN() {
      GL11.glDisable(2960);
   }
}
