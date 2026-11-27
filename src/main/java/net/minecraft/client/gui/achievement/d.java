package net.minecraft.client.gui.achievement;

import java.lang.invoke.StringConcatFactory;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.cl;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.l;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;

abstract class d extends cl {
   protected int byS;
   protected List<l> byT;
   protected Comparator<l> byU;
   protected int byV;
   protected int byW;

   protected d(c var1, net.minecraft.client.d var2) {
      super(var2, var1.width, var1.height, 32, var1.height - 64, 20);
      this.byX = var1;
      this.byS = -1;
      this.byV = -1;
      this.setShowSelectionBox(false);
      this.setHasListHeader(true, 20);
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
   }

   @Override
   protected boolean isSelected(int var1) {
      return false;
   }

   @Override
   protected void drawBackground() {
      this.byX.drawDefaultBackground();
   }

   @Override
   protected void drawListHeader(int var1, int var2, Tessellator var3) {
      if (!Mouse.isButtonDown(0)) {
         this.byS = -1;
      }

      if (this.byS == 0) {
         this.byX.f(var1 + 115 - 18, var2 + 1, 0, 0);
      } else {
         this.byX.f(var1 + 115 - 18, var2 + 1, 0, 18);
      }

      if (this.byS == 1) {
         this.byX.f(var1 + 165 - 18, var2 + 1, 0, 0);
      } else {
         this.byX.f(var1 + 165 - 18, var2 + 1, 0, 18);
      }

      if (this.byS == 2) {
         this.byX.f(var1 + 215 - 18, var2 + 1, 0, 0);
      } else {
         this.byX.f(var1 + 215 - 18, var2 + 1, 0, 18);
      }

      if (this.byV != -1) {
         short var4 = 79;
         byte var5 = 18;
         if (this.byV == 1) {
            var4 = 129;
         } else if (this.byV == 2) {
            var4 = 179;
         }

         if (this.byW == 1) {
            var5 = 36;
         }

         this.byX.f(var1 + var4, var2 + 1, var5, 0);
      }
   }

   @Override
   protected void func_148132_a(int var1, int var2) {
      this.byS = -1;
      if (var1 >= 79 && var1 < 115) {
         this.byS = 0;
      } else if (var1 >= 129 && var1 < 165) {
         this.byS = 1;
      } else if (var1 >= 179 && var1 < 215) {
         this.byS = 2;
      }

      if (this.byS >= 0) {
         this.cd(this.byS);
         this.mc.Cj().a(PositionedSoundRecord.a(new ResourceLocation("gui.button.press"), 1.0F));
      }
   }

   @Override
   protected final int getSize() {
      return this.byT.size();
   }

   protected final l cb(int var1) {
      return this.byT.get(var1);
   }

   protected abstract String cc(int var1);

   protected void a(net.minecraft.stats.f var1, int var2, int var3, boolean var4) {
      if (var1 != null) {
         String var5 = var1.hj(this.byX.byO.c(var1));
         this.byX.drawString(c.a(this.byX), var5, var2 - c.b(this.byX).bQ(var5), var3 + 5, var4 ? 16777215 : 9474192);
      } else {
         String var6 = "-";
         this.byX.drawString(c.c(this.byX), "-", var2 - c.d(this.byX).bQ("-"), var3 + 5, var4 ? 16777215 : 9474192);
      }
   }

   @Override
   protected void func_148142_b(int var1, int var2) {
      if (var2 >= this.top && var2 <= this.bottom) {
         int var3 = this.getSlotIndexFromScreenCoords(var1, var2);
         int var4 = this.width / 2 - 92 - 16;
         if (var3 >= 0) {
            if (var1 < var4 + 40 || var1 > var4 + 40 + 20) {
               return;
            }

            l var11 = this.cb(var3);
            this.a(var11, var1, var2);
         } else {
            String var5 = "";
            if (var1 >= var4 + 115 - 18 && var1 <= var4 + 115) {
               var5 = this.cc(0);
            } else if (var1 >= var4 + 165 - 18 && var1 <= var4 + 165) {
               var5 = this.cc(1);
            } else {
               if (var1 < var4 + 215 - 18 || var1 > var4 + 215) {
                  return;
               }

               var5 = this.cc(2);
            }

            var5 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(I18n.b(var5)).trim();
            if (var5.length() > 0) {
               int var6 = var1 + 12;
               int var7 = var2 - 12;
               int var8 = c.e(this.byX).bQ(var5);
               c.a(this.byX, var6 - 3, var7 - 3, var6 + var8 + 3, var7 + 8 + 3, -1073741824, -1073741824);
               c.f(this.byX).b(var5, (double)((float)var6), (double)((float)var7), -1);
            }
         }
      }
   }

   protected void a(l var1, int var2, int var3) {
      if (var1 != null) {
         Item var4 = var1.aqi();
         ItemStack var5 = new ItemStack(var4);
         String var6 = var5.yo();
         String var7 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(I18n.b(var6 + ".name")).trim();
         if (var7.length() > 0) {
            int var8 = var2 + 12;
            int var9 = var3 - 12;
            int var10 = c.g(this.byX).bQ(var7);
            c.b(this.byX, var8 - 3, var9 - 3, var8 + var10 + 3, var9 + 8 + 3, -1073741824, -1073741824);
            c.h(this.byX).b(var7, (double)((float)var8), (double)((float)var9), -1);
         }
      }
   }

   protected void cd(int var1) {
      if (var1 != this.byV) {
         this.byV = var1;
         this.byW = -1;
      } else if (this.byW == -1) {
         this.byW = 1;
      } else {
         this.byV = -1;
         this.byW = 0;
      }

      Collections.sort(this.byT, this.byU);
   }
}
