package net.minecraft.command.server;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.command.aw;
import net.minecraft.command.bn;
import net.minecraft.command.bo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.an;

public class v extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "scoreboard";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.scoreboard.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (!this.b(var1, var2)) {
         if (var2.length < 1) {
            throw new bo("commands.scoreboard.usage");
         }

         if (var2[0].equalsIgnoreCase("objectives")) {
            if (var2.length == 1) {
               throw new bo("commands.scoreboard.objectives.usage");
            }

            if (var2[1].equalsIgnoreCase("list")) {
               this.f(var1);
            } else if (var2[1].equalsIgnoreCase("add")) {
               if (var2.length < 4) {
                  throw new bo("commands.scoreboard.objectives.add.usage");
               }

               this.b(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("remove")) {
               if (var2.length != 3) {
                  throw new bo("commands.scoreboard.objectives.remove.usage");
               }

               this.l(var1, var2[2]);
            } else {
               if (!var2[1].equalsIgnoreCase("setdisplay")) {
                  throw new bo("commands.scoreboard.objectives.usage");
               }

               if (var2.length != 3 && var2.length != 4) {
                  throw new bo("commands.scoreboard.objectives.setdisplay.usage");
               }

               this.j(var1, var2, 2);
            }
         } else if (var2[0].equalsIgnoreCase("players")) {
            if (var2.length == 1) {
               throw new bo("commands.scoreboard.players.usage");
            }

            if (var2[1].equalsIgnoreCase("list")) {
               if (var2.length > 3) {
                  throw new bo("commands.scoreboard.players.list.usage");
               }

               this.k(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("add")) {
               if (var2.length < 5) {
                  throw new bo("commands.scoreboard.players.add.usage");
               }

               this.l(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("remove")) {
               if (var2.length < 5) {
                  throw new bo("commands.scoreboard.players.remove.usage");
               }

               this.l(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("set")) {
               if (var2.length < 5) {
                  throw new bo("commands.scoreboard.players.set.usage");
               }

               this.l(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("reset")) {
               if (var2.length != 3 && var2.length != 4) {
                  throw new bo("commands.scoreboard.players.reset.usage");
               }

               this.m(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("enable")) {
               if (var2.length != 4) {
                  throw new bo("commands.scoreboard.players.enable.usage");
               }

               this.n(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("test")) {
               if (var2.length != 5 && var2.length != 6) {
                  throw new bo("commands.scoreboard.players.test.usage");
               }

               this.o(var1, var2, 2);
            } else {
               if (!var2[1].equalsIgnoreCase("operation")) {
                  throw new bo("commands.scoreboard.players.usage");
               }

               if (var2.length != 7) {
                  throw new bo("commands.scoreboard.players.operation.usage");
               }

               this.p(var1, var2, 2);
            }
         } else {
            if (!var2[0].equalsIgnoreCase("teams")) {
               throw new bo("commands.scoreboard.usage");
            }

            if (var2.length == 1) {
               throw new bo("commands.scoreboard.teams.usage");
            }

            if (var2[1].equalsIgnoreCase("list")) {
               if (var2.length > 3) {
                  throw new bo("commands.scoreboard.teams.list.usage");
               }

               this.f(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("add")) {
               if (var2.length < 3) {
                  throw new bo("commands.scoreboard.teams.add.usage");
               }

               this.c(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("remove")) {
               if (var2.length != 3) {
                  throw new bo("commands.scoreboard.teams.remove.usage");
               }

               this.e(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("empty")) {
               if (var2.length != 3) {
                  throw new bo("commands.scoreboard.teams.empty.usage");
               }

               this.i(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("join")) {
               if (var2.length < 4 && (var2.length != 3 || !(var1 instanceof EntityPlayer))) {
                  throw new bo("commands.scoreboard.teams.join.usage");
               }

               this.g(var1, var2, 2);
            } else if (var2[1].equalsIgnoreCase("leave")) {
               if (var2.length < 3 && !(var1 instanceof EntityPlayer)) {
                  throw new bo("commands.scoreboard.teams.leave.usage");
               }

               this.h(var1, var2, 2);
            } else {
               if (!var2[1].equalsIgnoreCase("option")) {
                  throw new bo("commands.scoreboard.teams.usage");
               }

               if (var2.length != 4 && var2.length != 5) {
                  throw new bo("commands.scoreboard.teams.option.usage");
               }

               this.d(var1, var2, 2);
            }
         }
      }
   }

   private boolean b(aw var1, String[] var2) {
      int var3 = -1;

      for (int var4 = 0; var4 < var2.length; var4++) {
         if (this.d(var2, var4) && "*".equals(var2[var4])) {
            if (var3 >= 0) {
               throw new net.minecraft.command.n("commands.scoreboard.noMultiWildcard");
            }

            var3 = var4;
         }
      }

      if (var3 < 0) {
         return false;
      } else {
         ArrayList var12 = Lists.newArrayList(this.Tp().aln());
         String var5 = var2[var3];
         ArrayList var6 = Lists.newArrayList();

         for (String var8 : var12) {
            var2[var3] = var8;

            try {
               this.a(var1, var2);
               var6.add(var8);
            } catch (net.minecraft.command.n var11) {
               net.minecraft.util.t var10 = new net.minecraft.util.t(var11.getMessage(), var11.SO());
               var10.asb().b(an.dzn);
               var1.a(var10);
            }
         }

         var2[var3] = var5;
         var1.a(net.minecraft.command.ad.crF, var6.size());
         if (var6.size() == 0) {
            throw new bo("commands.scoreboard.allMatchesFailed");
         } else {
            return true;
         }
      }
   }

   protected net.minecraft.scoreboard.i Tp() {
      return MinecraftServer.age().ha(0).Tp();
   }

   protected net.minecraft.scoreboard.g i(String var1, boolean var2) {
      net.minecraft.scoreboard.i var3 = this.Tp();
      net.minecraft.scoreboard.g var4 = var3.fr(var1);
      if (var4 == null) {
         throw new net.minecraft.command.n("commands.scoreboard.objectiveNotFound", var1);
      } else if (var2 && var4.alb().akT()) {
         throw new net.minecraft.command.n("commands.scoreboard.objectiveReadOnly", var1);
      } else {
         return var4;
      }
   }

   protected net.minecraft.scoreboard.h ea(String var1) {
      net.minecraft.scoreboard.i var2 = this.Tp();
      net.minecraft.scoreboard.h var3 = var2.ea(var1);
      if (var3 == null) {
         throw new net.minecraft.command.n("commands.scoreboard.teamNotFound", var1);
      } else {
         return var3;
      }
   }

   protected void b(aw var1, String[] var2, int var3) {
      String var4 = var2[var3++];
      String var5 = var2[var3++];
      net.minecraft.scoreboard.i var6 = this.Tp();
      net.minecraft.scoreboard.b var7 = net.minecraft.scoreboard.b.dmF.get(var5);
      if (var7 == null) {
         throw new bo("commands.scoreboard.objectives.add.wrongType", var5);
      } else if (var6.fr(var4) != null) {
         throw new net.minecraft.command.n("commands.scoreboard.objectives.add.alreadyExists", var4);
      } else if (var4.length() > 16) {
         throw new bn("commands.scoreboard.objectives.add.tooLong", var4, 16);
      } else if (var4.length() == 0) {
         throw new bo("commands.scoreboard.objectives.add.usage");
      } else {
         if (var2.length > var3) {
            String var8 = a(var1, var2, var3).asc();
            if (var8.length() > 32) {
               throw new bn("commands.scoreboard.objectives.add.displayTooLong", var8, 32);
            }

            if (var8.length() > 0) {
               var6.a(var4, var7).ap(var8);
            } else {
               var6.a(var4, var7);
            }
         } else {
            var6.a(var4, var7);
         }

         a(var1, this, "commands.scoreboard.objectives.add.success", new Object[]{var4});
      }
   }

   protected void c(aw var1, String[] var2, int var3) {
      String var4 = var2[var3++];
      net.minecraft.scoreboard.i var5 = this.Tp();
      if (var5.ea(var4) != null) {
         throw new net.minecraft.command.n("commands.scoreboard.teams.add.alreadyExists", var4);
      } else if (var4.length() > 16) {
         throw new bn("commands.scoreboard.teams.add.tooLong", var4, 16);
      } else if (var4.length() == 0) {
         throw new bo("commands.scoreboard.teams.add.usage");
      } else {
         if (var2.length > var3) {
            String var6 = a(var1, var2, var3).asc();
            if (var6.length() > 32) {
               throw new bn("commands.scoreboard.teams.add.displayTooLong", var6, 32);
            }

            if (var6.length() > 0) {
               var5.ft(var4).fo(var6);
            } else {
               var5.ft(var4);
            }
         } else {
            var5.ft(var4);
         }

         a(var1, this, "commands.scoreboard.teams.add.success", new Object[]{var4});
      }
   }

   protected void d(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.h var4 = this.ea(var2[var3++]);
      if (var4 != null) {
         String var5 = var2[var3++].toLowerCase();
         if (!var5.equalsIgnoreCase("color")
            && !var5.equalsIgnoreCase("friendlyfire")
            && !var5.equalsIgnoreCase("seeFriendlyInvisibles")
            && !var5.equalsIgnoreCase("nametagVisibility")
            && !var5.equalsIgnoreCase("deathMessageVisibility")) {
            throw new bo("commands.scoreboard.teams.option.usage");
         }

         if (var2.length == 4) {
            if (var5.equalsIgnoreCase("color")) {
               throw new bo("commands.scoreboard.teams.option.noValue", var5, c(an.i(true, false)));
            }

            if (!var5.equalsIgnoreCase("friendlyfire") && !var5.equalsIgnoreCase("seeFriendlyInvisibles")) {
               if (!var5.equalsIgnoreCase("nametagVisibility") && !var5.equalsIgnoreCase("deathMessageVisibility")) {
                  throw new bo("commands.scoreboard.teams.option.usage");
               }

               throw new bo("commands.scoreboard.teams.option.noValue", var5, b(net.minecraft.scoreboard.m.alw()));
            }

            throw new bo("commands.scoreboard.teams.option.noValue", var5, c(Arrays.asList("true", "false")));
         }

         String var6 = var2[var3];
         if (var5.equalsIgnoreCase("color")) {
            an var7 = an.gh(var6);
            if (var7 == null || var7.ati()) {
               throw new bo("commands.scoreboard.teams.option.noValue", var5, c(an.i(true, false)));
            }

            var4.a(var7);
            var4.fp(var7.toString());
            var4.fq(an.dzx.toString());
         } else if (var5.equalsIgnoreCase("friendlyfire")) {
            if (!var6.equalsIgnoreCase("true") && !var6.equalsIgnoreCase("false")) {
               throw new bo("commands.scoreboard.teams.option.noValue", var5, c(Arrays.asList("true", "false")));
            }

            var4.cc(var6.equalsIgnoreCase("true"));
         } else if (var5.equalsIgnoreCase("seeFriendlyInvisibles")) {
            if (!var6.equalsIgnoreCase("true") && !var6.equalsIgnoreCase("false")) {
               throw new bo("commands.scoreboard.teams.option.noValue", var5, c(Arrays.asList("true", "false")));
            }

            var4.cd(var6.equalsIgnoreCase("true"));
         } else if (var5.equalsIgnoreCase("nametagVisibility")) {
            net.minecraft.scoreboard.m var10 = net.minecraft.scoreboard.m.fy(var6);
            if (var10 == null) {
               throw new bo("commands.scoreboard.teams.option.noValue", var5, b(net.minecraft.scoreboard.m.alw()));
            }

            var4.a(var10);
         } else if (var5.equalsIgnoreCase("deathMessageVisibility")) {
            net.minecraft.scoreboard.m var11 = net.minecraft.scoreboard.m.fy(var6);
            if (var11 == null) {
               throw new bo("commands.scoreboard.teams.option.noValue", var5, b(net.minecraft.scoreboard.m.alw()));
            }

            var4.b(var11);
         }

         a(var1, this, "commands.scoreboard.teams.option.success", new Object[]{var5, var4.alc(), var6});
      }
   }

   protected void e(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      net.minecraft.scoreboard.h var5 = this.ea(var2[var3]);
      if (var5 != null) {
         var4.a(var5);
         a(var1, this, "commands.scoreboard.teams.remove.success", new Object[]{var5.alc()});
      }
   }

   protected void f(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      if (var2.length > var3) {
         net.minecraft.scoreboard.h var5 = this.ea(var2[var3]);
         if (var5 == null) {
            return;
         }

         Collection var6 = var5.ald();
         var1.a(net.minecraft.command.ad.crH, var6.size());
         if (var6.size() <= 0) {
            throw new net.minecraft.command.n("commands.scoreboard.teams.list.player.empty", var5.alc());
         }

         net.minecraft.util.t var7 = new net.minecraft.util.t("commands.scoreboard.teams.list.player.count", var6.size(), var5.alc());
         var7.asb().b(an.dzd);
         var1.a(var7);
         var1.a(new net.minecraft.util.s(b(var6.toArray())));
      } else {
         Collection var9 = var4.alq();
         var1.a(net.minecraft.command.ad.crH, var9.size());
         if (var9.size() <= 0) {
            throw new net.minecraft.command.n("commands.scoreboard.teams.list.empty");
         }

         net.minecraft.util.t var10 = new net.minecraft.util.t("commands.scoreboard.teams.list.count", var9.size());
         var10.asb().b(an.dzd);
         var1.a(var10);

         for (net.minecraft.scoreboard.h var8 : var9) {
            var1.a(new net.minecraft.util.t("commands.scoreboard.teams.list.entry", var8.alc(), var8.aiI(), var8.ald().size()));
         }
      }
   }

   protected void g(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      String var5 = var2[var3++];
      HashSet var6 = Sets.newHashSet();
      HashSet var7 = Sets.newHashSet();
      if (var1 instanceof EntityPlayer && var3 == var2.length) {
         String var13 = b(var1).yH();
         if (var4.T(var13, var5)) {
            var6.add(var13);
         } else {
            var7.add(var13);
         }
      } else {
         while (var3 < var2.length) {
            String var8 = var2[var3++];
            if (var8.startsWith("@")) {
               for (Entity var10 : c(var1, var8)) {
                  String var11 = e(var1, var10.UX().toString());
                  if (var4.T(var11, var5)) {
                     var6.add(var11);
                  } else {
                     var7.add(var11);
                  }
               }
            } else {
               String var9 = e(var1, var8);
               if (var4.T(var9, var5)) {
                  var6.add(var9);
               } else {
                  var7.add(var9);
               }
            }
         }
      }

      if (!var6.isEmpty()) {
         var1.a(net.minecraft.command.ad.crF, var6.size());
         a(var1, this, "commands.scoreboard.teams.join.success", new Object[]{var6.size(), var5, b(var6.toArray(new String[var6.size()]))});
      }

      if (!var7.isEmpty()) {
         throw new net.minecraft.command.n("commands.scoreboard.teams.join.failure", var7.size(), var5, b(var7.toArray(new String[var7.size()])));
      }
   }

   protected void h(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      HashSet var5 = Sets.newHashSet();
      HashSet var6 = Sets.newHashSet();
      if (var1 instanceof EntityPlayer && var3 == var2.length) {
         String var11 = b(var1).yH();
         if (var4.fu(var11)) {
            var5.add(var11);
         } else {
            var6.add(var11);
         }
      } else {
         while (var3 < var2.length) {
            String var7 = var2[var3++];
            if (var7.startsWith("@")) {
               for (Entity var9 : c(var1, var7)) {
                  String var10 = e(var1, var9.UX().toString());
                  if (var4.fu(var10)) {
                     var5.add(var10);
                  } else {
                     var6.add(var10);
                  }
               }
            } else {
               String var8 = e(var1, var7);
               if (var4.fu(var8)) {
                  var5.add(var8);
               } else {
                  var6.add(var8);
               }
            }
         }
      }

      if (!var5.isEmpty()) {
         var1.a(net.minecraft.command.ad.crF, var5.size());
         a(var1, this, "commands.scoreboard.teams.leave.success", new Object[]{var5.size(), b(var5.toArray(new String[var5.size()]))});
      }

      if (!var6.isEmpty()) {
         throw new net.minecraft.command.n("commands.scoreboard.teams.leave.failure", var6.size(), b(var6.toArray(new String[var6.size()])));
      }
   }

   protected void i(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      net.minecraft.scoreboard.h var5 = this.ea(var2[var3]);
      if (var5 != null) {
         ArrayList var6 = Lists.newArrayList(var5.ald());
         var1.a(net.minecraft.command.ad.crF, var6.size());
         if (var6.isEmpty()) {
            throw new net.minecraft.command.n("commands.scoreboard.teams.empty.alreadyEmpty", var5.alc());
         }

         for (String var8 : var6) {
            var4.a(var8, var5);
         }

         a(var1, this, "commands.scoreboard.teams.empty.success", new Object[]{var6.size(), var5.alc()});
      }
   }

   protected void l(aw var1, String var2) {
      net.minecraft.scoreboard.i var3 = this.Tp();
      net.minecraft.scoreboard.g var4 = this.i(var2, false);
      var3.c(var4);
      a(var1, this, "commands.scoreboard.objectives.remove.success", new Object[]{var2});
   }

   protected void f(aw var1) {
      net.minecraft.scoreboard.i var2 = this.Tp();
      Collection var3 = var2.alm();
      if (var3.size() <= 0) {
         throw new net.minecraft.command.n("commands.scoreboard.objectives.list.empty");
      } else {
         net.minecraft.util.t var4 = new net.minecraft.util.t("commands.scoreboard.objectives.list.count", var3.size());
         var4.asb().b(an.dzd);
         var1.a(var4);

         for (net.minecraft.scoreboard.g var6 : var3) {
            var1.a(new net.minecraft.util.t("commands.scoreboard.objectives.list.entry", var6.getName(), var6.getDisplayName(), var6.alb().getName()));
         }
      }
   }

   protected void j(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      String var5 = var2[var3++];
      int var6 = net.minecraft.scoreboard.i.fx(var5);
      net.minecraft.scoreboard.g var7 = null;
      if (var2.length == 4) {
         var7 = this.i(var2[var3], false);
      }

      if (var6 < 0) {
         throw new net.minecraft.command.n("commands.scoreboard.objectives.setdisplay.invalidSlot", var5);
      } else {
         var4.a(var6, var7);
         if (var7 != null) {
            a(var1, this, "commands.scoreboard.objectives.setdisplay.successSet", new Object[]{net.minecraft.scoreboard.i.gZ(var6), var7.getName()});
         } else {
            a(var1, this, "commands.scoreboard.objectives.setdisplay.successCleared", new Object[]{net.minecraft.scoreboard.i.gZ(var6)});
         }
      }
   }

   protected void k(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      if (var2.length > var3) {
         String var5 = e(var1, var2[var3]);
         Map var6 = var4.fs(var5);
         var1.a(net.minecraft.command.ad.crH, var6.size());
         if (var6.size() <= 0) {
            throw new net.minecraft.command.n("commands.scoreboard.players.list.player.empty", var5);
         }

         net.minecraft.util.t var7 = new net.minecraft.util.t("commands.scoreboard.players.list.player.count", var6.size(), var5);
         var7.asb().b(an.dzd);
         var1.a(var7);

         for (net.minecraft.scoreboard.d var9 : var6.values()) {
            var1.a(new net.minecraft.util.t("commands.scoreboard.players.list.player.entry", var9.akY(), var9.akZ().getDisplayName(), var9.akZ().getName()));
         }
      } else {
         Collection var10 = var4.aln();
         var1.a(net.minecraft.command.ad.crH, var10.size());
         if (var10.size() <= 0) {
            throw new net.minecraft.command.n("commands.scoreboard.players.list.empty");
         }

         net.minecraft.util.t var11 = new net.minecraft.util.t("commands.scoreboard.players.list.count", var10.size());
         var11.asb().b(an.dzd);
         var1.a(var11);
         var1.a(new net.minecraft.util.s(b(var10.toArray())));
      }
   }

   protected void l(aw var1, String[] var2, int var3) {
      String var4 = var2[var3 - 1];
      int var5 = var3;
      String var6 = e(var1, var2[var3++]);
      if (var6.length() > 40) {
         throw new bn("commands.scoreboard.players.name.tooLong", var6, 40);
      } else {
         net.minecraft.scoreboard.g var7 = this.i(var2[var3++], true);
         int var8 = var4.equalsIgnoreCase("set") ? dP(var2[var3++]) : x(var2[var3++], 0);
         if (var2.length > var3) {
            Entity var9 = b(var1, var2[var5]);

            try {
               net.minecraft.nbt.n var10 = net.minecraft.nbt.b.eC(c(var2, var3));
               net.minecraft.nbt.n var11 = new net.minecraft.nbt.n();
               var9.b(var11);
               if (!net.minecraft.nbt.aa.a(var10, var11, true)) {
                  throw new net.minecraft.command.n("commands.scoreboard.players.set.tagMismatch", var6);
               }
            } catch (net.minecraft.nbt.i var12) {
               throw new net.minecraft.command.n("commands.scoreboard.players.set.tagError", var12.getMessage());
            }
         }

         net.minecraft.scoreboard.i var16 = this.Tp();
         net.minecraft.scoreboard.d var17 = var16.b(var6, var7);
         if (var4.equalsIgnoreCase("set")) {
            var17.gW(var8);
         } else if (var4.equalsIgnoreCase("add")) {
            var17.gU(var8);
         } else {
            var17.gV(var8);
         }

         a(var1, this, "commands.scoreboard.players.set.success", new Object[]{var7.getName(), var6, var17.akY()});
      }
   }

   protected void m(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      String var5 = e(var1, var2[var3++]);
      if (var2.length > var3) {
         net.minecraft.scoreboard.g var6 = this.i(var2[var3++], false);
         var4.c(var5, var6);
         a(var1, this, "commands.scoreboard.players.resetscore.success", new Object[]{var6.getName(), var5});
      } else {
         var4.c(var5, null);
         a(var1, this, "commands.scoreboard.players.reset.success", new Object[]{var5});
      }
   }

   protected void n(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      String var5 = d(var1, var2[var3++]);
      if (var5.length() > 40) {
         throw new bn("commands.scoreboard.players.name.tooLong", var5, 40);
      } else {
         net.minecraft.scoreboard.g var6 = this.i(var2[var3], false);
         if (var6.alb() != net.minecraft.scoreboard.b.dmH) {
            throw new net.minecraft.command.n("commands.scoreboard.players.enable.noTrigger", var6.getName());
         } else {
            net.minecraft.scoreboard.d var7 = var4.b(var5, var6);
            var7.cb(false);
            a(var1, this, "commands.scoreboard.players.enable.success", new Object[]{var6.getName(), var5});
         }
      }
   }

   protected void o(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      String var5 = e(var1, var2[var3++]);
      if (var5.length() > 40) {
         throw new bn("commands.scoreboard.players.name.tooLong", var5, 40);
      } else {
         net.minecraft.scoreboard.g var6 = this.i(var2[var3++], false);
         if (!var4.a(var5, var6)) {
            throw new net.minecraft.command.n("commands.scoreboard.players.test.notFound", var6.getName(), var5);
         } else {
            int var7 = var2[var3].equals("*") ? Integer.MIN_VALUE : dP(var2[var3]);
            var3++;
            int var8 = var3 < var2.length && !var2[var3].equals("*") ? x(var2[var3], var7) : Integer.MAX_VALUE;
            net.minecraft.scoreboard.d var9 = var4.b(var5, var6);
            if (var9.akY() >= var7 && var9.akY() <= var8) {
               a(var1, this, "commands.scoreboard.players.test.success", new Object[]{var9.akY(), var7, var8});
            } else {
               throw new net.minecraft.command.n("commands.scoreboard.players.test.failed", var9.akY(), var7, var8);
            }
         }
      }
   }

   protected void p(aw var1, String[] var2, int var3) {
      net.minecraft.scoreboard.i var4 = this.Tp();
      String var5 = e(var1, var2[var3++]);
      net.minecraft.scoreboard.g var6 = this.i(var2[var3++], true);
      String var7 = var2[var3++];
      String var8 = e(var1, var2[var3++]);
      net.minecraft.scoreboard.g var9 = this.i(var2[var3], false);
      if (var5.length() > 40) {
         throw new bn("commands.scoreboard.players.name.tooLong", var5, 40);
      } else if (var8.length() > 40) {
         throw new bn("commands.scoreboard.players.name.tooLong", var8, 40);
      } else {
         net.minecraft.scoreboard.d var10 = var4.b(var5, var6);
         if (!var4.a(var8, var9)) {
            throw new net.minecraft.command.n("commands.scoreboard.players.operation.notFound", var9.getName(), var8);
         } else {
            net.minecraft.scoreboard.d var11 = var4.b(var8, var9);
            if (var7.equals("+=")) {
               var10.gW(var10.akY() + var11.akY());
            } else if (var7.equals("-=")) {
               var10.gW(var10.akY() - var11.akY());
            } else if (var7.equals("*=")) {
               var10.gW(var10.akY() * var11.akY());
            } else if (var7.equals("/=")) {
               if (var11.akY() != 0) {
                  var10.gW(var10.akY() / var11.akY());
               }
            } else if (var7.equals("%=")) {
               if (var11.akY() != 0) {
                  var10.gW(var10.akY() % var11.akY());
               }
            } else if (var7.equals("=")) {
               var10.gW(var11.akY());
            } else if (var7.equals("<")) {
               var10.gW(Math.min(var10.akY(), var11.akY()));
            } else if (var7.equals(">")) {
               var10.gW(Math.max(var10.akY(), var11.akY()));
            } else {
               if (!var7.equals("><")) {
                  throw new net.minecraft.command.n("commands.scoreboard.players.operation.invalidOperation", var7);
               }

               int var12 = var10.akY();
               var10.gW(var11.akY());
               var11.gW(var12);
            }

            a(var1, this, "commands.scoreboard.players.operation.success", new Object[0]);
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      if (var2.length == 1) {
         return a(var2, new String[]{"objectives", "players", "teams"});
      } else {
         if (var2[0].equalsIgnoreCase("objectives")) {
            if (var2.length == 2) {
               return a(var2, new String[]{"list", "add", "remove", "setdisplay"});
            }

            if (var2[1].equalsIgnoreCase("add")) {
               if (var2.length == 4) {
                  Set var4 = net.minecraft.scoreboard.b.dmF.keySet();
                  return a(var2, var4);
               }
            } else if (var2[1].equalsIgnoreCase("remove")) {
               if (var2.length == 3) {
                  return a(var2, this.aC(false));
               }
            } else if (var2[1].equalsIgnoreCase("setdisplay")) {
               if (var2.length == 3) {
                  return a(var2, net.minecraft.scoreboard.i.alr());
               }

               if (var2.length == 4) {
                  return a(var2, this.aC(false));
               }
            }
         } else if (var2[0].equalsIgnoreCase("players")) {
            if (var2.length == 2) {
               return a(var2, new String[]{"set", "add", "remove", "reset", "list", "enable", "test", "operation"});
            }

            if (!var2[1].equalsIgnoreCase("set")
               && !var2[1].equalsIgnoreCase("add")
               && !var2[1].equalsIgnoreCase("remove")
               && !var2[1].equalsIgnoreCase("reset")) {
               if (var2[1].equalsIgnoreCase("enable")) {
                  if (var2.length == 3) {
                     return a(var2, MinecraftServer.age().SM());
                  }

                  if (var2.length == 4) {
                     return a(var2, this.Tq());
                  }
               } else if (!var2[1].equalsIgnoreCase("list") && !var2[1].equalsIgnoreCase("test")) {
                  if (var2[1].equalsIgnoreCase("operation")) {
                     if (var2.length == 3) {
                        return a(var2, this.Tp().aln());
                     }

                     if (var2.length == 4) {
                        return a(var2, this.aC(true));
                     }

                     if (var2.length == 5) {
                        return a(var2, new String[]{"+=", "-=", "*=", "/=", "%=", "=", "<", ">", "><"});
                     }

                     if (var2.length == 6) {
                        return a(var2, MinecraftServer.age().SM());
                     }

                     if (var2.length == 7) {
                        return a(var2, this.aC(false));
                     }
                  }
               } else {
                  if (var2.length == 3) {
                     return a(var2, this.Tp().aln());
                  }

                  if (var2.length == 4 && var2[1].equalsIgnoreCase("test")) {
                     return a(var2, this.aC(false));
                  }
               }
            } else {
               if (var2.length == 3) {
                  return a(var2, MinecraftServer.age().SM());
               }

               if (var2.length == 4) {
                  return a(var2, this.aC(true));
               }
            }
         } else if (var2[0].equalsIgnoreCase("teams")) {
            if (var2.length == 2) {
               return a(var2, new String[]{"add", "remove", "join", "leave", "empty", "list", "option"});
            }

            if (var2[1].equalsIgnoreCase("join")) {
               if (var2.length == 3) {
                  return a(var2, this.Tp().alp());
               }

               if (var2.length >= 4) {
                  return a(var2, MinecraftServer.age().SM());
               }
            } else {
               if (var2[1].equalsIgnoreCase("leave")) {
                  return a(var2, MinecraftServer.age().SM());
               }

               if (!var2[1].equalsIgnoreCase("empty") && !var2[1].equalsIgnoreCase("list") && !var2[1].equalsIgnoreCase("remove")) {
                  if (var2[1].equalsIgnoreCase("option")) {
                     if (var2.length == 3) {
                        return a(var2, this.Tp().alp());
                     }

                     if (var2.length == 4) {
                        return a(var2, new String[]{"color", "friendlyfire", "seeFriendlyInvisibles", "nametagVisibility", "deathMessageVisibility"});
                     }

                     if (var2.length == 5) {
                        if (var2[3].equalsIgnoreCase("color")) {
                           return a(var2, an.i(true, false));
                        }

                        if (var2[3].equalsIgnoreCase("nametagVisibility") || var2[3].equalsIgnoreCase("deathMessageVisibility")) {
                           return a(var2, net.minecraft.scoreboard.m.alw());
                        }

                        if (var2[3].equalsIgnoreCase("friendlyfire") || var2[3].equalsIgnoreCase("seeFriendlyInvisibles")) {
                           return a(var2, new String[]{"true", "false"});
                        }
                     }
                  }
               } else if (var2.length == 3) {
                  return a(var2, this.Tp().alp());
               }
            }
         }

         return null;
      }
   }

   protected List<String> aC(boolean var1) {
      Collection var2 = this.Tp().alm();
      ArrayList var3 = Lists.newArrayList();

      for (net.minecraft.scoreboard.g var5 : var2) {
         if (!var1 || !var5.alb().akT()) {
            var3.add(var5.getName());
         }
      }

      return var3;
   }

   protected List<String> Tq() {
      Collection var1 = this.Tp().alm();
      ArrayList var2 = Lists.newArrayList();

      for (net.minecraft.scoreboard.g var4 : var1) {
         if (var4.alb() == net.minecraft.scoreboard.b.dmH) {
            var2.add(var4.getName());
         }
      }

      return var2;
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return !var1[0].equalsIgnoreCase("players")
         ? var1[0].equalsIgnoreCase("teams") && var2 == 2
         : (var1.length > 1 && var1[1].equalsIgnoreCase("operation") ? var2 == 2 || var2 == 5 : var2 == 2);
   }
}
