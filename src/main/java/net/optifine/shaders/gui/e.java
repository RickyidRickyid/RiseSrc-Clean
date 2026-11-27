package net.optifine.shaders.gui;

import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.bt;
import net.optifine.aw;
import net.optifine.gui.l;
import net.optifine.gui.n;
import net.optifine.gui.r;
import net.optifine.shaders.ah;
import net.optifine.shaders.config.o;
import net.optifine.shaders.config.p;
import net.optifine.shaders.config.s;

public class e extends l {
   private final bp eLx;
   protected String aDm;
   private final net.minecraft.client.settings.a eLy;
   private final n eLz = new n(this, new r());
   private String eLA = null;
   private String eLB = null;
   private boolean bvK = false;
   public static final String eLC = "<profile>";
   public static final String eLD = "<empty>";
   public static final String eLE = "*";
   private static final net.minecraft.client.d eLF = net.minecraft.client.d.BL();

   public e(bp var1, net.minecraft.client.settings.a var2) {
      this.aDm = "Shader Options";
      this.eLx = var1;
      this.eLy = var2;
   }

   public e(bp var1, net.minecraft.client.settings.a var2, String var3) {
      this(var1, var2);
      this.eLA = var3;
      if (var3 != null) {
         this.eLB = ah.ak("screen." + var3, var3);
      }
   }

   @Override
   public void initGui() {
      this.aDm = I18n.b("of.options.shaderOptionsTitle");
      byte var1 = 100;
      int var2 = 0;
      byte var3 = 30;
      byte var4 = 20;
      byte var5 = 120;
      byte var6 = 20;
      int var7 = ah.T(this.eLA, 2);
      o[] var8 = ah.iO(this.eLA);
      if (var8 != null) {
         int var9 = bt.aL((double)var8.length / 9.0);
         if (var7 < var9) {
            var7 = var9;
         }

         for (int var10 = 0; var10 < var8.length; var10++) {
            o var11 = var8[var10];
            if (var11 != null && var11.xr()) {
               int var12 = var10 % var7;
               int var13 = var10 / var7;
               int var14 = Math.min(this.width / var7, 200);
               var2 = (this.width - var14 * var7) / 2;
               int var15 = var12 * var14 + 5 + var2;
               int var16 = 30 + var13 * 20;
               int var17 = var14 - 10;
               String var18 = b(var11, var17);
               Object var19;
               if (ah.iQ(var11.getName())) {
                  var19 = new h(100 + var10, var15, var16, var17, 20, var11, var18);
               } else {
                  var19 = new d(100 + var10, var15, var16, var17, 20, var11, var18);
               }

               ((d)var19).enabled = var11.isEnabled();
               this.buttonList.add((GuiButton)var19);
            }
         }
      }

      this.buttonList.add(new GuiButton(201, this.width / 2 - 120 - 20, this.height / 6 + 168 + 11, 120, 20, I18n.b("controls.reset")));
      this.buttonList.add(new GuiButton(200, this.width / 2 + 20, this.height / 6 + 168 + 11, 120, 20, I18n.b("gui.done")));
   }

   public static String b(o var0, int var1) {
      String var2 = var0.aIT();
      if (var0 instanceof s var6) {
         return var2 + "...";
      } else {
         RiseFontRenderer var3 = net.minecraft.src.a.BL().fontRendererObj;
         int var4 = var3.bQ(": " + aw.aCo()) + 5;

         while (var3.bQ(var2) + var4 >= var1 && var2.length() > 0) {
            var2 = var2.substring(0, var2.length() - 1);
         }

         String var7 = var0.aIS() ? var0.jv(var0.Tz()) : "";
         String var5 = var0.ju(var0.Tz());
         return var2 + ": " + var7 + var5;
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id < 200 && var1 instanceof d var2) {
            o var3 = var2.aJg();
            if (var3 instanceof s) {
               String var8 = var3.getName();
               e var5 = new e(this, this.eLy, var8);
               eLF.a(var5);
               return;
            }

            if (isShiftKeyDown()) {
               var3.aIk();
            } else if (var2.aJi()) {
               var3.aIe();
            }

            this.aJj();
            this.bvK = true;
         }

         if (var1.id == 201) {
            o[] var6 = ah.b(ah.aFQ());

            for (int var7 = 0; var7 < var6.length; var7++) {
               o var4 = var6[var7];
               var4.aIk();
               this.bvK = true;
            }

            this.aJj();
         }

         if (var1.id == 200) {
            if (this.bvK) {
               ah.aFR();
               this.bvK = false;
               ah.aGj();
            }

            eLF.a(this.eLx);
         }
      }
   }

   @Override
   protected void a(GuiButton var1) {
      if (var1 instanceof d var2) {
         o var3 = var2.aJg();
         if (isShiftKeyDown()) {
            var3.aIk();
         } else if (var2.aJi()) {
            var3.aIQ();
         }

         this.aJj();
         this.bvK = true;
      }
   }

   @Override
   public void onGuiClosed() {
      super.onGuiClosed();
      if (this.bvK) {
         ah.aFR();
         this.bvK = false;
         ah.aGj();
      }
   }

   private void aJj() {
      for (GuiButton var2 : this.buttonList) {
         if (var2 instanceof d) {
            d var3 = (d)var2;
            o var4 = var3.aJg();
            if (var4 instanceof p var5) {
               var5.aIX();
            }

            var3.displayString = b(var4, var3.getButtonWidth());
            var3.aJh();
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      if (this.eLB != null) {
         this.drawCenteredString(this.fontRendererObj, this.eLB, this.width / 2, 15, 16777215);
      } else {
         this.drawCenteredString(this.fontRendererObj, this.aDm, this.width / 2, 15, 16777215);
      }

      super.drawScreen(var1, var2, var3);
      this.eLz.b(var1, var2, this.buttonList);
   }
}
