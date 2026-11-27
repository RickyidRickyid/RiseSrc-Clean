package net.minecraft.network.play.server;

import java.util.Collection;

public class ai {
   private final String dgA;
   private final double dgB;
   private final Collection<net.minecraft.entity.ai.attributes.a> dgC;

   public ai(String var1, double var2, Collection<net.minecraft.entity.ai.attributes.a> param4, Collection var5) {
      this.dgA = var2;
      this.dgB = var3;
      this.dgC = var5;
   }

   public String ahO() {
      return this.dgA;
   }

   public double ahP() {
      return this.dgB;
   }

   public Collection<net.minecraft.entity.ai.attributes.a> ahQ() {
      return this.dgC;
   }
}
