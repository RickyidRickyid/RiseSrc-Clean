package net.minecraft.client.gui;

import java.util.Arrays;
import net.minecraft.client.resources.I18n;
import org.apache.commons.lang3.ArrayUtils;

public class ab extends ai {
   final j brv;
   final net.minecraft.client.d brw;
   private final aj[] brx;
   int bry = 0;

   public ab(j var1, net.minecraft.client.d var2) {
      super(var2, var1.width, var1.height, 63, var1.height - 32, 20);
      this.brv = var1;
      this.brw = var2;
      net.minecraft.client.settings.d[] var3 = (net.minecraft.client.settings.d[])ArrayUtils.clone(var2.aLB.clj);
      this.brx = new aj[var3.length + net.minecraft.client.settings.d.RP().size()];
      Arrays.sort((Object[])var3);
      int var4 = 0;
      String var5 = null;

      for (net.minecraft.client.settings.d var9 : var3) {
         String var10 = var9.RR();
         if (!var10.equals(var5)) {
            var5 = var10;
            this.brx[var4++] = new ac(this, var10);
         }

         int var11 = var2.fontRendererObj.bQ(I18n.b(var9.RU()));
         if (var11 > this.bry) {
            this.bry = var11;
         }

         this.brx[var4++] = new ad(this, var9);
      }
   }

   @Override
   protected int getSize() {
      return this.brx.length;
   }

   @Override
   public aj bB(int var1) {
      return this.brx[var1];
   }

   @Override
   protected int getScrollBarX() {
      return super.getScrollBarX() + 15;
   }

   @Override
   public int getListWidth() {
      return super.getListWidth() + 32;
   }
}
