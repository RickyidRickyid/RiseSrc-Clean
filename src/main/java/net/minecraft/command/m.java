package net.minecraft.command;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public class m extends a {
   @Override
   public String SJ() {
      return "entitydata";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.entitydata.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 2) {
         throw new bo("commands.entitydata.usage");
      } else {
         Entity var3 = b(var1, var2[0]);
         if (var3 instanceof EntityPlayer) {
            throw new n("commands.entitydata.noPlayers", var3.yJ());
         } else {
            net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
            var3.b(var4);
            net.minecraft.nbt.n var5 = (net.minecraft.nbt.n)var4.afs();

            net.minecraft.nbt.n var6;
            try {
               var6 = net.minecraft.nbt.b.eC(a(var1, var2, 1).asc());
            } catch (net.minecraft.nbt.i var8) {
               throw new n("commands.entitydata.tagError", var8.getMessage());
            }

            var6.eS("UUIDMost");
            var6.eS("UUIDLeast");
            var4.w(var6);
            if (var4.equals(var5)) {
               throw new n("commands.entitydata.failed", var4.toString());
            } else {
               var3.a(var4);
               a(var1, this, "commands.entitydata.success", new Object[]{var4.toString()});
            }
         }
      }
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
