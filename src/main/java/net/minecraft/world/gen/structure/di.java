package net.minecraft.world.gen.structure;

public class di {
   public Class<? extends dm> dVX;
   public final int dVY;
   public int dVZ;
   public int dWa;

   public di(Class<? extends dm> var1, int var2, int var3) {
      this.dVX = var1;
      this.dVY = var2;
      this.dWa = var3;
   }

   public boolean iL(int var1) {
      return this.dWa == 0 || this.dVZ < this.dWa;
   }

   public boolean azX() {
      return this.dWa == 0 || this.dVZ < this.dWa;
   }
}
