package hackclient.rise;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;

public final class agr {
   private static final Color aMi = new Color(255, 255, 255, 0);
   private static final int aMj = 4;
   private static final int aMk = 255;
   private final Font aMl;
   private final boolean aMm;
   private final boolean aMn;
   private final ConcurrentHashMap<Integer, Float> aMo = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Integer, ago> aMp = new ConcurrentHashMap<>();

   public agr(Font var1, boolean var2, boolean var3) {
      this.aMl = var1;
      this.aMm = var2;
      this.aMn = var3;
   }

   public float j(char var1) {
      return this.aMo.computeIfAbsent(Integer.valueOf(var1), var2 -> this.k(var1));
   }

   public void a(char var1, float var2, float var3) {
      ago var5 = this.aMp.get(Integer.valueOf(var1));
      if (var5 == null) {
         var5 = this.l(var1);
         if (var5 == null) {
            return;
         }

         ago var6 = this.aMp.putIfAbsent(Integer.valueOf(var1), var5);
         if (var6 != null) {
            var5 = var6;
         }
      }

      var5.e(var2, var3);
   }

   private float k(char var1) {
      if (!this.aMl.canDisplay(var1)) {
         return 0.0F;
      } else {
         BufferedImage var2 = new BufferedImage(1, 1, 2);
         Graphics2D var3 = (Graphics2D)var2.getGraphics();
         var3.setFont(this.aMl);
         this.a(var3);
         FontMetrics var4 = var3.getFontMetrics(this.aMl);
         Rectangle2D var5 = var4.getStringBounds(String.valueOf(var1), var3);
         int var6 = net.minecraft.util.bt.bM((float)var5.getWidth()) + 8;
         return Math.max(0.0F, (float)(var6 - 8));
      }
   }

   private ago l(char var1) {
      if (!uj()) {
         return null;
      } else if (!this.aMl.canDisplay(var1)) {
         return null;
      } else {
         BufferedImage var2 = new BufferedImage(1, 1, 2);
         Graphics2D var3 = (Graphics2D)var2.getGraphics();
         var3.setFont(this.aMl);
         this.a(var3);
         FontMetrics var4 = var3.getFontMetrics(this.aMl);
         Rectangle2D var5 = var4.getStringBounds(String.valueOf(var1), var3);
         BufferedImage var6 = new BufferedImage(net.minecraft.util.bt.bM((float)var5.getWidth()) + 8, net.minecraft.util.bt.bM((float)var5.getHeight()), 2);
         Graphics2D var7 = (Graphics2D)var6.getGraphics();
         var7.setFont(this.aMl);
         this.a(var7);
         int var8 = var6.getWidth();
         int var9 = var6.getHeight();
         var7.setColor(aMi);
         var7.fillRect(0, 0, var8, var9);
         var7.setColor(Color.WHITE);
         var7.drawString(String.valueOf(var1), 4, this.aMl.getSize());
         int var10 = GL11.glGenTextures();
         this.a(var10, var6, var8, var9);
         return new ago(var10, (float)var8, (float)var9);
      }
   }

   private static boolean uj() {
      try {
         if (!Display.isCreated()) {
            return false;
         } else {
            GLContext.getCapabilities();
            return true;
         }
      } catch (Throwable var0) {
         return false;
      }
   }

   private void a(Graphics2D var1) {
      var1.setColor(Color.WHITE);
      if (this.aMn) {
         var1.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var1.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      }

      var1.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      var1.setRenderingHint(
         RenderingHints.KEY_FRACTIONALMETRICS, this.aMm ? RenderingHints.VALUE_FRACTIONALMETRICS_ON : RenderingHints.VALUE_FRACTIONALMETRICS_OFF
      );
   }

   private void a(int var1, BufferedImage var2, int var3, int var4) {
      int[] var5 = var2.getRGB(0, 0, var3, var4, new int[var3 * var4], 0, var3);
      ByteBuffer var6 = BufferUtils.createByteBuffer(var3 * var4 * 4);

      for (int var7 = 0; var7 < var4; var7++) {
         for (int var8 = 0; var8 < var3; var8++) {
            int var9 = var5[var8 + var7 * var3];
            var6.put((byte)(var9 >> 16 & 0xFF));
            var6.put((byte)(var9 >> 8 & 0xFF));
            var6.put((byte)(var9 & 0xFF));
            var6.put((byte)(var9 >> 24 & 0xFF));
         }
      }

      var6.flip();
      GlStateManager.ap(var1);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexImage2D(3553, 0, 6408, var3, var4, 0, 6408, 5121, var6);
   }
}
