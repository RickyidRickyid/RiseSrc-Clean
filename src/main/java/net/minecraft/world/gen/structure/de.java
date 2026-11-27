package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class de extends dm {
   private static final List<net.minecraft.util.dg> dVU = Lists.newArrayList(
      new net.minecraft.util.dg[]{
         new net.minecraft.util.dg(Items.cSC, 0, 1, 3, 3),
         new net.minecraft.util.dg(Items.cSD, 0, 1, 5, 10),
         new net.minecraft.util.dg(Items.cSE, 0, 1, 3, 5),
         new net.minecraft.util.dg(Items.cTj, 0, 1, 3, 15),
         new net.minecraft.util.dg(Items.cSy, 0, 1, 3, 15),
         new net.minecraft.util.dg(Items.cSv, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cSF, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTt, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTs, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTu, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTv, 0, 1, 1, 5),
         new net.minecraft.util.dg(Item.I(Blocks.cPr), 0, 3, 7, 5),
         new net.minecraft.util.dg(Item.I(Blocks.cOy), 0, 3, 7, 5),
         new net.minecraft.util.dg(Items.cTU, 0, 1, 1, 3),
         new net.minecraft.util.dg(Items.cVE, 0, 1, 1, 1),
         new net.minecraft.util.dg(Items.cVF, 0, 1, 1, 1),
         new net.minecraft.util.dg(Items.cVG, 0, 1, 1, 1)
      }
   );
   private boolean dVp;

   public de() {
   }

   public de(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
   }

   public static de i(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      w var8 = w.a(var3, var4, var5, 0, 0, 0, 10, 6, 7, var6);
      return f(var8) && y.a(var1, var8) == null ? new de(var0, var7, var2, var8, var6) : null;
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
   public boolean a(World var1, Random var2, w var3) {
      if (this.dWh < 0) {
         this.dWh = this.b(var1, var3);
         if (this.dWh < 0) {
            return true;
         }

         this.dTY.ad(0, this.dWh - this.dTY.dTV + 6 - 1, 0);
      }

      this.a(var1, var3, 0, 1, 0, 9, 4, 6, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 0, 0, 9, 0, 6, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 4, 0, 9, 4, 6, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 5, 0, 9, 5, 6, Blocks.cPm.yz(), Blocks.cPm.yz(), false);
      this.a(var1, var3, 1, 5, 1, 8, 5, 5, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 1, 1, 0, 2, 3, 0, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 1, 0, 0, 4, 0, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 3, 1, 0, 3, 4, 0, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 0, 1, 6, 0, 4, 6, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, Blocks.cOx.yz(), 3, 3, 1, var3);
      this.a(var1, var3, 3, 1, 2, 3, 3, 2, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 4, 1, 3, 5, 3, 3, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 1, 1, 0, 3, 5, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 1, 6, 5, 3, 6, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 5, 1, 0, 5, 3, 0, Blocks.cQg.yz(), Blocks.cQg.yz(), false);
      this.a(var1, var3, 9, 1, 0, 9, 3, 0, Blocks.cQg.yz(), Blocks.cQg.yz(), false);
      this.a(var1, var3, 6, 1, 4, 9, 4, 6, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, Blocks.cOC.yz(), 7, 1, 5, var3);
      this.a(var1, Blocks.cOC.yz(), 8, 1, 5, var3);
      this.a(var1, Blocks.cQA.yz(), 9, 2, 5, var3);
      this.a(var1, Blocks.cQA.yz(), 9, 2, 4, var3);
      this.a(var1, var3, 7, 2, 4, 8, 2, 5, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, Blocks.cOw.yz(), 6, 1, 3, var3);
      this.a(var1, Blocks.cPD.yz(), 6, 2, 3, var3);
      this.a(var1, Blocks.cPD.yz(), 6, 3, 3, var3);
      this.a(var1, Blocks.cPl.yz(), 8, 1, 1, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 4, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 2, 6, var3);
      this.a(var1, Blocks.cQB.yz(), 4, 2, 6, var3);
      this.a(var1, Blocks.cQg.yz(), 2, 1, 4, var3);
      this.a(var1, Blocks.cPT.yz(), 2, 2, 4, var3);
      this.a(var1, Blocks.cOx.yz(), 1, 1, 5, var3);
      this.a(var1, Blocks.cPv.aM(this.g(Blocks.cPv, 3)), 2, 1, 5, var3);
      this.a(var1, Blocks.cPv.aM(this.g(Blocks.cPv, 1)), 1, 1, 4, var3);
      if (!this.dVp && var3.k(new net.minecraft.util.b(this.bp(5, 5), this.iH(1), this.bq(5, 5)))) {
         this.dVp = true;
         this.a(var1, var3, var2, 5, 1, 5, dVU, 3 + var2.nextInt(6));
      }

      for (int var4 = 6; var4 <= 8; var4++) {
         if (this.a(var1, var4, 0, -1, var3).dg().xO() == Material.bhM && this.a(var1, var4, -1, -1, var3).dg().xO() != Material.bhM) {
            this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), var4, 0, -1, var3);
         }
      }

      for (int var6 = 0; var6 < 7; var6++) {
         for (int var5 = 0; var5 < 10; var5++) {
            this.b(var1, var5, 6, var6, var3);
            this.b(var1, Blocks.cOw.yz(), var5, -1, var6, var3);
         }
      }

      this.a(var1, var3, 7, 1, 1, 1);
      return true;
   }

   @Override
   protected int bs(int var1, int var2) {
      return 3;
   }
}
