package net.minecraft.entity;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Set;
import net.minecraft.entity.passive.ak;
import net.minecraft.entity.projectile.c;
import net.minecraft.network.Packet;
import net.minecraft.util.bj;
import net.minecraft.util.cl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class w {
   private static final Logger cyK = LogManager.getLogger();
   private final net.minecraft.world.ai cyL;
   private final Set<y> cyM = Sets.newHashSet();
   private final bj<y> cyN = new bj<>();
   private final int cyO;

   public w(net.minecraft.world.ai var1) {
      this.cyL = var1;
      this.cyO = var1.axf().amq().ana();
   }

   public void ak(Entity var1) {
      if (var1 instanceof net.minecraft.entity.player.e) {
         this.a(var1, 512, 2);
         net.minecraft.entity.player.e var2 = (net.minecraft.entity.player.e)var1;

         for (y var4 : this.cyM) {
            if (var4.cyR != var2) {
               var4.e(var2);
            }
         }
      } else if (var1 instanceof net.minecraft.entity.projectile.d) {
         this.a(var1, 64, 5, true);
      } else if (var1 instanceof net.minecraft.entity.projectile.a) {
         this.a(var1, 64, 20, false);
      } else if (var1 instanceof net.minecraft.entity.projectile.g) {
         this.a(var1, 64, 10, false);
      } else if (var1 instanceof c) {
         this.a(var1, 64, 10, false);
      } else if (var1 instanceof net.minecraft.entity.projectile.h) {
         this.a(var1, 64, 10, true);
      } else if (var1 instanceof net.minecraft.entity.item.e) {
         this.a(var1, 64, 10, true);
      } else if (var1 instanceof net.minecraft.entity.item.d) {
         this.a(var1, 64, 4, true);
      } else if (var1 instanceof net.minecraft.entity.projectile.b) {
         this.a(var1, 64, 10, true);
      } else if (var1 instanceof net.minecraft.entity.projectile.f) {
         this.a(var1, 64, 10, true);
      } else if (var1 instanceof net.minecraft.entity.item.f) {
         this.a(var1, 64, 10, true);
      } else if (var1 instanceof net.minecraft.entity.item.h) {
         this.a(var1, 64, 10, true);
      } else if (var1 instanceof net.minecraft.entity.item.i) {
         this.a(var1, 64, 20, true);
      } else if (var1 instanceof net.minecraft.entity.item.k) {
         this.a(var1, 80, 3, true);
      } else if (var1 instanceof net.minecraft.entity.item.b) {
         this.a(var1, 80, 3, true);
      } else if (var1 instanceof net.minecraft.entity.passive.w) {
         this.a(var1, 64, 3, true);
      } else if (var1 instanceof net.minecraft.entity.boss.d) {
         this.a(var1, 80, 3, false);
      } else if (var1 instanceof net.minecraft.entity.passive.c) {
         this.a(var1, 80, 3, false);
      } else if (var1 instanceof net.minecraft.entity.boss.b) {
         this.a(var1, 160, 3, true);
      } else if (var1 instanceof ak) {
         this.a(var1, 80, 3, true);
      } else if (var1 instanceof net.minecraft.entity.item.v) {
         this.a(var1, 160, 10, true);
      } else if (var1 instanceof net.minecraft.entity.item.g) {
         this.a(var1, 160, 20, true);
      } else if (var1 instanceof l) {
         this.a(var1, 160, Integer.MAX_VALUE, false);
      } else if (var1 instanceof net.minecraft.entity.item.a) {
         this.a(var1, 160, 3, true);
      } else if (var1 instanceof net.minecraft.entity.item.w) {
         this.a(var1, 160, 20, true);
      } else if (var1 instanceof net.minecraft.entity.item.c) {
         this.a(var1, 256, Integer.MAX_VALUE, false);
      }
   }

   public void a(Entity var1, int var2, int var3) {
      this.a(var1, var2, var3, false);
   }

   public void a(Entity var1, int var2, int var3, boolean var4) {
      if (var2 > this.cyO) {
         var2 = this.cyO;
      }

      try {
         if (this.cyN.hF(var1.getEntityId())) {
            throw new IllegalStateException("Entity is already tracked!");
         }

         y var5 = new y(var1, var2, var3, var4);
         this.cyM.add(var5);
         this.cyN.c(var1.getEntityId(), var5);
         var5.D(this.cyL.dGo);
      } catch (Throwable var11) {
         net.minecraft.crash.a var6 = net.minecraft.crash.a.a(var11, "Adding entity to track");
         net.minecraft.crash.i var7 = var6.eb("Entity To Track");
         var7.b("Tracking range", var2 + " blocks");
         var7.a("Update interval", new x(this, var3));
         var1.a(var7);
         net.minecraft.crash.i var8 = var6.eb("Entity That Is Already Tracked");
         this.cyN.hE(var1.getEntityId()).cyR.a(var8);

         try {
            throw new cl(var6);
         } catch (cl var10) {
            cyK.error("\"Silently\" catching entity tracking error.", (Throwable)var10);
         }
      }
   }

   public void al(Entity var1) {
      if (var1 instanceof net.minecraft.entity.player.e var2) {
         for (y var4 : this.cyM) {
            var4.d(var2);
         }
      }

      y var5 = this.cyN.hI(var1.getEntityId());
      if (var5 != null) {
         this.cyM.remove(var5);
         var5.Xd();
      }
   }

   public void Xb() {
      ArrayList var1 = Lists.newArrayList();

      try {
         for (y var3 : this.cyM) {
            var3.C(this.cyL.dGo);
            if (var3.czk && var3.cyR instanceof net.minecraft.entity.player.e) {
               var1.add((net.minecraft.entity.player.e)var3.cyR);
            }
         }

         for (int var7 = 0; var7 < var1.size(); var7++) {
            net.minecraft.entity.player.e var8 = (net.minecraft.entity.player.e)var1.get(var7);

            for (y var5 : this.cyM) {
               if (var5.cyR != var8) {
                  var5.e(var8);
               }
            }
         }
      } catch (Exception var6) {
      }
   }

   public void b(net.minecraft.entity.player.e var1) {
      for (y var3 : this.cyM) {
         if (var3.cyR == var1) {
            var3.D(this.cyL.dGo);
         } else {
            var3.e(var1);
         }
      }
   }

   public void a(Entity var1, Packet var2) {
      y var3 = this.cyN.hE(var1.getEntityId());
      if (var3 != null) {
         var3.y(var2);
      }
   }

   public void b(Entity var1, Packet var2) {
      y var3 = this.cyN.hE(var1.getEntityId());
      if (var3 != null) {
         var3.z(var2);
      }
   }

   public void c(net.minecraft.entity.player.e var1) {
      for (y var3 : this.cyM) {
         var3.h(var1);
      }
   }

   public void a(net.minecraft.entity.player.e var1, net.minecraft.world.chunk.a var2) {
      for (y var4 : this.cyM) {
         if (var4.cyR != var1 && var4.cyR.cwc == var2.dMa && var4.cyR.cwe == var2.dMb) {
            var4.e(var1);
         }
      }
   }
}
