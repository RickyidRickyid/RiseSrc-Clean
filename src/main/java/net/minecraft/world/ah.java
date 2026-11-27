package net.minecraft.world;

public abstract class ah {
   public final String dHj;
   private boolean aEZ;

   public ah(String var1) {
      this.dHj = var1;
   }

   public abstract void a(net.minecraft.nbt.n var1);

   public abstract void b(net.minecraft.nbt.n var1);

   public void Mi() {
      this.cv(true);
   }

   public void cv(boolean var1) {
      this.aEZ = var1;
   }

   public boolean awT() {
      return this.aEZ;
   }
}
