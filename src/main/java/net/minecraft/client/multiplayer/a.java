package net.minecraft.client.multiplayer;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.aa;
import net.minecraft.util.be;
import net.minecraft.util.bq;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class a implements net.minecraft.world.chunk.h {
   private static final Logger bGE = LogManager.getLogger();
   private final net.minecraft.world.chunk.a bGF;
   private final bq<net.minecraft.world.chunk.a> bGG = new bq<>();
   private final List<net.minecraft.world.chunk.a> bGH = Lists.newArrayList();
   private final World bGI;

   public a(World var1) {
      this.bGF = new net.minecraft.world.chunk.g(var1, 0, 0);
      this.bGI = var1;
   }

   @Override
   public boolean G(int var1, int var2) {
      return true;
   }

   public void H(int var1, int var2) {
      net.minecraft.world.chunk.a var3 = this.J(var1, var2);
      if (!var3.isEmpty()) {
         var3.ayl();
      }

      this.bGG.E(net.minecraft.world.b.aM(var1, var2));
      this.bGH.remove(var3);
   }

   public net.minecraft.world.chunk.a I(int var1, int var2) {
      net.minecraft.world.chunk.a var3 = new net.minecraft.world.chunk.a(this.bGI, var1, var2);
      this.bGG.a(net.minecraft.world.b.aM(var1, var2), var3);
      this.bGH.add(var3);
      var3.cA(true);
      return var3;
   }

   @Override
   public net.minecraft.world.chunk.a J(int var1, int var2) {
      net.minecraft.world.chunk.a var3 = this.bGG.B(net.minecraft.world.b.aM(var1, var2));
      return var3 == null ? this.bGF : var3;
   }

   @Override
   public boolean a(boolean var1, be var2) {
      return true;
   }

   @Override
   public void HV() {
   }

   @Override
   public boolean HW() {
      long var1 = System.currentTimeMillis();

      for (net.minecraft.world.chunk.a var4 : this.bGH) {
         var4.cz(System.currentTimeMillis() - var1 > 5L);
      }

      if (System.currentTimeMillis() - var1 > 100L) {
         bGE.info("Warning: Clientside chunk ticking took {} ms", System.currentTimeMillis() - var1);
      }

      return false;
   }

   @Override
   public boolean HX() {
      return false;
   }

   @Override
   public void a(net.minecraft.world.chunk.h var1, int var2, int var3) {
   }

   @Override
   public boolean a(net.minecraft.world.chunk.h var1, net.minecraft.world.chunk.a var2, int var3, int var4) {
      return false;
   }

   @Override
   public String HY() {
      return "MultiplayerChunkCache: " + this.bGG.atZ() + ", " + this.bGH.size();
   }

   @Override
   public List<net.minecraft.world.biome.m> a(aa var1, net.minecraft.util.b var2) {
      return null;
   }

   @Override
   public net.minecraft.util.b a(World var1, String var2, net.minecraft.util.b var3) {
      return null;
   }

   @Override
   public int HZ() {
      return this.bGH.size();
   }

   @Override
   public void a(net.minecraft.world.chunk.a var1, int var2, int var3) {
   }

   @Override
   public net.minecraft.world.chunk.a H(net.minecraft.util.b var1) {
      return this.J(var1.xf() >> 4, var1.xj() >> 4);
   }
}
