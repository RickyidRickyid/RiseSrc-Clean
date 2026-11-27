package net.minecraft.command.server;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;

public class a extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "achievement";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.achievement.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 2) {
         throw new bo("commands.achievement.usage");
      } else {
         net.minecraft.stats.f var3 = net.minecraft.stats.n.fW(var2[1]);
         if (var3 == null && !var2[1].equals("*")) {
            throw new net.minecraft.command.n("commands.achievement.unknownAchievement", var2[1]);
         } else {
            net.minecraft.entity.player.e var4 = var2.length >= 3 ? a(var1, var2[2]) : b(var1);
            boolean var5 = var2[0].equalsIgnoreCase("give");
            boolean var6 = var2[0].equalsIgnoreCase("take");
            if (var5 || var6) {
               if (var3 == null) {
                  if (var5) {
                     for (net.minecraft.stats.a var8 : net.minecraft.stats.b.drT) {
                        var4.a(var8);
                     }

                     a(var1, this, "commands.achievement.give.success.all", new Object[]{var4.yH()});
                  } else if (var6) {
                     for (net.minecraft.stats.a var16 : Lists.reverse(net.minecraft.stats.b.drT)) {
                        var4.b(var16);
                     }

                     a(var1, this, "commands.achievement.take.success.all", new Object[]{var4.yH()});
                  }
               } else {
                  if (var3 instanceof net.minecraft.stats.a var15) {
                     if (var5) {
                        if (var4.adh().d(var15)) {
                           throw new net.minecraft.command.n("commands.achievement.alreadyHave", var4.yH(), var3.aqf());
                        }

                        ArrayList var18;
                        for (var18 = Lists.newArrayList(); var15.drK != null && !var4.adh().d(var15.drK); var15 = var15.drK) {
                           var18.add(var15.drK);
                        }

                        for (net.minecraft.stats.a var21 : Lists.reverse(var18)) {
                           var4.a(var21);
                        }
                     } else if (var6) {
                        if (!var4.adh().d(var15)) {
                           throw new net.minecraft.command.n("commands.achievement.dontHave", var4.yH(), var3.aqf());
                        }

                        ArrayList var17 = Lists.newArrayList(Iterators.filter(net.minecraft.stats.b.drT.iterator(), new b(this, var4, var3)));
                        ArrayList var9 = Lists.newArrayList(var17);

                        for (net.minecraft.stats.a var11 : var17) {
                           net.minecraft.stats.a var12 = var11;

                           boolean var13;
                           for (var13 = false; var12 != null; var12 = var12.drK) {
                              if (var12 == var3) {
                                 var13 = true;
                              }
                           }

                           if (!var13) {
                              for (net.minecraft.stats.a var23 = var11; var23 != null; var23 = var23.drK) {
                                 var9.remove(var11);
                              }
                           }
                        }

                        for (net.minecraft.stats.a var22 : var9) {
                           var4.b(var22);
                        }
                     }
                  }

                  if (var5) {
                     var4.a(var3);
                     a(var1, this, "commands.achievement.give.success.one", new Object[]{var4.yH(), var3.aqf()});
                  } else if (var6) {
                     var4.b(var3);
                     a(var1, this, "commands.achievement.take.success.one", new Object[]{var3.aqf(), var4.yH()});
                  }
               }
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      if (var2.length == 1) {
         return a(var2, new String[]{"give", "take"});
      } else if (var2.length != 2) {
         return var2.length == 3 ? a(var2, MinecraftServer.age().SM()) : null;
      } else {
         ArrayList var4 = Lists.newArrayList();

         for (net.minecraft.stats.f var6 : net.minecraft.stats.n.dsS) {
            var4.add(var6.dsD);
         }

         return a(var2, var4);
      }
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 2;
   }
}
