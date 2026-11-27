package net.minecraft.world.chunk;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import hackclient.rise.ahk;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.aq;
import net.minecraft.util.ar;
import net.minecraft.util.bt;
import net.minecraft.util.cl;
import net.minecraft.util.y;
import net.minecraft.world.World;
import net.minecraft.world.ap;
import net.minecraft.world.biome.aj;
import net.minecraft.world.biome.j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class a implements ahk {
   private static final Logger dLS = LogManager.getLogger();
   private final net.minecraft.world.chunk.storage.g[] dLT = new net.minecraft.world.chunk.storage.g[16];
   private final byte[] dLU = new byte[256];
   private final int[] dLV = new int[256];
   private final boolean[] dLW = new boolean[256];
   private boolean dLX;
   private final World dLY;
   private final int[] dLZ;
   public final int dMa;
   public final int dMb;
   private boolean dMc;
   private final Map<net.minecraft.util.b, net.minecraft.tileentity.d> dMd = Maps.newHashMap();
   private final y<Entity>[] dMe;
   private boolean dMf;
   private boolean dMg;
   private boolean dMh;
   private boolean dMi;
   private boolean dMj;
   private long dMk;
   private int dMl;
   private long dMm;
   private int dMn = 4096;
   private final ConcurrentLinkedQueue<net.minecraft.util.b> dMo = Queues.newConcurrentLinkedQueue();

   public a(World var1, int var2, int var3) {
      this.dMe = new y[16];
      this.dLY = var1;
      this.dMa = var2;
      this.dMb = var3;
      this.dLZ = new int[256];

      for (int var4 = 0; var4 < this.dMe.length; var4++) {
         this.dMe[var4] = new y<>(Entity.class);
      }

      Arrays.fill(this.dLV, -999);
      Arrays.fill(this.dLU, (byte)-1);
   }

   public a(World var1, f var2, int var3, int var4) {
      this(var1, var3, var4);
      short var5 = 256;
      boolean var6 = !var1.dGB.awR();

      for (int var7 = 0; var7 < 16; var7++) {
         for (int var8 = 0; var8 < 16; var8++) {
            for (int var9 = 0; var9 < 256; var9++) {
               int var10 = var7 * 256 * 16 | var8 * 256 | var9;
               IBlockState var11 = var2.is(var10);
               if (var11.dg().xO() != Material.bhM) {
                  int var12 = var9 >> 4;
                  if (this.dLT[var12] == null) {
                     this.dLT[var12] = new net.minecraft.world.chunk.storage.g(var12 << 4, var6);
                  }

                  this.dLT[var12].b(var7, var9 & 15, var8, var11);
               }
            }
         }
      }
   }

   public boolean aV(int var1, int var2) {
      return var1 == this.dMa && var2 == this.dMb;
   }

   public int bn(net.minecraft.util.b var1) {
      return this.aW(var1.xf() & 15, var1.xj() & 15);
   }

   public int aW(int var1, int var2) {
      return this.dLZ[var2 << 4 | var1];
   }

   public int ayh() {
      for (int var1 = this.dLT.length - 1; var1 >= 0; var1--) {
         if (this.dLT[var1] != null) {
            return this.dLT[var1].ayJ();
         }
      }

      return 0;
   }

   public net.minecraft.world.chunk.storage.g[] ayi() {
      return this.dLT;
   }

   protected void ayj() {
      int var1 = this.ayh();
      this.dMl = Integer.MAX_VALUE;

      for (int var2 = 0; var2 < 16; var2++) {
         for (int var3 = 0; var3 < 16; var3++) {
            this.dLV[var2 + (var3 << 4)] = -999;

            for (int var4 = var1 + 16; var4 > 0; var4--) {
               Block var5 = this.P(var2, var4 - 1, var3);
               if (var5.xK() != 0) {
                  this.dLZ[var3 << 4 | var2] = var4;
                  if (var4 < this.dMl) {
                     this.dMl = var4;
                  }
                  break;
               }
            }
         }
      }

      this.dMi = true;
   }

   public void ayk() {
      int var1 = this.ayh();
      this.dMl = Integer.MAX_VALUE;

      for (int var2 = 0; var2 < 16; var2++) {
         for (int var3 = 0; var3 < 16; var3++) {
            this.dLV[var2 + (var3 << 4)] = -999;

            for (int var4 = var1 + 16; var4 > 0; var4--) {
               if (this.O(var2, var4 - 1, var3) != 0) {
                  this.dLZ[var3 << 4 | var2] = var4;
                  if (var4 < this.dMl) {
                     this.dMl = var4;
                  }
                  break;
               }
            }

            if (!this.dLY.dGB.awR()) {
               int var8 = 15;
               int var5 = var1 + 16 - 1;

               while (true) {
                  int var6 = this.O(var2, var5, var3);
                  if (var6 == 0 && var8 != 15) {
                     var6 = 1;
                  }

                  var8 -= var6;
                  if (var8 > 0) {
                     net.minecraft.world.chunk.storage.g var7 = this.dLT[var5 >> 4];
                     if (var7 != null) {
                        var7.z(var2, var5 & 15, var3, var8);
                        this.dLY.Q(new net.minecraft.util.b((this.dMa << 4) + var2, var5, (this.dMb << 4) + var3));
                     }
                  }

                  if (--var5 <= 0 || var8 <= 0) {
                     break;
                  }
               }
            }
         }
      }

      this.dMi = true;
   }

   private void aX(int var1, int var2) {
      this.dLW[var1 + var2 * 16] = true;
      this.dMc = true;
   }

   private void cx(boolean var1) {
      this.dLY.dGJ.fb("recheckGaps");
      if (this.dLY.f(new net.minecraft.util.b(this.dMa * 16 + 8, 0, this.dMb * 16 + 8), 16)) {
         for (int var2 = 0; var2 < 16; var2++) {
            for (int var3 = 0; var3 < 16; var3++) {
               if (this.dLW[var2 + var3 * 16]) {
                  this.dLW[var2 + var3 * 16] = false;
                  int var4 = this.aW(var2, var3);
                  int var5 = this.dMa * 16 + var2;
                  int var6 = this.dMb * 16 + var3;
                  int var7 = Integer.MAX_VALUE;

                  for (ao var9 : ar.dAj) {
                     var7 = Math.min(var7, this.dLY.aO(var5 + var9.att(), var6 + var9.atv()));
                  }

                  this.M(var5, var6, var7);

                  for (ao var11 : ar.dAj) {
                     this.M(var5 + var11.att(), var6 + var11.atv(), var4);
                  }

                  if (var1) {
                     this.dLY.dGJ.akh();
                     return;
                  }
               }
            }
         }

         this.dMc = false;
      }

      this.dLY.dGJ.akh();
   }

   private void M(int var1, int var2, int var3) {
      int var4 = this.dLY.aQ(new net.minecraft.util.b(var1, 0, var2)).xg();
      if (var4 > var3) {
         this.y(var1, var2, var3, var4 + 1);
      } else if (var4 < var3) {
         this.y(var1, var2, var4, var3 + 1);
      }
   }

   private void y(int var1, int var2, int var3, int var4) {
      if (var4 > var3 && this.dLY.f(new net.minecraft.util.b(var1, 0, var2), 16)) {
         for (int var5 = var3; var5 < var4; var5++) {
            this.dLY.d(net.minecraft.world.g.dFp, new net.minecraft.util.b(var1, var5, var2));
         }

         this.dMi = true;
      }
   }

   private void N(int var1, int var2, int var3) {
      int var4 = this.dLZ[var3 << 4 | var1] & 0xFF;
      int var5 = var4;
      if (var2 > var4) {
         var5 = var2;
      }

      while (var5 > 0 && this.O(var1, var5 - 1, var3) == 0) {
         var5--;
      }

      if (var5 != var4) {
         this.dLY.x(var1 + this.dMa * 16, var3 + this.dMb * 16, var5, var4);
         this.dLZ[var3 << 4 | var1] = var5;
         int var6 = this.dMa * 16 + var1;
         int var7 = this.dMb * 16 + var3;
         if (!this.dLY.dGB.awR()) {
            if (var5 < var4) {
               for (int var8 = var5; var8 < var4; var8++) {
                  net.minecraft.world.chunk.storage.g var9 = this.dLT[var8 >> 4];
                  if (var9 != null) {
                     var9.z(var1, var8 & 15, var3, 15);
                     this.dLY.Q(new net.minecraft.util.b((this.dMa << 4) + var1, var8, (this.dMb << 4) + var3));
                  }
               }
            } else {
               for (int var13 = var4; var13 < var5; var13++) {
                  net.minecraft.world.chunk.storage.g var16 = this.dLT[var13 >> 4];
                  if (var16 != null) {
                     var16.z(var1, var13 & 15, var3, 0);
                     this.dLY.Q(new net.minecraft.util.b((this.dMa << 4) + var1, var13, (this.dMb << 4) + var3));
                  }
               }
            }

            int var14 = 15;

            while (var5 > 0 && var14 > 0) {
               int var17 = this.O(var1, --var5, var3);
               if (var17 == 0) {
                  var17 = 1;
               }

               var14 -= var17;
               if (var14 < 0) {
                  var14 = 0;
               }

               net.minecraft.world.chunk.storage.g var10 = this.dLT[var5 >> 4];
               if (var10 != null) {
                  var10.z(var1, var5 & 15, var3, var14);
               }
            }
         }

         int var15 = this.dLZ[var3 << 4 | var1];
         int var18 = var4;
         int var19 = var15;
         if (var15 < var4) {
            var18 = var15;
            var19 = var4;
         }

         if (var15 < this.dMl) {
            this.dMl = var15;
         }

         if (!this.dLY.dGB.awR()) {
            for (ao var12 : ar.dAj) {
               this.y(var6 + var12.att(), var7 + var12.atv(), var18, var19);
            }

            this.y(var6, var7, var18, var19);
         }

         this.dMi = true;
      }
   }

   public int bo(net.minecraft.util.b var1) {
      return this.bp(var1).xK();
   }

   private int O(int var1, int var2, int var3) {
      return this.P(var1, var2, var3).xK();
   }

   private Block P(int var1, int var2, int var3) {
      Block var4 = Blocks.cOs;
      if (var2 >= 0 && var2 >> 4 < this.dLT.length) {
         net.minecraft.world.chunk.storage.g var5 = this.dLT[var2 >> 4];
         if (var5 != null) {
            try {
               var4 = var5.W(var1, var2 & 15, var3);
            } catch (Throwable var8) {
               net.minecraft.crash.a var7 = net.minecraft.crash.a.a(var8, "Getting block");
               throw new cl(var7);
            }
         }
      }

      return var4;
   }

   public Block Q(int var1, int var2, int var3) {
      try {
         return this.P(var1 & 15, var2, var3 & 15);
      } catch (cl var6) {
         net.minecraft.crash.i var5 = var6.aul().eb("Block being got");
         var5.a("Location", new b(this, var1, var2, var3));
         throw var6;
      }
   }

   public Block bp(net.minecraft.util.b var1) {
      try {
         return this.P(var1.xf() & 15, var1.xg(), var1.xj() & 15);
      } catch (cl var4) {
         net.minecraft.crash.i var3 = var4.aul().eb("Block being got");
         var3.a("Location", new c(this, var1));
         throw var4;
      }
   }

   public IBlockState L(net.minecraft.util.b var1) {
      if (this.dLY.agZ() == ap.dHY) {
         IBlockState var7 = null;
         if (var1.xg() == 60) {
            var7 = Blocks.cRN.yz();
         }

         if (var1.xg() == 70) {
            var7 = net.minecraft.world.gen.a.bg(var1.xf(), var1.xj());
         }

         return var7 == null ? Blocks.cOs.yz() : var7;
      } else {
         try {
            if (var1.xg() >= 0 && var1.xg() >> 4 < this.dLT.length) {
               net.minecraft.world.chunk.storage.g var2 = this.dLT[var1.xg() >> 4];
               if (var2 != null) {
                  int var8 = var1.xf() & 15;
                  int var9 = var1.xg() & 15;
                  int var5 = var1.xj() & 15;
                  return var2.V(var8, var9, var5);
               }
            }

            return Blocks.cOs.yz();
         } catch (Throwable var6) {
            net.minecraft.crash.a var3 = net.minecraft.crash.a.a(var6, "Getting block state");
            net.minecraft.crash.i var4 = var3.eb("Block being got");
            var4.a("Location", new d(this, var1));
            throw new cl(var3);
         }
      }
   }

   private int R(int var1, int var2, int var3) {
      if (var2 >> 4 >= this.dLT.length) {
         return 0;
      } else {
         net.minecraft.world.chunk.storage.g var4 = this.dLT[var2 >> 4];
         return var4 != null ? var4.X(var1, var2 & 15, var3) : 0;
      }
   }

   public int bq(net.minecraft.util.b var1) {
      return this.R(var1.xf() & 15, var1.xg(), var1.xj() & 15);
   }

   public IBlockState e(net.minecraft.util.b var1, IBlockState var2) {
      int var3 = var1.xf() & 15;
      int var4 = var1.xg();
      int var5 = var1.xj() & 15;
      int var6 = var5 << 4 | var3;
      if (var4 >= this.dLV[var6] - 1) {
         this.dLV[var6] = -999;
      }

      int var7 = this.dLZ[var6];
      IBlockState var8 = this.L(var1);
      if (var8 == var2) {
         return null;
      } else {
         Block var9 = var2.dg();
         Block var10 = var8.dg();
         net.minecraft.world.chunk.storage.g var11 = this.dLT[var4 >> 4];
         boolean var12 = false;
         if (var11 == null) {
            if (var9 == Blocks.cOs) {
               return null;
            }

            var11 = this.dLT[var4 >> 4] = new net.minecraft.world.chunk.storage.g(var4 >> 4 << 4, !this.dLY.dGB.awR());
            var12 = var4 >= var7;
         }

         var11.b(var3, var4 & 15, var5, var2);
         if (var10 != var9) {
            if (!this.dLY.dGM) {
               var10.d(this.dLY, var1, var8);
            } else if (var10 instanceof ITileEntityProvider) {
               this.dLY.aU(var1);
            }
         }

         if (var11.W(var3, var4 & 15, var5) != var9) {
            return null;
         } else {
            if (var12) {
               this.ayk();
            } else {
               int var13 = var9.xK();
               int var14 = var10.xK();
               aQf.execute(() -> {
                  if (var13 > 0) {
                     if (var4 >= var7) {
                        this.N(var3, var4 + 1, var5);
                     }
                  } else if (var4 == var7 - 1) {
                     this.N(var3, var4, var5);
                  }
               });
               if (var13 != var14 && (var13 < var14 || this.b(net.minecraft.world.g.dFp, var1) > 0 || this.b(net.minecraft.world.g.dFq, var1) > 0)) {
                  this.aX(var3, var5);
               }
            }

            if (var10 instanceof ITileEntityProvider) {
               net.minecraft.tileentity.d var15 = this.a(var1, e.dMx);
               if (var15 != null) {
                  var15.aqG();
               }
            }

            if (!this.dLY.dGM && var10 != var9) {
               var9.c(this.dLY, var1, var2);
            }

            if (var9 instanceof ITileEntityProvider) {
               net.minecraft.tileentity.d var16 = this.a(var1, e.dMx);
               if (var16 == null) {
                  var16 = ((ITileEntityProvider)var9).a(this.dLY, var9.c(var2));
                  this.dLY.a(var1, var16);
               }

               if (var16 != null) {
                  var16.aqG();
               }
            }

            this.dMi = true;
            return var8;
         }
      }
   }

   public int b(net.minecraft.world.g var1, net.minecraft.util.b var2) {
      int var3 = var2.xf() & 15;
      int var4 = var2.xg();
      int var5 = var2.xj() & 15;
      net.minecraft.world.chunk.storage.g var6 = this.dLT[var4 >> 4];
      return var6 == null
         ? (this.aM(var2) ? var1.dFr : 0)
         : (
            var1 == net.minecraft.world.g.dFp
               ? (this.dLY.dGB.awR() ? 0 : var6.Y(var3, var4 & 15, var5))
               : (var1 == net.minecraft.world.g.dFq ? var6.Z(var3, var4 & 15, var5) : var1.dFr)
         );
   }

   public void a(net.minecraft.world.g var1, net.minecraft.util.b var2, int var3) {
      int var4 = var2.xf() & 15;
      int var5 = var2.xg();
      int var6 = var2.xj() & 15;
      net.minecraft.world.chunk.storage.g var7 = this.dLT[var5 >> 4];
      if (var7 == null) {
         var7 = this.dLT[var5 >> 4] = new net.minecraft.world.chunk.storage.g(var5 >> 4 << 4, !this.dLY.dGB.awR());
         this.ayk();
      }

      this.dMi = true;
      if (var1 == net.minecraft.world.g.dFp) {
         if (!this.dLY.dGB.awR()) {
            var7.z(var4, var5 & 15, var6, var3);
         }
      } else if (var1 == net.minecraft.world.g.dFq) {
         var7.A(var4, var5 & 15, var6, var3);
      }
   }

   public int g(net.minecraft.util.b var1, int var2) {
      int var3 = var1.xf() & 15;
      int var4 = var1.xg();
      int var5 = var1.xj() & 15;
      net.minecraft.world.chunk.storage.g var6 = this.dLT[var4 >> 4];
      if (var6 != null) {
         int var7 = this.dLY.dGB.awR() ? 0 : var6.Y(var3, var4 & 15, var5);
         var7 -= var2;
         int var8 = var6.Z(var3, var4 & 15, var5);
         if (var8 > var7) {
            var7 = var8;
         }

         return var7;
      } else {
         return !this.dLY.dGB.awR() && var2 < net.minecraft.world.g.dFp.dFr ? net.minecraft.world.g.dFp.dFr - var2 : 0;
      }
   }

   public void aF(Entity var1) {
      this.dMj = true;
      int var2 = bt.aI(var1.gW / 16.0);
      int var3 = bt.aI(var1.gY / 16.0);
      if (var2 != this.dMa || var3 != this.dMb) {
         dLS.warn("Wrong location! (" + var2 + ", " + var3 + ") should be (" + this.dMa + ", " + this.dMb + "), " + var1, var1);
         var1.Uf();
      }

      int var4 = bt.aI(var1.gX / 16.0);
      if (var4 < 0) {
         var4 = 0;
      }

      if (var4 >= this.dMe.length) {
         var4 = this.dMe.length - 1;
      }

      var1.cwb = true;
      var1.cwc = this.dMa;
      var1.cwd = var4;
      var1.cwe = this.dMb;
      this.dMe[var4].add(var1);
   }

   public void I(Entity var1) {
      this.e(var1, var1.cwd);
   }

   public void e(Entity var1, int var2) {
      if (var2 < 0) {
         var2 = 0;
      }

      if (var2 >= this.dMe.length) {
         var2 = this.dMe.length - 1;
      }

      this.dMe[var2].remove(var1);
   }

   public boolean aM(net.minecraft.util.b var1) {
      int var2 = var1.xf() & 15;
      int var3 = var1.xg();
      int var4 = var1.xj() & 15;
      return var3 >= this.dLZ[var4 << 4 | var2];
   }

   private net.minecraft.tileentity.d br(net.minecraft.util.b var1) {
      Block var2 = this.bp(var1);
      return !var2.xW() ? null : ((ITileEntityProvider)var2).a(this.dLY, this.bq(var1));
   }

   public net.minecraft.tileentity.d a(net.minecraft.util.b var1, e var2) {
      net.minecraft.tileentity.d var3 = this.dMd.get(var1);
      if (var3 == null) {
         if (var2 == e.dMv) {
            var3 = this.br(var1);
            this.dLY.a(var1, var3);
         } else if (var2 == e.dMw) {
            this.dMo.add(var1);
         }
      } else if (var3.aqD()) {
         this.dMd.remove(var1);
         return null;
      }

      return var3;
   }

   public void a(net.minecraft.tileentity.d var1) {
      this.c(var1.AN(), var1);
      if (this.dLX) {
         this.dLY.f(var1);
      }
   }

   public void c(net.minecraft.util.b var1, net.minecraft.tileentity.d var2) {
      var2.n(this.dLY);
      var2.ap(var1);
      if (this.bp(var1) instanceof ITileEntityProvider) {
         if (this.dMd.containsKey(var1)) {
            this.dMd.get(var1).aqE();
         }

         var2.aqF();
         this.dMd.put(var1, var2);
      }
   }

   public void aU(net.minecraft.util.b var1) {
      if (this.dLX) {
         net.minecraft.tileentity.d var2 = this.dMd.remove(var1);
         if (var2 != null) {
            var2.aqE();
         }
      }
   }

   public void UD() {
      this.dLX = true;
      this.dLY.g(this.dMd.values());

      for (int var1 = 0; var1 < this.dMe.length; var1++) {
         for (Entity var3 : this.dMe[var1]) {
            var3.UD();
         }

         this.dLY.h(this.dMe[var1]);
      }
   }

   public void ayl() {
      this.dLX = false;

      for (net.minecraft.tileentity.d var2 : this.dMd.values()) {
         this.dLY.g(var2);
      }

      for (int var3 = 0; var3 < this.dMe.length; var3++) {
         this.dLY.i(this.dMe[var3]);
      }
   }

   public void aym() {
      this.dMi = true;
   }

   public void a(Entity var1, AxisAlignedBB var2, List<Entity> var3, Predicate<? super Entity> var4) {
      int var5 = bt.aI((var2.dwY - 2.0) / 16.0);
      int var6 = bt.aI((var2.dxb + 2.0) / 16.0);
      var5 = bt.F(var5, 0, this.dMe.length - 1);
      var6 = bt.F(var6, 0, this.dMe.length - 1);

      try {
         for (int var7 = var5; var7 <= var6; var7++) {
            if (!this.dMe[var7].isEmpty()) {
               for (Entity var9 : this.dMe[var7]) {
                  if (var9 != null && var9.Ve().q(var2) && var9 != var1) {
                     if (var4 == null || var4.apply(var9)) {
                        var3.add(var9);
                     }

                     Entity[] var10 = var9.UQ();
                     if (var10 != null) {
                        for (Entity var14 : var10) {
                           if (var14 != var1 && var14.Ve().q(var2) && (var4 == null || var4.apply(var14))) {
                              var3.add(var14);
                           }
                        }
                     }
                  }
               }
            }
         }
      } catch (Exception var15) {
         var15.printStackTrace();
      }
   }

   public <T extends Entity> void a(Class<? extends T> var1, AxisAlignedBB var2, List<T> var3, Predicate<? super T> var4) {
      int var5 = bt.aI((var2.dwY - 2.0) / 16.0);
      int var6 = bt.aI((var2.dxb + 2.0) / 16.0);
      var5 = bt.F(var5, 0, this.dMe.length - 1);
      var6 = bt.F(var6, 0, this.dMe.length - 1);

      for (int var7 = var5; var7 <= var6; var7++) {
         for (Entity var9 : this.dMe[var7].q(var1)) {
            if (var9.Ve().q(var2) && (var4 == null || var4.apply(var9))) {
               var3.add(var9);
            }
         }
      }
   }

   public boolean cy(boolean var1) {
      if (var1) {
         if (this.dMj && this.dLY.getTotalWorldTime() != this.dMk || this.dMi) {
            return true;
         }
      } else if (this.dMj && this.dLY.getTotalWorldTime() >= this.dMk + 600L) {
         return true;
      }

      return this.dMi;
   }

   public Random L(long var1) {
      return new Random(
         this.dLY.awp()
               + (long)(this.dMa * this.dMa * 4987142)
               + (long)(this.dMa * 5947611)
               + (long)(this.dMb * this.dMb) * 4392871L
               + (long)(this.dMb * 389711)
            ^ var1
      );
   }

   public boolean isEmpty() {
      return false;
   }

   public void a(h var1, h var2, int var3, int var4) {
      boolean var5 = var1.G(var3, var4 - 1);
      boolean var6 = var1.G(var3 + 1, var4);
      boolean var7 = var1.G(var3, var4 + 1);
      boolean var8 = var1.G(var3 - 1, var4);
      boolean var9 = var1.G(var3 - 1, var4 - 1);
      boolean var10 = var1.G(var3 + 1, var4 + 1);
      boolean var11 = var1.G(var3 - 1, var4 + 1);
      boolean var12 = var1.G(var3 + 1, var4 - 1);
      if (var6 && var7 && var10) {
         if (!this.dMf) {
            var1.a(var2, var3, var4);
         } else {
            var1.a(var2, this, var3, var4);
         }
      }

      if (var8 && var7 && var11) {
         a var13 = var1.J(var3 - 1, var4);
         if (!var13.dMf) {
            var1.a(var2, var3 - 1, var4);
         } else {
            var1.a(var2, var13, var3 - 1, var4);
         }
      }

      if (var5 && var6 && var12) {
         a var14 = var1.J(var3, var4 - 1);
         if (!var14.dMf) {
            var1.a(var2, var3, var4 - 1);
         } else {
            var1.a(var2, var14, var3, var4 - 1);
         }
      }

      if (var9 && var5 && var8) {
         a var15 = var1.J(var3 - 1, var4 - 1);
         if (!var15.dMf) {
            var1.a(var2, var3 - 1, var4 - 1);
         } else {
            var1.a(var2, var15, var3 - 1, var4 - 1);
         }
      }
   }

   public net.minecraft.util.b aS(net.minecraft.util.b var1) {
      int var2 = var1.xf() & 15;
      int var3 = var1.xj() & 15;
      int var4 = var2 | var3 << 4;
      net.minecraft.util.b var5 = new net.minecraft.util.b(var1.xf(), this.dLV[var4], var1.xj());
      if (var5.xg() == -999) {
         int var6 = this.ayh() + 15;
         var5 = new net.minecraft.util.b(var1.xf(), var6, var1.xj());
         int var7 = -1;

         while (var5.xg() > 0 && var7 == -1) {
            Block var8 = this.bp(var5);
            Material var9 = var8.xO();
            if (!var9.Ak() && !var9.Ah()) {
               var5 = var5.arK();
            } else {
               var7 = var5.xg() + 1;
            }
         }

         this.dLV[var4] = var7;
      }

      return new net.minecraft.util.b(var1.xf(), this.dLV[var4], var1.xj());
   }

   public void cz(boolean var1) {
      if (this.dMc && !this.dLY.dGB.awR() && !var1) {
         this.cx(this.dLY.dGM);
      }

      this.dMh = true;
      if (!this.dMg && this.dMf) {
         this.ays();
      }

      while (!this.dMo.isEmpty()) {
         net.minecraft.util.b var2 = this.dMo.poll();
         if (this.a(var2, e.dMx) == null && this.bp(var2).xW()) {
            net.minecraft.tileentity.d var3 = this.br(var2);
            this.dLY.a(var2, var3);
            this.dLY.f(var2, var2);
         }
      }
   }

   public boolean ayn() {
      return this.dMh && this.dMf && this.dMg;
   }

   public net.minecraft.world.b ayo() {
      return new net.minecraft.world.b(this.dMa, this.dMb);
   }

   public boolean aY(int var1, int var2) {
      if (var1 < 0) {
         var1 = 0;
      }

      if (var2 >= 256) {
         var2 = 255;
      }

      for (int var3 = var1; var3 <= var2; var3 += 16) {
         net.minecraft.world.chunk.storage.g var4 = this.dLT[var3 >> 4];
         if (var4 != null && !var4.isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public void a(net.minecraft.world.chunk.storage.g[] var1) {
      if (this.dLT.length != var1.length) {
         dLS.warn("Could not set level chunk sections, array length is " + var1.length + " instead of " + this.dLT.length);
      } else {
         System.arraycopy(var1, 0, this.dLT, 0, this.dLT.length);
      }
   }

   public void a(byte[] var1, int var2, boolean var3) {
      int var4 = 0;
      boolean var5 = !this.dLY.dGB.awR();

      for (int var6 = 0; var6 < this.dLT.length; var6++) {
         if ((var2 & 1 << var6) != 0) {
            if (this.dLT[var6] == null) {
               this.dLT[var6] = new net.minecraft.world.chunk.storage.g(var6 << 4, var5);
            }

            char[] var7 = this.dLT[var6].ayL();

            for (int var8 = 0; var8 < var7.length; var8++) {
               var7[var8] = (char)((var1[var4 + 1] & 255) << 8 | var1[var4] & 255);
               var4 += 2;
            }
         } else if (var3 && this.dLT[var6] != null) {
            this.dLT[var6] = null;
         }
      }

      for (int var9 = 0; var9 < this.dLT.length; var9++) {
         if ((var2 & 1 << var9) != 0 && this.dLT[var9] != null) {
            i var14 = this.dLT[var9].ayM();
            System.arraycopy(var1, var4, var14.ayC(), 0, var14.ayC().length);
            var4 += var14.ayC().length;
         }
      }

      if (var5) {
         for (int var10 = 0; var10 < this.dLT.length; var10++) {
            if ((var2 & 1 << var10) != 0 && this.dLT[var10] != null) {
               i var15 = this.dLT[var10].ayN();
               System.arraycopy(var1, var4, var15.ayC(), 0, var15.ayC().length);
               var4 += var15.ayC().length;
            }
         }
      }

      if (var3) {
         System.arraycopy(var1, var4, this.dLU, 0, this.dLU.length);
         int var11 = var4 + this.dLU.length;
      }

      for (int var12 = 0; var12 < this.dLT.length; var12++) {
         if (this.dLT[var12] != null && (var2 & 1 << var12) != 0) {
            this.dLT[var12].ayK();
         }
      }

      this.dMg = true;
      this.dMf = true;
      this.ayj();

      for (net.minecraft.tileentity.d var16 : this.dMd.values()) {
         var16.aqG();
      }
   }

   public j a(net.minecraft.util.b var1, aj var2) {
      int var3 = var1.xf() & 15;
      int var4 = var1.xj() & 15;
      int var5 = this.dLU[var4 << 4 | var3] & 255;
      if (var5 == 255) {
         j var6 = var2.b(var1, j.dJw);
         var5 = var6.dKE;
         this.dLU[var4 << 4 | var3] = (byte)(var5 & 0xFF);
      }

      j var7 = j.io(var5);
      return var7 == null ? j.dJw : var7;
   }

   public byte[] ayp() {
      return this.dLU;
   }

   public void m(byte[] var1) {
      if (this.dLU.length != var1.length) {
         dLS.warn("Could not set level chunk biomes, array length is " + var1.length + " instead of " + this.dLU.length);
      } else {
         for (int var2 = 0; var2 < this.dLU.length; var2++) {
            this.dLU[var2] = var1[var2];
         }
      }
   }

   public void ayq() {
      this.dMn = 0;
   }

   public void ayr() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(this.dMa << 4, 0, this.dMb << 4);

      for (int var2 = 0; var2 < 8; var2++) {
         if (this.dMn >= 4096) {
            return;
         }

         int var3 = this.dMn % 16;
         int var4 = this.dMn / 16 % 16;
         int var5 = this.dMn / 256;
         this.dMn++;

         for (int var6 = 0; var6 < 16; var6++) {
            net.minecraft.util.b var7 = var1.C(var4, (var3 << 4) + var6, var5);
            boolean var8 = var6 == 0 || var6 == 15 || var4 == 0 || var4 == 15 || var5 == 0 || var5 == 15;
            if (this.dLT[var3] == null && var8 || this.dLT[var3] != null && this.dLT[var3].W(var4, var6, var5).xO() == Material.bhM) {
               for (ao var12 : ao.values()) {
                  net.minecraft.util.b var13 = var7.x(var12);
                  if (this.dLY.L(var13).dg().xM() > 0) {
                     this.dLY.aZ(var13);
                  }
               }

               this.dLY.aZ(var7);
            }
         }
      }
   }

   public void ays() {
      this.dMf = true;
      this.dMg = true;
      net.minecraft.util.b var1 = new net.minecraft.util.b(this.dMa << 4, 0, this.dMb << 4);
      if (!this.dLY.dGB.awR()) {
         if (this.dLY.e(var1.C(-1, 0, -1), var1.C(16, this.dLY.awn(), 16))) {
            label44:
            for (int var2 = 0; var2 < 16; var2++) {
               for (int var3 = 0; var3 < 16; var3++) {
                  if (!this.aZ(var2, var3)) {
                     this.dMg = false;
                     break label44;
                  }
               }
            }

            if (this.dMg) {
               for (ao var6 : ar.dAj) {
                  int var4 = var6.atn() == aq.dAe ? 16 : 1;
                  this.dLY.aK(var1.d(var6, var4)).y(var6.ato());
               }

               this.ayt();
            }
         } else {
            this.dMg = false;
         }
      }
   }

   private void ayt() {
      for (int var1 = 0; var1 < this.dLW.length; var1++) {
         this.dLW[var1] = true;
      }

      this.cx(false);
   }

   private void y(ao var1) {
      if (this.dMf) {
         if (var1 == ao.dzL) {
            for (int var2 = 0; var2 < 16; var2++) {
               this.aZ(15, var2);
            }
         } else if (var1 == ao.dzK) {
            for (int var3 = 0; var3 < 16; var3++) {
               this.aZ(0, var3);
            }
         } else if (var1 == ao.dzJ) {
            for (int var4 = 0; var4 < 16; var4++) {
               this.aZ(var4, 15);
            }
         } else if (var1 == ao.dzI) {
            for (int var5 = 0; var5 < 16; var5++) {
               this.aZ(var5, 0);
            }
         }
      }
   }

   private boolean aZ(int var1, int var2) {
      int var3 = this.ayh();
      boolean var4 = false;
      boolean var5 = false;
      net.minecraft.util.g var6 = new net.minecraft.util.g((this.dMa << 4) + var1, 0, (this.dMb << 4) + var2);

      for (int var7 = var3 + 16 - 1; var7 > this.dLY.awn() || var7 > 0 && !var5; var7--) {
         var6.E(var6.xf(), var7, var6.xj());
         int var8 = this.bo(var6);
         if (var8 == 255 && var6.xg() < this.dLY.awn()) {
            var5 = true;
         }

         if (!var4 && var8 > 0) {
            var4 = true;
         } else if (var4 && var8 == 0 && !this.dLY.aZ(var6)) {
            return false;
         }
      }

      for (int var9 = var6.xg(); var9 > 0; var9--) {
         var6.E(var6.xf(), var9, var6.xj());
         if (this.bp(var6).xM() > 0) {
            this.dLY.aZ(var6);
         }
      }

      return true;
   }

   public boolean isLoaded() {
      return this.dLX;
   }

   public void cA(boolean var1) {
      this.dLX = var1;
   }

   public World df() {
      return this.dLY;
   }

   public int[] ayu() {
      return this.dLZ;
   }

   public void n(int[] var1) {
      if (this.dLZ.length != var1.length) {
         dLS.warn("Could not set level chunk heightmap, array length is " + var1.length + " instead of " + this.dLZ.length);
      } else {
         for (int var2 = 0; var2 < this.dLZ.length; var2++) {
            this.dLZ[var2] = var1[var2];
         }
      }
   }

   public Map<net.minecraft.util.b, net.minecraft.tileentity.d> ayv() {
      return this.dMd;
   }

   public y<Entity>[] ayw() {
      return this.dMe;
   }

   public boolean ayx() {
      return this.dMf;
   }

   public void cB(boolean var1) {
      this.dMf = var1;
   }

   public boolean ayy() {
      return this.dMg;
   }

   public void cC(boolean var1) {
      this.dMg = var1;
   }

   public void cD(boolean var1) {
      this.dMi = var1;
   }

   public void cE(boolean var1) {
      this.dMj = var1;
   }

   public void M(long var1) {
      this.dMk = var1;
   }

   public int ayz() {
      return this.dMl;
   }

   public long ayA() {
      return this.dMm;
   }

   public void N(long var1) {
      this.dMm = var1;
   }
}
