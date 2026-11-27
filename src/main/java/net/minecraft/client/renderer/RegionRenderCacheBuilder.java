package net.minecraft.client.renderer;

import net.minecraft.util.av;

public class RegionRenderCacheBuilder {
   private final WorldRenderer[] bRd = new WorldRenderer[av.values().length];

   public RegionRenderCacheBuilder() {
      this.bRd[av.dBl.ordinal()] = new WorldRenderer(2097152);
      this.bRd[av.dBn.ordinal()] = new WorldRenderer(131072);
      this.bRd[av.dBm.ordinal()] = new WorldRenderer(131072);
      this.bRd[av.dBo.ordinal()] = new WorldRenderer(262144);
   }

   public WorldRenderer b(av var1) {
      return this.bRd[var1.ordinal()];
   }

   public WorldRenderer di(int var1) {
      return this.bRd[var1];
   }
}
