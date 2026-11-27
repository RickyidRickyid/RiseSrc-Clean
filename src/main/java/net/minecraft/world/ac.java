package net.minecraft.world;

import hackclient.rise.AmbienceModule;
import net.minecraft.init.Blocks;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;

public abstract class ac {
   public static final float[] dHa = new float[]{1.0F, 0.75F, 0.5F, 0.25F, 0.0F, 0.25F, 0.5F, 0.75F};
   protected World bes;
   private ap dHb;
   private String dHc;
   protected net.minecraft.world.biome.aj dHd;
   protected boolean dHe;
   protected boolean dHf;
   protected final float[] dHg = new float[16];
   protected int dHh;
   private final float[] dHi = new float[4];

   public final void p(World var1) {
      this.bes = var1;
      this.dHb = var1.awt().axo();
      this.dHc = var1.awt().aAy();
      this.awG();
      this.awF();
   }

   protected void awF() {
      float var1 = 0.0F;

      for (int var2 = 0; var2 <= 15; var2++) {
         float var3 = 1.0F - (float)var2 / 15.0F;
         this.dHg[var2] = (1.0F - var3) / (var3 * 3.0F + 1.0F) * 1.0F + 0.0F;
      }
   }

   protected void awG() {
      ap var1 = this.bes.awt().axo();
      if (var1 == ap.dHU) {
         net.minecraft.world.gen.j var2 = net.minecraft.world.gen.j.gL(this.bes.awt().aAy());
         this.dHd = new net.minecraft.world.biome.ak(net.minecraft.world.biome.j.a(var2.ayV(), net.minecraft.world.biome.j.dKj), 0.5F);
      } else if (var1 == ap.dHY) {
         this.dHd = new net.minecraft.world.biome.ak(net.minecraft.world.biome.j.dJw, 0.0F);
      } else {
         this.dHd = new net.minecraft.world.biome.aj(this.bes);
      }
   }

   public net.minecraft.world.chunk.h awH() {
      return (net.minecraft.world.chunk.h)(this.dHb == ap.dHU
         ? new net.minecraft.world.gen.c(this.bes, this.bes.awp(), this.bes.awt().axn(), this.dHc)
         : (
            this.dHb == ap.dHY
               ? new net.minecraft.world.gen.a(this.bes)
               : new net.minecraft.world.gen.d(this.bes, this.bes.awp(), this.bes.awt().axn(), this.dHc)
         ));
   }

   public boolean aQ(int var1, int var2) {
      return this.bes.aH(new net.minecraft.util.b(var1, 0, var2)) == Blocks.cOu;
   }

   public float a(long var1, float var3) {
      int var4 = (int)(var1 % 24000L);
      float var5 = ((float)var4 + var3) / 24000.0F - 0.25F;
      if (var5 < 0.0F) {
         var5++;
      }

      if (var5 > 1.0F) {
         var5--;
      }

      var5 = 1.0F - (float)((Math.cos((double)var5 * Math.PI) + 1.0) / 2.0);
      return var5 + (var5 - var5) / 3.0F;
   }

   public int J(long var1) {
      return (int)(var1 / 24000L % 8L + 8L) % 8;
   }

   public boolean awI() {
      return true;
   }

   public float[] A(float var1, float var2) {
      float var3 = 0.4F;
      float var4 = bt.bB(var1 * (float) Math.PI * 2.0F) - 0.0F;
      float var5 = -0.0F;
      if (var4 >= -0.4F && var4 <= 0.4F) {
         float var6 = (var4 - -0.0F) / 0.4F * 0.5F + 0.5F;
         float var7 = 1.0F - (1.0F - bt.bx(var6 * (float) Math.PI)) * 0.99F;
         var7 *= var7;
         this.dHi[0] = var6 * 0.3F + 0.7F;
         this.dHi[1] = var6 * var6 * 0.7F + 0.2F;
         this.dHi[2] = var6 * var6 * 0.0F + 0.2F;
         this.dHi[3] = var7;
         return this.dHi;
      } else {
         return null;
      }
   }

   public Vec3 B(float var1, float var2) {
      float var3 = bt.bB(var1 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      var3 = bt.I(var3, 0.0F, 1.0F);
      float var4 = 0.7529412F;
      float var5 = 0.84705883F;
      float var6 = 1.0F;
      AmbienceModule var7 = hackclient.rise.a.a.g().c(AmbienceModule.class);
      if (var7 != null && var7.isEnabled() && var7.ls().xq().getName().equals("Nether Particles")) {
         var4 = 0.85F;
         var5 = 0.68F;
         var6 = 0.62F;
      } else {
         var4 *= var3 * 0.94F + 0.06F;
         var5 *= var3 * 0.94F + 0.06F;
         var6 *= var3 * 0.91F + 0.09F;
      }

      return new Vec3((double)var4, (double)var5, (double)var6);
   }

   public boolean awJ() {
      return true;
   }

   public static ac ig(int var0) {
      return (ac)(var0 == -1 ? new ae() : (var0 == 0 ? new ag() : (var0 == 1 ? new ad() : null)));
   }

   public float awK() {
      return 128.0F;
   }

   public boolean awL() {
      return true;
   }

   public net.minecraft.util.b awM() {
      return null;
   }

   public int awN() {
      return this.dHb == ap.dHU ? 4 : this.bes.awn() + 1;
   }

   public double awO() {
      return this.dHb == ap.dHU ? 1.0 : 0.03125;
   }

   public boolean aR(int var1, int var2) {
      return false;
   }

   public abstract String getDimensionName();

   public abstract String awP();

   public net.minecraft.world.biome.aj awb() {
      return this.dHd;
   }

   public boolean awQ() {
      return this.dHe;
   }

   public boolean awR() {
      return this.dHf;
   }

   public float[] awS() {
      return this.dHg;
   }

   public int getDimensionId() {
      return this.dHh;
   }

   public net.minecraft.world.border.c Th() {
      return new net.minecraft.world.border.c();
   }
}
