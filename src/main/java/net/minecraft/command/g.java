package net.minecraft.command;

import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class g extends a {
   @Override
   public String SJ() {
      return "testforblocks";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.compare.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 9) {
         throw new bo("commands.compare.usage");
      } else {
         var1.a(ad.crE, 0);
         net.minecraft.util.b var3 = a(var1, var2, 0, false);
         net.minecraft.util.b var4 = a(var1, var2, 3, false);
         net.minecraft.util.b var5 = a(var1, var2, 6, false);
         net.minecraft.world.gen.structure.w var6 = new net.minecraft.world.gen.structure.w(var3, var4);
         net.minecraft.world.gen.structure.w var7 = new net.minecraft.world.gen.structure.w(var5, var5.b(var6.azw()));
         int var8 = var6.azx() * var6.azy() * var6.azz();
         if (var8 > 524288) {
            throw new n("commands.compare.tooManyBlocks", var8, 524288);
         } else if (var6.dTS >= 0 && var6.dTV < 256 && var7.dTS >= 0 && var7.dTV < 256) {
            World var9 = var1.SQ();
            if (var9.a(var6) && var9.a(var7)) {
               boolean var10 = var2.length > 9 && var2[9].equals("masked");
               var8 = 0;
               net.minecraft.util.b var11 = new net.minecraft.util.b(var7.dTR - var6.dTR, var7.dTS - var6.dTS, var7.dTT - var6.dTT);
               net.minecraft.util.g var12 = new net.minecraft.util.g();
               net.minecraft.util.g var13 = new net.minecraft.util.g();

               for (int var14 = var6.dTT; var14 <= var6.dTW; var14++) {
                  for (int var15 = var6.dTS; var15 <= var6.dTV; var15++) {
                     for (int var16 = var6.dTR; var16 <= var6.dTU; var16++) {
                        var12.E(var16, var15, var14);
                        var13.E(var16 + var11.xf(), var15 + var11.xg(), var14 + var11.xj());
                        boolean var17 = false;
                        IBlockState var18 = var9.L(var12);
                        if (!var10 || var18.dg() != Blocks.cOs) {
                           if (var18 == var9.L(var13)) {
                              net.minecraft.tileentity.d var19 = var9.K(var12);
                              net.minecraft.tileentity.d var20 = var9.K(var13);
                              if (var19 != null && var20 != null) {
                                 net.minecraft.nbt.n var21 = new net.minecraft.nbt.n();
                                 var19.b(var21);
                                 var21.eS("x");
                                 var21.eS("y");
                                 var21.eS("z");
                                 net.minecraft.nbt.n var22 = new net.minecraft.nbt.n();
                                 var20.b(var22);
                                 var22.eS("x");
                                 var22.eS("y");
                                 var22.eS("z");
                                 if (!var21.equals(var22)) {
                                    var17 = true;
                                 }
                              } else if (var19 != null) {
                                 var17 = true;
                              }
                           } else {
                              var17 = true;
                           }

                           var8++;
                           if (var17) {
                              throw new n("commands.compare.failed");
                           }
                        }
                     }
                  }
               }

               var1.a(ad.crE, var8);
               a(var1, this, "commands.compare.success", new Object[]{var8});
            } else {
               throw new n("commands.compare.outOfWorld");
            }
         } else {
            throw new n("commands.compare.outOfWorld");
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length > 0 && var2.length <= 3
         ? a(var2, 0, var3)
         : (
            var2.length > 3 && var2.length <= 6
               ? a(var2, 3, var3)
               : (var2.length > 6 && var2.length <= 9 ? a(var2, 6, var3) : (var2.length == 10 ? a(var2, new String[]{"masked", "all"}) : null))
         );
   }
}
