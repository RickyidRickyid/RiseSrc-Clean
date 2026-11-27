package net.minecraft.client.renderer.block.statemap;

import com.google.common.collect.Maps;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class StateMap extends StateMapperBase {
   private final IProperty<?> bVH;
   private final String bVI;
   private final List<IProperty<?>> bVJ;

   StateMap(IProperty<?> var1, String var2, List<IProperty<?>> var3) {
      this.bVH = var1;
      this.bVI = var2;
      this.bVJ = var3;
   }

   @Override
   protected ModelResourceLocation C(IBlockState var1) {
      LinkedHashMap var2 = Maps.newLinkedHashMap(var1.AH());
      String var3;
      if (this.bVH == null) {
         var3 = Block.aVt.y(var1.dg()).toString();
      } else {
         var3 = ((IProperty<Object>)this.bVH).a((Comparable)var2.remove(this.bVH));
      }

      if (this.bVI != null) {
         var3 = var3 + this.bVI;
      }

      for (IProperty var5 : this.bVJ) {
         var2.remove(var5);
      }

      return new ModelResourceLocation(var3, this.g(var2));
   }
}
