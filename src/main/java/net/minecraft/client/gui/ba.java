package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;

public class ba extends ai {
   private final List<bd> btS = Lists.newArrayList();
   private final net.minecraft.util.bj<Gui> btT = new net.minecraft.util.bj<>();
   private final List<cq> btU = Lists.newArrayList();
   private final bf[][] btV;
   private int btW;
   private final bg btX;
   private Gui btY;

   public ba(net.minecraft.client.d var1, int var2, int var3, int var4, int var5, int var6, bg var7, bf[]... var8) {
      super(var1, var2, var3, var4, var5, var6);
      this.btX = var7;
      this.btV = var8;
      this.field_148163_i = false;
      this.FS();
      this.FT();
   }

   private void FS() {
      for (bf[] var4 : this.btV) {
         for (byte var5 = 0; var5 < var4.length; var5 += 2) {
            bf var6 = var4[var5];
            bf var7 = var5 < var4.length - 1 ? var4[var5 + 1] : null;
            Gui var8 = this.a(var6, 0, var7 == null);
            Gui var9 = this.a(var7, 160, var6 == null);
            bd var10 = new bd(var8, var9);
            this.btS.add(var10);
            if (var6 != null && var8 != null) {
               this.btT.c(var6.Gd(), var8);
               if (var8 instanceof cq) {
                  this.btU.add((cq)var8);
               }
            }

            if (var7 != null && var9 != null) {
               this.btT.c(var7.Gd(), var9);
               if (var9 instanceof cq) {
                  this.btU.add((cq)var9);
               }
            }
         }
      }
   }

   private void FT() {
      this.btS.clear();

      for (byte var1 = 0; var1 < this.btV[this.btW].length; var1 += 2) {
         bf var2 = this.btV[this.btW][var1];
         bf var3 = var1 < this.btV[this.btW].length - 1 ? this.btV[this.btW][var1 + 1] : null;
         Gui var4 = this.btT.hE(var2.Gd());
         Gui var5 = var3 != null ? this.btT.hE(var3.Gd()) : null;
         bd var6 = new bd(var4, var5);
         this.btS.add(var6);
      }
   }

   public void bH(int var1) {
      if (var1 != this.btW) {
         int var2 = this.btW;
         this.btW = var1;
         this.FT();
         this.z(var2, var1);
         this.amountScrolled = 0.0F;
      }
   }

   public int FU() {
      return this.btW;
   }

   public int FV() {
      return this.btV.length;
   }

   public Gui FW() {
      return this.btY;
   }

   public void FX() {
      if (this.btW > 0) {
         this.bH(this.btW - 1);
      }
   }

   public void FY() {
      if (this.btW < this.btV.length - 1) {
         this.bH(this.btW + 1);
      }
   }

   public Gui bI(int var1) {
      return this.btT.hE(var1);
   }

   private void z(int var1, int var2) {
      for (bf var6 : this.btV[var1]) {
         if (var6 != null) {
            this.a(this.btT.hE(var6.Gd()), false);
         }
      }

      for (bf var10 : this.btV[var2]) {
         if (var10 != null) {
            this.a(this.btT.hE(var10.Gd()), true);
         }
      }
   }

   private void a(Gui var1, boolean var2) {
      if (var1 instanceof GuiButton) {
         ((GuiButton)var1).visible = var2;
      } else if (var1 instanceof cq) {
         ((cq)var1).N(var2);
      } else if (var1 instanceof ae) {
         ((ae)var1).visible = var2;
      }
   }

   private Gui a(bf var1, int var2, boolean var3) {
      return (Gui)(var1 instanceof bh
         ? this.a(this.width / 2 - 155 + var2, 0, (bh)var1)
         : (
            var1 instanceof bc
               ? this.a(this.width / 2 - 155 + var2, 0, (bc)var1)
               : (
                  var1 instanceof bb
                     ? this.a(this.width / 2 - 155 + var2, 0, (bb)var1)
                     : (var1 instanceof be ? this.a(this.width / 2 - 155 + var2, 0, (be)var1, var3) : null)
               )
         ));
   }

   public void ad(boolean var1) {
      for (bd var3 : this.btS) {
         if (var3.buc instanceof GuiButton) {
            ((GuiButton)var3.buc).enabled = var1;
         }

         if (var3.bud instanceof GuiButton) {
            ((GuiButton)var3.bud).enabled = var1;
         }
      }
   }

   @Override
   public boolean mouseClicked(int var1, int var2, int var3) {
      boolean var4 = super.mouseClicked(var1, var2, var3);
      int var5 = this.getSlotIndexFromScreenCoords(var1, var2);
      if (var5 >= 0) {
         bd var6 = this.bJ(var5);
         if (this.btY != var6.bue && this.btY != null && this.btY instanceof cq) {
            ((cq)this.btY).ah(false);
         }

         this.btY = var6.bue;
      }

      return var4;
   }

   private cj a(int var1, int var2, bh var3) {
      cj var4 = new cj(this.btX, var3.Gd(), var1, var2, var3.Ge(), var3.Gh(), var3.Gi(), var3.Gj(), var3.Gg());
      var4.visible = var3.Gf();
      return var4;
   }

   private ah a(int var1, int var2, bc var3) {
      ah var4 = new ah(this.btX, var3.Gd(), var1, var2, var3.Ge(), var3.Ga());
      var4.visible = var3.Gf();
      return var4;
   }

   private cq a(int var1, int var2, bb var3) {
      cq var4 = new cq(var3.Gd(), this.mc.fontRendererObj, var1, var2, 150, 20);
      var4.bX(var3.Ge());
      var4.a(this.btX);
      var4.N(var3.Gf());
      var4.b(var3.FZ());
      return var4;
   }

   private ae a(int var1, int var2, be var3, boolean var4) {
      ae var5;
      if (var4) {
         var5 = new ae(this.mc.fontRendererObj, var3.Gd(), var1, var2, this.width - var1 * 2, 20, -1);
      } else {
         var5 = new ae(this.mc.fontRendererObj, var3.Gd(), var1, var2, 150, 20, -1);
      }

      var5.visible = var3.Gf();
      var5.cP(var3.Ge());
      var5.Fq();
      return var5;
   }

   public void c(char var1, int var2) {
      if (this.btY instanceof cq var3) {
         if (!bp.isKeyComboCtrlV(var2)) {
            if (var2 == 15) {
               var3.ah(false);
               int var4 = this.btU.indexOf(this.btY);
               if (bp.isShiftKeyDown()) {
                  if (var4 == 0) {
                     var4 = this.btU.size() - 1;
                  } else {
                     var4--;
                  }
               } else if (var4 == this.btU.size() - 1) {
                  var4 = 0;
               } else {
                  var4++;
               }

               this.btY = this.btU.get(var4);
               cq var12 = (cq)this.btY;
               var12.ah(true);
               int var5 = var12.yPosition + this.slotHeight;
               int var6 = var12.yPosition;
               if (var5 > this.bottom) {
                  this.amountScrolled = this.amountScrolled + (float)(var5 - this.bottom);
               } else if (var6 < this.top) {
                  this.amountScrolled = (float)var6;
               }
            } else {
               var3.f(var1, var2);
            }
         } else {
            String var14 = bp.getClipboardString();
            String[] var15 = var14.split(";");
            int var16 = this.btU.indexOf(this.btY);
            int var7 = var16;

            for (String var11 : var15) {
               this.btU.get(var7).bX(var11);
               if (var7 == this.btU.size() - 1) {
                  var7 = 0;
               } else {
                  var7++;
               }

               if (var7 == var16) {
                  break;
               }
            }
         }
      }
   }

   public bd bJ(int var1) {
      return this.btS.get(var1);
   }

   @Override
   public int getSize() {
      return this.btS.size();
   }

   @Override
   public int getListWidth() {
      return 400;
   }

   @Override
   protected int getScrollBarX() {
      return super.getScrollBarX() + 32;
   }
}
