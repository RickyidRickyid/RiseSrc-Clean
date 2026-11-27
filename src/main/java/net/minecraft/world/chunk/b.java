package net.minecraft.world.chunk;

import java.util.concurrent.Callable;

class b implements Callable<String> {
   b(a var1, int var2, int var3, int var4) {
      this.dMs = var1;
      this.dMp = var2;
      this.dMq = var3;
      this.dMr = var4;
   }

   public String IH() {
      return net.minecraft.crash.i.Z(new net.minecraft.util.b(this.dMs.dMa * 16 + this.dMp, this.dMq, this.dMs.dMb * 16 + this.dMr));
   }
}
