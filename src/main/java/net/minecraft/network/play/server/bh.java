package net.minecraft.network.play.server;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.network.Packet;

public class bh implements Packet<net.minecraft.network.play.a> {
   private Map<net.minecraft.stats.f, Integer> dhL;

   public bh() {
   }

   public bh(Map<net.minecraft.stats.f, Integer> var1) {
      this.dhL = var1;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      int var2 = var1.agi();
      this.dhL = Maps.newHashMap();

      for (int var3 = 0; var3 < var2; var3++) {
         net.minecraft.stats.f var4 = net.minecraft.stats.n.fW(var1.gs(32767));
         int var5 = var1.agi();
         if (var4 != null) {
            this.dhL.put(var4, var5);
         }
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.dhL.size());

      for (Entry var3 : this.dhL.entrySet()) {
         var1.eV(((net.minecraft.stats.f)var3.getKey()).dsD);
         var1.gr((Integer)var3.getValue());
      }
   }

   public Map<net.minecraft.stats.f, Integer> aiy() {
      return this.dhL;
   }
}
