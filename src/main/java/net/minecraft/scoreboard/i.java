package net.minecraft.scoreboard;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.an;

public class i {
   private final Map<String, g> dnq = Maps.newHashMap();
   private final Map<b, List<g>> dnr = Maps.newHashMap();
   private final Map<String, Map<g, d>> dns = Maps.newHashMap();
   private final g[] dnt = new g[19];
   private final Map<String, h> dnu = Maps.newHashMap();
   private final Map<String, h> dnv = Maps.newHashMap();
   private static String[] dnw = null;

   public g fr(String var1) {
      return this.dnq.get(var1);
   }

   public g a(String var1, b var2) {
      if (var1.length() > 16) {
         throw new IllegalArgumentException("The objective name '" + var1 + "' is too long!");
      } else {
         g var3 = this.fr(var1);
         if (var3 != null) {
            throw new IllegalArgumentException("An objective with the name '" + var1 + "' already exists!");
         } else {
            var3 = new g(this, var1, var2);
            Object var4 = this.dnr.get(var2);
            if (var4 == null) {
               var4 = Lists.newArrayList();
               this.dnr.put(var2, (List<g>)var4);
            }

            var4.add(var3);
            this.dnq.put(var1, var3);
            this.d(var3);
            return var3;
         }
      }
   }

   public Collection<g> a(b var1) {
      Collection var2 = this.dnr.get(var1);
      return var2 == null ? Lists.newArrayList() : Lists.newArrayList(var2);
   }

   public boolean a(String var1, g var2) {
      Map var3 = this.dns.get(var1);
      if (var3 == null) {
         return false;
      } else {
         d var4 = (d)var3.get(var2);
         return var4 != null;
      }
   }

   public d b(String var1, g var2) {
      if (var1.length() > 40) {
         throw new IllegalArgumentException("The player name '" + var1 + "' is too long!");
      } else {
         Object var3 = this.dns.get(var1);
         if (var3 == null) {
            var3 = Maps.newHashMap();
            this.dns.put(var1, (Map<g, d>)var3);
         }

         d var4 = (d)var3.get(var2);
         if (var4 == null) {
            var4 = new d(this, var2, var1);
            var3.put(var2, var4);
         }

         return var4;
      }
   }

   public Collection<d> b(g var1) {
      ArrayList var2 = Lists.newArrayList();

      for (Map var4 : this.dns.values()) {
         d var5 = (d)var4.get(var1);
         if (var5 != null) {
            var2.add(var5);
         }
      }

      var2.sort(d.dmT);
      return var2;
   }

   public Collection<g> alm() {
      return this.dnq.values();
   }

   public Collection<String> aln() {
      return this.dns.keySet();
   }

   public void c(String var1, g var2) {
      if (var2 == null) {
         Map var3 = this.dns.remove(var1);
         if (var3 != null) {
            this.fw(var1);
         }
      } else {
         Map var6 = this.dns.get(var1);
         if (var6 != null) {
            d var4 = (d)var6.remove(var2);
            if (var6.size() < 1) {
               Map var5 = this.dns.remove(var1);
               if (var5 != null) {
                  this.fw(var1);
               }
            } else if (var4 != null) {
               this.d(var1, var2);
            }
         }
      }
   }

   public Collection<d> alo() {
      Collection var1 = this.dns.values();
      ArrayList var2 = Lists.newArrayList();

      for (Map var4 : var1) {
         var2.addAll(var4.values());
      }

      return var2;
   }

   public Map<g, d> fs(String var1) {
      Object var2 = this.dns.get(var1);
      if (var2 == null) {
         var2 = Maps.newHashMap();
      }

      return (Map<g, d>)var2;
   }

   public void c(g var1) {
      if (var1 != null && this.dnq != null) {
         this.dnq.remove(var1.getName());

         for (int var2 = 0; var2 < 19; var2++) {
            if (this.gY(var2) == var1) {
               this.a(var2, null);
            }
         }

         List var5 = this.dnr.get(var1.alb());
         if (var5 != null) {
            var5.remove(var1);
         }

         for (Map var4 : this.dns.values()) {
            var4.remove(var1);
         }

         this.f(var1);
      }
   }

   public void a(int var1, g var2) {
      this.dnt[var1] = var2;
   }

   public g gY(int var1) {
      return this.dnt[var1];
   }

   public h ea(String var1) {
      return this.dnu.get(var1);
   }

   public h ft(String var1) {
      if (var1.length() > 16) {
         throw new IllegalArgumentException("The team name '" + var1 + "' is too long!");
      } else {
         h var2 = this.ea(var1);
         if (var2 != null) {
            throw new IllegalArgumentException("A team with the name '" + var1 + "' already exists!");
         } else {
            var2 = new h(this, var1);
            this.dnu.put(var1, var2);
            this.b(var2);
            return var2;
         }
      }
   }

   public void a(h var1) {
      if (var1 != null) {
         this.dnu.remove(var1.alc());

         for (String var3 : var1.ald()) {
            this.dnv.remove(var3);
         }

         this.d(var1);
      }
   }

   public boolean T(String var1, String var2) {
      if (var1.length() > 40) {
         throw new IllegalArgumentException("The player name '" + var1 + "' is too long!");
      } else if (!this.dnu.containsKey(var2)) {
         return false;
      } else {
         h var3 = this.ea(var2);
         if (this.fv(var1) != null) {
            this.fu(var1);
         }

         this.dnv.put(var1, var3);
         var3.ald().add(var1);
         return true;
      }
   }

   public boolean fu(String var1) {
      h var2 = this.fv(var1);
      if (var2 != null) {
         this.a(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   public void a(String var1, h var2) {
      if (this.fv(var1) != var2) {
         net.minecraft.client.d.BL()
            .f(
               () -> {
                  try {
                     this.dnv.remove(var1);
                     var2.ald().remove(var1);
                  } catch (Exception var4) {
                     System.out
                        .println(
                           "Scoreboard Failed to remove player, loc: Scoreboard.java func: removePlayerFromTeam line: 307 (\"Player is either on another team or not on any team. Cannot remove from team '\" + p_96512_2_.getRegisteredName() + \"'.\")"
                        );
                  }
               }
            );
      } else {
         this.dnv.remove(var1);
         var2.ald().remove(var1);
      }
   }

   public Collection<String> alp() {
      return this.dnu.keySet();
   }

   public Collection<h> alq() {
      return this.dnu.values();
   }

   public h fv(String var1) {
      return this.dnv.get(var1);
   }

   public void d(g var1) {
   }

   public void e(g var1) {
   }

   public void f(g var1) {
   }

   public void e(d var1) {
   }

   public void fw(String var1) {
   }

   public void d(String var1, g var2) {
   }

   public void b(h var1) {
   }

   public void c(h var1) {
   }

   public void d(h var1) {
   }

   public static String gZ(int var0) {
      switch (var0) {
         case 0:
            return "list";
         case 1:
            return "sidebar";
         case 2:
            return "belowName";
         default:
            if (var0 >= 3 && var0 <= 18) {
               an var1 = an.hx(var0 - 3);
               if (var1 != null && var1 != an.dzx) {
                  return "sidebar.team." + var1.atk();
               }
            }

            return null;
      }
   }

   public static int fx(String var0) {
      if (var0.equalsIgnoreCase("list")) {
         return 0;
      } else if (var0.equalsIgnoreCase("sidebar")) {
         return 1;
      } else if (var0.equalsIgnoreCase("belowName")) {
         return 2;
      } else {
         if (var0.startsWith("sidebar.team.")) {
            String var1 = var0.substring("sidebar.team.".length());
            an var2 = an.gh(var1);
            if (var2 != null && var2.ath() >= 0) {
               return var2.ath() + 3;
            }
         }

         return -1;
      }
   }

   public static String[] alr() {
      if (dnw == null) {
         dnw = new String[19];

         for (int var0 = 0; var0 < 19; var0++) {
            dnw[var0] = gZ(var0);
         }
      }

      return dnw;
   }

   public void aw(Entity var1) {
      if (var1 != null && !(var1 instanceof EntityPlayer) && !var1.UE()) {
         String var2 = var1.UX().toString();
         this.c(var2, null);
         this.fu(var2);
      }
   }
}
