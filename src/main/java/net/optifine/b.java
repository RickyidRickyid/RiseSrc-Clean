package net.optifine;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockLever$EnumOrientation;
import net.minecraft.block.BlockMushroom;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockRedstoneTorch;
import net.minecraft.block.BlockReed;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockWall;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;

public class b {
   private static IBakedModel dYp = null;

   public static void jR() {
      dYp = net.minecraft.src.a.BL().Cq().JK().B(Blocks.cPZ.yz());
   }

   public static IBakedModel aAM() {
      return dYp;
   }

   public static IBlockState aAN() {
      return Blocks.cPZ.yz();
   }

   public static boolean a(net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2) {
      Block var3 = var1.dg();
      return a(var3, var1) && z(var0, var2);
   }

   private static boolean z(net.minecraft.world.l var0, net.minecraft.util.b var1) {
      Block var2 = Blocks.cPZ;
      return (var0.L(var1.arL()).dg() == var2 || var0.L(var1.arM()).dg() == var2 || var0.L(var1.arN()).dg() == var2 || var0.L(var1.arO()).dg() == var2)
         && var0.L(var1.arK()).dg().xX();
   }

   private static boolean a(Block var0, IBlockState var1) {
      if (var0.xS()) {
         return false;
      } else if (var0.xX()) {
         return false;
      } else if (var0 instanceof BlockSnow) {
         return false;
      } else if (var0 instanceof BlockDoublePlant
         || var0 instanceof BlockFlower
         || var0 instanceof BlockMushroom
         || var0 instanceof BlockSapling
         || var0 instanceof BlockTallGrass) {
         return true;
      } else if (!(var0 instanceof BlockFence)
         && !(var0 instanceof BlockFenceGate)
         && !(var0 instanceof BlockFlowerPot)
         && !(var0 instanceof BlockPane)
         && !(var0 instanceof BlockReed)
         && !(var0 instanceof BlockWall)) {
         if (var0 instanceof BlockRedstoneTorch && var1.b(BlockTorch.bgd) == net.minecraft.util.ao.dzH) {
            return true;
         } else if (!(var0 instanceof BlockLever)) {
            return false;
         } else {
            Comparable var2 = var1.b(BlockLever.bac);
            return var2 == BlockLever$EnumOrientation.bam || var2 == BlockLever$EnumOrientation.bal;
         }
      } else {
         return true;
      }
   }
}
