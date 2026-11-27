package net.minecraft.command.server;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.aw;
import net.minecraft.command.ax;
import net.minecraft.command.bo;
import net.minecraft.world.World;

public class ac extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "testforblock";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.testforblock.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 4) {
         throw new bo("commands.testforblock.usage");
      } else {
         var1.a(net.minecraft.command.ad.crE, 0);
         net.minecraft.util.b var3 = a(var1, var2, 0, false);
         Block var4 = Block.ct(var2[3]);
         if (var4 == null) {
            throw new ax("commands.setblock.notFound", var2[3]);
         } else {
            int var5 = -1;
            if (var2.length >= 5) {
               var5 = h(var2[4], -1, 15);
            }

            World var6 = var1.SQ();
            if (!var6.aJ(var3)) {
               throw new net.minecraft.command.n("commands.testforblock.outOfWorld");
            } else {
               net.minecraft.nbt.n var7 = new net.minecraft.nbt.n();
               boolean var8 = false;
               if (var2.length >= 6 && var4.xW()) {
                  String var9 = a(var1, var2, 5).asc();

                  try {
                     var7 = net.minecraft.nbt.b.eC(var9);
                     var8 = true;
                  } catch (net.minecraft.nbt.i var13) {
                     throw new net.minecraft.command.n("commands.setblock.tagError", var13.getMessage());
                  }
               }

               IBlockState var14 = var6.L(var3);
               Block var10 = var14.dg();
               if (var10 != var4) {
                  throw new net.minecraft.command.n("commands.testforblock.failed.tile", var3.xf(), var3.xg(), var3.xj(), var10.yn(), var4.yn());
               } else {
                  if (var5 > -1) {
                     int var11 = var14.dg().c(var14);
                     if (var11 != var5) {
                        throw new net.minecraft.command.n("commands.testforblock.failed.data", var3.xf(), var3.xg(), var3.xj(), var11, var5);
                     }
                  }

                  if (var8) {
                     net.minecraft.tileentity.d var15 = var6.K(var3);
                     if (var15 == null) {
                        throw new net.minecraft.command.n("commands.testforblock.failed.tileEntity", var3.xf(), var3.xg(), var3.xj());
                     }

                     net.minecraft.nbt.n var12 = new net.minecraft.nbt.n();
                     var15.b(var12);
                     if (!net.minecraft.nbt.aa.a(var7, var12, true)) {
                        throw new net.minecraft.command.n("commands.testforblock.failed.nbt", var3.xf(), var3.xg(), var3.xj());
                     }
                  }

                  var1.a(net.minecraft.command.ad.crE, 1);
                  a(var1, this, "commands.testforblock.success", new Object[]{var3.xf(), var3.xg(), var3.xj()});
               }
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length > 0 && var2.length <= 3 ? a(var2, 0, var3) : (var2.length == 4 ? a(var2, Block.aVt.auk()) : null);
   }
}
