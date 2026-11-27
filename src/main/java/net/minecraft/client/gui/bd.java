package net.minecraft.client.gui;

public class bd implements aj {
   private final net.minecraft.client.d bub = net.minecraft.client.d.BL();
   final Gui buc;
   final Gui bud;
   Gui bue;

   public bd(Gui var1, Gui var2) {
      this.buc = var1;
      this.bud = var2;
   }

   public Gui Gb() {
      return this.buc;
   }

   public Gui Gc() {
      return this.bud;
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      this.a(this.buc, var3, var6, var7, false);
      this.a(this.bud, var3, var6, var7, false);
   }

   private void a(Gui var1, int var2, int var3, int var4, boolean var5) {
      if (var1 != null) {
         if (var1 instanceof GuiButton) {
            this.a((GuiButton)var1, var2, var3, var4, var5);
         } else if (var1 instanceof cq) {
            this.a((cq)var1, var2, var5);
         } else if (var1 instanceof ae) {
            this.a((ae)var1, var2, var3, var4, var5);
         }
      }
   }

   private void a(GuiButton var1, int var2, int var3, int var4, boolean var5) {
      var1.yPosition = var2;
      if (!var5) {
         var1.drawButton(this.bub, var3, var4);
      }
   }

   private void a(cq var1, int var2, boolean var3) {
      var1.yPosition = var2;
      if (!var3) {
         var1.GR();
      }
   }

   private void a(ae var1, int var2, int var3, int var4, boolean var5) {
      var1.brK = var2;
      if (!var5) {
         var1.a(this.bub, var3, var4);
      }
   }

   @Override
   public void o(int var1, int var2, int var3) {
      this.a(this.buc, var3, 0, 0, true);
      this.a(this.bud, var3, 0, 0, true);
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      boolean var7 = this.a(this.buc, var2, var3, var4);
      boolean var8 = this.a(this.bud, var2, var3, var4);
      return var7 || var8;
   }

   private boolean a(Gui var1, int var2, int var3, int var4) {
      if (var1 == null) {
         return false;
      } else if (var1 instanceof GuiButton) {
         return this.a((GuiButton)var1, var2, var3, var4);
      } else {
         if (var1 instanceof cq) {
            this.a((cq)var1, var2, var3, var4);
         }

         return false;
      }
   }

   private boolean a(GuiButton var1, int var2, int var3, int var4) {
      boolean var5 = var1.mousePressed(this.bub, var2, var3);
      if (var5) {
         this.bue = var1;
      }

      return var5;
   }

   private void a(cq var1, int var2, int var3, int var4) {
      var1.mouseClicked(var2, var3, var4);
      if (var1.GV()) {
         this.bue = var1;
      }
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b(this.buc, var2, var3, var4);
      this.b(this.bud, var2, var3, var4);
   }

   private void b(Gui var1, int var2, int var3, int var4) {
      if (var1 != null && var1 instanceof GuiButton) {
         this.b((GuiButton)var1, var2, var3, var4);
      }
   }

   private void b(GuiButton var1, int var2, int var3, int var4) {
      var1.mouseReleased(var2, var3);
   }
}
