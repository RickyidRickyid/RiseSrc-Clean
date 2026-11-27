package net.minecraft.client.renderer;

import net.minecraft.util.ao;

public enum BlockModelRenderer$Orientation {
   bLr(ao.dzG, false),
   bLs(ao.dzH, false),
   bLt(ao.dzI, false),
   bLu(ao.dzJ, false),
   bLv(ao.dzK, false),
   bLw(ao.dzL, false),
   bLx(ao.dzG, true),
   bLy(ao.dzH, true),
   bLz(ao.dzI, true),
   bLA(ao.dzJ, true),
   bLB(ao.dzK, true),
   bLC(ao.dzL, true);

   final int bLD;

   private BlockModelRenderer$Orientation(ao var3, boolean var4) {
      this.bLD = var3.PK() + (var4 ? ao.values().length : 0);
   }
}
