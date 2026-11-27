package net.minecraft.item;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class bz extends Item {
   private static final Map<String, bz> dad = Maps.newHashMap();
   public final String dae;

   protected bz(String var1) {
      this.dae = var1;
      this.cYD = 1;
      this.d(net.minecraft.creativetab.a.csZ);
      dad.put("records." + var1, this);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      IBlockState var9 = var3.L(var4);
      if (var9.dg() != Blocks.cQf || var9.b(BlockJukebox.aZR)) {
         return false;
      } else if (var3.dGM) {
         return true;
      } else {
         ((BlockJukebox)Blocks.cQf).a(var3, var4, var9, var1);
         var3.b(null, 1005, var4, Item.p(this));
         var1.dap--;
         var2.a(net.minecraft.stats.n.dtO);
         return true;
      }
   }

   @Override
   public void a(ItemStack var1, EntityPlayer var2, List<String> var3, boolean var4) {
      var3.add(this.aeM());
   }

   public String aeM() {
      return net.minecraft.util.cr.go("item.record." + this.dae + ".desc");
   }

   @Override
   public c av(ItemStack var1) {
      return c.cYt;
   }

   public static bz eA(String var0) {
      return dad.get(var0);
   }
}
