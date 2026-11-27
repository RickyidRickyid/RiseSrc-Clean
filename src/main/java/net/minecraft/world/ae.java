package net.minecraft.world;

import net.minecraft.util.Vec3;

public class ae extends ac {
   @Override
   public void awG() {
      this.dHd = new net.minecraft.world.biome.ak(net.minecraft.world.biome.j.dJD, 0.0F);
      this.dHe = true;
      this.dHf = true;
      this.dHh = -1;
   }

   @Override
   public Vec3 B(float var1, float var2) {
      return new Vec3(0.2F, 0.03F, 0.03F);
   }

   @Override
   protected void awF() {
      float var1 = 0.1F;

      for (int var2 = 0; var2 <= 15; var2++) {
         float var3 = 1.0F - (float)var2 / 15.0F;
         this.dHg[var2] = (1.0F - var3) / (var3 * 3.0F + 1.0F) * 0.9F + 0.1F;
      }
   }

   @Override
   public net.minecraft.world.chunk.h awH() {
      return new net.minecraft.world.gen.e(this.bes, this.bes.awt().axn(), this.bes.awp());
   }

   @Override
   public boolean awI() {
      return false;
   }

   @Override
   public boolean aQ(int var1, int var2) {
      return false;
   }

   @Override
   public float a(long var1, float var3) {
      return 0.5F;
   }

   @Override
   public boolean awJ() {
      return false;
   }

   @Override
   public boolean aR(int var1, int var2) {
      return true;
   }

   @Override
   public String getDimensionName() {
      return "Nether";
   }

   @Override
   public String awP() {
      return "_nether";
   }

   @Override
   public net.minecraft.world.border.c Th() {
      return new af(this);
   }
}
