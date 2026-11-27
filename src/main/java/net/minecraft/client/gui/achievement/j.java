package net.minecraft.client.gui.achievement;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import java.util.List;
import net.minecraft.client.gui.cl;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.n;
import net.minecraft.entity.o;

class j extends cl {
   private final List<o> bzf;

   public j(c var1, net.minecraft.client.d var2) {
      this.bzg = var1;
      int var10002 = var1.width;
      int var10003 = var1.height;
      int var10005 = var1.height - 64;
      c.l(var1);
      super(var2, var10002, var10003, 32, var10005, RiseFontRenderer.aLi * 4);
      this.bzf = Lists.newArrayList();
      this.setShowSelectionBox(false);

      for (o var4 : n.cxa.values()) {
         if (var1.byO.c(var4.cxe) > 0 || var1.byO.c(var4.cxf) > 0) {
            this.bzf.add(var4);
         }
      }
   }

   @Override
   protected int getSize() {
      return this.bzf.size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
   }

   @Override
   protected boolean isSelected(int var1) {
      return false;
   }

   @Override
   protected int getContentHeight() {
      int var10000 = this.getSize();
      c.m(this.bzg);
      return var10000 * RiseFontRenderer.aLi * 4;
   }

   @Override
   protected void drawBackground() {
      this.bzg.drawDefaultBackground();
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      o var7 = this.bzf.get(var1);
      String var8 = I18n.b("entity." + n.eF(var7.cxb) + ".name");
      int var9 = this.bzg.byO.c(var7.cxe);
      int var10 = this.bzg.byO.c(var7.cxf);
      String var11 = I18n.b("stat.entityKills", var9, var8);
      String var12 = I18n.b("stat.entityKilledBy", var8, var10);
      if (var9 == 0) {
         var11 = I18n.b("stat.entityKills.none", var8);
      }

      if (var10 == 0) {
         var12 = I18n.b("stat.entityKilledBy.none", var8);
      }

      this.bzg.drawString(c.n(this.bzg), var8, var2 + 2 - 10, var3 + 1, 16777215);
      c var10000 = this.bzg;
      RiseFontRenderer var10001 = c.o(this.bzg);
      int var10003 = var2 + 2;
      int var10004 = var3 + 1;
      c.p(this.bzg);
      var10000.drawString(var10001, var11, var10003, var10004 + RiseFontRenderer.aLi, var9 == 0 ? 6316128 : 9474192);
      var10000 = this.bzg;
      var10001 = c.q(this.bzg);
      var10003 = var2 + 2;
      var10004 = var3 + 1;
      c.r(this.bzg);
      var10000.drawString(var10001, var12, var10003, var10004 + RiseFontRenderer.aLi * 2, var10 == 0 ? 6316128 : 9474192);
   }
}
