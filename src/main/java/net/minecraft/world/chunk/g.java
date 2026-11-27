package net.minecraft.world.chunk;

import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class g extends a {
   public g(World var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public boolean aV(int var1, int var2) {
      return var1 == this.dMa && var2 == this.dMb;
   }

   @Override
   public int aW(int var1, int var2) {
      return 0;
   }

   @Override
   public void ayj() {
   }

   @Override
   public void ayk() {
   }

   @Override
   public Block bp(net.minecraft.util.b var1) {
      return Blocks.cOs;
   }

   @Override
   public int bo(net.minecraft.util.b var1) {
      return 255;
   }

   @Override
   public int bq(net.minecraft.util.b var1) {
      return 0;
   }

   @Override
   public int b(net.minecraft.world.g var1, net.minecraft.util.b var2) {
      return var1.dFr;
   }

   @Override
   public void a(net.minecraft.world.g var1, net.minecraft.util.b var2, int var3) {
   }

   @Override
   public int g(net.minecraft.util.b var1, int var2) {
      return 0;
   }

   @Override
   public void aF(Entity var1) {
   }

   @Override
   public void I(Entity var1) {
   }

   @Override
   public void e(Entity var1, int var2) {
   }

   @Override
   public boolean aM(net.minecraft.util.b var1) {
      return false;
   }

   @Override
   public net.minecraft.tileentity.d a(net.minecraft.util.b var1, e var2) {
      return null;
   }

   @Override
   public void a(net.minecraft.tileentity.d var1) {
   }

   @Override
   public void c(net.minecraft.util.b var1, net.minecraft.tileentity.d var2) {
   }

   @Override
   public void aU(net.minecraft.util.b var1) {
   }

   @Override
   public void UD() {
   }

   @Override
   public void ayl() {
   }

   @Override
   public void aym() {
   }

   @Override
   public void a(Entity var1, AxisAlignedBB var2, List<Entity> var3, Predicate<? super Entity> var4) {
   }

   @Override
   public <T extends Entity> void a(Class<? extends T> var1, AxisAlignedBB var2, List<T> var3, Predicate<? super T> var4) {
   }

   @Override
   public boolean cy(boolean var1) {
      return false;
   }

   @Override
   public Random L(long var1) {
      return new Random(
         this.df().awp()
               + (long)(this.dMa * this.dMa * 4987142)
               + (long)(this.dMa * 5947611)
               + (long)(this.dMb * this.dMb) * 4392871L
               + (long)(this.dMb * 389711)
            ^ var1
      );
   }

   @Override
   public boolean isEmpty() {
      return true;
   }

   @Override
   public boolean aY(int var1, int var2) {
      return true;
   }
}
