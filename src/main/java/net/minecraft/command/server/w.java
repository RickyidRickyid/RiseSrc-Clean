package net.minecraft.command.server;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class w extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "setblock";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.setblock.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 4) {
         throw new bo("commands.setblock.usage");
      } else {
         var1.a(net.minecraft.command.ad.crE, 0);
         net.minecraft.util.b var3 = a(var1, var2, 0, false);
         Block var4 = net.minecraft.command.a.g(var1, var2[3]);
         int var5 = 0;
         if (var2.length >= 5) {
            var5 = h(var2[4], 0, 15);
         }

         World var6 = var1.SQ();
         if (!var6.aJ(var3)) {
            throw new net.minecraft.command.n("commands.setblock.outOfWorld");
         } else {
            net.minecraft.nbt.n var7 = new net.minecraft.nbt.n();
            boolean var8 = false;
            if (var2.length >= 7 && var4.xW()) {
               String var9 = a(var1, var2, 6).asc();

               try {
                  var7 = net.minecraft.nbt.b.eC(var9);
                  var8 = true;
               } catch (net.minecraft.nbt.i var12) {
                  throw new net.minecraft.command.n("commands.setblock.tagError", var12.getMessage());
               }
            }

            if (var2.length >= 6) {
               if (var2[5].equals("destroy")) {
                  var6.c(var3, true);
                  if (var4 == Blocks.cOs) {
                     a(var1, this, "commands.setblock.success", new Object[0]);
                     return;
                  }
               } else if (var2[5].equals("keep") && !var6.aG(var3)) {
                  throw new net.minecraft.command.n("commands.setblock.noChange");
               }
            }

            net.minecraft.tileentity.d var13 = var6.K(var3);
            if (var13 != null) {
               if (var13 instanceof net.minecraft.inventory.ab) {
                  ((net.minecraft.inventory.ab)var13).clear();
               }

               var6.a(var3, Blocks.cOs.yz(), var4 == Blocks.cOs ? 2 : 4);
            }

            IBlockState var10 = var4.aM(var5);
            if (!var6.a(var3, var10, 2)) {
               throw new net.minecraft.command.n("commands.setblock.noChange");
            } else {
               if (var8) {
                  net.minecraft.tileentity.d var11 = var6.K(var3);
                  if (var11 != null) {
                     var7.B("x", var3.xf());
                     var7.B("y", var3.xg());
                     var7.B("z", var3.xj());
                     var11.a(var7);
                  }
               }

               var6.b(var3, var10.dg());
               var1.a(net.minecraft.command.ad.crE, 1);
               a(var1, this, "commands.setblock.success", new Object[0]);
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length > 0 && var2.length <= 3
         ? a(var2, 0, var3)
         : (var2.length == 4 ? a(var2, Block.aVt.auk()) : (var2.length == 6 ? a(var2, new String[]{"replace", "destroy", "keep"}) : null));
   }
}
