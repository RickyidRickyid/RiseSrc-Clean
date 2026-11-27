package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;

public class ae extends Gui {
   protected int brH = 200;
   protected int brI = 20;
   public int brJ;
   public int brK;
   private final List<String> brL;
   public int brM;
   private boolean brN;
   public boolean visible = true;
   private final boolean brO;
   private final int brP;
   private final int brQ;
   private final int brR;
   private final int brS;
   private final RiseFontRenderer brT;
   private final int brU;

   public ae(RiseFontRenderer var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.brT = var1;
      this.brM = var2;
      this.brJ = var3;
      this.brK = var4;
      this.brH = var5;
      this.brI = var6;
      this.brL = Lists.newArrayList();
      this.brN = false;
      this.brO = false;
      this.brP = var7;
      this.brQ = -1;
      this.brR = -1;
      this.brS = -1;
      this.brU = 0;
   }

   public void cP(String var1) {
      this.brL.add(I18n.b(var1));
   }

   public ae Fq() {
      this.brN = true;
      return this;
   }

   public void a(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         this.b(var1, var2, var3);
         int var4 = this.brK + this.brI / 2 + this.brU / 2;
         int var5 = var4 - this.brL.size() * 10 / 2;

         for (int var6 = 0; var6 < this.brL.size(); var6++) {
            if (this.brN) {
               this.drawCenteredString(this.brT, this.brL.get(var6), this.brJ + this.brH / 2, var5 + var6 * 10, this.brP);
            } else {
               this.drawString(this.brT, this.brL.get(var6), this.brJ, var5 + var6 * 10, this.brP);
            }
         }
      }
   }

   protected void b(net.minecraft.client.d var1, int var2, int var3) {
      if (this.brO) {
         int var4 = this.brH + this.brU * 2;
         int var5 = this.brI + this.brU * 2;
         int var6 = this.brJ - this.brU;
         int var7 = this.brK - this.brU;
         drawRect(var6, var7, var6 + var4, var7 + var5, this.brQ);
         this.drawHorizontalLine(var6, var6 + var4, var7, this.brR);
         this.drawHorizontalLine(var6, var6 + var4, var7 + var5, this.brS);
         this.drawVerticalLine(var6, var7, var7 + var5, this.brR);
         this.drawVerticalLine(var6 + var4, var7, var7 + var5, this.brS);
      }
   }
}
