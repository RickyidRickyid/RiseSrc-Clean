package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cj extends cv {
   public cj() {
   }

   public cj(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dVJ = this.o(var2);
      this.dTY = var3;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      if (this.dTZ != net.minecraft.util.ao.dzI && this.dTZ != net.minecraft.util.ao.dzL) {
         this.c((cr)var1, var2, var3, 1, 1);
      } else {
         this.b((cr)var1, var2, var3, 1, 1);
      }
   }

   public static cj p(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, -1, 0, 5, 5, 5, var5);
      return e(var7) && y.a(var0, var7) == null ? new cj(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 0, 0, 4, 4, 4, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 1, 1, 0);
         if (this.dTZ != net.minecraft.util.ao.dzI && this.dTZ != net.minecraft.util.ao.dzL) {
            this.a(var1, var3, 4, 1, 1, 4, 3, 3, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         } else {
            this.a(var1, var3, 0, 1, 1, 0, 3, 3, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         return true;
      }
   }
}
