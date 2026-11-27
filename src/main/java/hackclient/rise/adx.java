package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.d;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.bp;
import net.minecraft.util.ResourceLocation;
import rip.vantage.commons.util.time.a;
import rise.local.config.ConfigRuntime;

public class adx extends bp {
   private final String aFx = "";
   private final String aFy = "";
   private final ArrayList<adz> aFz = new ady(this);
   private final a aFA = new a();
   private final int aFB = 0;
   private boolean yp = false;
   private final afq aFC = new afq(afr.aJF, 3000L);

   public void initGui() {
   }

   public void drawScreen(int var1, int var2, float var3) {
      if (!this.yp) {
         this.yp = true;
         this.aFA.aX();
         this.aFC.V(255.0);
         this.aFC.aX();
      }

      this.aFC.S(0.0);
      ScaledResolution var4 = new ScaledResolution(aHu);
      RenderUtil.e(Color.WHITE);
      RenderUtil.d(0.0, 0.0, (double)var4.getScaledWidth(), (double)var4.getScaledHeight(), Color.BLACK);
      RenderUtil.a(
         new ResourceLocation("rise/images/splash.png"),
         (double)var4.getScaledWidth() / 2.0 - 75.0,
         (double)var4.getScaledHeight() / 2.0 - 25.0,
         150.0,
         50.0,
         new Color(255, 255, 255, (int)this.aFC.tp())
      );
      if (this.aFA.T(4000L)) {
         d var10000 = aHu;
         ConfigRuntime.restoreProfile();
         aeb var10001 = new aeb();
         try {
            Class.forName("OfflineBootstrap").getMethod("clientReady").invoke(null);
         } catch (Throwable ignored) {
         }
         var10000.a(var10001);
      }
   }
}
