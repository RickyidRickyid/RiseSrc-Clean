package net.minecraft.client.gui;

enum al {
   bsi(0, 146),
   bsj(0, 166),
   bsk(0, 186),
   bsl(20, 146),
   bsm(20, 166),
   bsn(20, 186);

   private final int bso;
   private final int bsp;

   private al(int var3, int var4) {
      this.bso = var3;
      this.bsp = var4;
   }

   public int Ft() {
      return this.bso;
   }

   public int Fu() {
      return this.bsp;
   }
}
