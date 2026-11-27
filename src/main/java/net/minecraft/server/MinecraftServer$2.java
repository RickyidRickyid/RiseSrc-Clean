package net.minecraft.server;

import java.util.concurrent.Callable;

class MinecraftServer$2 implements Callable<String> {
   MinecraftServer$2(MinecraftServer var1) {
      this.doH = var1;
   }

   public String IH() {
      return this.doH.dnR.dlk ? this.doH.dnR.aki() : "N/A (disabled)";
   }
}
