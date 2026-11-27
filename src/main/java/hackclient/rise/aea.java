package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;

public class aea extends net.minecraft.client.gui.bp {
   private final afq aFG = new afq(afr.aJF, 1000L);
   private final rip.vantage.commons.util.time.a aFH = new rip.vantage.commons.util.time.a();

   @Override
   public void initGui() {
      this.aFG.aX();
      this.aFH.aX();
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      RenderUtil.d(0.0, 0.0, (double)aHu.bjX, (double)aHu.bjY, Color.BLACK);
      this.aFG.S(this.aFH.aLy() > 4000L ? 0.0 : 255.0);
      ScaledResolution var4 = new ScaledResolution(aHu);
      gc.ku
         .a(24, ge.kI)
         .c(
            "Note: This is private prerelease software",
            (double)var4.getScaledWidth() / 2.0,
            (double)var4.getScaledHeight() / 2.0 - 70.0,
            ajd.d(Color.WHITE, (int)this.aFG.tp()).getRGB()
         );
      gc.ku
         .a(24, ge.kI)
         .c(
            "Features, interfaces and sequences are not final and can be expected to change at any time",
            (double)var4.getScaledWidth() / 2.0,
            (double)var4.getScaledHeight() / 2.0 - 50.0,
            ajd.d(Color.WHITE, (int)this.aFG.tp()).getRGB()
         );
      gc.ku
         .a(16, ge.kI)
         .c(
            "© Rise Client 2022. All Rights Reserved",
            (double)var4.getScaledWidth() / 2.0,
            (double)var4.getScaledHeight() / 2.0 + 70.0,
            ajd.d(Color.WHITE, (int)this.aFG.tp() / 2).getRGB()
         );
      if (this.aFH.T(5000L)) {
         aHu.a(new aap());
      }
   }
}
