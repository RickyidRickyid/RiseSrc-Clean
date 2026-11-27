package com.alan.clients.ui.menu.impl.account.impl;

import com.alan.clients.ui.menu.impl.account.AccountManagerScreen;
import hackclient.rise.RenderUtil;
import hackclient.rise.adp;
import hackclient.rise.ads;
import hackclient.rise.aeh;
import hackclient.rise.ael;
import hackclient.rise.afo;
import hackclient.rise.afq;
import hackclient.rise.afr;
import hackclient.rise.agm;
import hackclient.rise.ajd;
import hackclient.rise.ajk;
import hackclient.rise.ajo;
import hackclient.rise.gc;
import hackclient.rise.ge;
import hackclient.rise.gh;
import java.awt.Color;
import java.awt.Desktop;
import java.net.URI;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.bp;
import net.minecraft.util.ResourceLocation;

public class AddAccountScreen extends bp implements aeh {
   private static final agm FONT_RENDERER = gc.ku.a(36, ge.kJ);
   private static final agm AD_FONT_RENDERER = gc.ku.a(16, ge.kI);
   private static final agm DISCOUNT_FONT_RENDERER = gc.ku.a(14, ge.kJ);
   private static final ResourceLocation XBOX_RESOURCE = new ResourceLocation("rise/images/xbox.png");
   private static final ResourceLocation MICROSOFT_RESOURCE = new ResourceLocation("rise/images/microsoft.png");
   private static final ResourceLocation CRACKED_RESOURCE = new ResourceLocation("rise/images/minecraft.png");
   private static final ResourceLocation COOKIE_RESOURCE = new ResourceLocation("rise/images/Cookie.png");
   private static final ResourceLocation LOCALTS_RESOURCE = new ResourceLocation("rise/images/localts.png");
   private static final String AD_TEXT = "Need alts? Localts purchases in Rise are 5% off — Click here!";
   private static final String AD_URL = "https://localts.store/?campaign=rise";
   private static final int AD_LOGO_SIZE = 24;
   private static final int AD_GAP = 8;
   private static final int AD_SIDE_PADDING = 14;
   private static final float CENTER_REF_HEIGHT = gc.ku.a(24, ge.kJ).tZ();
   private static bp reference;
   private afq animation;
   private afq adHoverAnimation;
   private int adX;
   private int adY;
   private int adWidth;
   private int adHeight;
   private static final Runnable BACKGROUND_RUNNABLE = () -> {
      ScaledResolution var0 = new ScaledResolution(aHu);
      RenderUtil.d(0.0, 0.0, (double)var0.getScaledWidth(), (double)var0.getScaledHeight(), Color.BLACK);
   };
   private static final Runnable CANCEL_RUNNABLE = () -> aHu.a(new AccountManagerScreen(reference));
   private static final Runnable CRACKED_RUNNABLE = () -> aHu.a(new AddCrackedScreen());
   private static final Runnable MICROSOFT_RUNNABLE = () -> aHu.a(new AddMicrosoftScreen());
   private static final Runnable GAMEPASS_RUNNABLE = () -> aHu.a(new AddSessionIDScreen());
   private static final Runnable COOKIE_RUNNABLE = () -> aHu.a(new AddCookieScreen());
   private static final Runnable LOCALTS_RUNNABLE = () -> aHu.a(new AddLocaltsScreen());
   private final ads[] menuButtons = new ads[5];

   private static float centeredTextY(double var0, double var2, agm var4) {
      return (float)(var0 + var2 / 2.0 - 4.0 * (double)var4.tZ() / (double)CENTER_REF_HEIGHT);
   }

   public AddAccountScreen() {
      reference = this;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.animation.S(0.0);
      ajk.aTW.a(ajo.aUd, var3, null);
      this.b(gh.kW).c(BACKGROUND_RUNNABLE);
      this.adHoverAnimation.S(ael.a((double)this.adX, (double)this.adY, (double)this.adWidth, (double)this.adHeight, var1, var2) ? 100.0 : 45.0);
      this.b(gh.kX)
         .c(
            () -> FONT_RENDERER.c(
                  "Select your login method", (double)(this.width / 2), (double)(this.height / 2 - 76) + this.animation.tp(), Color.WHITE.getRGB()
               )
         );
      Color var4 = ajd.d(Color.BLACK, 150);
      Color var5 = ajd.d(Color.WHITE, (int)(150.0 + this.adHoverAnimation.tp()));
      this.b(gh.kW).c(() -> RenderUtil.c((double)this.adX, (double)this.adY, (double)this.adWidth, (double)this.adHeight, 5.0, Color.WHITE));
      this.b(gh.kV)
         .c(
            () -> RenderUtil.c(
                  (double)((float)this.adX + 0.5F), (double)((float)this.adY + 0.5F), (double)(this.adWidth - 1), (double)(this.adHeight - 1), 6.0, var4
               )
         );
      this.b(gh.kX)
         .c(
            () -> {
               RenderUtil.c(
                  (double)this.adX, (double)this.adY, (double)this.adWidth, (double)this.adHeight, 5.0, ajd.d(adp.aFj, (int)this.adHoverAnimation.tp() - 15)
               );
               RenderUtil.a((double)this.adX, (double)this.adY, (double)this.adWidth, (double)this.adHeight, 5.0, 1.0, ajd.d(adp.aFd, 32), ajd.d(adp.aFc, 32));
               int var2x = this.adX + 14;
               int var3x = this.adY + (this.adHeight - 24) / 2;
               RenderUtil.a(LOCALTS_RESOURCE, (float)var2x, (float)var3x, 24.0F, 24.0F, var5);
               float var4x = (float)(var2x + 24 + 8);
               float var5x = centeredTextY((double)this.adY, (double)this.adHeight, AD_FONT_RENDERER);
               AD_FONT_RENDERER.a("Need alts? Localts purchases in Rise are 5% off — Click here!", (double)var4x, (double)var5x, var5.getRGB());
            }
         );

      for (ads var9 : this.menuButtons) {
         var9.c(var1, var2, var3);
      }

      this.b(gh.kX)
         .c(
            () -> {
               ads var1x = this.menuButtons[4];
               if (var1x != null) {
                  String var2x = "5% OFF";
                  float var3x = 16.0F;
                  float var4x = (float)(DISCOUNT_FONT_RENDERER.bQ(var2x) + 16);
                  float var5x = (float)(var1x.getX() + var1x.px() / 2.0 - (double)(var4x / 2.0F));
                  float var6 = (float)(var1x.getY() + var1x.db() - (double)var3x - 10.0);
                  RenderUtil.c((double)var5x, (double)var6, (double)var4x, (double)var3x, 7.0, new Color(38, 132, 93, 225));
                  DISCOUNT_FONT_RENDERER.c(
                     var2x, (double)(var5x + var4x / 2.0F), (double)centeredTextY((double)var6, (double)var3x, DISCOUNT_FONT_RENDERER), Color.WHITE.getRGB()
                  );
               }
            }
         );
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      if (ael.a((double)this.adX, (double)this.adY, (double)this.adWidth, (double)this.adHeight, var1, var2)) {
         afo.A("login_ad", "https://localts.store/?campaign=rise");

         try {
            Desktop.getDesktop().browse(new URI("https://localts.store/?campaign=rise"));
         } catch (Exception var8) {
            var8.printStackTrace();
         }
      } else {
         for (ads var7 : this.menuButtons) {
            if (ael.a(var7.getX(), var7.getY(), var7.px(), var7.db(), var1, var2)) {
               var7.rX();
               break;
            }
         }
      }
   }

   @Override
   public void initGui() {
      int var1 = this.menuButtons.length;
      byte var2 = 100;
      short var3 = 140;
      byte var4 = 5;
      int var5 = this.width / 2 - ((var1 & 1) == 0 ? (var2 + var4) * (var1 / 2) + var4 / 2 : (var2 + var4) * (var1 / 2) + var2 / 2);
      this.menuButtons[0] = new ads(0.0, 0.0, 0.0, 0.0, GAMEPASS_RUNNABLE, "SessionID/refID", XBOX_RESOURCE);
      this.menuButtons[1] = new ads(0.0, 0.0, 0.0, 0.0, MICROSOFT_RUNNABLE, "Microsoft", MICROSOFT_RESOURCE);
      this.menuButtons[2] = new ads(0.0, 0.0, 0.0, 0.0, CRACKED_RUNNABLE, "Cracked", CRACKED_RESOURCE);
      this.menuButtons[3] = new ads(0.0, 0.0, 0.0, 0.0, COOKIE_RUNNABLE, "Cookie", COOKIE_RESOURCE);
      this.menuButtons[4] = new ads(0.0, 0.0, 0.0, 0.0, LOCALTS_RUNNABLE, "Localts", LOCALTS_RESOURCE);

      for (ads var9 : this.menuButtons) {
         var9.setX((double)var5);
         var9.setY((double)(this.height / 2 - var3 / 2 + 24));
         var9.R((double)var2);
         var9.h((double)var3);
         var5 += var2 + var4;
      }

      this.animation = new afq(afr.aJK, 600L);
      this.animation.T(-200.0);
      this.adHoverAnimation = new afq(afr.aJz, 200L);
      this.adWidth = 60 + AD_FONT_RENDERER.bQ("Need alts? Localts purchases in Rise are 5% off — Click here!");
      this.adHeight = 40;
      this.adX = this.width / 2 - this.adWidth / 2;
      this.adY = this.height - 50;
   }
}
