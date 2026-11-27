package com.alan.clients.script.api;

import com.alan.clients.script.api.wrapper.impl.ScriptItemStack;
import com.alan.clients.script.api.wrapper.impl.ScriptMCFontRenderer;
import com.alan.clients.script.api.wrapper.impl.ScriptRiseFontRenderer;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector3d;
import hackclient.rise.RenderUtil;
import hackclient.rise.a;
import hackclient.rise.aef;
import hackclient.rise.aeh;
import hackclient.rise.agp;
import hackclient.rise.cl;
import hackclient.rise.gc;
import hackclient.rise.ge;
import hackclient.rise.gh;
import java.awt.Color;
import java.awt.Font;
import java.util.Arrays;
import javax.script.ScriptException;
import net.minecraft.client.renderer.entity.RenderManager;
import org.openjdk.nashorn.api.scripting.JSObject;

public class RenderAPI extends API implements aeh {
   public ScriptVector3d getCameraPosition() {
      MC.Cr();
      double var10002 = RenderManager.bYY;
      MC.Cr();
      double var10003 = RenderManager.bYZ;
      MC.Cr();
      return new ScriptVector3d(var10002, var10003, RenderManager.bZa);
   }

   public static Color intArrayToColor(int[] var0) {
      int[] var1 = Arrays.stream(var0).map(var0x -> Math.min(var0x, 255)).toArray();
      return new Color(var1[0], var1[1], var1[2], var1.length >= 4 ? var1[3] : 255);
   }

   public void rectangle(double var1, double var3, double var5, double var7, int[] var9) {
      try {
      try {
         RenderUtil.d(var1, var3, var5, var7, intArrayToColor(var9));
      } catch (Exception var11) {
         throw new ScriptException("Not enough elements in the array!");
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void rectangle(double var1, double var3, double var5, double var7) {
      RenderUtil.rectangle(var1, var3, var5, var7);
   }

   public void rainbowRectangle(double var1, double var3, double var5, double var7) {
      RenderUtil.rainbowRectangle(var1, var3, var5, var7);
   }

   public void roundedRectangle(double var1, double var3, double var5, double var7, double var9, int[] var11) {
      RenderUtil.c(var1, var3, var5, var7, var9, intArrayToColor(var11));
   }

   public void roundedOutlineRectangle(double var1, double var3, double var5, double var7, double var9, double var11, int[] var13) {
      RenderUtil.a(var1, var3, var5, var7, var9, var11, intArrayToColor(var13));
   }

   public void centeredRectangle(double var1, double var3, double var5, double var7, int[] var9) {
      try {
      try {
         RenderUtil.d(var1 - var5 / 2.0, var3 - var7 / 2.0, var5, var7, intArrayToColor(var9));
      } catch (Exception var11) {
         throw new ScriptException("Not enough elements in the array!");
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void centeredRectangle(double var1, double var3, double var5, double var7) {
      RenderUtil.rectangle(var1 - var5 / 2.0, var3 - var7 / 2.0, var5, var7);
   }

   public void smoothCamera() {
      cl.cn();
   }

   public void renderItemIcon(double var1, double var3, int var5, ScriptItemStack var6) {
      RenderUtil.a(var1, var3, var5, var6.getWrapped());
   }

   public void drawLine3D(double var1, double var3, double var5, double var7, double var9, double var11, int[] var13, float var14) {
      RenderUtil.a(var1, var3, var5, var7, var9, var11, intArrayToColor(var13), var14);
   }

   public void drawLine3D(ScriptVector3d var1, ScriptVector3d var2, int[] var3, float var4) {
      this.drawLine3D(var1.getX(), var1.getY(), var1.getZ(), var2.getX(), var2.getY(), var2.getZ(), var3, var4);
   }

   public ScriptMCFontRenderer getMinecraftFontRenderer() {
      return new ScriptMCFontRenderer(MC.fontRendererObj);
   }

   public ScriptRiseFontRenderer getMainFontRenderer(int var1) {
      return new ScriptRiseFontRenderer((agp)gc.ku.a(var1, ge.kI));
   }

   public ScriptRiseFontRenderer getMainFontRendererBold(int var1) {
      return new ScriptRiseFontRenderer((agp)gc.ku.a(var1, ge.kJ));
   }

   public ScriptRiseFontRenderer getMainFontRendererMedium(int var1) {
      return new ScriptRiseFontRenderer((agp)gc.ku.a(var1, ge.kH));
   }

   public ScriptRiseFontRenderer getMainFontRendererLight(int var1) {
      return new ScriptRiseFontRenderer((agp)gc.ku.a(var1, ge.kG));
   }

   public ScriptRiseFontRenderer getCustomFontRenderer(String var1, int var2, boolean var3) {
      return new ScriptRiseFontRenderer(new agp(new Font(var1, 0, var2), var3));
   }

   public ScriptRiseFontRenderer getCustomFontRendererBold(String var1, int var2, boolean var3) {
      return new ScriptRiseFontRenderer(new agp(new Font(var1, 1, var2), var3));
   }

   public ScriptRiseFontRenderer getCustomFontRendererItalic(String var1, int var2, boolean var3) {
      return new ScriptRiseFontRenderer(new agp(new Font(var1, 2, var2), var3));
   }

   public ScriptRiseFontRenderer getCustomFontRendererBoldItalic(String var1, int var2, boolean var3) {
      return new ScriptRiseFontRenderer(new agp(new Font(var1, 3, var2), var3));
   }

   public float getEyeHeight() {
      return MC.bki.getEyeHeight();
   }

   public int[] getThemeColor() {
      int[] var1 = new int[4];
      Color var2 = a.a.k().sj().sk();
      var1[0] = var2.getRed();
      var1[1] = var2.getGreen();
      var1[2] = var2.getBlue();
      var1[3] = var2.getAlpha();
      return var1;
   }

   public int[] getSecondaryColor() {
      int[] var1 = new int[4];
      Color var2 = a.a.k().sj().sl();
      var1[0] = var2.getRed();
      var1[1] = var2.getGreen();
      var1[2] = var2.getBlue();
      var1[3] = var2.getAlpha();
      return var1;
   }

   public void blur(JSObject var1) {
      try {
      if (!var1.isFunction()) {
         throw new ScriptException("Not a function!");
      } else {
         this.b(gh.kW).c(() -> var1.call(null, new Object[0]));
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void postBloom(JSObject var1) {
      this.bloom(var1);
   }

   public void bloom(JSObject var1) {
      try {
      if (!var1.isFunction()) {
         throw new ScriptException("Not a function!");
      } else {
         this.b(gh.kV).c(() -> var1.call(null, new Object[0]));
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public int[] getBackgroundShade() {
      this.sj();
      Color var1 = aef.su();
      return new int[]{var1.getRed(), var1.getBlue(), var1.getGreen(), var1.getAlpha()};
   }

   public int[] getDropShadow() {
      Color var1 = this.sj().so();
      return new int[]{var1.getRed(), var1.getBlue(), var1.getGreen(), var1.getAlpha()};
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
