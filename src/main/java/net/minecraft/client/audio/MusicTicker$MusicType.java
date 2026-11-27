package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

public enum MusicTicker$MusicType {
   blN(new ResourceLocation("minecraft:music.menu"), 20, 600),
   blO(new ResourceLocation("minecraft:music.game"), 12000, 24000),
   blP(new ResourceLocation("minecraft:music.game.creative"), 1200, 3600),
   blQ(new ResourceLocation("minecraft:music.game.end.credits"), Integer.MAX_VALUE, Integer.MAX_VALUE),
   blR(new ResourceLocation("minecraft:music.game.nether"), 1200, 3600),
   blS(new ResourceLocation("minecraft:music.game.end.dragon"), 0, 0),
   blT(new ResourceLocation("minecraft:music.game.end"), 6000, 24000);

   private final ResourceLocation blU;
   private final int blV;
   private final int blW;

   private MusicTicker$MusicType(ResourceLocation var3, int var4, int var5) {
      this.blU = var3;
      this.blV = var4;
      this.blW = var5;
   }

   public ResourceLocation Db() {
      return this.blU;
   }

   public int Dc() {
      return this.blV;
   }

   public int Dd() {
      return this.blW;
   }
}
