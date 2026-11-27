package net.minecraft.command;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;

public class o extends a {
   @Override
   public String SJ() {
      return "execute";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.execute.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 5) {
         throw new bo("commands.execute.usage");
      } else {
         Entity var3 = a(var1, var2[0], Entity.class);
         double var4 = b(var3.gW, var2[1], false);
         double var6 = b(var3.gX, var2[2], false);
         double var8 = b(var3.gY, var2[3], false);
         net.minecraft.util.b var10 = new net.minecraft.util.b(var4, var6, var8);
         byte var11 = 4;
         if ("detect".equals(var2[4]) && var2.length > 10) {
            World var12 = var3.SQ();
            double var13 = b(var4, var2[5], false);
            double var15 = b(var6, var2[6], false);
            double var17 = b(var8, var2[7], false);
            Block var19 = g(var1, var2[8]);
            int var20 = h(var2[9], -1, 15);
            net.minecraft.util.b var21 = new net.minecraft.util.b(var13, var15, var17);
            IBlockState var22 = var12.L(var21);
            if (var22.dg() != var19 || var20 >= 0 && var22.dg().c(var22) != var20) {
               throw new n("commands.execute.failed", "detect", var3.yH());
            }

            var11 = 10;
         }

         String var24 = c(var2, var11);
         p var25 = new p(this, var3, var1, var10, var4, var6, var8);
         av var14 = MinecraftServer.age().alU();

         try {
            int var26 = var14.i(var25, var24);
            if (var26 < 1) {
               throw new n("commands.execute.allInvocationsFailed", var24);
            }
         } catch (Throwable var23) {
            throw new n("commands.execute.failed", var24, var3.yH());
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1
         ? a(var2, MinecraftServer.age().SM())
         : (
            var2.length > 1 && var2.length <= 4
               ? a(var2, 1, var3)
               : (
                  var2.length > 5 && var2.length <= 8 && "detect".equals(var2[4])
                     ? a(var2, 5, var3)
                     : (var2.length == 9 && "detect".equals(var2[4]) ? a(var2, Block.aVt.auk()) : null)
               )
         );
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
