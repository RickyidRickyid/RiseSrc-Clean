package net.minecraft.entity.passive;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.as;
import net.minecraft.world.World;

public class i extends e {
   public i(World var1) {
      super(var1);
      this.p(0.9F, 1.3F);
      this.cIS = Blocks.cQO;
   }

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (var2 != null && var2.bP() == Items.cST && this.Vj() >= 0) {
         if (var2.dap == 1) {
            var1.cLn.g(var1.cLn.cMU, new ItemStack(Items.cSU));
            return true;
         }

         if (var1.cLn.ah(new ItemStack(Items.cSU)) && !var1.cLJ.cNc) {
            var1.cLn.ar(var1.cLn.cMU, 1);
            return true;
         }
      }

      if (var2 != null && var2.bP() == Items.cUy && this.Vj() >= 0) {
         this.Uf();
         this.bes.a(as.dAn, this.gW, this.gX + (double)(this.height / 2.0F), this.gY, 0.0, 0.0, 0.0);
         if (!this.bes.dGM) {
            e var3 = new e(this.bes);
            var3.b(this.gW, this.gX, this.gY, this.pn, this.po);
            var3.aY(this.getHealth());
            var3.cxY = this.cxY;
            if (this.yI()) {
               var3.ef(this.UZ());
            }

            this.bes.H(var3);

            for (int var4 = 0; var4 < 5; var4++) {
               this.bes.H(new net.minecraft.entity.item.i(this.bes, this.gW, this.gX + (double)this.height, this.gY, new ItemStack(Blocks.cPi)));
            }

            var2.b(1, var1);
            this.a("mob.sheep.shear", 1.0F, 1.0F);
         }

         return true;
      } else {
         return super.q(var1);
      }
   }

   public i d(net.minecraft.entity.h var1) {
      return new i(this.bes);
   }
}
