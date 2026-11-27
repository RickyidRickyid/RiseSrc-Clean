package net.minecraft.entity.item;

import net.minecraft.block.BlockChest;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.ad;
import net.minecraft.util.ao;
import net.minecraft.world.World;

public class n extends o {
   public n(World var1) {
      super(var1);
   }

   public n(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   public void c(ad var1) {
      super.c(var1);
      if (this.bes.SU().gy("doEntityDrops")) {
         this.a(Item.I(Blocks.cPw), 1, 0.0F);
      }
   }

   @Override
   public int Zu() {
      return 27;
   }

   @Override
   public m WY() {
      return m.cFZ;
   }

   @Override
   public IBlockState WZ() {
      return Blocks.cPw.yz().a(BlockChest.aWQ, net.minecraft.util.ao.dzI);
   }

   @Override
   public int Zq() {
      return 8;
   }

   @Override
   public String yK() {
      return "minecraft:chest";
   }

   @Override
   public net.minecraft.inventory.b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new net.minecraft.inventory.h(var1, this, var2);
   }
}
