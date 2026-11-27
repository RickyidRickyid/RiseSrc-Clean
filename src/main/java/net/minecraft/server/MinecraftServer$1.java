package net.minecraft.server;

import net.minecraft.util.be;

class MinecraftServer$1 implements be {
   private long fa = System.currentTimeMillis();

   MinecraftServer$1(MinecraftServer var1) {
   }

   @Override
   public void cy(String var1) {
   }

   @Override
   public void cx(String var1) {
   }

   @Override
   public void bv(int var1) {
      if (System.currentTimeMillis() - this.fa >= 1000L) {
         this.fa = System.currentTimeMillis();
         MinecraftServer.dnK.info("Converting... " + var1 + "%");
      }
   }

   @Override
   public void Ba() {
   }

   @Override
   public void cA(String var1) {
   }
}
