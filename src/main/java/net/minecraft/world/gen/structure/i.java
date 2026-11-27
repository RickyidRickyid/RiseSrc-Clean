package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;

public class i extends o {
   private final List<net.minecraft.world.biome.m> dTp = Lists.newArrayList();

   public i() {
      this.dTp.add(new net.minecraft.world.biome.m(net.minecraft.entity.monster.a.class, 10, 2, 3));
      this.dTp.add(new net.minecraft.world.biome.m(net.minecraft.entity.monster.ab.class, 5, 4, 4));
      this.dTp.add(new net.minecraft.world.biome.m(net.minecraft.entity.monster.ah.class, 10, 4, 4));
      this.dTp.add(new net.minecraft.world.biome.m(net.minecraft.entity.monster.z.class, 3, 4, 4));
   }

   @Override
   public String azq() {
      return "Fortress";
   }

   public List<net.minecraft.world.biome.m> azr() {
      return this.dTp;
   }

   @Override
   protected boolean bm(int var1, int var2) {
      int var3 = var1 >> 4;
      int var4 = var2 >> 4;
      this.tc.setSeed((long)(var3 ^ var4 << 4) ^ this.bes.awp());
      this.tc.nextInt();
      return this.tc.nextInt(3) == 0 && var1 == (var3 << 4) + 4 + this.tc.nextInt(8) && var2 == (var4 << 4) + 4 + this.tc.nextInt(8);
   }

   @Override
   protected cb bn(int var1, int var2) {
      return new j(this.bes, this.tc, var1, var2);
   }
}
