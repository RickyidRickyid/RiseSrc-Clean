package hackclient.rise;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;

public final class AntiBot_Mode_hj extends aks<AntiBotModule> {
   private final Set<UUID> rk = new HashSet<>();
   private final Set<UUID> rl = new HashSet<>();
   private final Set<String> rm = new HashSet<>();
   private final Map<String, Integer> rn = new HashMap<>();
   @EventLink
   public final dk<ej> ro = var1x -> {
      if (aHu.bkd != null && aHu.bki != null) {
         for (Object var3 : aHu.bkd.dGo) {
            if (var3 instanceof EntityPlayer) {
               EntityPlayer var4 = (EntityPlayer)var3;
               if (var4 != aHu.bki) {
                  String var5 = var4.yH();
                  this.rn.putIfAbsent(var5, var4.getEntityId());
                  if (this.rm.contains(var5) && this.rn.get(var5) != var4.getEntityId()) {
                     a.a.x().b(this, var4);
                  } else {
                     this.rm.add(var5);
                     if (var4.IQ() == null) {
                        a.a.x().b(this, var4);
                     } else {
                        UUID var6 = var4.IQ().getId();
                        if (var6 == null) {
                           a.a.x().b(this, var4);
                        } else if (var6.version() != 4) {
                           a.a.x().b(this, var4);
                        } else if (this.rl.contains(var6)) {
                           a.a.x().b(this, var4);
                        } else if (!this.rk.contains(var6)) {
                           this.rk.add(var6);
                           aet.a(var6, var2x -> {
                              this.rk.remove(var6);
                              if (!var2x) {
                                 this.rl.add(var6);
                                 if (aHu.bkd != null) {
                                    for (Object var4x : aHu.bkd.dGo) {
                                       if (var4x instanceof EntityPlayer) {
                                          EntityPlayer var5x = (EntityPlayer)var4x;
                                          if (var5x.IQ() != null && var6.equals(var5x.IQ().getId())) {
                                             a.a.x().b(this, var5x);
                                          }
                                       }
                                    }
                                 }
                              } else if (aHu.bkd != null) {
                                 for (Object var7 : aHu.bkd.dGo) {
                                    if (var7 instanceof EntityPlayer) {
                                       EntityPlayer var8 = (EntityPlayer)var7;
                                       if (var8.IQ() != null && var6.equals(var8.IQ().getId())) {
                                          a.a.x().c(this, var8);
                                       }
                                    }
                                 }
                              }
                           });
                        }
                     }
                  }
               }
            }
         }
      }
   };
   @EventLink
   public final dk<fh> rp = var1x -> {
      a.a.x().a(this);
      this.rk.clear();
      this.rl.clear();
      this.rm.clear();
      this.rn.clear();
      aet.sL();
   };

   public AntiBot_Mode_hj(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
      this.rk.clear();
      this.rl.clear();
      this.rm.clear();
      this.rn.clear();
   }
}
