package net.minecraft.network.play.server;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class an implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.util.b dgO;
   private IBlockState cri;

   public an() {
   }

   public an(World var1, net.minecraft.util.b var2) {
      this.dgO = var2;
      this.cri = var1.L(var2);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dgO = var1.agg();
      this.cri = Block.aVu.hS(var1.agi());
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.ak(this.dgO);
      var1.gr(Block.aVu.x(this.cri));
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public IBlockState zG() {
      return this.cri;
   }

   public net.minecraft.util.b ahW() {
      return this.dgO;
   }
}
