package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ak extends av {
   private boolean dUp;

   public ak() {
   }

   public ak(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
      this.dUp = var2.nextInt(3) == 0;
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dUp = var1.eR("Chest");
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("Chest", this.dUp);
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.b((ay)var1, var2, var3, 0, 1, true);
   }

   public static ak b(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, 0, 0, 5, 7, 5, var5);
      return d(var7) && y.a(var0, var7) == null ? new ak(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, 0, 0, 4, 1, 4, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 0, 4, 5, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 4, 2, 0, 4, 5, 4, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 4, 3, 1, 4, 4, 1, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 4, 3, 3, 4, 4, 3, Blocks.cQR.yz(), Blocks.cQR.yz(), false);
      this.a(var1, var3, 0, 2, 0, 0, 5, 0, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 0, 2, 4, 3, 5, 4, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 1, 3, 4, 1, 4, 4, Blocks.cQR.yz(), Blocks.cQQ.yz(), false);
      this.a(var1, var3, 3, 3, 4, 3, 4, 4, Blocks.cQR.yz(), Blocks.cQQ.yz(), false);
      if (this.dUp && var3.k(new net.minecraft.util.b(this.bp(3, 3), this.iH(2), this.bq(3, 3)))) {
         this.dUp = false;
         this.a(var1, var3, var2, 3, 2, 3, dUs, 2 + var2.nextInt(4));
      }

      this.a(var1, var3, 0, 6, 0, 4, 6, 4, Blocks.cQQ.yz(), Blocks.cQQ.yz(), false);

      for (int var4 = 0; var4 <= 4; var4++) {
         for (int var5 = 0; var5 <= 4; var5++) {
            this.b(var1, Blocks.cQQ.yz(), var4, -1, var5, var3);
         }
      }

      return true;
   }
}
