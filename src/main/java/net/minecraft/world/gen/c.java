package net.minecraft.world.gen;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.aa;
import net.minecraft.init.Blocks;
import net.minecraft.util.be;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.v;
import net.minecraft.world.gen.structure.bb;

public class c implements net.minecraft.world.chunk.h {
   private final World dNN;
   private final Random dNO;
   private final IBlockState[] dNP = new IBlockState[256];
   private final j dNQ;
   private final List<net.minecraft.world.gen.structure.o> dNR = Lists.newArrayList();
   private final boolean dNS;
   private final boolean dNT;
   private v dNU;
   private v dNV;

   public c(World var1, long var2, boolean var4, String var5) {
      this.dNN = var1;
      this.dNO = new Random(var2);
      this.dNQ = j.gL(var5);
      if (var4) {
         Map var6 = this.dNQ.ayW();
         if (var6.containsKey("village")) {
            Map var7 = (Map)var6.get("village");
            if (!var7.containsKey("size")) {
               var7.put("size", "1");
            }

            this.dNR.add(new net.minecraft.world.gen.structure.u(var7));
         }

         if (var6.containsKey("biome_1")) {
            this.dNR.add(new net.minecraft.world.gen.structure.k((Map<String, String>)var6.get("biome_1")));
         }

         if (var6.containsKey("mineshaft")) {
            this.dNR.add(new net.minecraft.world.gen.structure.h((Map<String, String>)var6.get("mineshaft")));
         }

         if (var6.containsKey("stronghold")) {
            this.dNR.add(new net.minecraft.world.gen.structure.m((Map<String, String>)var6.get("stronghold")));
         }

         if (var6.containsKey("oceanmonument")) {
            this.dNR.add(new bb((Map<String, String>)var6.get("oceanmonument")));
         }
      }

      if (this.dNQ.ayW().containsKey("lake")) {
         this.dNU = new v(Blocks.cOB);
      }

      if (this.dNQ.ayW().containsKey("lava_lake")) {
         this.dNV = new v(Blocks.cOD);
      }

      this.dNT = this.dNQ.ayW().containsKey("dungeon");
      int var13 = 0;
      int var14 = 0;
      boolean var8 = true;

      for (k var10 : this.dNQ.ayX()) {
         for (int var11 = var10.aze(); var11 < var10.aze() + var10.aza(); var11++) {
            IBlockState var12 = var10.azb();
            if (var12.dg() != Blocks.cOs) {
               var8 = false;
               this.dNP[var11] = var12;
            }
         }

         if (var10.azb().dg() == Blocks.cOs) {
            var14 += var10.aza();
         } else {
            var13 += var10.aza() + var14;
            var14 = 0;
         }
      }

      var1.id(var13);
      this.dNS = !var8 && this.dNQ.ayW().containsKey("decoration");
   }

   @Override
   public net.minecraft.world.chunk.a J(int var1, int var2) {
      net.minecraft.world.chunk.f var3 = new net.minecraft.world.chunk.f();

      for (int var4 = 0; var4 < this.dNP.length; var4++) {
         IBlockState var5 = this.dNP[var4];
         if (var5 != null) {
            for (int var6 = 0; var6 < 16; var6++) {
               for (int var7 = 0; var7 < 16; var7++) {
                  var3.a(var6, var4, var7, var5);
               }
            }
         }
      }

      for (m var10 : this.dNR) {
         var10.a(this, this.dNN, var1, var2, var3);
      }

      net.minecraft.world.chunk.a var9 = new net.minecraft.world.chunk.a(this.dNN, var3, var1, var2);
      net.minecraft.world.biome.j[] var11 = this.dNN.awb().b(null, var1 * 16, var2 * 16, 16, 16);
      byte[] var12 = var9.ayp();

      for (int var13 = 0; var13 < var12.length; var13++) {
         var12[var13] = (byte)var11[var13].dKE;
      }

      var9.ayk();
      return var9;
   }

   @Override
   public boolean G(int var1, int var2) {
      return true;
   }

   @Override
   public void a(net.minecraft.world.chunk.h var1, int var2, int var3) {
      int var4 = var2 * 16;
      int var5 = var3 * 16;
      net.minecraft.util.b var6 = new net.minecraft.util.b(var4, 0, var5);
      net.minecraft.world.biome.j var7 = this.dNN.aF(new net.minecraft.util.b(var4 + 16, 0, var5 + 16));
      boolean var8 = false;
      this.dNO.setSeed(this.dNN.awp());
      long var9 = this.dNO.nextLong() / 2L * 2L + 1L;
      long var11 = this.dNO.nextLong() / 2L * 2L + 1L;
      this.dNO.setSeed((long)var2 * var9 + (long)var3 * var11 ^ this.dNN.awp());
      net.minecraft.world.b var13 = new net.minecraft.world.b(var2, var3);

      for (net.minecraft.world.gen.structure.o var15 : this.dNR) {
         boolean var16 = var15.a(this.dNN, this.dNO, var13);
         if (var15 instanceof net.minecraft.world.gen.structure.u) {
            var8 |= var16;
         }
      }

      if (this.dNU != null && !var8 && this.dNO.nextInt(4) == 0) {
         this.dNU.b(this.dNN, this.dNO, var6.C(this.dNO.nextInt(16) + 8, this.dNO.nextInt(256), this.dNO.nextInt(16) + 8));
      }

      if (this.dNV != null && !var8 && this.dNO.nextInt(8) == 0) {
         net.minecraft.util.b var17 = var6.C(this.dNO.nextInt(16) + 8, this.dNO.nextInt(this.dNO.nextInt(248) + 8), this.dNO.nextInt(16) + 8);
         if (var17.xg() < this.dNN.awn() || this.dNO.nextInt(10) == 0) {
            this.dNV.b(this.dNN, this.dNO, var17);
         }
      }

      if (this.dNT) {
         for (int var18 = 0; var18 < 8; var18++) {
            new net.minecraft.world.gen.feature.l().b(this.dNN, this.dNO, var6.C(this.dNO.nextInt(16) + 8, this.dNO.nextInt(256), this.dNO.nextInt(16) + 8));
         }
      }

      if (this.dNS) {
         var7.a(this.dNN, this.dNO, var6);
      }
   }

   @Override
   public boolean a(net.minecraft.world.chunk.h var1, net.minecraft.world.chunk.a var2, int var3, int var4) {
      return false;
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
      return false;
   }

   @Override
   public boolean HX() {
      return true;
   }

   @Override
   public String HY() {
      return "FlatLevelSource";
   }

   @Override
   public List<net.minecraft.world.biome.m> a(aa var1, net.minecraft.util.b var2) {
      net.minecraft.world.biome.j var3 = this.dNN.aF(var2);
      return var3.a(var1);
   }

   @Override
   public net.minecraft.util.b a(World var1, String var2, net.minecraft.util.b var3) {
      if ("Stronghold".equals(var2)) {
         for (net.minecraft.world.gen.structure.o var5 : this.dNR) {
            if (var5 instanceof net.minecraft.world.gen.structure.m) {
               return var5.am(var1, var3);
            }
         }
      }

      return null;
   }

   @Override
   public int HZ() {
      return 0;
   }

   @Override
   public void a(net.minecraft.world.chunk.a var1, int var2, int var3) {
      for (net.minecraft.world.gen.structure.o var5 : this.dNR) {
         var5.a(this, this.dNN, var2, var3, null);
      }
   }

   @Override
   public net.minecraft.world.chunk.a H(net.minecraft.util.b var1) {
      return this.J(var1.xf() >> 4, var1.xj() >> 4);
   }
}
