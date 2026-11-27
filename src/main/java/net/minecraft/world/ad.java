package net.minecraft.world;

import net.minecraft.util.Vec3;
import net.minecraft.util.bt;

public class ad extends ac {
   @Override
   public void awG() {
      this.dHd = new net.minecraft.world.biome.ak(net.minecraft.world.biome.j.dJE, 0.0F);
      this.dHh = 1;
      this.dHf = true;
   }

   @Override
   public net.minecraft.world.chunk.h awH() {
      return new net.minecraft.world.gen.b(this.bes, this.bes.awp());
   }

   @Override
   public float a(long var1, float var3) {
      return 0.0F;
   }

   @Override
   public float[] A(float var1, float var2) {
      return null;
   }

   @Override
   public Vec3 B(float var1, float var2) {
      int var3 = 10518688;
      float var4 = bt.bB(var1 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      var4 = bt.I(var4, 0.0F, 1.0F);
      float var5 = 0.627451F;
      float var6 = 0.5019608F;
      float var7 = 0.627451F;
      var5 *= var4 * 0.0F + 0.15F;
      var6 *= var4 * 0.0F + 0.15F;
      var7 *= var4 * 0.0F + 0.15F;
      return new Vec3((double)var5, (double)var6, (double)var7);
   }

   @Override
   public boolean awL() {
      return false;
   }

   @Override
   public boolean awJ() {
      return false;
   }

   @Override
   public boolean awI() {
      return false;
   }

   @Override
   public float awK() {
      return 8.0F;
   }

   @Override
   public boolean aQ(int var1, int var2) {
      return this.bes.aH(new net.minecraft.util.b(var1, 0, var2)).xO().Ak();
   }

   @Override
   public net.minecraft.util.b awM() {
      return new net.minecraft.util.b(100, 50, 0);
   }

   @Override
   public int awN() {
      return 50;
   }

   @Override
   public boolean aR(int var1, int var2) {
      return true;
   }

   @Override
   public String getDimensionName() {
      return "The End";
   }

   @Override
   public String awP() {
      return "_end";
   }
}
