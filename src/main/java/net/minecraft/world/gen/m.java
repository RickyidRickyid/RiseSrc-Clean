package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.world.World;

public class m {
   protected int dQN = 8;
   protected Random tc = new Random();
   protected World bes;

   public void a(net.minecraft.world.chunk.h var1, World var2, int var3, int var4, net.minecraft.world.chunk.f var5) {
      int var6 = this.dQN;
      this.bes = var2;
      this.tc.setSeed(var2.awp());
      long var7 = this.tc.nextLong();
      long var9 = this.tc.nextLong();

      for (int var11 = var3 - var6; var11 <= var3 + var6; var11++) {
         for (int var12 = var4 - var6; var12 <= var4 + var6; var12++) {
            long var13 = (long)var11 * var7;
            long var15 = (long)var12 * var9;
            this.tc.setSeed(var13 ^ var15 ^ var2.awp());
            this.a(var2, var11, var12, var3, var4, var5);
         }
      }
   }

   protected void a(World var1, int var2, int var3, int var4, int var5, net.minecraft.world.chunk.f var6) {
   }
}
