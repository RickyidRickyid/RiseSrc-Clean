package net.minecraft.client.renderer.block.model;

class ItemModelGenerator$Span {
   private final ItemModelGenerator$SpanFacing bUS;
   private int bUT;
   private int bUU;
   private final int bUV;

   public ItemModelGenerator$Span(ItemModelGenerator$SpanFacing var1, int var2, int var3) {
      this.bUS = var1;
      this.bUT = var2;
      this.bUU = var2;
      this.bUV = var3;
   }

   public void ds(int var1) {
      if (var1 < this.bUT) {
         this.bUT = var1;
      } else if (var1 > this.bUU) {
         this.bUU = var1;
      }
   }

   public ItemModelGenerator$SpanFacing MT() {
      return this.bUS;
   }

   public int MU() {
      return this.bUT;
   }

   public int MV() {
      return this.bUU;
   }

   public int MW() {
      return this.bUV;
   }
}
