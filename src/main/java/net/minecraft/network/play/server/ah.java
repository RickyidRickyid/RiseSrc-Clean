package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.minecraft.network.Packet;

public class ah implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private final List<ai> dgz = Lists.newArrayList();

   public ah() {
   }

   public ah(int var1, Collection<net.minecraft.entity.ai.attributes.e> var2) {
      this.cuU = var1;

      for (net.minecraft.entity.ai.attributes.e var4 : var2) {
         this.dgz.add(new ai(this, (double)var4.Yj().Ye(), var4.Yk(), var4.Yl()));
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      int var2 = var1.readInt();

      for (int var3 = 0; var3 < var2; var3++) {
         String var4 = var1.gs(64);
         double var5 = var1.readDouble();
         ArrayList var7 = Lists.newArrayList();
         int var8 = var1.agi();

         for (int var9 = 0; var9 < var8; var9++) {
            UUID var10 = var1.agk();
            var7.add(new net.minecraft.entity.ai.attributes.a(var10, "Unknown synced attribute modifier", var1.readDouble(), var1.readByte()));
         }

         this.dgz.add(new ai(this, (double)var4, var5, var7));
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.writeInt(this.dgz.size());

      for (ai var3 : this.dgz) {
         var1.eV(var3.ahO());
         var1.writeDouble(var3.ahP());
         var1.gr(var3.ahQ().size());

         for (net.minecraft.entity.ai.attributes.a var5 : var3.ahQ()) {
            var1.i(var5.Ya());
            var1.writeDouble(var5.Yc());
            var1.writeByte(var5.Yb());
         }
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityId() {
      return this.cuU;
   }

   public List<ai> ahN() {
      return this.dgz;
   }
}
