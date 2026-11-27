package net.optifine.gui;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.as;
import net.minecraft.client.gui.bp;
import net.minecraft.client.resources.I18n;

public class e extends bp {
   private final bp emY;
   private final String emZ;
   private final String ena;
   private final List enb = Lists.newArrayList();
   protected String bxp;
   private int bxs;

   public e(bp var1, String var2, String var3) {
      this.emY = var1;
      this.emZ = var2;
      this.ena = var3;
      this.bxp = I18n.b("gui.done");
   }

   @Override
   public void initGui() {
      this.buttonList.add(new as(0, this.width / 2 - 74, this.height / 6 + 96, this.bxp));
      this.enb.clear();
      this.enb.addAll(this.fontRendererObj.m(this.ena, this.width - 50));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      net.minecraft.src.a.BL().a(this.emY);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.emZ, this.width / 2, 70, 16777215);
      int var4 = 90;

      for (Object var6 : this.enb) {
         String var7 = (String)var6;
         this.drawCenteredString(this.fontRendererObj, var7, this.width / 2, var4, 16777215);
         var4 += RiseFontRenderer.aLi;
      }

      super.drawScreen(var1, var2, var3);
   }

   public void bZ(int var1) {
      this.bxs = var1;

      for (GuiButton var3 : this.buttonList) {
         var3.enabled = false;
      }
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      if (--this.bxs == 0) {
         for (GuiButton var2 : this.buttonList) {
            var2.enabled = true;
         }
      }
   }
}
