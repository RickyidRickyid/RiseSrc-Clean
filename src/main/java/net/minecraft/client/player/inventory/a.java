package net.minecraft.client.player.inventory;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.g;
import net.minecraft.inventory.ad;
import net.minecraft.util.ba;
import net.minecraft.world.n;
import net.minecraft.world.q;

public class a extends ad implements n {
   private final String bKF;
   private final Map<Integer, Integer> bKG = Maps.newHashMap();

   public a(String var1, ba var2, int var3) {
      super(var2, var3);
      this.bKF = var1;
   }

   @Override
   public int cx(int var1) {
      return this.bKG.containsKey(var1) ? this.bKG.get(var1) : 0;
   }

   @Override
   public void M(int var1, int var2) {
      this.bKG.put(var1, var2);
   }

   @Override
   public int Js() {
      return this.bKG.size();
   }

   @Override
   public boolean Jt() {
      return false;
   }

   @Override
   public void a(q var1) {
   }

   @Override
   public q Ju() {
      return q.dFO;
   }

   @Override
   public String yK() {
      return this.bKF;
   }

   @Override
   public net.minecraft.inventory.b a(g var1, EntityPlayer var2) {
      throw new UnsupportedOperationException();
   }
}
