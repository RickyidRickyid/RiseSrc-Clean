package net.minecraft.entity.ai;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class bi extends net.minecraft.entity.item.k {
   private final net.minecraft.tileentity.b cDK = new bj(this);

   public bi(World var1) {
      super(var1);
   }

   public bi(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   public net.minecraft.entity.item.m WY() {
      return net.minecraft.entity.item.m.cGc;
   }

   @Override
   public IBlockState WZ() {
      return Blocks.cPu.yz();
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cDK.a(var1);
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      this.cDK.b(var1);
   }

   @Override
   public void a(byte var1) {
      this.cDK.hk(var1);
   }

   @Override
   public void DY() {
      super.DY();
      this.cDK.aqu();
   }

   public net.minecraft.tileentity.b XU() {
      return this.cDK;
   }
}
