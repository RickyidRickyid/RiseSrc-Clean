package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class cd extends bg {
   private final Block dag;
   private final Block dah;

   public cd(int var1, float var2, Block var3, Block var4) {
      super(var1, var2, false);
      this.dag = var3;
      this.dah = var4;
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var5 != net.minecraft.util.ao.dzH) {
         return false;
      } else if (!var2.a(var4.x(var5), var5, var1)) {
         return false;
      } else if (var3.L(var4).dg() == this.dah && var3.aG(var4.arJ())) {
         var3.d(var4.arJ(), this.dag.yz());
         var1.dap--;
         return true;
      } else {
         return false;
      }
   }
}
