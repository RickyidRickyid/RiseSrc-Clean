package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ba extends av {
   private boolean dUC;

   public ba() {
   }

   public ba(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dUC = var1.eR("Mob");
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("Mob", this.dUC);
   }

   public static ba b(List<y> var0, Random var1, int var2, int var3, int var4, int var5, net.minecraft.util.ao var6) {
      w var7 = w.a(var2, var3, var4, -2, 0, 0, 7, 8, 9, var6);
      return d(var7) && y.a(var0, var7) == null ? new ba(var5, var1, var7, var6) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, 2, 0, 6, 7, 7, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 1, 0, 0, 5, 1, 7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 2, 1, 5, 2, 7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 3, 2, 5, 3, 7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 4, 3, 5, 4, 7, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 2, 0, 1, 4, 2, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 5, 2, 0, 5, 4, 2, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 5, 2, 1, 5, 3, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 5, 5, 2, 5, 5, 3, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 5, 3, 0, 5, 8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 6, 5, 3, 6, 5, 8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 5, 8, 5, 5, 8, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, Blocks.cQR.yz(), 1, 6, 3, var3);
      this.a(var1, Blocks.cQR.yz(), 5, 6, 3, var3);
      this.a(var1, var3, 0, 6, 3, 0, 6, 8, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 6, 6, 3, 6, 6, 8, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 1, 6, 8, 5, 7, 8, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 2, 8, 8, 4, 8, 8, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      if (!this.dUC) {
         net.minecraft.util.b var4 = new net.minecraft.util.b(this.bp(3, 5), this.iH(5), this.bq(3, 5));
         if (var3.k(var4)) {
            this.dUC = true;
            var1.a(var4, Blocks.cPu.yz(), 2);
            net.minecraft.tileentity.d var5 = var1.K(var4);
            if (var5 instanceof net.minecraft.tileentity.ab) {
               ((net.minecraft.tileentity.ab)var5).aru().fY("Blaze");
            }
         }
      }

      for (int var6 = 0; var6 <= 6; var6++) {
         for (int var7 = 0; var7 <= 6; var7++) {
            this.b(var1, Blocks.cQQ.yz(), var6, -1, var7, var3);
         }
      }

      return true;
   }
}
