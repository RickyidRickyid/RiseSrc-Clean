package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class co extends cj {
   @Override
   public void a(y var1, List<y> var2, Random var3) {
      if (this.dTZ != net.minecraft.util.ao.dzI && this.dTZ != net.minecraft.util.ao.dzL) {
         this.b((cr)var1, var2, var3, 1, 1);
      } else {
         this.c((cr)var1, var2, var3, 1, 1);
      }
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 0, 0, 4, 4, 4, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 1, 1, 0);
         if (this.dTZ != net.minecraft.util.ao.dzI && this.dTZ != net.minecraft.util.ao.dzL) {
            this.a(var1, var3, 0, 1, 1, 0, 3, 3, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         } else {
            this.a(var1, var3, 4, 1, 1, 4, 3, 3, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         return true;
      }
   }
}
