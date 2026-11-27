package com.alan.clients.ui.menu.impl.account.display;

import com.alan.clients.ui.menu.impl.account.impl.RenameAccountScreen;
import hackclient.rise.RenderUtil;
import hackclient.rise.adp;
import hackclient.rise.adv;
import hackclient.rise.aef;
import hackclient.rise.aeh;
import hackclient.rise.ael;
import hackclient.rise.aer;
import hackclient.rise.aes;
import hackclient.rise.aev;
import hackclient.rise.aez;
import hackclient.rise.afa;
import hackclient.rise.afq;
import hackclient.rise.afr;
import hackclient.rise.agm;
import hackclient.rise.ajd;
import hackclient.rise.ajh;
import hackclient.rise.gc;
import hackclient.rise.ge;
import hackclient.rise.gh;
import java.awt.Color;
import java.text.DateFormat;
import java.util.Date;
import lombok.Generated;

public class AccountViewModel<T extends aev> implements adp, aeh {
   private static final agm FONT_RENDERER = gc.ku.a(24, ge.kJ);
   private static final agm INFO_FONT_RENDERER = gc.ku.a(18, ge.kH);
   private static final DateFormat DATE_FORMAT = DateFormat.getDateInstance(3);
   private static final Color BLOOM_COLOR = ajd.d(Color.BLACK, 150);
   private static final Color FONT_COLOR = ajd.d(Color.WHITE, 150);
   private static final Color INFO_COLOR = ajd.d(FONT_COLOR.darker(), 150);
   private static final Color BACKGROUND_COLOR = ajd.d(aFj, 50);
   private static final Color BORDER_ONE_COLOR = ajd.d(aFd, 32);
   private static final Color BORDER_TWO_COLOR = ajd.d(aFc, 32);
   private final afq hoverAnimation;
   private final afq positionAnimation;
   private T account;
   private float x;
   private float y;
   private double scroll;
   private float width;
   private float height;
   private int screenHeight;
   private boolean removable;
   private adv[] labelButtons;
   private final Runnable defaultRenderRunnable = () -> {
      RenderUtil.c((double)this.x, (double)this.y + this.scroll, (double)this.width, (double)this.height, 5.0, BACKGROUND_COLOR);
      RenderUtil.a((double)this.x, (double)this.y + this.scroll, (double)this.width, (double)this.height, 5.0, 1.0, BORDER_ONE_COLOR, BORDER_TWO_COLOR);
      this.renderHead((double)(this.x + 4.0F), (double)(this.y + 4.0F) + this.scroll, 32);
      FONT_RENDERER.a(this.account.getName(), (double)(this.x + 40.0F), (double)(this.y + 6.0F) + this.scroll, FONT_COLOR.getRGB());
      String var1x = this.account.sT() < 31536000000L ? "Not yet" : DATE_FORMAT.format(new Date(this.account.sT()));
      INFO_FONT_RENDERER.a("Last login: " + var1x, (double)(this.x + 40.0F), (double)(this.y + 19.0F) + this.scroll, INFO_COLOR.getRGB());
      INFO_FONT_RENDERER.a("Actions:", (double)(this.x + 40.0F), (double)(this.y + 29.0F) + this.scroll, INFO_COLOR.getRGB());

      for (adv var5x : this.labelButtons) {
         var5x.setY(var5x.getY() + this.scroll);
         var5x.c(0, 0, 0.0F);
         var5x.setY(var5x.getY() - this.scroll);
      }
   };
   private final Runnable invalidRenderRunnable = () -> {
      RenderUtil.c((double)this.x, (double)this.y, (double)this.width, (double)this.height, 5.0, BACKGROUND_COLOR);
      RenderUtil.a((double)this.x, (double)this.y, (double)this.width, (double)this.height, 5.0, 1.0, BORDER_ONE_COLOR, BORDER_TWO_COLOR);
      this.renderInvalidHead((double)(this.x + 4.0F), (double)(this.y + 4.0F), 32);
      FONT_RENDERER.a("Waiting...", (double)(this.x + 40.0F), (double)(this.y + 6.0F), FONT_COLOR.getRGB());
      INFO_FONT_RENDERER.a("Last login: -", (double)(this.x + 40.0F), (double)(this.y + 19.0F), INFO_COLOR.getRGB());
      INFO_FONT_RENDERER.a("Actions: -", (double)(this.x + 40.0F), (double)(this.y + 29.0F), INFO_COLOR.getRGB());
   };
   private final Runnable bloomRunnable = () -> RenderUtil.c(
         (double)(this.x + 0.5F), (double)(this.y + 0.5F) + this.scroll, (double)(this.width - 1.0F), (double)(this.height - 1.0F), 6.0, BLOOM_COLOR
      );

   public AccountViewModel(T var1, float var2, float var3, float var4, float var5) {
      this.account = (T)var1;
      this.x = var2;
      this.y = var3;
      this.width = var4;
      this.height = var5;
      this.hoverAnimation = new afq(afr.aJE, 200L);
      this.positionAnimation = new afq(afr.aJE, 200L);
      if (!(var1 instanceof aez) && !(var1 instanceof afa)) {
         byte var6 = 2;
         this.labelButtons = new adv[]{
            new adv((double)(var2 + 76.0F), (double)(var3 + var5 - 12.0F), 28.0, 8.0, () -> aHu.a(new RenameAccountScreen(this)), "Rename", Color.YELLOW),
            new adv((double)(var2 + 76.0F + 28.0F + (float)var6), (double)(var3 + var5 - 12.0F), 24.0, 8.0, () -> this.removable = true, "Delete", Color.RED)
         };
      } else {
         this.labelButtons = new adv[]{
            new adv((double)(var2 + 76.0F), (double)(var3 + var5 - 12.0F), 24.0, 8.0, () -> this.removable = true, "Delete", Color.RED)
         };
      }
   }

   public boolean draw() {
      if (this.isOutOfScreen()) {
         return false;
      } else {
         this.b(gh.kV).c(this.bloomRunnable);
         if (this.account.lI()) {
            this.b(gh.kX).c(this.defaultRenderRunnable);
         } else {
            this.b(gh.kX).c(this.invalidRenderRunnable);
         }

         return true;
      }
   }

   public boolean mouseClicked(int var1, int var2, int var3) {
      if (var3 != 0) {
         return false;
      } else if (!ael.a((double)this.x, (double)this.y + this.scroll, (double)this.width, (double)this.height, var1, var2)) {
         return false;
      } else {
         if (this.account.lI()) {
            for (adv var7 : this.labelButtons) {
               if (ael.a(var7.getX(), var7.getY() + this.scroll, var7.px(), var7.db(), var1, var2)) {
                  var7.rX();
                  return true;
               }
            }
         }

         return this.account.sO();
      }
   }

   private void renderHead(double var1, double var3, int var5) {
      ajh.wL();
      ajh.wM();
      double var10002 = (double)var5;
      double var10003 = (double)var5;
      this.sj();
      RenderUtil.c(var1, var3, var10002, var10003, 5.0, aef.su());
      ajh.aD(1);
      RenderUtil.a(aer.a(aes.aHP, this.account.sR(), 24), var1, var3, (double)var5, (double)var5, ajd.d(Color.WHITE, (int)(200.0 + this.hoverAnimation.tp())));
      ajh.wN();
   }

   private void renderInvalidHead(double var1, double var3, int var5) {
      double var6 = Math.sin((double)System.currentTimeMillis() * 0.003) * -0.5 + 0.5;
      Color var8 = Color.getHSBColor(1.0F, 0.0F, (float)(var6 * 0.25) + 0.5F);
      RenderUtil.c(var1, var3, (double)var5, (double)var5, 5.0, var8);
   }

   public boolean update() {
      if (!this.account.lI()) {
         return false;
      } else {
         this.positionAnimation.S((double)this.y);
         return true;
      }
   }

   private void addScrollOffset(float var1) {
      this.y += var1;
   }

   private boolean isOutOfScreen() {
      double var1 = (double)this.y + this.scroll;
      return var1 + (double)this.height < 0.0 || var1 > (double)this.screenHeight;
   }

   public boolean isRemovable() {
      return this.removable || !this.account.lI();
   }

   @Generated
   public T getAccount() {
      return this.account;
   }

   @Generated
   public void setScroll(double var1) {
      this.scroll = var1;
   }

   @Generated
   public float getHeight() {
      return this.height;
   }

   @Generated
   public int getScreenHeight() {
      return this.screenHeight;
   }

   @Generated
   public void setScreenHeight(int var1) {
      this.screenHeight = var1;
   }
}
