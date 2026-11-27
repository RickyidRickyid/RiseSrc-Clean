package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ch extends cv {
   private int dVq;

   public ch() {
   }

   public ch(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
      this.dVq = var4 != net.minecraft.util.ao.dzI && var4 != net.minecraft.util.ao.dzJ ? var3.azx() : var3.azz();
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.B("Steps", this.dVq);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVq = var1.eJ("Steps");
   }

   public static w d(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5) {
      byte var6 = 3;
      w var7 = w.a(var2, var3, var4, -1, -1, 0, 5, 5, 4, var5);
      y var8 = y.a(var0, var7);
      if (var8 == null) {
         return null;
      } else {
         if (var8.azD().dTS == var7.dTS) {
            for (int var9 = 3; var9 >= 1; var9--) {
               var7 = w.a(var2, var3, var4, -1, -1, 0, 5, 5, var9 - 1, var5);
               if (!var8.azD().b(var7)) {
                  return w.a(var2, var3, var4, -1, -1, 0, 5, 5, var9, var5);
               }
            }
         }

         return null;
      }
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         for (int var4 = 0; var4 < this.dVq; var4++) {
            this.a(var1, Blocks.cQx.yz(), 0, 0, var4, var3);
            this.a(var1, Blocks.cQx.yz(), 1, 0, var4, var3);
            this.a(var1, Blocks.cQx.yz(), 2, 0, var4, var3);
            this.a(var1, Blocks.cQx.yz(), 3, 0, var4, var3);
            this.a(var1, Blocks.cQx.yz(), 4, 0, var4, var3);

            for (int var5 = 1; var5 <= 3; var5++) {
               this.a(var1, Blocks.cQx.yz(), 0, var5, var4, var3);
               this.a(var1, Blocks.cOs.yz(), 1, var5, var4, var3);
               this.a(var1, Blocks.cOs.yz(), 2, var5, var4, var3);
               this.a(var1, Blocks.cOs.yz(), 3, var5, var4, var3);
               this.a(var1, Blocks.cQx.yz(), 4, var5, var4, var3);
            }

            this.a(var1, Blocks.cQx.yz(), 0, 4, var4, var3);
            this.a(var1, Blocks.cQx.yz(), 1, 4, var4, var3);
            this.a(var1, Blocks.cQx.yz(), 2, 4, var4, var3);
            this.a(var1, Blocks.cQx.yz(), 3, 4, var4, var3);
            this.a(var1, Blocks.cQx.yz(), 4, 4, var4, var3);
         }

         return true;
      }
   }
}
