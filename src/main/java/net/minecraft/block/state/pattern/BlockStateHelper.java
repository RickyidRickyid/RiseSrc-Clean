package net.minecraft.block.state.pattern;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;

public class BlockStateHelper implements Predicate<IBlockState> {
   private final BlockState bju;
   private final Map<IProperty, Predicate> bjv = Maps.newHashMap();

   private BlockStateHelper(BlockState var1) {
      this.bju = var1;
   }

   public static BlockStateHelper y(Block var0) {
      return new BlockStateHelper(var0.yy());
   }

   public boolean o(IBlockState var1) {
      if (var1 != null && var1.dg().equals(this.bju.dg())) {
         for (Entry var3 : this.bjv.entrySet()) {
            Comparable var4 = var1.b((IProperty<Comparable>)var3.getKey());
            if (!((Predicate)var3.getValue()).apply(var4)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public <V extends Comparable<V>> BlockStateHelper a(IProperty<V> var1, Predicate<? extends V> var2) {
      if (!this.bju.AF().contains(var1)) {
         throw new IllegalArgumentException(this.bju + " cannot support property " + var1);
      } else {
         this.bjv.put(var1, var2);
         return this;
      }
   }
}
