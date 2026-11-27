package net.minecraft.client.multiplayer;

import net.minecraft.util.ba;
import net.minecraft.util.t;

public enum g {
   bHq("enabled"),
   bHr("disabled"),
   bHs("prompt");

   private final ba bHt;

   private g(String var3) {
      this.bHt = new t("addServer.resourcePack." + var3);
   }

   public ba It() {
      return this.bHt;
   }
}
