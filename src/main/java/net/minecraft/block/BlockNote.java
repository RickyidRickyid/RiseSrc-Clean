package net.minecraft.block;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.stats.n;
import net.minecraft.tileentity.ad;
import net.minecraft.tileentity.d;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockNote extends BlockContainer {
   private static final List<String> baI = Lists.newArrayList(new String[]{"harp", "bd", "snare", "hat", "bassattack"});

   public BlockNote() {
      super(Material.bhP);
      this.a(a.csX);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      boolean var5 = var1.bb(var2);
      if (var1.K(var2) instanceof ad var7 && var7.dwE != var5) {
         if (var5) {
            var7.ae(var1, var2);
         }

         var7.dwE = var5;
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         if (var1.K(var2) instanceof ad var10) {
            var10.arv();
            var10.ae(var1, var2);
            var4.a(n.dtJ);
         }

         return true;
      }
   }

   @Override
   public void a(World var1, b var2, EntityPlayer var3) {
      if (!var1.dGM) {
         d var4 = var1.K(var2);
         if (var4 instanceof ad) {
            ((ad)var4).ae(var1, var2);
            var3.a(n.dtI);
         }
      }
   }

   @Override
   public d a(World var1, int var2) {
      return new ad();
   }

   private String bc(int var1) {
      if (var1 < 0 || var1 >= baI.size()) {
         var1 = 0;
      }

      return baI.get(var1);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, int var4, int var5) {
      float var6 = (float)Math.pow(2.0, (double)(var5 - 12) / 12.0);
      var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, "note." + this.bc(var4), 3.0F, var6);
      var1.a(as.dAJ, (double)var2.xf() + 0.5, (double)var2.xg() + 1.2, (double)var2.xj() + 0.5, (double)var5 / 24.0, 0.0, 0.0);
      return true;
   }

   @Override
   public int xT() {
      return 3;
   }
}
