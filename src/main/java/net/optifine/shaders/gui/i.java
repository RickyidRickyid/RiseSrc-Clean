package net.optifine.shaders.gui;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.client.gui.cl;
import net.minecraft.client.gui.cu;
import net.minecraft.client.resources.I18n;
import net.optifine.aw;
import net.optifine.shaders.ah;
import net.optifine.shaders.m;

class i extends cl {
   private ArrayList eLV;
   private int aEd;
   private long eLW = 0L;
   final f eLX;

   public i(f var1, int var2, int var3, int var4, int var5, int var6) {
      super(var1.aJk(), var2, var3, var4, var5, var6);
      this.eLX = var1;
      this.aJm();
      this.amountScrolled = 0.0F;
      int var7 = this.aEd * var6;
      int var8 = (var5 - var4) / 2;
      if (var7 > var8) {
         this.scrollBy(var7 - var8);
      }
   }

   @Override
   public int getListWidth() {
      return this.width - 20;
   }

   public void aJm() {
      this.eLV = ah.aFT();
      this.aEd = 0;
      int var1 = 0;

      for (int var2 = this.eLV.size(); var1 < var2; var1++) {
         if (this.eLV.get(var1).equals(ah.eGH)) {
            this.aEd = var1;
            break;
         }
      }
   }

   @Override
   protected int getSize() {
      return this.eLV.size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      if (var1 != this.aEd || this.lastClicked != this.eLW) {
         String var5 = (String)this.eLV.get(var1);
         m var6 = ah.iN(var5);
         if (this.a(var6, var1)) {
            this.ko(var1);
         }
      }
   }

   void ko(int var1) {
      this.aEd = var1;
      this.eLW = this.lastClicked;
      ah.iM((String)this.eLV.get(var1));
      ah.aGj();
      this.eLX.Go();
   }

   boolean a(m var1, int var2) {
      if (var1 == null) {
         return true;
      } else {
         InputStream var3 = var1.iB("/shaders/shaders.properties");
         Properties var4 = net.optifine.util.ah.c(var3, "Shaders");
         if (var4 == null) {
            return true;
         } else {
            String var5 = "version.1.8.9";
            String var6 = var4.getProperty("version.1.8.9");
            if (var6 == null) {
               return true;
            } else {
               var6 = var6.trim();
               String var7 = "L5";
               int var8 = net.minecraft.src.a.W("L5", var6);
               if (var8 >= 0) {
                  return true;
               } else {
                  String var9 = ("HD_U_" + var6).replace('_', ' ');
                  String var10 = I18n.b("of.message.shaders.nv1", var9);
                  String var11 = I18n.b("of.message.shaders.nv2");
                  j var12 = new j(this, var2);
                  cu var13 = new cu(var12, var10, var11, 0);
                  this.mc.a(var13);
                  return false;
               }
            }
         }
      }
   }

   @Override
   protected boolean isSelected(int var1) {
      return var1 == this.aEd;
   }

   @Override
   protected int getScrollBarX() {
      return this.width - 6;
   }

   @Override
   protected int getContentHeight() {
      return this.getSize() * 18;
   }

   @Override
   protected void drawBackground() {
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      String var7 = (String)this.eLV.get(var1);
      if (var7.equals("OFF")) {
         var7 = aw.cf("of.options.shaders.packNone");
      } else if (var7.equals("(internal)")) {
         var7 = aw.cf("of.options.shaders.packDefault");
      }

      this.eLX.drawCenteredString(var7, this.width / 2, var3 + 1, 14737632);
   }

   public int uW() {
      return this.aEd;
   }
}
