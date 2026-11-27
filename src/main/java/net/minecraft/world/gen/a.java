package net.minecraft.world.gen;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.aa;
import net.minecraft.init.Blocks;
import net.minecraft.util.be;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class a implements net.minecraft.world.chunk.h {
   private static final List<IBlockState> dNv = Lists.newArrayList();
   private static final int dNw;
   private static final int dNx;
   private final World dNy;

   public a(World var1) {
      this.dNy = var1;
   }

   @Override
   public net.minecraft.world.chunk.a J(int var1, int var2) {
      net.minecraft.world.chunk.f var3 = new net.minecraft.world.chunk.f();

      for (int var4 = 0; var4 < 16; var4++) {
         for (int var5 = 0; var5 < 16; var5++) {
            int var6 = var1 * 16 + var4;
            int var7 = var2 * 16 + var5;
            var3.a(var4, 60, var5, Blocks.cRN.yz());
            IBlockState var8 = bg(var6, var7);
            if (var8 != null) {
               var3.a(var4, 70, var5, var8);
            }
         }
      }

      net.minecraft.world.chunk.a var9 = new net.minecraft.world.chunk.a(this.dNy, var3, var1, var2);
      var9.ayk();
      net.minecraft.world.biome.j[] var10 = this.dNy.awb().b(null, var1 * 16, var2 * 16, 16, 16);
      byte[] var11 = var9.ayp();

      for (int var12 = 0; var12 < var11.length; var12++) {
         var11[var12] = (byte)var10[var12].dKE;
      }

      var9.ayk();
      return var9;
   }

   public static IBlockState bg(int var0, int var1) {
      IBlockState var2 = null;
      if (var0 > 0 && var1 > 0 && var0 % 2 != 0 && var1 % 2 != 0) {
         var0 /= 2;
         var1 /= 2;
         if (var0 <= dNw && var1 <= dNx) {
            int var3 = bt.hN(var0 * dNw + var1);
            if (var3 < dNv.size()) {
               var2 = dNv.get(var3);
            }
         }
      }

      return var2;
   }

   @Override
   public boolean G(int var1, int var2) {
      return true;
   }

   @Override
   public void a(net.minecraft.world.chunk.h var1, int var2, int var3) {
   }

   @Override
   public boolean a(net.minecraft.world.chunk.h var1, net.minecraft.world.chunk.a var2, int var3, int var4) {
      return false;
   }

   @Override
   public boolean a(boolean var1, be var2) {
      return true;
   }

   @Override
   public void HV() {
   }

   @Override
   public boolean HW() {
      return false;
   }

   @Override
   public boolean HX() {
      return true;
   }

   @Override
   public String HY() {
      return "DebugLevelSource";
   }

   @Override
   public List<net.minecraft.world.biome.m> a(aa var1, net.minecraft.util.b var2) {
      net.minecraft.world.biome.j var3 = this.dNy.aF(var2);
      return var3.a(var1);
   }

   @Override
   public net.minecraft.util.b a(World var1, String var2, net.minecraft.util.b var3) {
      return null;
   }

   @Override
   public int HZ() {
      return 0;
   }

   @Override
   public void a(net.minecraft.world.chunk.a var1, int var2, int var3) {
   }

   @Override
   public net.minecraft.world.chunk.a H(net.minecraft.util.b var1) {
      return this.J(var1.xf() >> 4, var1.xj() >> 4);
   }

   static {
      for (Block var1 : Block.aVt) {
         dNv.addAll(var1.yy().AC());
      }

      dNw = bt.bM(bt.bK((float)dNv.size()));
      dNx = bt.bM((float)dNv.size() / (float)dNw);
   }
}
