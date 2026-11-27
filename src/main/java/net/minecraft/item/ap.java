package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockDoor$EnumDoorHalf;
import net.minecraft.block.BlockDoor$EnumHingePosition;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ap extends Item {
   private final Block cZr;

   public ap(Block var1) {
      this.cZr = var1;
      this.d(net.minecraft.creativetab.a.csX);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var5 != net.minecraft.util.ao.dzH) {
         return false;
      } else {
         IBlockState var9 = var3.L(var4);
         Block var10 = var9.dg();
         if (!var10.a(var3, var4)) {
            var4 = var4.x(var5);
         }

         if (!var2.a(var4, var5, var1)) {
            return false;
         } else if (!this.cZr.d(var3, var4)) {
            return false;
         } else {
            a(var3, var4, net.minecraft.util.ao.aF((double)var2.pn), this.cZr);
            var1.dap--;
            return true;
         }
      }
   }

   public static void a(World var0, net.minecraft.util.b var1, net.minecraft.util.ao var2, Block var3) {
      net.minecraft.util.b var4 = var1.x(var2.atp());
      net.minecraft.util.b var5 = var1.x(var2.ats());
      int var6 = (var0.L(var5).dg().xQ() ? 1 : 0) + (var0.L(var5.arJ()).dg().xQ() ? 1 : 0);
      int var7 = (var0.L(var4).dg().xQ() ? 1 : 0) + (var0.L(var4.arJ()).dg().xQ() ? 1 : 0);
      boolean var8 = var0.L(var5).dg() == var3 || var0.L(var5.arJ()).dg() == var3;
      boolean var9 = var0.L(var4).dg() == var3 || var0.L(var4.arJ()).dg() == var3;
      boolean var10 = var8 && !var9 || var7 > var6;
      net.minecraft.util.b var11 = var1.arJ();
      IBlockState var12 = var3.yz().a(BlockDoor.aXo, var2).a(BlockDoor.aXq, var10 ? BlockDoor$EnumHingePosition.aXx : BlockDoor$EnumHingePosition.aXw);
      var0.a(var1, var12.a(BlockDoor.aXs, BlockDoor$EnumDoorHalf.aXu), 2);
      var0.a(var11, var12.a(BlockDoor.aXs, BlockDoor$EnumDoorHalf.aXt), 2);
      var0.c(var1, var3);
      var0.c(var11, var3);
   }
}
