package net.minecraft.client.renderer;

import java.nio.FloatBuffer;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class RenderHelper {
   private static final FloatBuffer bSM = GLAllocation.cG(16);
   private static final Vec3 bSN = new Vec3(0.2F, 1.0, -0.7F).auD();
   private static final Vec3 bSO = new Vec3(-0.2F, 1.0, 0.7F).auD();

   public static void LR() {
      GlStateManager.Km();
      GlStateManager.cI(0);
      GlStateManager.cI(1);
      GlStateManager.Ko();
   }

   public static void LS() {
      GlStateManager.Kl();
      GlStateManager.cH(0);
      GlStateManager.cH(1);
      GlStateManager.Kn();
      GlStateManager.Q(1032, 5634);
      float var0 = 0.4F;
      float var1 = 0.6F;
      float var2 = 0.0F;
      GL11.glLight(16384, 4611, i(bSN.dDW, bSN.dDX, bSN.dDY, 0.0));
      GL11.glLight(16384, 4609, f(0.6F, 0.6F, 0.6F, 1.0F));
      GL11.glLight(16384, 4608, f(0.0F, 0.0F, 0.0F, 1.0F));
      GL11.glLight(16384, 4610, f(0.0F, 0.0F, 0.0F, 1.0F));
      GL11.glLight(16385, 4611, i(bSO.dDW, bSO.dDX, bSO.dDY, 0.0));
      GL11.glLight(16385, 4609, f(0.6F, 0.6F, 0.6F, 1.0F));
      GL11.glLight(16385, 4608, f(0.0F, 0.0F, 0.0F, 1.0F));
      GL11.glLight(16385, 4610, f(0.0F, 0.0F, 0.0F, 1.0F));
      GlStateManager.cP(7424);
      GL11.glLightModel(2899, f(0.4F, 0.4F, 0.4F, 1.0F));
   }

   private static FloatBuffer i(double var0, double var2, double var4, double var6) {
      return f((float)var0, (float)var2, (float)var4, (float)var6);
   }

   private static FloatBuffer f(float var0, float var1, float var2, float var3) {
      bSM.clear();
      bSM.put(var0).put(var1).put(var2).put(var3);
      bSM.flip();
      return bSM;
   }

   public static void LT() {
      GlStateManager.KH();
      GlStateManager.d(-30.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(165.0F, 1.0F, 0.0F, 0.0F);
      LS();
      GlStateManager.KI();
   }
}
