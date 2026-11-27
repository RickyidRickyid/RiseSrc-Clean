package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class cg extends cv {
   private static final List<net.minecraft.util.dg> dVo = Lists.newArrayList(
      new net.minecraft.util.dg[]{
         new net.minecraft.util.dg(Items.cUO, 0, 1, 1, 10),
         new net.minecraft.util.dg(Items.cSC, 0, 1, 3, 3),
         new net.minecraft.util.dg(Items.cSD, 0, 1, 5, 10),
         new net.minecraft.util.dg(Items.cSE, 0, 1, 3, 5),
         new net.minecraft.util.dg(Items.cTW, 0, 4, 9, 5),
         new net.minecraft.util.dg(Items.cTj, 0, 1, 3, 15),
         new net.minecraft.util.dg(Items.cSy, 0, 1, 3, 15),
         new net.minecraft.util.dg(Items.cSv, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cSF, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTt, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTs, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTu, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTv, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTI, 0, 1, 1, 1),
         new net.minecraft.util.dg(Items.cTU, 0, 1, 1, 1),
         new net.minecraft.util.dg(Items.cVE, 0, 1, 1, 1),
         new net.minecraft.util.dg(Items.cVF, 0, 1, 1, 1),
         new net.minecraft.util.dg(Items.cVG, 0, 1, 1, 1)
      }
   );
   private boolean dVp;

   public cg() {
   }

   public cg(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dVJ = this.o(var2);
      this.dTY = var3;
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("Chest", this.dVp);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVp = var1.eR("Chest");
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      this.a((cr)var1, var2, var3, 1, 1);
   }

   public static cg n(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, -1, 0, 5, 5, 7, var5);
      return e(var7) && y.a(var0, var7) == null ? new cg(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 0, 0, 4, 4, 6, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 1, 1, 0);
         this.a(var1, var2, var3, cw.dVK, 1, 1, 6);
         this.a(var1, var3, 3, 1, 2, 3, 1, 4, Blocks.cQx.yz(), Blocks.cQx.yz(), false);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfD.yP()), 3, 1, 1, var3);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfD.yP()), 3, 1, 5, var3);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfD.yP()), 3, 2, 2, var3);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfD.yP()), 3, 2, 4, var3);

         for (int var4 = 2; var4 <= 4; var4++) {
            this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfD.yP()), 2, 1, var4, var3);
         }

         if (!this.dVp && var3.k(new net.minecraft.util.b(this.bp(3, 3), this.iH(2), this.bq(3, 3)))) {
            this.dVp = true;
            this.a(var1, var3, var2, 3, 2, 3, net.minecraft.util.dg.a(dVo, Items.cVx.f(var2)), 2 + var2.nextInt(2));
         }

         return true;
      }
   }
}
