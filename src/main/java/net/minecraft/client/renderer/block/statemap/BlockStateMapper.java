package net.minecraft.client.renderer.block.statemap;

import com.google.common.base.Objects;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class BlockStateMapper {
   private final Map<Block, IStateMapper> bVF = Maps.newIdentityHashMap();
   private final Set<Block> bVG = Sets.newIdentityHashSet();

   public void b(Block var1, IStateMapper var2) {
      this.bVF.put(var1, var2);
   }

   public void a(Block... var1) {
      Collections.addAll(this.bVG, var1);
   }

   public Map<IBlockState, ModelResourceLocation> Nn() {
      IdentityHashMap var1 = Maps.newIdentityHashMap();

      for (Block var3 : Block.aVt) {
         if (!this.bVG.contains(var3)) {
            var1.putAll(((IStateMapper)Objects.firstNonNull(this.bVF.get(var3), new DefaultStateMapper())).B(var3));
         }
      }

      return var1;
   }
}
