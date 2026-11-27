package net.minecraft.command;

import java.util.List;
import net.minecraft.world.World;

public class c extends a {
   @Override
   public String SJ() {
      return "blockdata";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.blockdata.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 4) {
         throw new bo("commands.blockdata.usage");
      } else {
         var1.a(ad.crE, 0);
         net.minecraft.util.b var3 = a(var1, var2, 0, false);
         World var4 = var1.SQ();
         if (!var4.aJ(var3)) {
            throw new n("commands.blockdata.outOfWorld");
         } else {
            net.minecraft.tileentity.d var5 = var4.K(var3);
            if (var5 == null) {
               throw new n("commands.blockdata.notValid");
            } else {
               net.minecraft.nbt.n var6 = new net.minecraft.nbt.n();
               var5.b(var6);
               net.minecraft.nbt.n var7 = (net.minecraft.nbt.n)var6.afs();

               net.minecraft.nbt.n var8;
               try {
                  var8 = net.minecraft.nbt.b.eC(a(var1, var2, 3).asc());
               } catch (net.minecraft.nbt.i var10) {
                  throw new n("commands.blockdata.tagError", var10.getMessage());
               }

               var6.w(var8);
               var6.B("x", var3.xf());
               var6.B("y", var3.xg());
               var6.B("z", var3.xj());
               if (var6.equals(var7)) {
                  throw new n("commands.blockdata.failed", var6.toString());
               } else {
                  var5.a(var6);
                  var5.Mi();
                  var4.P(var3);
                  var1.a(ad.crE, 1);
                  a(var1, this, "commands.blockdata.success", new Object[]{var6.toString()});
               }
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length > 0 && var2.length <= 3 ? a(var2, 0, var3) : null;
   }
}
