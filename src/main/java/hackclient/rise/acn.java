package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;

public class acn implements ach, aeh {
   @Override
   public void b(int var1, int var2, float var3) {
      Vector2f var4 = this.v().pH();
      Vector2f var5 = this.v().pI();
      double var6 = this.v().pJ().aBA;
      gc.ku.a(32, ge.kI).a(a.b, (double)var4.getX() + var6 + 20.0, (double)(var4.getY() + 20.0F), Color.WHITE.getRGB());
      gc.ku
         .a(16, ge.kI)
         .a("6", (double)var4.getX() + var6 + 20.0 + (double)gc.ku.a(32, ge.kI).bQ(a.b), (double)(var4.getY() + 18.0F), new Color(255, 255, 255, 100).getRGB());
      gc.ku.a(17, ge.kI).a("6.9.95", (double)var4.getX() + var6 + 20.0, (double)(var4.getY() + 50.0F), new Color(255, 255, 255, 164).getRGB());
      double var9 = (double)System.currentTimeMillis() / 1000.0 % 45.0 * 11.0;
      ajg.ii();
      ajg.a(new ScaledResolution(aHu), (double)var4.getX() + var6, (double)(var4.getY() + 90.0F), (double)var5.getX(), (double)(var5.getY() - 175.0F));
      gc.ku
         .a(17, ge.kI)
         .a(
            re(),
            (double)var4.getX() + var6 + 20.0,
            (double)(var4.getY() + 100.0F) - var9 + (double)(var5.getY() - 175.0F),
            new Color(164, 164, 164, 64).getRGB()
         );
      gc.ku
         .a(17, ge.kI)
         .a(
            rf(),
            (double)var4.getX() + var6 + 155.0,
            (double)(var4.getY() + 100.0F) - var9 + (double)(var5.getY() - 175.0F),
            new Color(164, 164, 164, 64).getRGB()
         );
      ajg.disable();
   }

   private static String re() {
      return "Rise 6 (riseclient.com)\n\nDesigned and built by Alan and Hazsi.\n\nAdditional Development\n  -> Nicklas, Tecnio, Patrick, Strikeless\n\nUI/UX Design\n  -> Hazsi, Alan\n\nRendering/OpenGL\n  -> Patrick, Strikeless\n\nProtection and Obfuscation\n  -> Alan, NyanCatForEver\n\nScripting Documentation\n  -> Alice\n\nLocalization\n-> a cat (Romanian)\n-> Alice (Russian)\n-> Bx2 (Arabic)\n-> El Gatito Grande (Portuguese)\n-> days (Hebrew)\n-> Duits/Jess (Indonesian)\n-> fan87 (Chinese Traditional)\n-> Grekgamer13 (Greek)\n-> Jb (Austrian)\n-> kinja (Polish)\n-> I_only_die_twice (Swedish)\n\nSpecial Thanks\n  -> Auth and Error as contributing to development\n  -> Config and script makers\n  -> You, as a user of Rise. Thank you, on behalf of all of us!\n";
   }

   private static String rf() {
      return "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n-> im ray (Latvian)\n-> Novus (Spanish)\n-> Mongrall (Hungarian)\n-> MOON (Italian)\n-> Stimular (Czech)\n-> Tapludeforfair (French)\n-> toastedwaffles (Vietnamese)\n-> trollo (German)\n-> Velcola (Norwegian)\n-> whoistinywifi (Thai)\n-> YK_FCZ (Chinese Simplified)\n";
   }
}
