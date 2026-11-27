package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cs extends cv {
   public cs() {
   }

   public cs(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dVJ = this.o(var2);
      this.dTY = var3;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((cr)var1, var2, var3, 1, 1);
   }

   public static cs v(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, -7, 0, 5, 11, 8, var5);
      return e(var7) && y.a(var0, var7) == null ? new cs(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 0, 0, 4, 10, 7, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 1, 7, 0);
         this.a(var1, var2, var3, cw.dVK, 1, 1, 7);
         int var4 = this.g(Blocks.cPO, 2);

         for (int var5 = 0; var5 < 6; var5++) {
            this.a(var1, Blocks.cPO.aM(var4), 1, 6 - var5, 1 + var5, var3);
            this.a(var1, Blocks.cPO.aM(var4), 2, 6 - var5, 1 + var5, var3);
            this.a(var1, Blocks.cPO.aM(var4), 3, 6 - var5, 1 + var5, var3);
            if (var5 < 5) {
               this.a(var1, Blocks.cQx.yz(), 1, 5 - var5, 1 + var5, var3);
               this.a(var1, Blocks.cQx.yz(), 2, 5 - var5, 1 + var5, var3);
               this.a(var1, Blocks.cQx.yz(), 3, 5 - var5, 1 + var5, var3);
            }
         }

         return true;
      }
   }
}
