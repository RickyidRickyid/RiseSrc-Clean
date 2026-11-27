package net.minecraft.block.state;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Maps;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;

class BlockState$StateImplementation extends BlockStateBase {
   private final Block biT;
   private final ImmutableMap<IProperty, Comparable> biU;
   private ImmutableTable<IProperty, Comparable, IBlockState> biV;

   BlockState$StateImplementation(Block var1, ImmutableMap<IProperty, Comparable> var2) {
      this.biT = var1;
      this.biU = var2;
   }

   @Override
   public Collection<IProperty> AG() {
      return Collections.unmodifiableCollection(this.biU.keySet());
   }

   @Override
   public <T extends Comparable<T>> T b(IProperty<T> var1) {
      if (!this.biU.containsKey(var1)) {
         throw new IllegalArgumentException("Cannot get property " + var1 + " as it does not exist in " + this.biT.yy());
      } else {
         return (T)var1.Ay().cast(this.biU.get(var1));
      }
   }

   @Override
   public <T extends Comparable<T>, V extends T> IBlockState a(IProperty<T> var1, V var2) {
      if (!this.biU.containsKey(var1)) {
         throw new IllegalArgumentException("Cannot set property " + var1 + " as it does not exist in " + this.biT.yy());
      } else if (!var1.Ax().contains(var2)) {
         throw new IllegalArgumentException(
            "Cannot set property " + var1 + " to " + var2 + " on block " + Block.aVt.y(this.biT) + ", it is not an allowed value"
         );
      } else {
         return (IBlockState)(this.biU.get(var1) == var2 ? this : (IBlockState)this.biV.get(var1, var2));
      }
   }

   @Override
   public ImmutableMap<IProperty, Comparable> AH() {
      return this.biU;
   }

   @Override
   public Block dg() {
      return this.biT;
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1;
   }

   @Override
   public int hashCode() {
      return this.biU.hashCode();
   }

   public void d(Map<Map<IProperty, Comparable>, BlockState$StateImplementation> var1) {
      if (this.biV != null) {
         throw new IllegalStateException();
      } else {
         HashBasedTable var2 = HashBasedTable.create();
         UnmodifiableIterator var3 = this.biU.keySet().iterator();

         while (var3.hasNext()) {
            IProperty var4 = (IProperty)var3.next();

            for (Object var6 : var4.Ax()) {
               if (var6 != this.biU.get(var4)) {
                  var2.put(var4, (Comparable)var6, (IBlockState)var1.get(this.b(var4, (Comparable)var6)));
               }
            }
         }

         this.biV = ImmutableTable.copyOf(var2);
      }
   }

   private Map<IProperty, Comparable> b(IProperty var1, Comparable var2) {
      HashMap var3 = Maps.newHashMap(this.biU);
      var3.put(var1, var2);
      return var3;
   }
}
