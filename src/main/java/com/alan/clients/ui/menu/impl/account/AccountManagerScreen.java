package com.alan.clients.ui.menu.impl.account;

import com.alan.clients.ui.menu.impl.account.display.AccountViewModel;
import com.alan.clients.ui.menu.impl.account.impl.AddAccountScreen;
import hackclient.rise.RenderUtil;
import hackclient.rise.a;
import hackclient.rise.adr;
import hackclient.rise.adw;
import hackclient.rise.aeb;
import hackclient.rise.aeh;
import hackclient.rise.ael;
import hackclient.rise.aev;
import hackclient.rise.afq;
import hackclient.rise.afr;
import hackclient.rise.agf;
import hackclient.rise.agu;
import hackclient.rise.ajg;
import hackclient.rise.ajk;
import hackclient.rise.ajo;
import hackclient.rise.gh;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.d;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.bp;
import org.lwjgl.opengl.GL11;

public class AccountManagerScreen extends bp implements aeh {
   private static final agf ALT_MANAGER = a.a.q();
   private static final Runnable ADD_ACCOUNT_RUNNABLE = () -> aHu.a(new AddAccountScreen());
   private static final Runnable CANCEL_RUNNABLE = () -> aHu.a(new aeb());
   private static final Runnable BACKGROUND_RUNNABLE = () -> {
      ScaledResolution var0 = new ScaledResolution(aHu);
      RenderUtil.d(0.0, 0.0, (double)var0.getScaledWidth(), (double)var0.getScaledHeight(), Color.BLACK);
   };
   private static final afq SLIDE_ANIMATION = new afq(afr.aJT, 350L);
   private static final adr[] MENU_BUTTONS = new adr[2];
   private static final List<AccountViewModel<?>> ACCOUNT_DISPLAY_LIST = new ArrayList<>();
   private static bp prevScreen;
   private boolean updateMarker;
   private static int screenWidth;
   private static int screenHeight;
   agu scrollUtil = new agu();
   private static int accountsInRow;

   public AccountManagerScreen(bp var1) {
      prevScreen = var1;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      ajk.aTW.a(ajo.aUd, var3, null);
      this.b(gh.kW).c(BACKGROUND_RUNNABLE);
      GL11.glPushMatrix();
      ajg.ii();
      this.b(gh.kV).c(() -> bp.drawRect(0, 0, 0, 0, 0));
      this.scrollUtil.ri();
      if (!ACCOUNT_DISPLAY_LIST.isEmpty()) {
         int var4 = (int)ACCOUNT_DISPLAY_LIST.get(0).getHeight();
         byte var5 = 5;
         int var6 = (int)Math.ceil((double)ACCOUNT_DISPLAY_LIST.size() / (double)accountsInRow);
         int var7 = var6 * (var4 + var5) + 16;
         int var8 = this.height - 48;
         int var9 = Math.min(0, -(var7 - var8));
         this.scrollUtil.X((double)var9);
      } else {
         this.scrollUtil.X(0.0);
      }

      for (int var10 = 0; var10 < ACCOUNT_DISPLAY_LIST.size(); var10++) {
         AccountViewModel var12 = ACCOUNT_DISPLAY_LIST.get(var10);
         var12.setScroll(this.scrollUtil.un());
         var12.draw();
      }

      ajg.a(new ScaledResolution(aHu), 0.0, 0.0, (double)this.width, (double)(this.height - 48));
      ajg.disable();
      GL11.glPopMatrix();

      for (adr var15 : MENU_BUTTONS) {
         if (var15 != null) {
            var15.c(var1, var2, var3);
         }
      }
   }

   @Override
   public void updateScreen() {
      if (this.updateMarker) {
         this.updateMarker = false;
         var var1 = new ArrayList();

         for (AccountViewModel var3 : ACCOUNT_DISPLAY_LIST) {
            if (var3.isRemovable()) {
               ALT_MANAGER.tU().remove(var3.getAccount());
               var1.add(var3);
            }
         }

         ACCOUNT_DISPLAY_LIST.removeAll(var1);
         ALT_MANAGER.update();
         this.reorderViewModels();
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      for (adr var7 : MENU_BUTTONS) {
         if (ael.a(var7.getX(), var7.getY(), var7.px(), var7.db(), var1, var2)) {
            var7.rX();
            return;
         }
      }

      for (AccountViewModel var9 : ACCOUNT_DISPLAY_LIST) {
         if (var9.mouseClicked(var1, var2, var3)) {
            this.updateMarker = true;
            return;
         }
      }
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      super.mouseReleased(var1, var2, var3);
   }

   @Override
   public void initGui() {
      super.initGui();
      screenWidth = this.width;
      screenHeight = this.height;
      int var1 = MENU_BUTTONS.length;
      byte var2 = 100;
      byte var3 = 24;
      byte var4 = 5;
      int var5 = this.width / 2 - ((var1 & 1) == 0 ? (var2 + var4) * (var1 / 2) - var4 / 2 : (var2 + var4) * (var1 / 2) + var2 / 2);
      MENU_BUTTONS[0] = new adw(0.0, 0.0, 0.0, 0.0, ADD_ACCOUNT_RUNNABLE, "Add Account");
      MENU_BUTTONS[1] = new adw(0.0, 0.0, 0.0, 0.0, CANCEL_RUNNABLE, "Cancel");

      for (adr var9 : MENU_BUTTONS) {
         var9.setX((double)var5);
         var9.setY((double)(this.height - var3 - var4 * 2));
         var9.R((double)var2);
         var9.h((double)var3);
         var5 += var2 + var4;
      }

      if (prevScreen instanceof AccountManagerScreen) {
         this.reorderViewModels();
      } else {
         ACCOUNT_DISPLAY_LIST.clear();
         ALT_MANAGER.tT();

         for (aev var12 : ALT_MANAGER.tU()) {
            addDisplay(var12);
         }

         this.b(gh.kX).c(BACKGROUND_RUNNABLE);
      }
   }

   public static void addAccount(aev var0) {
      addDisplay(var0);
      ALT_MANAGER.tU().add(var0);
      ALT_MANAGER.update();
   }

   private static void addDisplay(aev var0) {
      short var1 = 172;
      byte var2 = 40;
      byte var3 = 5;
      accountsInRow = Math.max(1, Math.min(3, (screenWidth - var1 / 3) / (var1 + var3)));
      int var4 = 16 + (var2 + var3) * (ACCOUNT_DISPLAY_LIST.size() / accountsInRow);
      int var5 = screenWidth / 2 - ((accountsInRow & 1) == 0 ? (var1 + var3) * (accountsInRow / 2) - var3 / 2 : (var1 + var3) * (accountsInRow / 2) + var1 / 2);
      var5 += (var1 + var3) * (ACCOUNT_DISPLAY_LIST.size() % accountsInRow);
      AccountViewModel var6 = new AccountViewModel<>(var0, (float)var5, (float)var4, (float)var1, (float)var2);
      var6.setScreenHeight(screenHeight);
      ACCOUNT_DISPLAY_LIST.add(var6);
   }

   private void reorderViewModels() {
      var var1 = new ArrayList<>(ACCOUNT_DISPLAY_LIST);
      ACCOUNT_DISPLAY_LIST.clear();

      for (AccountViewModel var3 : var1) {
         addDisplay(var3.getAccount());
      }
   }

   @Override
   public void onResize(d var1, int var2, int var3) {
      prevScreen = this;
      super.onResize(var1, var2, var3);
   }

   @Override
   public void onGuiClosed() {
      ACCOUNT_DISPLAY_LIST.clear();
      Arrays.fill(MENU_BUTTONS, null);
   }
}
