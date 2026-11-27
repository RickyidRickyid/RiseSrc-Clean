package net.minecraft.block.state;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableTable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.ResourceLocation;

public abstract class BlockStateBase implements IBlockState {
   private static final Joiner biW = Joiner.on(',');
   private static final Function<Entry<IProperty, Comparable>, String> biX = var0 -> {
      if (var0 == null) {
         return "<NULL>";
      } else {
         IProperty var1 = (IProperty)var0.getKey();
         return var1.getName() + "=" + var1.a((Comparable)var0.getValue());
      }
   };
   private int biY = -1;
   private int biZ = -1;
   private int aXg = -1;
   private ResourceLocation bja = null;

   public int AI() {
      if (this.biY < 0) {
         this.biY = Block.i(this.dg());
      }

      return this.biY;
   }

   public int AJ() {
      if (this.biZ < 0) {
         this.biZ = Block.a(this);
      }

      return this.biZ;
   }

   public int yP() {
      if (this.aXg < 0) {
         this.aXg = this.dg().c(this);
      }

      return this.aXg;
   }

   public ResourceLocation AK() {
      if (this.bja == null) {
         this.bja = Block.aVt.y(this.dg());
      }

      return this.bja;
   }

   public ImmutableTable<IProperty<?>, Comparable<?>, IBlockState> AL() {
      return null;
   }

   @Override
   public <T extends Comparable<T>> IBlockState c(IProperty<T> var1) {
      return this.a(var1, a(var1.Ax(), this.b(var1)));
   }

   protected static <T> T a(Collection<T> var0, T var1) {
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         if (var2.next().equals(var1)) {
            if (var2.hasNext()) {
               return (T)var2.next();
            }

            return (T)var0.iterator().next();
         }
      }

      return (T)var2.next();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(Block.aVt.y(this.dg()));
      if (!this.AH().isEmpty()) {
         var1.append("[");
         biW.appendTo(var1, this.AH().entrySet().stream().map(biX::apply).collect(Collectors.toList()));
         var1.append("]");
      }

      return var1.toString();
   }
}
