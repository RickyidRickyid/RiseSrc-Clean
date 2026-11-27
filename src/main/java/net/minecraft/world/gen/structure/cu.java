package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cu extends cv {
   private boolean dVH;
   private boolean dVI;

   public cu() {
   }

   public cu(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dVJ = this.o(var2);
      this.dTY = var3;
      this.dVH = var2.nextInt(2) == 0;
      this.dVI = var2.nextInt(2) == 0;
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("Left", this.dVH);
      var1.o("Right", this.dVI);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVH = var1.eR("Left");
      this.dVI = var1.eR("Right");
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((cr)var1, var2, var3, 1, 1);
      if (this.dVH) {
         this.b((cr)var1, var2, var3, 1, 2);
      }

      if (this.dVI) {
         this.c((cr)var1, var2, var3, 1, 2);
      }
   }

   public static cu w(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, -1, 0, 5, 5, 7, var5);
      return e(var7) && y.a(var0, var7) == null ? new cu(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 0, 0, 4, 4, 6, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 1, 1, 0);
         this.a(var1, var2, var3, cw.dVK, 1, 1, 6);
         this.a(var1, var3, var2, 0.1F, 1, 2, 1, Blocks.cPs.yz());
         this.a(var1, var3, var2, 0.1F, 3, 2, 1, Blocks.cPs.yz());
         this.a(var1, var3, var2, 0.1F, 1, 2, 5, Blocks.cPs.yz());
         this.a(var1, var3, var2, 0.1F, 3, 2, 5, Blocks.cPs.yz());
         if (this.dVH) {
            this.a(var1, var3, 0, 1, 2, 0, 3, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         if (this.dVI) {
            this.a(var1, var3, 4, 1, 2, 4, 3, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         return true;
      }
   }
}
