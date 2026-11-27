package net.minecraft.block.state;

import com.google.common.base.Predicate;
import net.minecraft.tileentity.d;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockWorldState {
   private final World bjb;
   private final b bjc;
   private final boolean bjd;
   private IBlockState bcF;
   private d bje;
   private boolean bjf;

   public BlockWorldState(World var1, b var2, boolean var3) {
      this.bjb = var1;
      this.bjc = var2;
      this.bjd = var3;
   }

   public IBlockState zG() {
      if (this.bcF == null && (this.bjd || this.bjb.aJ(this.bjc))) {
         this.bcF = this.bjb.L(this.bjc);
      }

      return this.bcF;
   }

   public d AM() {
      if (this.bje == null && !this.bjf) {
         this.bje = this.bjb.K(this.bjc);
         this.bjf = true;
      }

      return this.bje;
   }

   public b AN() {
      return this.bjc;
   }

   public static Predicate<BlockWorldState> a(Predicate<IBlockState> var0) {
      return var1 -> var1 != null && var0.apply(var1.zG());
   }
}
