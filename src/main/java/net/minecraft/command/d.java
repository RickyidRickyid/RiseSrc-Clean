package net.minecraft.command;

import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.server.MinecraftServer;

public class d extends a {
   @Override
   public String SJ() {
      return "clear";
   }

   @Override
   public String c(aw var1) {
      return "commands.clear.usage";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public void a(aw var1, String[] var2) {
      net.minecraft.entity.player.e var3 = var2.length == 0 ? b(var1) : a(var1, var2[0]);
      Item var4 = var2.length >= 2 ? f(var1, var2[1]) : null;
      int var5 = var2.length >= 3 ? x(var2[2], -1) : -1;
      int var6 = var2.length >= 4 ? x(var2[3], -1) : -1;
      net.minecraft.nbt.n var7 = null;
      if (var2.length >= 5) {
         try {
            var7 = net.minecraft.nbt.b.eC(c(var2, 4));
         } catch (net.minecraft.nbt.i var9) {
            throw new n("commands.clear.tagError", var9.getMessage());
         }
      }

      if (var2.length >= 2 && var4 == null) {
         throw new n("commands.clear.failure", var3.yH());
      } else {
         int var8 = var3.cLn.a(var4, var5, var6, var7);
         var3.cLp.adO();
         if (!var3.cLJ.cNc) {
            var3.acZ();
         }

         var1.a(ad.crG, var8);
         if (var8 == 0) {
            throw new n("commands.clear.failure", var3.yH());
         } else {
            if (var6 == 0) {
               var1.a(new net.minecraft.util.t("commands.clear.testing", var3.yH(), var8));
            } else {
               a(var1, this, "commands.clear.success", new Object[]{var3.yH(), var8});
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, this.SK()) : (var2.length == 2 ? a(var2, Item.cYy.auk()) : null);
   }

   protected String[] SK() {
      return MinecraftServer.age().SM();
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
