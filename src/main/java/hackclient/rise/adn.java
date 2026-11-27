package hackclient.rise;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public class adn implements aeh {
   private static final net.minecraft.client.d aEX = net.minecraft.client.d.BL();
   private static net.minecraft.client.shader.a aEY;
   public static boolean aEZ;
   private static ScaledResolution ka = new ScaledResolution(aHu);
   private static final Tessellator aFa = Tessellator.LU();
   private static final WorldRenderer aFb = aFa.LV();

   public static void w(float var0) {
      if (ka.getScaledWidth() != aHu.bjX || ka.getScaledHeight() != aHu.bjY) {
         ka = new ScaledResolution(aHu);
      }

      if (!OpenGlHelper.Lk()) {
      }

      int var1 = aEX.bjX;
      int var2 = aEX.bjY;
      GlStateManager.uk();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(Gui.icons);
      GlStateManager.uk();
      if (aHu.bky.Fh()) {
         GlStateManager.h(775, 769, 1, 0);
         GlStateManager.uf();
         aHu.bky.drawTexturedModalRect((float)ka.getScaledWidth() / 2.0F - 7.0F, ka.getScaledHeight() / 2 - 7, 0, 0, 16, 16);
      }

      if (aEY != null) {
         GlStateManager.uk();
         GlStateManager.uf();
         GlStateManager.h(1, 771, 1, 771);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         aEY.RY();
         a(0.0F, 0.0F, (float)ka.getScaledWidth(), (float)ka.getScaledHeight(), 0.0F, 1.0F, 1.0F, 0.0F, 9728);
         GlStateManager.h(770, 771, 1, 0);
      }

      if (aEZ) {
         aEY = a(aEY, var1, var2);
         aEY.Sb();
         aEY.aA(false);
         GlStateManager.ul();
         GlStateManager.h(770, 771, 1, 771);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.Km();
         GlStateManager.Ks();
         GlStateManager.bOv = true;
         aEX.bky.w(var0);
         GlStateManager.bOv = false;
         aEX.Bi().aA(false);
         GlStateManager.uk();
         aEZ = false;
      }
   }

   public static void k(int var0, int var1) {
      aEX.Cc().a(Gui.icons);
      GlStateManager.uk();
      GlStateManager.h(775, 769, 1, 0);
      GlStateManager.uf();
      aFb.a(7, DefaultVertexFormats.cfe);
      aFb.H((double)var0, (double)(var1 + 16), 100.0).s(0.0, 0.0625).Mj();
      aFb.H((double)(var0 + 16), (double)(var1 + 16), 100.0).s(0.0625, 0.0625).Mj();
      aFb.H((double)(var0 + 16), (double)var1, 100.0).s(0.0625, 0.0).Mj();
      aFb.H((double)var0, (double)var1, 100.0).s(0.0, 0.0).Mj();
      aFa.qu();
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      GlStateManager.Kz();
      GL11.glTexParameteri(3553, 10241, var8);
      GL11.glTexParameteri(3553, 10240, var8);
      aFb.a(7, DefaultVertexFormats.cfe);
      aFb.H((double)var0, (double)(var1 + var3), 0.0).s((double)var4, (double)var7).Mj();
      aFb.H((double)(var0 + var2), (double)(var1 + var3), 0.0).s((double)var5, (double)var7).Mj();
      aFb.H((double)(var0 + var2), (double)var1, 0.0).s((double)var5, (double)var6).Mj();
      aFb.H((double)var0, (double)var1, 0.0).s((double)var4, (double)var6).Mj();
      aFa.qu();
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
   }

   public static net.minecraft.client.shader.a a(net.minecraft.client.shader.a var0, int var1, int var2) {
      if (var0 == null) {
         var0 = new net.minecraft.client.shader.a(var1, var2, true);
         var0.ec(9728);
         var0.cpG[0] = 0.0F;
         var0.cpG[1] = 0.0F;
         var0.cpG[2] = 0.0F;
      } else if (var0.cpA != var1 || var0.cpB != var2) {
         var0.ak(var1, var2);
         var0.ec(9728);
      }

      aEY = var0;
      return var0;
   }
}
