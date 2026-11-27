package net.minecraft.item;

import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ci extends Item {
   private static final String[] dak = new String[]{"skeleton", "wither", "zombie", "char", "creeper"};

   public ci() {
      this.d(net.minecraft.creativetab.a.csW);
      this.fW(0);
      this.bN(true);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var5 == net.minecraft.util.ao.dzG) {
         return false;
      } else {
         IBlockState var9 = var3.L(var4);
         Block var10 = var9.dg();
         boolean var11 = var10.a(var3, var4);
         if (!var11) {
            if (!var3.L(var4).dg().xO().Ai()) {
               return false;
            }

            var4 = var4.x(var5);
         }

         if (!var2.a(var4, var5, var1)) {
            return false;
         } else if (!Blocks.cRw.d(var3, var4)) {
            return false;
         } else {
            if (!var3.dGM) {
               var3.a(var4, Blocks.cRw.yz().a(BlockSkull.beg, var5), 3);
               int var12 = 0;
               if (var5 == net.minecraft.util.ao.dzH) {
                  var12 = net.minecraft.util.bt.aI((double)(var2.pn * 16.0F / 360.0F) + 0.5) & 15;
               }

               if (var3.K(var4) instanceof net.minecraft.tileentity.aj var14) {
                  if (var1.yP() == 3) {
                     GameProfile var15 = null;
                     if (var1.aeV()) {
                        net.minecraft.nbt.n var16 = var1.aeW();
                        if (var16.C("SkullOwner", 10)) {
                           var15 = net.minecraft.nbt.aa.x(var16.eQ("SkullOwner"));
                        } else if (var16.C("SkullOwner", 8) && var16.eN("SkullOwner").length() > 0) {
                           var15 = new GameProfile(null, var16.eN("SkullOwner"));
                        }
                     }

                     var14.s(var15);
                  } else {
                     var14.ho(var1.yP());
                  }

                  var14.hp(var12);
                  Blocks.cRw.a(var3, var4, var14);
               }

               var1.dap--;
            }

            return true;
         }
      }
   }

   @Override
   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      for (int var4 = 0; var4 < dak.length; var4++) {
         var3.add(new ItemStack(var1, 1, var4));
      }
   }

   @Override
   public int fV(int var1) {
      return var1;
   }

   @Override
   public String ao(ItemStack var1) {
      int var2 = var1.yP();
      if (var2 < 0 || var2 >= dak.length) {
         var2 = 0;
      }

      return super.yo() + "." + dak[var2];
   }

   @Override
   public String at(ItemStack var1) {
      if (var1.yP() == 3 && var1.aeV()) {
         if (var1.aeW().C("SkullOwner", 8)) {
            return net.minecraft.util.cr.d("item.skull.player.name", var1.aeW().eN("SkullOwner"));
         }

         if (var1.aeW().C("SkullOwner", 10)) {
            net.minecraft.nbt.n var2 = var1.aeW().eQ("SkullOwner");
            if (var2.C("Name", 8)) {
               return net.minecraft.util.cr.d("item.skull.player.name", var2.eN("Name"));
            }
         }
      }

      return super.at(var1);
   }

   @Override
   public boolean q(net.minecraft.nbt.n var1) {
      super.q(var1);
      if (var1.C("SkullOwner", 8) && var1.eN("SkullOwner").length() > 0) {
         GameProfile var2 = new GameProfile(null, var1.eN("SkullOwner"));
         var2 = net.minecraft.tileentity.aj.t(var2);
         var1.b("SkullOwner", net.minecraft.nbt.aa.a(new net.minecraft.nbt.n(), var2));
         return true;
      } else {
         return false;
      }
   }
}
