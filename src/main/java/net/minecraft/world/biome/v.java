package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.ao;

public class v extends j {
   private final ao dKW = new net.minecraft.world.gen.feature.aa(Blocks.cQw.yz().a(BlockSilverfish.bdU, BlockSilverfish$EnumType.bdV), 9);
   private final net.minecraft.world.gen.feature.aj dKX = new net.minecraft.world.gen.feature.aj(false);
   private final int dKY = 0;
   private final int dKZ = 1;
   private final int dLa = 2;
   private int dLb = 0;

   protected v(int var1, boolean var2) {
      super(var1);
      if (var2) {
         this.dKx.dIR = 3;
         this.dLb = 1;
      }
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return (net.minecraft.world.gen.feature.a)(var1.nextInt(3) > 0 ? this.dKX : super.j(var1));
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      super.a(var1, var2, var3);
      int var4 = 3 + var2.nextInt(6);

      for (int var5 = 0; var5 < var4; var5++) {
         int var6 = var2.nextInt(16);
         int var7 = var2.nextInt(28) + 4;
         int var8 = var2.nextInt(16);
         net.minecraft.util.b var9 = var3.C(var6, var7, var8);
         if (var1.L(var9).dg() == Blocks.cOt) {
            var1.a(var9, Blocks.cRh.yz(), 2);
         }
      }

      for (int var10 = 0; var10 < 7; var10++) {
         int var11 = var2.nextInt(16);
         int var12 = var2.nextInt(64);
         int var13 = var2.nextInt(16);
         this.dKW.b(var1, var2, var3.C(var11, var12, var13));
      }
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.world.chunk.f var3, int var4, int var5, double var6) {
      this.dKp = Blocks.cOu.yz();
      this.dKq = Blocks.cOv.yz();
      if ((var6 < -1.0 || var6 > 2.0) && this.dLb == 2) {
         this.dKp = Blocks.cOF.yz();
         this.dKq = Blocks.cOF.yz();
      } else if (var6 > 1.0 && this.dLb != 1) {
         this.dKp = Blocks.cOt.yz();
         this.dKq = Blocks.cOt.yz();
      }

      this.b(var1, var2, var3, var4, var5, var6);
   }

   private v c(j var1) {
      this.dLb = 2;
      this.s(var1.lr, true);
      this.gG(var1.dKn + " M");
      this.a(new l(var1.dKs, var1.dKt));
      this.C(var1.dKu, var1.dKv);
      return this;
   }

   @Override
   protected j in(int var1) {
      return new v(var1, false).c(this);
   }
}
