package net.minecraft.init;

import com.mojang.authlib.GameProfile;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockSkull;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.aa;
import net.minecraft.nbt.n;
import net.minecraft.tileentity.aj;
import net.minecraft.tileentity.d;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.ct;
import net.minecraft.world.World;

class Bootstrap$15 extends a {
   private boolean cSp = true;

   @Override
   protected ItemStack b(e var1, ItemStack var2) {
      World var3 = var1.df();
      ao var4 = BlockDispenser.aQ(var1.zS());
      b var5 = var1.dh().x(var4);
      BlockSkull var6 = Blocks.cRw;
      if (!var3.aG(var5) || !var6.b(var3, var5, var2)) {
         this.cSp = false;
      } else if (!var3.dGM) {
         var3.a(var5, var6.yz().a(BlockSkull.beg, ao.dzH), 3);
         d var7 = var3.K(var5);
         if (var7 instanceof aj) {
            if (var2.yP() == 3) {
               GameProfile var8 = null;
               if (var2.aeV()) {
                  n var9 = var2.aeW();
                  if (var9.C("SkullOwner", 10)) {
                     var8 = aa.x(var9.eQ("SkullOwner"));
                  } else if (var9.C("SkullOwner", 8)) {
                     String var10 = var9.eN("SkullOwner");
                     if (!ct.cX(var10)) {
                        var8 = new GameProfile(null, var10);
                     }
                  }
               }

               ((aj)var7).s(var8);
            } else {
               ((aj)var7).ho(var2.yP());
            }

            ((aj)var7).hp(var4.ato().atm() * 4);
            Blocks.cRw.a(var3, var5, (aj)var7);
         }

         var2.dap--;
      }

      return var2;
   }

   @Override
   protected void b(e var1) {
      if (this.cSp) {
         var1.df().e(1000, var1.dh(), 0);
      } else {
         var1.df().e(1001, var1.dh(), 0);
      }
   }
}
