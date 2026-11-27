package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import java.util.List;
import net.minecraft.client.resources.I18n;

public class cu extends bp {
   protected cv bxl;
   protected String bxm;
   private final String bxn;
   private final List<String> bxo = Lists.newArrayList();
   protected String bxp;
   protected String bxq;
   protected int bxr;
   private int bxs;

   public cu(cv var1, String var2, String var3, int var4) {
      this.bxl = var1;
      this.bxm = var2;
      this.bxn = var3;
      this.bxr = var4;
      this.bxp = I18n.b("gui.yes");
      this.bxq = I18n.b("gui.no");
   }

   public cu(cv var1, String var2, String var3, String var4, String var5, int var6) {
      this.bxl = var1;
      this.bxm = var2;
      this.bxn = var3;
      this.bxp = var4;
      this.bxq = var5;
      this.bxr = var6;
   }

   @Override
   public void initGui() {
      this.buttonList.add(new as(0, this.width / 2 - 155, this.height / 6 + 96, this.bxp));
      this.buttonList.add(new as(1, this.width / 2 - 155 + 160, this.height / 6 + 96, this.bxq));
      this.bxo.clear();
      this.bxo.addAll(this.fontRendererObj.m(this.bxn, this.width - 50));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      this.bxl.confirmClicked(var1.id == 0, this.bxr);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.bxm, this.width / 2, 70, 16777215);
      int var4 = 90;

      for (String var6 : this.bxo) {
         this.drawCenteredString(this.fontRendererObj, var6, this.width / 2, var4, 16777215);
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
