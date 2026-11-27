package net.minecraft.block.state.pattern;

import com.google.common.base.Predicate;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.util.Vec3i;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockPattern {
   private final Predicate<BlockWorldState>[][][] bjh;
   private final int bji;
   private final int bjj;
   private final int bjk;

   public BlockPattern(Predicate<BlockWorldState>[][][] var1) {
      this.bjh = var1;
      this.bji = var1.length;
      if (this.bji > 0) {
         this.bjj = var1[0].length;
         if (this.bjj > 0) {
            this.bjk = var1[0][0].length;
         } else {
            this.bjk = 0;
         }
      } else {
         this.bjj = 0;
         this.bjk = 0;
      }
   }

   public int AO() {
      return this.bjj;
   }

   public int AP() {
      return this.bjk;
   }

   BlockPattern$PatternHelper a(b var1, ao var2, ao var3, LoadingCache<b, BlockWorldState> var4) {
      for (int var5 = 0; var5 < this.bjk; var5++) {
         for (int var6 = 0; var6 < this.bjj; var6++) {
            for (int var7 = 0; var7 < this.bji; var7++) {
               if (!this.bjh[var7][var6][var5].apply((BlockWorldState)var4.getUnchecked(a(var1, var2, var3, var5, var6, var7)))) {
                  return null;
               }
            }
         }
      }

      return new BlockPattern$PatternHelper(var1, var2, var3, var4, this.bjk, this.bjj, this.bji);
   }

   public BlockPattern$PatternHelper Y(World var1, b var2) {
      LoadingCache var3 = a(var1, false);
      int var4 = Math.max(Math.max(this.bjk, this.bjj), this.bji);

      for (b var6 : b.b(var2, var2.C(var4 - 1, var4 - 1, var4 - 1))) {
         for (ao var10 : ao.values()) {
            for (ao var14 : ao.values()) {
               if (var14 != var10 && var14 != var10.ato()) {
                  BlockPattern$PatternHelper var15 = this.a(var6, var10, var14, var3);
                  if (var15 != null) {
                     return var15;
                  }
               }
            }
         }
      }

      return null;
   }

   public static LoadingCache<b, BlockWorldState> a(World var0, boolean var1) {
      return CacheBuilder.newBuilder().build(new BlockPattern$CacheLoader(var0, var1));
   }

   protected static b a(b var0, ao var1, ao var2, int var3, int var4, int var5) {
      if (var1 != var2 && var1 != var2.ato()) {
         Vec3i var6 = new Vec3i(var1.att(), var1.atu(), var1.atv());
         Vec3i var7 = new Vec3i(var2.att(), var2.atu(), var2.atv());
         Vec3i var8 = var6.f(var7);
         return var0.C(
            var7.xf() * -var4 + var8.xf() * var3 + var6.xf() * var5,
            var7.xg() * -var4 + var8.xg() * var3 + var6.xg() * var5,
            var7.xj() * -var4 + var8.xj() * var3 + var6.xj() * var5
         );
      } else {
         throw new IllegalArgumentException("Invalid forwards & up combination");
      }
   }
}
