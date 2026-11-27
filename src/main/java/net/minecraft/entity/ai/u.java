package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class u extends ad {
   private final net.minecraft.entity.passive.z cBt;
   private boolean cBu;
   private boolean cBv;
   private int cBw;

   public u(net.minecraft.entity.passive.z var1, double var2) {
      super(var1, var2, 16);
      this.cBt = var1;
   }

   @Override
   public boolean Xo() {
      if (this.cBY <= 0) {
         if (!this.cBt.bes.SU().gy("mobGriefing")) {
            return false;
         }

         this.cBw = -1;
         this.cBu = this.cBt.acm();
         this.cBv = this.cBt.acl();
      }

      return super.Xo();
   }

   @Override
   public boolean Xp() {
      return this.cBw >= 0 && super.Xp();
   }

   @Override
   public void Xs() {
      super.Xs();
   }

   @Override
   public void Xq() {
      super.Xq();
   }

   @Override
   public void Xr() {
      super.Xr();
      this.cBt.VD().d((double)this.cCa.xf() + 0.5, (double)(this.cCa.xg() + 1), (double)this.cCa.xj() + 0.5, 10.0F, (float)this.cBt.VS());
      if (this.XF()) {
         World var1 = this.cBt.bes;
         net.minecraft.util.b var2 = this.cCa.arJ();
         IBlockState var3 = var1.L(var2);
         Block var4 = var3.dg();
         if (this.cBw == 0 && var4 instanceof BlockCrops && var3.b(BlockCrops.aWW) == 7) {
            var1.c(var2, true);
         } else if (this.cBw == 1 && var4 == Blocks.cOs) {
            net.minecraft.inventory.ad var5 = this.cBt.aci();

            for (int var6 = 0; var6 < var5.Zu(); var6++) {
               ItemStack var7 = var5.fi(var6);
               boolean var8 = false;
               if (var7 != null) {
                  if (var7.bP() == Items.cTh) {
                     var1.a(var2, Blocks.cPB.yz(), 3);
                     var8 = true;
                  } else if (var7.bP() == Items.cVm) {
                     var1.a(var2, Blocks.cRu.yz(), 3);
                     var8 = true;
                  } else if (var7.bP() == Items.cVl) {
                     var1.a(var2, Blocks.cRt.yz(), 3);
                     var8 = true;
                  }
               }

               if (var8) {
                  var7.dap--;
                  if (var7.dap <= 0) {
                     var5.g(var6, null);
                  }
                  break;
               }
            }
         }

         this.cBw = -1;
         this.cBY = 10;
      }
   }

   @Override
   protected boolean ab(World var1, net.minecraft.util.b var2) {
      Block var3 = var1.L(var2).dg();
      if (var3 == Blocks.cPC) {
         var2 = var2.arJ();
         IBlockState var4 = var1.L(var2);
         var3 = var4.dg();
         if (var3 instanceof BlockCrops && var4.b(BlockCrops.aWW) == 7 && this.cBv && (this.cBw == 0 || this.cBw < 0)) {
            this.cBw = 0;
            return true;
         }

         if (var3 == Blocks.cOs && this.cBu && (this.cBw == 1 || this.cBw < 0)) {
            this.cBw = 1;
            return true;
         }
      }

      return false;
   }
}
