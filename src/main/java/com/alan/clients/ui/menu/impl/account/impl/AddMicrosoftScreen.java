package com.alan.clients.ui.menu.impl.account.impl;

import com.alan.clients.ui.menu.impl.account.AccountManagerScreen;
import com.alan.clients.ui.menu.impl.account.display.AccountViewModel;
import hackclient.rise.RenderUtil;
import hackclient.rise.Vector2d;
import hackclient.rise.adr;
import hackclient.rise.adw;
import hackclient.rise.aeh;
import hackclient.rise.ael;
import hackclient.rise.aez;
import hackclient.rise.afq;
import hackclient.rise.afr;
import hackclient.rise.agm;
import hackclient.rise.ajk;
import hackclient.rise.ajo;
import hackclient.rise.gc;
import hackclient.rise.ge;
import hackclient.rise.gh;
import java.awt.Color;
import net.minecraft.client.d;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.bp;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class AddMicrosoftScreen extends bp implements aeh {
   private static final agm FONT_RENDERER = gc.ku.a(36, ge.kJ);
   private static final agm INFO_FONT_RENDERER = gc.ku.a(18, ge.kI);
   private static AccountViewModel<aez> accountViewModel;
   private static bp reference;
   private final adr[] menuButtons = new adr[2];
   private afq animation;
   private static final Runnable CANCEL_RUNNABLE = () -> aHu.a(new AccountManagerScreen(reference));
   private static final Runnable ADD_RUNNABLE = () -> {
      if (accountViewModel.getAccount().lI()) {
         AccountManagerScreen.addAccount(accountViewModel.getAccount());
         CANCEL_RUNNABLE.run();
      }
   };
   private static final Runnable BACKGROUND_RUNNABLE = () -> {
      ScaledResolution var0 = new ScaledResolution(aHu);
      RenderUtil.d(0.0, 0.0, (double)var0.getScaledWidth(), (double)var0.getScaledHeight(), Color.BLACK);
   };

   public AddMicrosoftScreen() {
      reference = this;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      if (accountViewModel.getAccount().lI()) {
         this.animation.S(36.0);
      } else {
         this.animation.S(0.0);
      }

      ajk.aTW.a(ajo.aUd, var3, null);
      this.b(gh.kW).c(BACKGROUND_RUNNABLE);
      this.b(gh.kX)
         .c(
            () -> {
               FONT_RENDERER.c(
                  "Log in to your microsoft account", (double)(this.width / 2), (double)(this.height / 2 - 96) + this.animation.tp(), Color.WHITE.getRGB()
               );
               INFO_FONT_RENDERER.c(
                  "A link has been copied to your clipboard.",
                  (double)(this.width / 2),
                  (double)(this.height / 2 - 64) + this.animation.tp(),
                  Color.WHITE.darker().getRGB()
               );
               INFO_FONT_RENDERER.c(
                  "To load a cookie, please use firefox and install \"Cookie Quick Manager\".",
                  (double)(this.width / 2),
                  (double)(this.height / 2 - 48) + this.animation.tp(),
                  Color.WHITE.darker().getRGB()
               );
               INFO_FONT_RENDERER.c(
                  "To login to your own account, just fill out the form.",
                  (double)(this.width / 2),
                  (double)(this.height / 2 - 32) + this.animation.tp(),
                  Color.WHITE.darker().getRGB()
               );
               int var1x = this.width / 2;
               int var2x = this.height / 2 + 4;
               byte var3x = 12;
               if (!accountViewModel.getAccount().lI()) {
                  GlStateManager.KH();
                  GlStateManager.E((double)var1x, (double)var2x + this.animation.tp(), 0.0);
                  GlStateManager.KH();
                  GlStateManager.uk();
                  GlStateManager.R(770, 771);
                  GlStateManager.Kk();
                  GlStateManager.KA();
                  GL11.glEnable(2832);
                  GL11.glPointSize(8.0F);
                  GL11.glBegin(0);
                  long var4 = (long)((double)d.BV() * 0.5);
                  var4 %= 360L;
                  var4 -= var4 % 30L;

                  for (int var6 = 0; var6 < 360; var6 += 30) {
                     double var7x = (Math.PI * 2) * (double)var6 / 360.0;
                     double var9 = Math.cos(var7x);
                     double var11 = Math.sin(var7x);
                     float var13 = 1.0F - (float)((long)var6 + var4) % 360.0F / 360.0F;
                     GL11.glColor4f(1.0F, 1.0F, 1.0F, var13);
                     GL11.glVertex2d(var9 * (double)var3x, var11 * (double)var3x);
                  }

                  GL11.glEnd();
                  GL11.glDisable(2832);
                  GL11.glLineWidth(1.0F);
                  GlStateManager.Kz();
                  GlStateManager.ul();
                  GlStateManager.uf();
                  GlStateManager.KI();
                  GlStateManager.KI();
               }
            }
         );
      accountViewModel.draw();

      for (adr var7 : this.menuButtons) {
         var7.c(var1, var2, var3);
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      for (adr var7 : this.menuButtons) {
         if (ael.a(var7.getX(), var7.getY(), var7.px(), var7.db(), var1, var2)) {
            var7.rX();
            break;
         }
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
   }

   @Override
   public void initGui() {
      short var1 = 200;
      byte var2 = 24;
      byte var3 = 4;
      float var4 = (float)(var1 - var3) / 2.0F;
      Vector2d var5 = new Vector2d((double)(this.width / 2 - var1 / 2), (double)(this.height / 2 + 76));
      this.menuButtons[0] = new adw(var5.x, var5.y, (double)var4, (double)var2, ADD_RUNNABLE, "Add");
      this.menuButtons[1] = new adw(var5.x + (double)var4 + (double)var3, var5.y, (double)var4, (double)var2, CANCEL_RUNNABLE, "Back");
      accountViewModel = new AccountViewModel<>(aez.sX(), (float)(this.width / 2 - 100), (float)(this.height / 2 + 32), 200.0F, 40.0F);
      accountViewModel.setScreenHeight(this.height);
      this.animation = new afq(afr.aJK, 600L);
      this.animation.T(-200.0);
   }
}
