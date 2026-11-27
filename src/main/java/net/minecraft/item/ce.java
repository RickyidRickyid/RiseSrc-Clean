package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ce extends Item {
   private final Block dai;
   private final Block daj;

   public ce(Block var1, Block var2) {
      this.dai = var1;
      this.daj = var2;
      this.d(net.minecraft.creativetab.a.ctf);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var5 != net.minecraft.util.ao.dzH) {
         return false;
      } else if (!var2.a(var4.x(var5), var5, var1)) {
         return false;
      } else if (var3.L(var4).dg() == this.daj && var3.aG(var4.arJ())) {
         var3.d(var4.arJ(), this.dai.yz());
         var1.dap--;
         return true;
      } else {
         return false;
      }
   }
}
