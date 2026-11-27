package net.minecraft.client.gui;

import java.net.URI;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bx extends bp {
   private static final Logger bvs = LogManager.getLogger();
   private static final ResourceLocation bvt = new ResourceLocation("textures/gui/demo_background.png");

   @Override
   public void initGui() {
      this.buttonList.clear();
      byte var1 = -16;
      this.buttonList.add(new GuiButton(1, this.width / 2 - 116, this.height / 2 + 62 + -16, 114, 20, I18n.b("demo.help.buy")));
      this.buttonList.add(new GuiButton(2, this.width / 2 + 2, this.height / 2 + 62 + -16, 114, 20, I18n.b("demo.help.later")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      switch (var1.id) {
         case 1:
            var1.enabled = false;

            try {
               Class var2 = Class.forName("java.awt.Desktop");
               Object var3 = var2.getMethod("getDesktop").invoke(null);
               var2.getMethod("browse", URI.class).invoke(var3, new URI("http://www.minecraft.net/store?source=demo"));
            } catch (Throwable var4) {
               bvs.error("Couldn't open link", var4);
            }
            break;
         case 2:
            aHu.a(null);
            aHu.Bw();
      }
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
   }

   @Override
   public void drawDefaultBackground() {
      super.drawDefaultBackground();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bvt);
      int var1 = (this.width - 248) / 2;
      int var2 = (this.height - 166) / 2;
      this.drawTexturedModalRect((float)var1, var2, 0, 0, 248, 166);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      int var4 = (this.width - 248) / 2 + 10;
      int var5 = (this.height - 166) / 2 + 8;
      this.fontRendererObj.a(I18n.b("demo.help.title"), (double)var4, (double)var5, 2039583);
      var5 += 12;
      net.minecraft.client.settings.a var6 = aHu.aLB;
      this.fontRendererObj
         .a(
            I18n.b(
               "demo.help.movementShort",
               net.minecraft.client.settings.a.dY(var6.ckK.cO()),
               net.minecraft.client.settings.a.dY(var6.ckL.cO()),
               net.minecraft.client.settings.a.dY(var6.ckM.cO()),
               net.minecraft.client.settings.a.dY(var6.ckN.cO())
            ),
            (double)var4,
            (double)var5,
            5197647
         );
      this.fontRendererObj.a(I18n.b("demo.help.movementMouse"), (double)var4, (double)(var5 + 12), 5197647);
      this.fontRendererObj.a(I18n.b("demo.help.jump", net.minecraft.client.settings.a.dY(var6.ckO.cO())), (double)var4, (double)(var5 + 24), 5197647);
      this.fontRendererObj.a(I18n.b("demo.help.inventory", net.minecraft.client.settings.a.dY(var6.ckR.cO())), (double)var4, (double)(var5 + 36), 5197647);
      this.fontRendererObj.a(I18n.b("demo.help.fullWrapped"), var4, var5 + 68, 218, 2039583);
      super.drawScreen(var1, var2, var3);
   }
}
