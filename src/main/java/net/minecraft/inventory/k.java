package net.minecraft.inventory;

class k extends ad {
   k(j var1, String var2, boolean var3, int var4) {
      super(var2, var3, var4);
      this.cWx = var1;
   }

   @Override
   public int Zv() {
      return 64;
   }

   @Override
   public void Mi() {
      super.Mi();
      this.cWx.b(this);
   }
}
