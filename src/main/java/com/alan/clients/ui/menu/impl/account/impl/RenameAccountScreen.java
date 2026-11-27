package com.alan.clients.ui.menu.impl.account.impl;

import com.alan.clients.ui.menu.impl.account.AccountManagerScreen;
import com.alan.clients.ui.menu.impl.account.display.AccountViewModel;
import hackclient.rise.RenderUtil;
import hackclient.rise.Vector2d;
import hackclient.rise.a;
import hackclient.rise.adr;
import hackclient.rise.adw;
import hackclient.rise.aeh;
import hackclient.rise.ael;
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

public class RenameAccountScreen extends bp implements aeh {
   private static final agm FONT_RENDERER = gc.ku.a(36, ge.kJ);
   private final adr[] menuButtons = new adr[3];
   private static agw usernameBox;
   private static bp reference;
   private AccountViewModel<?> accountViewModel;
   private afq animation;
   private static final Runnable TEXT_BOX_RUNNABLE = () -> usernameBox.J(true);
   private final Runnable CANCEL_RUNNABLE = () -> aHu.a(new AccountManagerScreen(reference));
   private final Runnable UPDATE_RUNNABLE = () -> {
      String var1x = usernameBox.aaw;
      if (this.validate(var1x)) {
         System.out.println("Updating username to " + var1x);
         this.accountViewModel.getAccount().setName(var1x);
         this.accountViewModel.getAccount().sO();
         a.a.q().update();
         this.CANCEL_RUNNABLE.run();
         System.out.println("Write");
      }
   };
   private static final Runnable BACKGROUND_RUNNABLE = () -> {
      ScaledResolution var0 = new ScaledResolution(aHu);
      RenderUtil.d(0.0, 0.0, (double)var0.getScaledWidth(), (double)var0.getScaledHeight(), Color.BLACK);
   };

   public RenameAccountScreen(AccountViewModel<?> var1) {
      this.accountViewModel = var1;
      reference = this;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.animation.S(0.0);
      ajk.aTW.a(ajo.aUd, var3, null);
      this.b(gh.kW).c(BACKGROUND_RUNNABLE);
      FONT_RENDERER.c("Update your username", (double)(this.width / 2), (double)(this.height / 2 - 64) + this.animation.tp(), Color.WHITE.getRGB());
      this.accountViewModel.draw();

      for (adr var7 : this.menuButtons) {
         var7.c(var1, var2, var3);
      }

      usernameBox.qu();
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
      float var4 = (float)(var1 - var3) / 2.0F;
      Vector2d var5 = new Vector2d((double)(this.width / 2 - var1 / 2), (double)(this.height / 2 - 32));
      this.accountViewModel = new AccountViewModel<>(this.accountViewModel.getAccount(), (float)var5.x, (float)var5.y, 200.0F, 40.0F);
      this.accountViewModel.setScreenHeight(this.height);
      var5 = new Vector2d((double)(this.width / 2 - var1 / 2), (double)(this.height / 2 + 32));
      usernameBox = new agw(var5.q((double)(var1 / 2), 8.0), gc.ku.a(24, ge.kI), Color.WHITE, agv.aMw, "Username", (float)var1);
      usernameBox.bX(this.accountViewModel.getAccount().getName());
      this.menuButtons[0] = new adw(var5.x, var5.y, (double)var1, (double)var2, TEXT_BOX_RUNNABLE, "");
      this.menuButtons[1] = new adw(var5.x, var5.y + (double)var2 + (double)var3, (double)var4, (double)var2, this.UPDATE_RUNNABLE, "Update");
      this.menuButtons[2] = new adw(
         var5.x + (double)var4 + (double)var3, var5.y + (double)var2 + (double)var3, (double)var4, (double)var2, this.CANCEL_RUNNABLE, "Back"
      );
      this.animation = new afq(afr.aJK, 600L);
      this.animation.T(-200.0);
   }

   private boolean validate(String var1) {
      if (var1.length() >= 3 && var1.length() <= 16) {
         for (char var5 : var1.toCharArray()) {
            if (!Character.isLetterOrDigit(var5) && var5 != '_') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }
}
