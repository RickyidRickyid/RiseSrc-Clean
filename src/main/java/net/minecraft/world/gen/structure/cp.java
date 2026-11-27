package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class cp extends cv {
   private static final List<net.minecraft.util.dg> dVB = Lists.newArrayList(
      new net.minecraft.util.dg[]{
         new net.minecraft.util.dg(Items.cSD, 0, 1, 5, 10),
         new net.minecraft.util.dg(Items.cSE, 0, 1, 3, 5),
         new net.minecraft.util.dg(Items.cTW, 0, 4, 9, 5),
         new net.minecraft.util.dg(Items.cSB, 0, 3, 8, 10),
         new net.minecraft.util.dg(Items.cTj, 0, 1, 3, 15),
         new net.minecraft.util.dg(Items.cSy, 0, 1, 3, 15),
         new net.minecraft.util.dg(Items.cSv, 0, 1, 1, 1)
      }
   );
   protected int dVC;

   public cp() {
   }

   public cp(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dVJ = this.o(var2);
      this.dTY = var3;
      this.dVC = var2.nextInt(5);
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.B("Type", this.dVC);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVC = var1.eJ("Type");
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((cr)var1, var2, var3, 4, 1);
      this.b((cr)var1, var2, var3, 1, 4);
      this.c((cr)var1, var2, var3, 1, 4);
   }

   public static cp t(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -4, -1, 0, 11, 7, 11, var5);
      return e(var7) && y.a(var0, var7) == null ? new cp(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 0, 0, 10, 6, 10, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 4, 1, 0);
         this.a(var1, var3, 4, 1, 10, 6, 3, 10, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         this.a(var1, var3, 0, 1, 4, 0, 3, 6, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         this.a(var1, var3, 10, 1, 4, 10, 3, 6, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         switch (this.dVC) {
            case 0:
               this.a(var1, Blocks.cQx.yz(), 5, 1, 5, var3);
               this.a(var1, Blocks.cQx.yz(), 5, 2, 5, var3);
               this.a(var1, Blocks.cQx.yz(), 5, 3, 5, var3);
               this.a(var1, Blocks.cPs.yz(), 4, 3, 5, var3);
               this.a(var1, Blocks.cPs.yz(), 6, 3, 5, var3);
               this.a(var1, Blocks.cPs.yz(), 5, 3, 4, var3);
               this.a(var1, Blocks.cPs.yz(), 5, 3, 6, var3);
               this.a(var1, Blocks.cPm.yz(), 4, 1, 4, var3);
               this.a(var1, Blocks.cPm.yz(), 4, 1, 5, var3);
               this.a(var1, Blocks.cPm.yz(), 4, 1, 6, var3);
               this.a(var1, Blocks.cPm.yz(), 6, 1, 4, var3);
               this.a(var1, Blocks.cPm.yz(), 6, 1, 5, var3);
               this.a(var1, Blocks.cPm.yz(), 6, 1, 6, var3);
               this.a(var1, Blocks.cPm.yz(), 5, 1, 4, var3);
               this.a(var1, Blocks.cPm.yz(), 5, 1, 6, var3);
               break;
            case 1:
               for (int var8 = 0; var8 < 5; var8++) {
                  this.a(var1, Blocks.cQx.yz(), 3, 1, 3 + var8, var3);
                  this.a(var1, Blocks.cQx.yz(), 7, 1, 3 + var8, var3);
                  this.a(var1, Blocks.cQx.yz(), 3 + var8, 1, 3, var3);
                  this.a(var1, Blocks.cQx.yz(), 3 + var8, 1, 7, var3);
               }

               this.a(var1, Blocks.cQx.yz(), 5, 1, 5, var3);
               this.a(var1, Blocks.cQx.yz(), 5, 2, 5, var3);
               this.a(var1, Blocks.cQx.yz(), 5, 3, 5, var3);
               this.a(var1, Blocks.cOA.yz(), 5, 4, 5, var3);
               break;
            case 2:
               for (int var4 = 1; var4 <= 9; var4++) {
                  this.a(var1, Blocks.cOw.yz(), 1, 3, var4, var3);
                  this.a(var1, Blocks.cOw.yz(), 9, 3, var4, var3);
               }

               for (int var5 = 1; var5 <= 9; var5++) {
                  this.a(var1, Blocks.cOw.yz(), var5, 3, 1, var3);
                  this.a(var1, Blocks.cOw.yz(), var5, 3, 9, var3);
               }

               this.a(var1, Blocks.cOw.yz(), 5, 1, 4, var3);
               this.a(var1, Blocks.cOw.yz(), 5, 1, 6, var3);
               this.a(var1, Blocks.cOw.yz(), 5, 3, 4, var3);
               this.a(var1, Blocks.cOw.yz(), 5, 3, 6, var3);
               this.a(var1, Blocks.cOw.yz(), 4, 1, 5, var3);
               this.a(var1, Blocks.cOw.yz(), 6, 1, 5, var3);
               this.a(var1, Blocks.cOw.yz(), 4, 3, 5, var3);
               this.a(var1, Blocks.cOw.yz(), 6, 3, 5, var3);

               for (int var6 = 1; var6 <= 3; var6++) {
                  this.a(var1, Blocks.cOw.yz(), 4, var6, 4, var3);
                  this.a(var1, Blocks.cOw.yz(), 6, var6, 4, var3);
                  this.a(var1, Blocks.cOw.yz(), 4, var6, 6, var3);
                  this.a(var1, Blocks.cOw.yz(), 6, var6, 6, var3);
               }

               this.a(var1, Blocks.cPs.yz(), 5, 3, 5, var3);

               for (int var7 = 2; var7 <= 8; var7++) {
                  this.a(var1, Blocks.cOx.yz(), 2, 3, var7, var3);
                  this.a(var1, Blocks.cOx.yz(), 3, 3, var7, var3);
                  if (var7 <= 3 || var7 >= 7) {
                     this.a(var1, Blocks.cOx.yz(), 4, 3, var7, var3);
                     this.a(var1, Blocks.cOx.yz(), 5, 3, var7, var3);
                     this.a(var1, Blocks.cOx.yz(), 6, 3, var7, var3);
                  }

                  this.a(var1, Blocks.cOx.yz(), 7, 3, var7, var3);
                  this.a(var1, Blocks.cOx.yz(), 8, 3, var7, var3);
               }

               this.a(var1, Blocks.cPM.aM(this.g(Blocks.cPM, net.minecraft.util.ao.dzK.PK())), 9, 1, 3, var3);
               this.a(var1, Blocks.cPM.aM(this.g(Blocks.cPM, net.minecraft.util.ao.dzK.PK())), 9, 2, 3, var3);
               this.a(var1, Blocks.cPM.aM(this.g(Blocks.cPM, net.minecraft.util.ao.dzK.PK())), 9, 3, 3, var3);
               this.a(var1, var3, var2, 3, 4, 8, net.minecraft.util.dg.a(dVB, Items.cVx.f(var2)), 1 + var2.nextInt(4));
         }

         return true;
      }
   }
}
