package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class dk extends dn {
   public net.minecraft.world.biome.aj dWb;
   public boolean dWc;
   public int dTN;
   public di dWd;
   public List<di> dWe;
   public List<y> dWf = Lists.newArrayList();
   public List<y> dWg = Lists.newArrayList();

   public dk() {
   }

   public dk(net.minecraft.world.biome.aj var1, int var2, Random var3, int var4, int var5, List<di> var6, int var7) {
      super(null, 0, var3, var4, var5);
      this.dWb = var1;
      this.dWe = var6;
      this.dTN = var7;
      net.minecraft.world.biome.j var8 = var1.b(new net.minecraft.util.b(var4, 0, var5), net.minecraft.world.biome.j.dKj);
      this.dWc = var8 == net.minecraft.world.biome.j.dJx || var8 == net.minecraft.world.biome.j.dJM;
      this.cF(this.dWc);
   }

   public net.minecraft.world.biome.aj awb() {
      return this.dWb;
   }
}
