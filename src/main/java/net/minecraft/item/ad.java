package net.minecraft.item;

import java.util.List;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.BlockWallSign;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.d;
import net.minecraft.world.World;

public class ad extends af {
   public ad() {
      super(Blocks.cSc);
      this.cYD = 16;
      this.d(net.minecraft.creativetab.a.csW);
      this.bN(true);
      this.fW(0);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var5 == net.minecraft.util.ao.dzG) {
         return false;
      } else if (!var3.L(var4).dg().xO().Ai()) {
         return false;
      } else {
         var4 = var4.x(var5);
         if (!var2.a(var4, var5, var1)) {
            return false;
         } else if (!Blocks.cSc.d(var3, var4)) {
            return false;
         } else if (var3.dGM) {
            return true;
         } else {
            if (var5 == net.minecraft.util.ao.dzH) {
               int var9 = net.minecraft.util.bt.aI((double)((var2.pn + 180.0F) * 16.0F / 360.0F) + 0.5) & 15;
               var3.a(var4, Blocks.cSc.yz().a(BlockStandingSign.beQ, var9), 3);
            } else {
               var3.a(var4, Blocks.cSd.yz().a(BlockWallSign.bgU, var5), 3);
            }

            var1.dap--;
            d var11 = var3.K(var4);
            if (var11 instanceof net.minecraft.tileentity.h) {
               ((net.minecraft.tileentity.h)var11).aQ(var1);
            }

            return true;
         }
      }
   }

   @Override
   public String at(ItemStack var1) {
      String var2 = "item.banner.";
      b var3 = this.aB(var1);
      var2 = var2 + var3.yo() + ".name";
      return net.minecraft.util.cr.go(var2);
   }

   @Override
   public void a(ItemStack var1, EntityPlayer var2, List<String> var3, boolean var4) {
      net.minecraft.nbt.n var5 = var1.j("BlockEntityTag", false);
      if (var5 != null && var5.eG("Patterns")) {
         net.minecraft.nbt.v var6 = var5.D("Patterns", 10);

         for (int var7 = 0; var7 < var6.afE() && var7 < 6; var7++) {
            net.minecraft.nbt.n var8 = var6.gi(var7);
            b var9 = b.fR(var8.eJ("Color"));
            net.minecraft.tileentity.i var10 = net.minecraft.tileentity.i.fZ(var8.eN("Pattern"));
            if (var10 != null) {
               var3.add(net.minecraft.util.cr.go("item.banner." + var10.aqO() + "." + var9.yo()));
            }
         }
      }
   }

   @Override
   public int e(ItemStack var1, int var2) {
      if (var2 == 0) {
         return 16777215;
      } else {
         b var3 = this.aB(var1);
         return var3.lQ().bhK;
      }
   }

   @Override
   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      for (b var7 : b.values()) {
         net.minecraft.nbt.n var8 = new net.minecraft.nbt.n();
         net.minecraft.tileentity.h.a(var8, var7.aea(), null);
         net.minecraft.nbt.n var9 = new net.minecraft.nbt.n();
         var9.b("BlockEntityTag", var8);
         ItemStack var10 = new ItemStack(var1, 1, var7.aea());
         var10.u(var9);
         var3.add(var10);
      }
   }

   @Override
   public net.minecraft.creativetab.a aep() {
      return net.minecraft.creativetab.a.csW;
   }

   private b aB(ItemStack var1) {
      net.minecraft.nbt.n var2 = var1.j("BlockEntityTag", false);
      b var3 = null;
      if (var2 != null && var2.eG("Base")) {
         var3 = b.fR(var2.eJ("Base"));
      } else {
         var3 = b.fR(var1.yP());
      }

      return var3;
   }
}
