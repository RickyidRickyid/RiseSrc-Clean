package hackclient.rise;

import com.alan.clients.ui.menu.impl.account.AccountManagerScreen;
import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;

public final class aeb extends ado {
   private afq animation = new afq(afr.aJK, 600L);
   private adw aFT;
   private adw aFU;
   private adw aFV;
   private adw aFW;
   private adr[] menuButtons;
   private boolean aFX;

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      adr[] var4 = this.menuButtons;
      if (var4 != null && this.aFT != null) {
         ScaledResolution var5 = aHu.ka;
         ajk.aTW.a(ajo.aUd, var3, null);
         this.b(gh.kW).c(() -> RenderUtil.d(0.0, 0.0, (double)var5.getScaledWidth(), (double)var5.getScaledHeight(), Color.BLACK));

         for (adr var9 : var4) {
            var9.c(var1, var2, var3);
         }

         agm var13 = gc.ku.a(64, ge.kI);
         double var14 = this.aFT.getY() - (double)var13.tZ();
         this.animation.S(var14);
         String var15 = this.aFX ? "Rice" : a.b;
         double var10 = this.animation.tp();
         Color var12 = ajd.d(Color.WHITE, (int)(var10 / var14 * 200.0));
         this.b(gh.kX)
            .c(
               () -> {
                  var13.c(var15, (double)((float)this.width / 2.0F), var10, var12.getRGB());
                  gc.ku
                     .a(16, ge.kI)
                     .d(
                        "Made with <3 by Alan and The_Bi11iona1re",
                        (double)(var5.getScaledWidth() - 5),
                        (double)(var5.getScaledHeight() - 20),
                        ajd.d(aFg, 100).getRGB()
                     );
                  gc.ku
                     .a(12, ge.kI)
                     .d(
                        "© Rise Client 2026. All Rights Reserved",
                        (double)(var5.getScaledWidth() - 5),
                        (double)(var5.getScaledHeight() - 10),
                        ajd.d(aFg, 100).getRGB()
                     );
                  if (!System.getProperty("java.vm.vendor").toLowerCase().contains("oracle corporation")) {
                     gc.ku.a(32, ge.kJ);
                  }
               }
            );
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      switch (var2) {
         case 203:
            System.out.println("Reconnecting");
            rip.vantage.network.core.a.aLC().aLJ();
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      if (this.menuButtons != null) {
         if (var3 == 0) {
            for (adr var7 : this.menuButtons) {
               if (ael.a(var7.getX(), var7.getY(), var7.px(), var7.db(), var1, var2)) {
                  var7.rX();
                  break;
               }
            }
         }
      }
   }

   @Override
   public void initGui() {
      this.aFX = Math.random() > 0.98;
      int var1 = this.width / 2;
      int var2 = this.height / 2;
      short var3 = 180;
      byte var4 = 24;
      byte var5 = 6;
      int var6 = var1 - var3 / 2;
      int var7 = var2 - var4 / 2 - var5 / 2 - var4 / 2;
      this.aFT = new adw((double)var6, (double)var7, (double)var3, (double)var4, () -> aHu.a(new net.minecraft.client.gui.ce(this)), "Singleplayer");
      this.aFU = new adw(
         (double)var6, (double)(var7 + var4 + var5), (double)var3, (double)var4, () -> aHu.a(new net.minecraft.client.gui.aq(this)), "Multiplayer"
      );
      this.aFV = new adw(
         (double)(var6 + var3 / 2 + var5 / 2),
         (double)(var7 + var4 * 2 + var5 * 2),
         (double)(var3 / 2 - var5 / 2),
         (double)var4,
         () -> aHu.a(new AccountManagerScreen(this)),
         "Alts"
      );
      this.aFW = new adw(
         (double)var6,
         (double)(var7 + var4 * 2 + var5 * 2),
         (double)(var3 / 2 - var5 / 2),
         (double)var4,
         () -> aHu.a(new net.minecraft.client.gui.au(this, aHu.aLB)),
         "Options"
      );
      this.animation = new afq(afr.aJK, 600L);
      this.menuButtons = new adr[]{this.aFT, this.aFU, this.aFV, this.aFW};
   }
}
