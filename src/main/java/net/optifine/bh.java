package net.optifine;

public class bh implements at {
   private net.minecraft.tileentity.d bje;

   @Override
   public int getId() {
      return net.minecraft.src.a.d(this.bje.AN(), this.bje.zS());
   }

   @Override
   public net.minecraft.util.b aCf() {
      return this.bje.AN();
   }

   @Override
   public String getName() {
      return net.optifine.util.an.l(this.bje);
   }

   @Override
   public net.minecraft.world.biome.j aCg() {
      return this.bje.df().aF(this.bje.AN());
   }

   @Override
   public int aCh() {
      return -1;
   }

   @Override
   public int aCi() {
      return -1;
   }

   public net.minecraft.tileentity.d AM() {
      return this.bje;
   }

   public void h(net.minecraft.tileentity.d var1) {
      this.bje = var1;
   }
}
