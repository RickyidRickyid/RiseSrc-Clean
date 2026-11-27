package net.minecraft.block;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.g;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.y;
import net.minecraft.util.b;
import net.minecraft.util.ba;
import net.minecraft.util.t;
import net.minecraft.world.World;
import net.minecraft.world.m;

public class BlockWorkbench$InterfaceCraftingTable implements m {
   private final World bgX;
   private final b bgY;

   public BlockWorkbench$InterfaceCraftingTable(World var1, b var2) {
      this.bgX = var1;
      this.bgY = var2;
   }

   @Override
   public String yH() {
      return null;
   }

   @Override
   public boolean yI() {
      return false;
   }

   @Override
   public ba yJ() {
      return new t(Blocks.cPA.yo() + ".name");
   }

   @Override
   public net.minecraft.inventory.b a(g var1, EntityPlayer var2) {
      return new y(var1, this.bgX, this.bgY);
   }

   @Override
   public String yK() {
      return "minecraft:crafting_table";
   }
}
