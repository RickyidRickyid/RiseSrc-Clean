package net.minecraft.client.gui;

import net.minecraft.client.settings.c;

public class ax implements aj {
   private final net.minecraft.client.d btL = net.minecraft.client.d.BL();
   private final GuiButton btM;
   private final GuiButton btN;

   public ax(GuiButton var1, GuiButton var2) {
      this.btM = var1;
      this.btN = var2;
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      if (this.btM != null) {
         this.btM.yPosition = var3;
         this.btM.drawButton(this.btL, var6, var7);
      }

      if (this.btN != null) {
         this.btN.yPosition = var3;
         this.btN.drawButton(this.btL, var6, var7);
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.btM.mousePressed(this.btL, var2, var3)) {
         if (this.btM instanceof as) {
            this.btL.aLB.a(((as)this.btM).FM(), 1);
            this.btM.displayString = this.btL.aLB.c(c.dZ(this.btM.id));
         }

         return true;
      } else if (this.btN != null && this.btN.mousePressed(this.btL, var2, var3)) {
         if (this.btN instanceof as) {
            this.btL.aLB.a(((as)this.btN).FM(), 1);
            this.btN.displayString = this.btL.aLB.c(c.dZ(this.btN.id));
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.btM != null) {
         this.btM.mouseReleased(var2, var3);
      }

      if (this.btN != null) {
         this.btN.mouseReleased(var2, var3);
      }
   }

   @Override
   public void o(int var1, int var2, int var3) {
   }
}
