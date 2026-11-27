package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;

public class ak extends a {
   @Override
   public String SJ() {
      return "stats";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.stats.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 1) {
         throw new bo("commands.stats.usage");
      } else {
         boolean var3;
         if (var2[0].equals("entity")) {
            var3 = false;
         } else {
            if (!var2[0].equals("block")) {
               throw new bo("commands.stats.usage");
            }

            var3 = true;
         }

         int var4;
         if (var3) {
            if (var2.length < 5) {
               throw new bo("commands.stats.block.usage");
            }

            var4 = 4;
         } else {
            if (var2.length < 3) {
               throw new bo("commands.stats.entity.usage");
            }

            var4 = 2;
         }

         String var5 = var2[var4++];
         if ("set".equals(var5)) {
            if (var2.length < var4 + 3) {
               if (var4 == 5) {
                  throw new bo("commands.stats.block.set.usage");
               }

               throw new bo("commands.stats.entity.set.usage");
            }
         } else {
            if (!"clear".equals(var5)) {
               throw new bo("commands.stats.usage");
            }

            if (var2.length < var4 + 1) {
               if (var4 == 5) {
                  throw new bo("commands.stats.block.clear.usage");
               }

               throw new bo("commands.stats.entity.clear.usage");
            }
         }

         ad var6 = ad.dV(var2[var4++]);
         if (var6 == null) {
            throw new n("commands.stats.failed");
         } else {
            World var7 = var1.SQ();
            ab var8;
            if (var3) {
               net.minecraft.util.b var9 = a(var1, var2, 1, false);
               net.minecraft.tileentity.d var10 = var7.K(var9);
               if (var10 == null) {
                  throw new n("commands.stats.noCompatibleBlock", var9.xf(), var9.xg(), var9.xj());
               }

               if (var10 instanceof net.minecraft.tileentity.o) {
                  var8 = ((net.minecraft.tileentity.o)var10).To();
               } else {
                  if (!(var10 instanceof net.minecraft.tileentity.ag)) {
                     throw new n("commands.stats.noCompatibleBlock", var9.xf(), var9.xg(), var9.xj());
                  }

                  var8 = ((net.minecraft.tileentity.ag)var10).arC();
               }
            } else {
               Entity var14 = b(var1, var2[1]);
               var8 = var14.Vg();
            }

            if ("set".equals(var5)) {
               String var15 = var2[var4++];
               String var17 = var2[var4];
               if (var15.length() == 0 || var17.length() == 0) {
                  throw new n("commands.stats.failed");
               }

               ab.a(var8, var6, var15, var17);
               a(var1, this, "commands.stats.success", new Object[]{var6.SZ(), var17, var15});
            } else if ("clear".equals(var5)) {
               ab.a(var8, var6, null, null);
               a(var1, this, "commands.stats.cleared", new Object[]{var6.SZ()});
            }

            if (var3) {
               net.minecraft.util.b var16 = a(var1, var2, 1, false);
               net.minecraft.tileentity.d var18 = var7.K(var16);
               var18.Mi();
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1
         ? a(var2, new String[]{"entity", "block"})
         : (
            var2.length == 2 && var2[0].equals("entity")
               ? a(var2, this.Te())
               : (
                  var2.length >= 2 && var2.length <= 4 && var2[0].equals("block")
                     ? a(var2, 1, var3)
                     : (
                        (var2.length != 3 || !var2[0].equals("entity")) && (var2.length != 5 || !var2[0].equals("block"))
                           ? (
                              (var2.length != 4 || !var2[0].equals("entity")) && (var2.length != 6 || !var2[0].equals("block"))
                                 ? (var2.length == 6 && var2[0].equals("entity") || var2.length == 8 && var2[0].equals("block") ? a(var2, this.Tf()) : null)
                                 : a(var2, ad.Ta())
                           )
                           : a(var2, new String[]{"set", "clear"})
                     )
               )
         );
   }

   protected String[] Te() {
      return MinecraftServer.age().SM();
   }

   protected List<String> Tf() {
      Collection var1 = MinecraftServer.age().ha(0).Tp().alm();
      ArrayList var2 = Lists.newArrayList();

      for (net.minecraft.scoreboard.g var4 : var1) {
         if (!var4.alb().akT()) {
            var2.add(var4.getName());
         }
      }

      return var2;
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var1.length > 0 && var1[0].equals("entity") && var2 == 1;
   }
}
