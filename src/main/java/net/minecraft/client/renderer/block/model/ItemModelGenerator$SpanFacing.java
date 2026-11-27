package net.minecraft.client.renderer.block.model;

import net.minecraft.util.ao;

enum ItemModelGenerator$SpanFacing {
   bUW(ao.dzH, 0, -1),
   bUX(ao.dzG, 0, 1),
   bUY(ao.dzL, -1, 0),
   bUZ(ao.dzK, 1, 0);

   private final ao bVa;
   private final int bVb;
   private final int bVc;

   private ItemModelGenerator$SpanFacing(ao var3, int var4, int var5) {
      this.bVa = var3;
      this.bVb = var4;
      this.bVc = var5;
   }

   public ao zj() {
      return this.bVa;
   }

   public int MX() {
      return this.bVb;
   }

   public int MY() {
      return this.bVc;
   }

   boolean MZ() {
      return this == bUX || this == bUW;
   }
}
