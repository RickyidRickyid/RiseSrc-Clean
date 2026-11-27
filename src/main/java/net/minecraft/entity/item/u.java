package net.minecraft.entity.item;

public enum u {
   cGt("Kebab", 16, 16, 0, 0),
   cGu("Aztec", 16, 16, 16, 0),
   cGv("Alban", 16, 16, 32, 0),
   cGw("Aztec2", 16, 16, 48, 0),
   cGx("Bomb", 16, 16, 64, 0),
   cGy("Plant", 16, 16, 80, 0),
   cGz("Wasteland", 16, 16, 96, 0),
   cGA("Pool", 32, 16, 0, 32),
   cGB("Courbet", 32, 16, 32, 32),
   cGC("Sea", 32, 16, 64, 32),
   cGD("Sunset", 32, 16, 96, 32),
   cGE("Creebet", 32, 16, 128, 32),
   cGF("Wanderer", 16, 32, 0, 64),
   cGG("Graham", 16, 32, 16, 64),
   cGH("Match", 32, 32, 0, 128),
   cGI("Bust", 32, 32, 32, 128),
   cGJ("Stage", 32, 32, 64, 128),
   cGK("Void", 32, 32, 96, 128),
   cGL("SkullAndRoses", 32, 32, 128, 128),
   cGM("Wither", 32, 32, 160, 128),
   cGN("Fighters", 64, 32, 0, 96),
   cGO("Pointer", 64, 64, 0, 192),
   cGP("Pigscene", 64, 64, 64, 192),
   cGQ("BurningSkull", 64, 64, 128, 192),
   cGR("Skeleton", 64, 48, 192, 64),
   cGS("DonkeyKong", 64, 48, 192, 112);

   public static final int cGT = "SkullAndRoses".length();
   public final String cGU;
   public final int cGV;
   public final int cGW;
   public final int cGX;
   public final int cGY;

   private u(String var3, int var4, int var5, int var6, int var7) {
      this.cGU = var3;
      this.cGV = var4;
      this.cGW = var5;
      this.cGX = var6;
      this.cGY = var7;
   }
}
