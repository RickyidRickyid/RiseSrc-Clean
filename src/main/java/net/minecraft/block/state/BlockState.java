package net.minecraft.block.state;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.bs;
import net.minecraft.util.h;

public class BlockState {
   private static final Joiner biO = Joiner.on(", ");
   private static final Function<IProperty, String> biP = var0 -> var0 == null ? "<NULL>" : var0.getName();
   private final Block biQ;
   private final ImmutableList<IProperty> biR;
   private final ImmutableList<IBlockState> biS;

   public BlockState(Block var1, IProperty... var2) {
      this.biQ = var1;
      Arrays.sort(var2, Comparator.comparing(IProperty::getName));
      this.biR = ImmutableList.copyOf(var2);
      LinkedHashMap var3 = Maps.newLinkedHashMap();
      ArrayList var4 = Lists.newArrayList();

      for (List var6 : h.a(this.AD())) {
         Map var7 = bs.a(this.biR, var6);
         BlockState$StateImplementation var8 = new BlockState$StateImplementation(var1, ImmutableMap.copyOf(var7));
         var3.put(var7, var8);
         var4.add(var8);
      }

      for (BlockState$StateImplementation var10 : var4) {
         var10.d(var3);
      }

      this.biS = ImmutableList.copyOf(var4);
   }

   public ImmutableList<IBlockState> AC() {
      return this.biS;
   }

   private List<Iterable<Comparable>> AD() {
      ArrayList var1 = Lists.newArrayList();

      for (int var2 = 0; var2 < this.biR.size(); var2++) {
         var1.add(((IProperty)this.biR.get(var2)).Ax());
      }

      return var1;
   }

   public IBlockState AE() {
      return (IBlockState)this.biS.get(0);
   }

   public Block dg() {
      return this.biQ;
   }

   public Collection<IProperty> AF() {
      return this.biR;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this)
         .add("block", Block.aVt.y(this.biQ))
         .add("properties", this.biR.stream().map(biP::apply).collect(Collectors.toList()))
         .toString();
   }
}
