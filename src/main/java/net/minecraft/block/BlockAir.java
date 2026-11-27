package net.minecraft.block;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockAir extends Block {
   private static final Map aWo = new IdentityHashMap();

   protected BlockAir() {
      super(Material.bhM);
   }

   @Override
   public int xT() {
      return -1;
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean a(IBlockState var1, boolean var2) {
      return false;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
   }

   @Override
   public boolean a(World var1, b var2) {
      return true;
   }

   public static void d(Block var0, int var1) {
      if (!aWo.containsKey(var0)) {
         aWo.put(var0, var0.aVK);
      }

      var0.aVK = var1;
   }

   public static void k(Block var0) {
      if (aWo.containsKey(var0)) {
         int var1 = (Integer)aWo.get(var0);
         d(var0, var1);
      }
   }
}
