package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cn extends cv {
   public cn() {
   }

   public cn(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dVJ = this.o(var2);
      this.dTY = var3;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((cr)var1, var2, var3, 1, 1);
   }

   public static cn s(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, -1, 0, 9, 5, 11, var5);
      return e(var7) && y.a(var0, var7) == null ? new cn(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 0, 0, 8, 4, 10, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 1, 1, 0);
         this.a(var1, var3, 1, 1, 10, 3, 3, 10, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         this.a(var1, var3, 4, 1, 1, 4, 3, 1, false, var2, cc.dVm);
         this.a(var1, var3, 4, 1, 3, 4, 3, 3, false, var2, cc.dVm);
         this.a(var1, var3, 4, 1, 7, 4, 3, 7, false, var2, cc.dVm);
         this.a(var1, var3, 4, 1, 9, 4, 3, 9, false, var2, cc.dVm);
         this.a(var1, var3, 4, 1, 4, 4, 3, 6, Blocks.cQA.yz(), Blocks.cQA.yz(), false);
         this.a(var1, var3, 5, 1, 5, 7, 3, 5, Blocks.cQA.yz(), Blocks.cQA.yz(), false);
         this.a(var1, Blocks.cQA.yz(), 4, 3, 2, var3);
         this.a(var1, Blocks.cQA.yz(), 4, 3, 8, var3);
         this.a(var1, Blocks.cPS.aM(this.g(Blocks.cPS, 3)), 4, 1, 2, var3);
         this.a(var1, Blocks.cPS.aM(this.g(Blocks.cPS, 3) + 8), 4, 2, 2, var3);
         this.a(var1, Blocks.cPS.aM(this.g(Blocks.cPS, 3)), 4, 1, 8, var3);
         this.a(var1, Blocks.cPS.aM(this.g(Blocks.cPS, 3) + 8), 4, 2, 8, var3);
         return true;
      }
   }
}
