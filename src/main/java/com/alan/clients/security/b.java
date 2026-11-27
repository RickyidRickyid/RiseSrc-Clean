package com.alan.clients.security;

import hackclient.rise.AntiCrashModule;
import hackclient.rise.EventLink;
import hackclient.rise.Event_fi;
import hackclient.rise.dk;
import java.util.ArrayList;
import net.minecraft.client.d;
import net.minecraft.network.Packet;

public final class b extends ArrayList<a> {
   private AntiCrashModule aAr;
   @EventLink
   public final dk<Event_fi> aAs = var1 -> var1.setCancelled(this.l(var1.ds()));

   public void init() {
      hackclient.rise.a.a.e().b(this);
      this.aAr = hackclient.rise.a.a.g().c(AntiCrashModule.class);
      if (this.aAr != null) {
         ;
      }
   }

   public boolean l(Packet<?> var1) {
      return this.aAr != null && this.aAr.isEnabled() && !d.BL().isSingleplayer() && this.stream().anyMatch(var1x -> var1x.k(var1));
   }
}
