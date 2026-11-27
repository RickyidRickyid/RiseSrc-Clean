package net.minecraft.entity.passive;

enum q {
   cJZ(0.0F, 0.0F, 30, 1),
   cKa(0.8F, 0.2F, 20, 10),
   cKb(1.0F, 0.45F, 14, 14),
   cKc(1.75F, 0.4F, 1, 8),
   cKd(2.0F, 0.7F, 7, 8);

   private final float cKe;
   private final float cKf;
   private final int cKg;
   private final int cKh;

   private q(float var3, float var4, int var5, int var6) {
      this.cKe = var3;
      this.cKf = var4;
      this.cKg = var5;
      this.cKh = var6;
   }

   public float abO() {
      return this.cKe;
   }

   public float abP() {
      return this.cKf;
   }

   public int getDuration() {
      return this.cKg;
   }

   public int abQ() {
      return this.cKh;
   }
}
