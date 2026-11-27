package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ae extends z {
   public ae(int var1, j var2) {
      super(var1, var2);
      this.dKx.dIR = 2;
      this.dKx.dIS = 2;
      this.dKx.dIT = 5;
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.world.chunk.f var3, int var4, int var5, double var6) {
      this.dKp = Blocks.cOu.yz();
      this.dKq = Blocks.cOv.yz();
      if (var6 > 1.75) {
         this.dKp = Blocks.cOt.yz();
         this.dKq = Blocks.cOt.yz();
      } else if (var6 > -0.5) {
         this.dKp = Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXd);
      }

      this.b(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      this.dKx.a(var1, var2, this, var3);
   }
}
