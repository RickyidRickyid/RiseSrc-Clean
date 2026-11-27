package net.minecraft.item;

import de.florianmichael.vialoadingbase.ViaLoadingBase;
import de.florianmichael.viamcp.fixes.FixedSoundEngine;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.d;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;

public class af extends Item {
   protected final Block cZm;

   public af(Block var1) {
      this.cZm = var1;
   }

   public af ez(String var1) {
      super.ex(var1);
      return this;
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      return ViaLoadingBase.getInstance().getTargetVersion().getVersion() != 47 && !d.BL().isSingleplayer()
         ? FixedSoundEngine.onItemUse(this, var1, var2, var3, var4.ai(0.5, 0.5, 0.5), var5, var6, var7, var8)
         : FixedSoundEngine.onItemUse(this, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static boolean a(World var0, EntityPlayer var1, net.minecraft.util.b var2, ItemStack var3) {
      MinecraftServer var4 = MinecraftServer.age();
      if (var4 == null) {
         return false;
      } else {
         if (var3.aeV() && var3.aeW().C("BlockEntityTag", 10)) {
            net.minecraft.tileentity.d var5 = var0.K(var2);
            if (var5 != null) {
               if (!var0.dGM && var5.aqH() && !var4.amq().k(var1.IQ())) {
                  return false;
               }

               net.minecraft.nbt.n var6 = new net.minecraft.nbt.n();
               net.minecraft.nbt.n var7 = (net.minecraft.nbt.n)var6.afs();
               var5.b(var6);
               net.minecraft.nbt.n var8 = (net.minecraft.nbt.n)var3.aeW().eE("BlockEntityTag");
               var6.w(var8);
               var6.B("x", var2.xf());
               var6.B("y", var2.xg());
               var6.B("z", var2.xj());
               if (!var6.equals(var7)) {
                  var5.a(var6);
                  var5.Mi();
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean a(World var1, net.minecraft.util.b var2, net.minecraft.util.ao var3, EntityPlayer var4, ItemStack var5) {
      Block var6 = var1.L(var2).dg();
      if (var6 == Blocks.cPZ) {
         var3 = net.minecraft.util.ao.dzH;
      } else if (!var6.a(var1, var2)) {
         var2 = var2.x(var3);
      }

      return var1.a(this.cZm, var2, false, var3, null, var5);
   }

   @Override
   public String ao(ItemStack var1) {
      return this.cZm.yo();
   }

   @Override
   public String yo() {
      return this.cZm.yo();
   }

   @Override
   public net.minecraft.creativetab.a aep() {
      return this.cZm.yt();
   }

   @Override
   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      this.cZm.a(var1, var2, var3);
   }

   public Block dg() {
      return this.cZm;
   }
}
