package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

public class cq extends Gui {
   private final int bwK;
   private final RiseFontRenderer bwL;
   public int xPosition;
   public int yPosition;
   private final int bwM;
   private final int bwN;
   private String aaw = "";
   private int bwO = 32;
   private int bwP;
   private boolean bwQ = true;
   private boolean bwR = true;
   private boolean bwS;
   private boolean atl = true;
   private int bwT;
   private int bwU;
   private int bwV;
   private int bwW = 14737632;
   private int bwX = 7368816;
   private boolean visible = true;
   private bg bwY;
   private Predicate<String> bwZ = Predicates.alwaysTrue();

   public cq(int var1, RiseFontRenderer var2, int var3, int var4, int var5, int var6) {
      this.bwK = var1;
      this.bwL = var2;
      this.xPosition = var3;
      this.yPosition = var4;
      this.bwM = var5;
      this.bwN = var6;
   }

   public void a(bg var1) {
      this.bwY = var1;
   }

   public void GN() {
      this.bwP++;
   }

   public void bX(String var1) {
      if (this.bwZ.apply(var1)) {
         if (var1.length() > this.bwO) {
            this.aaw = var1.substring(0, this.bwO);
         } else {
            this.aaw = var1;
         }

         this.GQ();
      }
   }

   public String getText() {
      return this.aaw;
   }

   public String GO() {
      int var1 = Math.min(this.bwU, this.bwV);
      int var2 = Math.max(this.bwU, this.bwV);
      return this.aaw.substring(var1, var2);
   }

   public void b(Predicate<String> var1) {
      this.bwZ = var1;
   }

   public void cW(String var1) {
      String var2 = "";
      String var3 = net.minecraft.util.l.gb(var1);
      int var4 = Math.min(this.bwU, this.bwV);
      int var5 = Math.max(this.bwU, this.bwV);
      int var6 = this.bwO - this.aaw.length() - (var4 - var5);
      int var7 = 0;
      if (this.aaw.length() > 0) {
         var2 = var2 + this.aaw.substring(0, var4);
      }

      if (var6 < var3.length()) {
         var2 = var2 + var3.substring(0, var6);
         var7 = var6;
      } else {
         var2 = var2 + var3;
         var7 = var3.length();
      }

      if (this.aaw.length() > 0 && var5 < this.aaw.length()) {
         var2 = var2 + this.aaw.substring(var5);
      }

      if (this.bwZ.apply(var2)) {
         this.aaw = var2;
         this.bT(var4 - this.bwV + var7);
         if (this.bwY != null) {
            this.bwY.d(this.bwK, this.aaw);
         }
      }
   }

   public void bQ(int var1) {
      if (this.aaw.length() != 0) {
         if (this.bwV != this.bwU) {
            this.cW("");
         } else {
            this.bR(this.bS(var1) - this.bwU);
         }
      }
   }

   public void bR(int var1) {
      if (this.aaw.length() != 0) {
         if (this.bwV != this.bwU) {
            this.cW("");
         } else {
            boolean var2 = var1 < 0;
            int var3 = var2 ? this.bwU + var1 : this.bwU;
            int var4 = var2 ? this.bwU : this.bwU + var1;
            String var5 = "";
            if (var3 >= 0) {
               var5 = this.aaw.substring(0, var3);
            }

            if (var4 < this.aaw.length()) {
               var5 = var5 + this.aaw.substring(var4);
            }

            if (this.bwZ.apply(var5)) {
               this.aaw = var5;
               if (var2) {
                  this.bT(var1);
               }

               if (this.bwY != null) {
                  this.bwY.d(this.bwK, this.aaw);
               }
            }
         }
      }
   }

   public int getId() {
      return this.bwK;
   }

   public int bS(int var1) {
      return this.B(var1, this.GT());
   }

   public int B(int var1, int var2) {
      return this.a(var1, var2, true);
   }

   public int a(int var1, int var2, boolean var3) {
      int var4 = var2;
      boolean var5 = var1 < 0;
      int var6 = Math.abs(var1);

      for (int var7 = 0; var7 < var6; var7++) {
         if (!var5) {
            int var8 = this.aaw.length();
            var4 = this.aaw.indexOf(32, var4);
            if (var4 == -1) {
               var4 = var8;
            } else {
               while (var3 && var4 < var8 && this.aaw.charAt(var4) == ' ') {
                  var4++;
               }
            }
         } else {
            while (var3 && var4 > 0 && this.aaw.charAt(var4 - 1) == ' ') {
               var4--;
            }

            while (var4 > 0 && this.aaw.charAt(var4 - 1) != ' ') {
               var4--;
            }
         }
      }

      return var4;
   }

   public void bT(int var1) {
      this.bU(this.bwV + var1);
   }

   public void bU(int var1) {
      this.bwU = var1;
      int var2 = this.aaw.length();
      this.bwU = net.minecraft.util.bt.F(this.bwU, 0, var2);
      this.bY(this.bwU);
   }

   public void GP() {
      this.bU(0);
   }

   public void GQ() {
      this.bU(this.aaw.length());
   }

   public boolean f(char var1, int var2) {
      if (!this.bwS) {
         return false;
      } else if (bp.isKeyComboCtrlA(var2)) {
         this.GQ();
         this.bY(0);
         return true;
      } else if (bp.isKeyComboCtrlC(var2)) {
         bp.setClipboardString(this.GO());
         return true;
      } else if (bp.isKeyComboCtrlV(var2)) {
         if (this.atl) {
            this.cW(bp.getClipboardString());
         }

         return true;
      } else if (bp.isKeyComboCtrlX(var2)) {
         bp.setClipboardString(this.GO());
         if (this.atl) {
            this.cW("");
         }

         return true;
      } else {
         switch (var2) {
            case 14:
               if (bp.isCtrlKeyDown()) {
                  if (this.atl) {
                     this.bQ(-1);
                  }
               } else if (this.atl) {
                  this.bR(-1);
               }

               return true;
            case 199:
               if (bp.isShiftKeyDown()) {
                  this.bY(0);
               } else {
                  this.GP();
               }

               return true;
            case 203:
               if (bp.isShiftKeyDown()) {
                  if (bp.isCtrlKeyDown()) {
                     this.bY(this.B(-1, this.GW()));
                  } else {
                     this.bY(this.GW() - 1);
                  }
               } else if (bp.isCtrlKeyDown()) {
                  this.bU(this.bS(-1));
               } else {
                  this.bT(-1);
               }

               return true;
            case 205:
               if (bp.isShiftKeyDown()) {
                  if (bp.isCtrlKeyDown()) {
                     this.bY(this.B(1, this.GW()));
                  } else {
                     this.bY(this.GW() + 1);
                  }
               } else if (bp.isCtrlKeyDown()) {
                  this.bU(this.bS(1));
               } else {
                  this.bT(1);
               }

               return true;
            case 207:
               if (bp.isShiftKeyDown()) {
                  this.bY(this.aaw.length());
               } else {
                  this.GQ();
               }

               return true;
            case 211:
               if (bp.isCtrlKeyDown()) {
                  if (this.atl) {
                     this.bQ(1);
                  }
               } else if (this.atl) {
                  this.bR(1);
               }

               return true;
            default:
               if (net.minecraft.util.l.o(var1)) {
                  if (this.atl) {
                     this.cW(Character.toString(var1));
                  }

                  return true;
               } else {
                  return false;
               }
         }
      }
   }

   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = var1 >= this.xPosition && var1 < this.xPosition + this.bwM && var2 >= this.yPosition && var2 < this.yPosition + this.bwN;
      if (this.bwR) {
         this.ah(var4);
      }

      if (this.bwS && var4 && var3 == 0) {
         int var5 = var1 - this.xPosition;
         if (this.bwQ) {
            var5 -= 4;
         }

         String var6 = this.bwL.k(this.aaw.substring(this.bwT), this.getWidth());
         this.bU(this.bwL.k(var6, var5).length() + this.bwT);
      }
   }

   public void GR() {
      if (this.GX()) {
         if (this.GU()) {
            drawRect(this.xPosition - 1, this.yPosition - 1, this.xPosition + this.bwM + 1, this.yPosition + this.bwN + 1, -6250336);
            drawRect(this.xPosition, this.yPosition, this.xPosition + this.bwM, this.yPosition + this.bwN, -16777216);
         }

         int var1 = this.atl ? this.bwW : this.bwX;
         int var2 = this.bwU - this.bwT;
         int var3 = this.bwV - this.bwT;
         String var4 = this.bwL.k(this.aaw.substring(this.bwT), this.getWidth());
         boolean var5 = var2 >= 0 && var2 <= var4.length();
         boolean var6 = this.bwS && this.bwP / 6 % 2 == 0 && var5;
         int var7 = this.bwQ ? this.xPosition + 4 : this.xPosition;
         int var8 = this.bwQ ? this.yPosition + (this.bwN - 8) / 2 : this.yPosition;
         int var9 = var7;
         if (var3 > var4.length()) {
            var3 = var4.length();
         }

         if (var4.length() > 0) {
            String var10 = var5 ? var4.substring(0, var2) : var4;
            var9 = this.bwL.b(var10, (double)((float)var7), (double)((float)var8 + 1.0F), var1);
         }

         boolean var14 = this.bwU < this.aaw.length() || this.aaw.length() >= this.GS();
         int var11 = var9;
         if (!var5) {
            var11 = var2 > 0 ? var7 + this.bwM : var7;
         } else if (var14) {
            var11 = var9 - 1;
            var9--;
         }

         if (var4.length() > 0 && var5 && var2 < var4.length()) {
            var9 = this.bwL.b(var4.substring(var2), (double)((float)var9), (double)((float)var8 + 1.0F), var1);
         }

         if (var6) {
            if (var14) {
               Gui.drawRect(var11, var8 - 1, var11 + 1, var8 + 1 + RiseFontRenderer.aLi, -3092272);
            } else {
               this.bwL.b("_", (double)((float)var11), (double)((float)var8 + 1.0F), var1);
            }
         }

         if (var3 != var2) {
            int var12 = var7 + this.bwL.bQ(var4.substring(0, var3));
            this.e(var11, var8 - 1, var12 - 1, var8 + 1 + RiseFontRenderer.aLi);
         }
      }
   }

   private void e(int var1, int var2, int var3, int var4) {
      if (var1 < var3) {
         int var5 = var1;
         var1 = var3;
         var3 = var5;
      }

      if (var2 < var4) {
         int var7 = var2;
         var2 = var4;
         var4 = var7;
      }

      if (var3 > this.xPosition + this.bwM) {
         var3 = this.xPosition + this.bwM;
      }

      if (var1 > this.xPosition + this.bwM) {
         var1 = this.xPosition + this.bwM;
      }

      Tessellator var8 = Tessellator.LU();
      WorldRenderer var6 = var8.LV();
      GlStateManager.e(0.0F, 0.0F, 255.0F, 255.0F);
      GlStateManager.KA();
      GlStateManager.Kx();
      GlStateManager.cM(5387);
      var6.a(7, DefaultVertexFormats.cfc);
      var6.H((double)var1, (double)var4, 0.0).Mj();
      var6.H((double)var3, (double)var4, 0.0).Mj();
      var6.H((double)var3, (double)var2, 0.0).Mj();
      var6.H((double)var1, (double)var2, 0.0).Mj();
      var8.qu();
      GlStateManager.Ky();
      GlStateManager.Kz();
   }

   public void bV(int var1) {
      this.bwO = var1;
      if (this.aaw.length() > var1) {
         this.aaw = this.aaw.substring(0, var1);
      }
   }

   public int GS() {
      return this.bwO;
   }

   public int GT() {
      return this.bwU;
   }

   public boolean GU() {
      return this.bwQ;
   }

   public void ag(boolean var1) {
      this.bwQ = var1;
   }

   public void bW(int var1) {
      this.bwW = var1;
   }

   public void bX(int var1) {
      this.bwX = var1;
   }

   public void ah(boolean var1) {
      if (var1 && !this.bwS) {
         this.bwP = 0;
      }

      this.bwS = var1;
   }

   public boolean GV() {
      return this.bwS;
   }

   public void setEnabled(boolean var1) {
      this.atl = var1;
   }

   public int GW() {
      return this.bwV;
   }

   public int getWidth() {
      return this.GU() ? this.bwM - 8 : this.bwM;
   }

   public void bY(int var1) {
      int var2 = this.aaw.length();
      if (var1 > var2) {
         var1 = var2;
      }

      if (var1 < 0) {
         var1 = 0;
      }

      this.bwV = var1;
      if (this.bwL != null) {
         if (this.bwT > var2) {
            this.bwT = var2;
         }

         int var3 = this.getWidth();
         String var4 = this.bwL.k(this.aaw.substring(this.bwT), var3);
         int var5 = var4.length() + this.bwT;
         if (var1 == this.bwT) {
            this.bwT = this.bwT - this.bwL.a(this.aaw, var3, true).length();
         }

         if (var1 > var5) {
            this.bwT += var1 - var5;
         } else if (var1 <= this.bwT) {
            this.bwT = this.bwT - (this.bwT - var1);
         }

         this.bwT = net.minecraft.util.bt.F(this.bwT, 0, var2);
      }
   }

   public void ai(boolean var1) {
      this.bwR = var1;
   }

   public boolean GX() {
      return this.visible;
   }

   public void N(boolean var1) {
      this.visible = var1;
   }
}
