package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;

public class t extends a {
   @Override
   public String SJ() {
      return "give";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.give.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 2) {
         throw new bo("commands.give.usage");
      } else {
         net.minecraft.entity.player.e var3 = a(var1, var2[0]);
         Item var4 = f(var1, var2[1]);
         int var5 = var2.length >= 3 ? h(var2[2], 1, 64) : 1;
         int var6 = var2.length >= 4 ? dP(var2[3]) : 0;
         ItemStack var7 = new ItemStack(var4, var5, var6);
         if (var2.length >= 5) {
            String var8 = a(var1, var2, 4).asc();

            try {
               var7.u(net.minecraft.nbt.b.eC(var8));
            } catch (net.minecraft.nbt.i var10) {
               throw new n("commands.give.tagError", var10.getMessage());
            }
         }

         boolean var11 = var3.cLn.ah(var7);
         if (var11) {
            var3.bes.a((Entity)var3, "random.pop", 0.2F, ((var3.Wn().nextFloat() - var3.Wn().nextFloat()) * 0.7F + 1.0F) * 2.0F);
            var3.cLp.adO();
         }

         if (var11 && var7.dap <= 0) {
            var7.dap = 1;
            var1.a(ad.crG, var5);
            net.minecraft.entity.item.i var12 = var3.d(var7, false);
            if (var12 != null) {
               var12.Ze();
            }
         } else {
            var1.a(ad.crG, var5 - var7.dap);
            net.minecraft.entity.item.i var9 = var3.d(var7, false);
            if (var9 != null) {
               var9.Za();
               var9.el(var3.yH());
            }
         }

         a(var1, this, "commands.give.success", new Object[]{var7.Ey(), var5, var3.yH()});
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, this.SV()) : (var2.length == 2 ? a(var2, Item.cYy.auk()) : null);
   }

   protected String[] SV() {
      return MinecraftServer.age().SM();
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
