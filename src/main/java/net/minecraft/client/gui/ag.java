package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.Language;
import net.minecraft.client.settings.c;

class ag extends cl {
   private final List<String> bsb;
   private final Map<String, Language> bsc;

   public ag(af var1, net.minecraft.client.d var2) {
      super(var2, var1.width, var1.height, 32, var1.height - 65 + 4, 18);
      this.bsd = var1;
      this.bsb = Lists.newArrayList();
      this.bsc = Maps.newHashMap();

      for (Language var4 : var1.brY.Qe()) {
         this.bsc.put(var4.PZ(), var4);
         this.bsb.add(var4.PZ());
      }
   }

   @Override
   protected int getSize() {
      return this.bsb.size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      Language var5 = this.bsc.get(this.bsb.get(var1));
      this.bsd.brY.b(var5);
      this.bsd.brX.cly = var5.PZ();
      this.mc.Bl();
      this.bsd.fontRendererObj.D(this.bsd.brY.Qb() || this.bsd.brX.clz);
      this.bsd.fontRendererObj.E(this.bsd.brY.Qc());
      this.bsd.bsa.displayString = I18n.b("gui.done");
      this.bsd.brZ.displayString = this.bsd.brX.c(c.cnL);
      this.bsd.brX.Rw();
   }

   @Override
   protected boolean isSelected(int var1) {
      return this.bsb.get(var1).equals(this.bsd.brY.Qd().PZ());
   }

   @Override
   protected int getContentHeight() {
      return this.getSize() * 18;
   }

   @Override
   protected void drawBackground() {
      this.bsd.drawDefaultBackground();
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.bsd.fontRendererObj.E(true);
      this.bsd.drawCenteredString(this.bsd.fontRendererObj, this.bsc.get(this.bsb.get(var1)).toString(), this.width / 2, var3 + 1, 16777215);
      this.bsd.fontRendererObj.E(this.bsd.brY.Qd().Qa());
   }
}
