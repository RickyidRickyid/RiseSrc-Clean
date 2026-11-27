package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import org.apache.commons.lang3.StringUtils;

public class x implements Packet<net.minecraft.network.play.b> {
   private String jc;
   private net.minecraft.util.b deZ;

   public x() {
   }

   public x(String var1) {
      this(var1, null);
   }

   public x(String var1, net.minecraft.util.b var2) {
      this.jc = var1;
      this.deZ = var2;
   }

   @Override
   public void a(ak var1) {
      this.jc = var1.gs(32767);
      boolean var2 = var1.readBoolean();
      if (var2) {
         this.deZ = var1.agg();
      }
   }

   @Override
   public void b(ak var1) {
      var1.eV(StringUtils.substring(this.jc, 0, 32767));
      boolean var2 = this.deZ != null;
      var1.writeBoolean(var2);
      if (var2) {
         var1.ak(this.deZ);
      }
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public String getMessage() {
      return this.jc;
   }

   public net.minecraft.util.b agR() {
      return this.deZ;
   }
}
