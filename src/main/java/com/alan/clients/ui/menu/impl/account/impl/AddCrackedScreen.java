package com.alan.clients.ui.menu.impl.account.impl;

import com.alan.clients.ui.menu.impl.account.AccountManagerScreen;
import hackclient.rise.RenderUtil;
import hackclient.rise.Vector2d;
import hackclient.rise.adr;
import hackclient.rise.adw;
import hackclient.rise.aeh;
import hackclient.rise.ael;
import hackclient.rise.aey;
import hackclient.rise.afp;
import hackclient.rise.afq;
import hackclient.rise.afr;
import hackclient.rise.agm;
import hackclient.rise.agv;
import hackclient.rise.agw;
import hackclient.rise.ajk;
import hackclient.rise.ajo;
import hackclient.rise.gc;
import hackclient.rise.ge;
import hackclient.rise.gh;
import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.bp;

public class AddCrackedScreen extends bp implements aeh {
   private static final agm FONT_RENDERER = gc.ku.a(36, ge.kJ);
   private final adr[] menuButtons = new adr[5];
   private static agw usernameBox;
   private static bp reference;
   private afq animation;
   private static final Runnable TEXT_BOX_RUNNABLE = () -> usernameBox.J(true);
   private static final Runnable CANCEL_RUNNABLE = () -> aHu.a(new AccountManagerScreen(reference));
   private static final Runnable GENERATE_RANDOM_RUNNABLE = () -> new Thread(() -> {
         String var0 = afp.th();
         if (var0 != null && validate(var0)) {
            usernameBox.bX(var0);
         }
      }, "Account generation thread").start();
   private static final Runnable ADD_RUNNABLE = () -> {
      String var0 = usernameBox.aaw;
      if (validate(var0)) {
         aey var1 = new aey(var0);
         AccountManagerScreen.addAccount(var1);
         var1.sO();
         CANCEL_RUNNABLE.run();
      }
   };
   private static final Runnable LOGIN_RUNNABLE = () -> {
      String var0 = usernameBox.aaw;
      if (validate(var0)) {
         new aey(var0).sO();
         CANCEL_RUNNABLE.run();
      }
   };
   private static final Runnable BACKGROUND_RUNNABLE = () -> {
      ScaledResolution var0 = new ScaledResolution(aHu);
      RenderUtil.d(0.0, 0.0, (double)var0.getScaledWidth(), (double)var0.getScaledHeight(), Color.BLACK);
   };

   public AddCrackedScreen() {
      reference = this;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.animation.S(0.0);
      ajk.aTW.a(ajo.aUd, var3, null);
      this.b(gh.kW).c(BACKGROUND_RUNNABLE);

      for (adr var7 : this.menuButtons) {
         var7.c(var1, var2, var3);
      }

      this.b(gh.kX).c(() -> {
         FONT_RENDERER.c("Select your username", (double)(this.width / 2), (double)(this.height / 2 - 64) + this.animation.tp(), Color.WHITE.getRGB());
         usernameBox.qu();
      });
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      usernameBox.d(var1, var2, var3);

      for (adr var7 : this.menuButtons) {
         if (ael.a(var7.getX(), var7.getY(), var7.px(), var7.db(), var1, var2)) {
            var7.rX();
            break;
         }
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (usernameBox.ux()) {
         usernameBox.b(var1, var2);
      }
   }

   @Override
   public void initGui() {
      short var1 = 200;
      byte var2 = 24;
      byte var3 = 4;
      float var4 = (float)(var1 - var3 * 2) / 3.0F;
      Vector2d var5 = new Vector2d((double)(this.width / 2 - var1 / 2), (double)(this.height / 2 - 24));
      usernameBox = new agw(var5.q((double)(var1 / 2), 8.0), gc.ku.a(24, ge.kJ), Color.WHITE, agv.aMw, "Username", (float)var1);
      this.menuButtons[0] = new adw(var5.x, var5.y, (double)var1, (double)var2, TEXT_BOX_RUNNABLE, "");
      this.menuButtons[1] = new adw(var5.x, var5.y + (double)var2 + (double)var3, (double)var1, (double)var2, GENERATE_RANDOM_RUNNABLE, "Generate random");
      this.menuButtons[2] = new adw(var5.x, var5.y + (double)((var2 + var3) * 2), (double)var4, (double)var2, ADD_RUNNABLE, "Add");
      this.menuButtons[3] = new adw(
         var5.x + (double)var4 + (double)var3, var5.y + (double)((var2 + var3) * 2), (double)var4, (double)var2, LOGIN_RUNNABLE, "Login"
      );
      this.menuButtons[4] = new adw(
         var5.x + (double)((var4 + (float)var3) * 2.0F), var5.y + (double)((var2 + var3) * 2), (double)var4, (double)var2, CANCEL_RUNNABLE, "Cancel"
      );
      this.animation = new afq(afr.aJK, 600L);
      this.animation.T(-200.0);
   }

   private static boolean validate(String var0) {
      if (var0.length() >= 3 && var0.length() <= 16) {
         for (char var4 : var0.toCharArray()) {
            if (!Character.isLetterOrDigit(var4) && var4 != '_') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }
}
