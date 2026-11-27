package net.optifine.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.init.Blocks;

public class c {
   private final List<BakedQuad> eoH = new ArrayList<>();
   private final List<IBlockState> eoI = new ArrayList<>();
   private final List<BakedQuad> eoJ = Arrays.asList();

   public void a(BakedQuad var1, IBlockState var2) {
      if (var1 != null) {
         this.eoH.add(var1);
         this.eoI.add(var2);
      }
   }

   public int size() {
      return this.eoH.size();
   }

   public BakedQuad jz(int var1) {
      return this.eoH.get(var1);
   }

   public IBlockState is(int var1) {
      return var1 >= 0 && var1 < this.eoI.size() ? this.eoI.get(var1) : Blocks.cOs.yz();
   }

   public List<BakedQuad> c(BakedQuad var1) {
      this.eoJ.set(0, var1);
      return this.eoJ;
   }

   public void clear() {
      this.eoH.clear();
      this.eoI.clear();
   }
}
