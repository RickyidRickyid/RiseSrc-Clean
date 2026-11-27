package com.alan.clients.security;

import hackclient.rise.aeh;
import net.minecraft.network.Packet;

public abstract class a implements aeh {
   private final String aAp;
   private final String aAq;

   public a(String var1, String var2) {
      this.aAp = var1;
      this.aAq = var2;
   }

   public abstract boolean k(Packet<?> var1);
}
