package net.minecraft.client.renderer;

import java.util.concurrent.Callable;
import net.minecraft.crash.i;

class RenderGlobal$1 implements Callable<String> {
   RenderGlobal$1(RenderGlobal var1, double var2, double var4, double var6) {
      this.bSG = var2;
      this.bSH = var4;
      this.bSI = var6;
   }

   public String IH() {
      return i.M(this.bSG, this.bSH, this.bSI);
   }
}
