package net.minecraft.block;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.g;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.v;
import net.minecraft.util.b;
import net.minecraft.util.ba;
import net.minecraft.util.t;
import net.minecraft.world.World;
import net.minecraft.world.m;

public class BlockAnvil$Anvil implements m {
   private final World aWr;
   private final b aWs;

   public BlockAnvil$Anvil(World var1, b var2) {
      this.aWr = var1;
      this.aWs = var2;
   }

   @Override
   public String yH() {
      return "anvil";
   }

   @Override
   public boolean yI() {
      return false;
   }

   @Override
   public ba yJ() {
      return new t(Blocks.cRx.yo() + ".name");
   }

   @Override
   public net.minecraft.inventory.b a(g var1, EntityPlayer var2) {
      return new v(var1, this.aWr, this.aWs, var2);
   }

   @Override
   public String yK() {
      return "minecraft:anvil";
   }
}
