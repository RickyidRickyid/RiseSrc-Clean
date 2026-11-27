package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockTorch;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class dl extends dm {
   public dl() {
   }

   public dl(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
   }

   public static w b(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6) {
      w var7 = w.a(var3, var4, var5, 0, 0, 0, 3, 4, 2, var6);
      return y.a(var1, var7) != null ? null : var7;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dWh < 0) {
         this.dWh = this.b(var1, var3);
         if (this.dWh < 0) {
            return true;
         }

         this.dTY.ad(0, this.dWh - this.dTY.dTV + 4 - 1, 0);
      }

      this.a(var1, var3, 0, 0, 0, 2, 3, 1, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, Blocks.cQg.yz(), 1, 0, 0, var3);
      this.a(var1, Blocks.cQg.yz(), 1, 1, 0, var3);
      this.a(var1, Blocks.cQg.yz(), 1, 2, 0, var3);
      this.a(var1, Blocks.cPd.aM(net.minecraft.item.b.cXS.aea()), 1, 3, 0, var3);
      boolean var4 = this.dTZ == net.minecraft.util.ao.dzL || this.dTZ == net.minecraft.util.ao.dzI;
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ.atp()), var4 ? 2 : 0, 3, 0, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ), 1, 3, 1, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ.ats()), var4 ? 0 : 2, 3, 0, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ.ato()), 1, 3, -1, var3);
      return true;
   }
}
