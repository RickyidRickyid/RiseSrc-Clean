package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.c;

public class cn extends bp {
   private final bp bww;
   private final net.minecraft.client.settings.a bwx;
   final List<String> bwy = Lists.newArrayList();
   final List<String> bwz = Lists.newArrayList();
   private String bwA;
   private String[] bwB;
   private co bwC;
   private GuiButton bwD;

   public cn(bp var1, net.minecraft.client.settings.a var2) {
      this.bww = var1;
      this.bwx = var2;
   }

   @Override
   public void initGui() {
      this.bwA = I18n.b("options.snooper.title");
      String var1 = I18n.b("options.snooper.desc");
      ArrayList var2 = Lists.newArrayList();
      var2.addAll(this.fontRendererObj.m(var1, this.width - 30));
      this.bwB = var2.toArray(new String[0]);
      this.bwy.clear();
      this.bwz.clear();
      this.buttonList.add(this.bwD = new GuiButton(1, this.width / 2 - 152, this.height - 30, 150, 20, this.bwx.c(c.cnB)));
      this.buttonList.add(new GuiButton(2, this.width / 2 + 2, this.height - 30, 150, 20, I18n.b("gui.done")));
      boolean var3 = aHu.BS() != null && aHu.BS().BU() != null;

      for (Entry var5 : new TreeMap<>(aHu.BU().akb()).entrySet()) {
         this.bwy.add((var3 ? "C " : "") + (String)var5.getKey());
         this.bwz.add(this.fontRendererObj.k((String)var5.getValue(), this.width - 220));
      }

      if (var3) {
         for (Entry var7 : new TreeMap<>(aHu.BS().BU().akb()).entrySet()) {
            this.bwy.add("S " + (String)var7.getKey());
            this.bwz.add(this.fontRendererObj.k((String)var7.getValue(), this.width - 220));
         }
      }

      this.bwC = new co(this);
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.bwC.handleMouseInput();
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 2) {
            this.bwx.Rw();
            this.bwx.Rw();
            aHu.a(this.bww);
         }

         if (var1.id == 1) {
            this.bwx.a(c.cnB, 1);
            this.bwD.displayString = this.bwx.c(c.cnB);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.bwC.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, this.bwA, this.width / 2, 8, 16777215);
      int var4 = 22;

      for (String var8 : this.bwB) {
         this.drawCenteredString(this.fontRendererObj, var8, this.width / 2, var4, 8421504);
         var4 += RiseFontRenderer.aLi;
      }

      super.drawScreen(var1, var2, var3);
   }
}
