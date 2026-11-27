package net.minecraft.world;

import com.google.common.base.Predicate;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import de.florianmichael.viamcp.fixes.FixedSoundEngine;
import hackclient.rise.ChatUtil;
import hackclient.rise.FullBrightModule;
import hackclient.rise.aeh;
import hackclient.rise.aep;
import hackclient.rise.ahk;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlab$EnumBlockHalf;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockStairs$EnumHalf;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ar;
import net.minecraft.util.as;
import net.minecraft.util.bi;
import net.minecraft.util.bj;
import net.minecraft.util.bt;
import net.minecraft.util.ce;
import net.minecraft.util.cf;
import net.minecraft.util.cl;
import net.minecraft.world.gen.structure.w;

public abstract class World implements aeh, ahk, Serializable, l {
   private int dGg = 63;
   protected boolean dGh;
   public final ConcurrentLinkedQueue<Entity> dGi = new ConcurrentLinkedQueue<>();
   protected final List<Entity> dGj = Lists.newArrayList();
   public final List<net.minecraft.tileentity.d> dGk = Lists.newArrayList();
   public final List<net.minecraft.tileentity.d> dGl = Lists.newArrayList();
   private final List<net.minecraft.tileentity.d> dGm = Lists.newArrayList();
   private final List<net.minecraft.tileentity.d> dGn = Lists.newArrayList();
   public final List<EntityPlayer> dGo = Lists.newArrayList();
   public final List<Entity> dGp = Lists.newArrayList();
   protected final bj<Entity> dGq = new bj<>();
   private final long dGr = 16777215L;
   private int dGs;
   protected int dGt = new Random().nextInt();
   protected final int dGu = 1013904223;
   protected float dGv;
   protected float dGw;
   protected float dGx;
   protected float dGy;
   private int dGz;
   public final Random dGA = new Random();
   public final ac dGB;
   protected List<o> dGC = Lists.newArrayList();
   protected net.minecraft.world.chunk.h dGD;
   protected final net.minecraft.world.storage.d dGE;
   protected net.minecraft.world.storage.o dGF;
   protected boolean dGG;
   protected net.minecraft.world.storage.h dGH;
   protected net.minecraft.village.e dGI;
   public final net.minecraft.profiler.d dGJ;
   private final Calendar dGK = Calendar.getInstance();
   protected net.minecraft.scoreboard.i dGL = new net.minecraft.scoreboard.i();
   public final boolean dGM;
   protected Set<b> dGN = Sets.newHashSet();
   private int dGO = this.dGA.nextInt(12000);
   protected boolean dGP = true;
   protected boolean dGQ = true;
   private boolean dGR;
   private final net.minecraft.world.border.c dGS;
   int[] dGT = new int[32768];

   protected World(net.minecraft.world.storage.d var1, net.minecraft.world.storage.o var2, ac var3, net.minecraft.profiler.d var4, boolean var5) {
      this.dGE = var1;
      this.dGJ = var4;
      this.dGF = var2;
      this.dGB = var3;
      this.dGM = var5;
      this.dGS = var3.Th();
   }

   public World awa() {
      return this;
   }

   @Override
   public net.minecraft.world.biome.j aF(net.minecraft.util.b var1) {
      if (this.aJ(var1)) {
         net.minecraft.world.chunk.a var2 = this.aK(var1);

         try {
            return var2.a(var1, this.dGB.awb());
         } catch (Throwable var6) {
            net.minecraft.crash.a var4 = net.minecraft.crash.a.a(var6, "Getting biome");
            net.minecraft.crash.i var5 = var4.eb("Coordinates of biome request");
            var5.a("Location", new x(this, var1));
            throw new cl(var4);
         }
      } else {
         return this.dGB.awb().b(var1, net.minecraft.world.biome.j.dJw);
      }
   }

   public net.minecraft.world.biome.aj awb() {
      return this.dGB.awb();
   }

   protected abstract net.minecraft.world.chunk.h Iz();

   public void a(an var1) {
      this.dGF.cJ(true);
   }

   public void awc() {
      this.bd(new net.minecraft.util.b(8, 64, 8));
   }

   public Block aH(net.minecraft.util.b var1) {
      net.minecraft.util.b var2 = new net.minecraft.util.b(var1.xf(), this.awn(), var1.xj());

      while (!this.aG(var2.arJ())) {
         var2 = var2.arJ();
      }

      return this.L(var2).dg();
   }

   private boolean aI(net.minecraft.util.b var1) {
      return var1 == null
         ? false
         : var1.xf() >= -30000000 && var1.xj() >= -30000000 && var1.xf() < 30000000 && var1.xj() < 30000000 && var1.xg() >= 0 && var1.xg() < 256;
   }

   @Override
   public boolean aG(net.minecraft.util.b var1) {
      return this.L(var1).dg().xO() == Material.bhM;
   }

   public boolean aJ(net.minecraft.util.b var1) {
      return this.b(var1, true);
   }

   public boolean b(net.minecraft.util.b var1, boolean var2) {
      return this.aI(var1) && this.e(var1.xf() >> 4, var1.xj() >> 4, var2);
   }

   public boolean f(net.minecraft.util.b var1, int var2) {
      return this.a(var1, var2, true);
   }

   public boolean a(net.minecraft.util.b var1, int var2, boolean var3) {
      return this.a(var1.xf() - var2, var1.xg() - var2, var1.xj() - var2, var1.xf() + var2, var1.xg() + var2, var1.xj() + var2, var3);
   }

   public boolean e(net.minecraft.util.b var1, net.minecraft.util.b var2) {
      return this.a(var1, var2, true);
   }

   public boolean a(net.minecraft.util.b var1, net.minecraft.util.b var2, boolean var3) {
      return this.a(var1.xf(), var1.xg(), var1.xj(), var2.xf(), var2.xg(), var2.xj(), var3);
   }

   public boolean a(w var1) {
      return this.a(var1, true);
   }

   public boolean a(w var1, boolean var2) {
      return this.a(var1.dTR, var1.dTS, var1.dTT, var1.dTU, var1.dTV, var1.dTW, var2);
   }

   private boolean a(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      if (var5 >= 0 && var2 < 256) {
         var1 >>= 4;
         var3 >>= 4;
         var4 >>= 4;
         var6 >>= 4;

         for (int var8 = var1; var8 <= var4; var8++) {
            for (int var9 = var3; var9 <= var6; var9++) {
               if (!this.e(var8, var9, var7)) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean e(int var1, int var2, boolean var3) {
      return this.dGD.G(var1, var2) && (var3 || !this.dGD.J(var1, var2).isEmpty());
   }

   public net.minecraft.world.chunk.a aK(net.minecraft.util.b var1) {
      return this.aN(var1.xf() >> 4, var1.xj() >> 4);
   }

   public net.minecraft.world.chunk.a aN(int var1, int var2) {
      return this.dGD.J(var1, var2);
   }

   public boolean a(net.minecraft.util.b var1, IBlockState var2, int var3) {
      if (!this.aI(var1)) {
         return false;
      } else if (!this.dGM && this.dGF.axo() == ap.dHY) {
         return false;
      } else {
         net.minecraft.world.chunk.a var4 = this.aK(var1);
         Block var5 = var2.dg();
         IBlockState var6 = var4.e(var1, var2);
         if (var6 == null) {
            return false;
         } else {
            Block var7 = var6.dg();
            if (var5.xK() != var7.xK() || var5.xM() != var7.xM()) {
               this.dGJ.fb("checkLight");
               this.aZ(var1);
               this.dGJ.akh();
            }

            if ((var3 & 2) != 0 && (!this.dGM || (var3 & 4) == 0) && var4.ayn()) {
               this.P(var1);
            }

            if (!this.dGM && (var3 & 1) != 0) {
               this.b(var1, var6.dg());
               if (var5.yw()) {
                  this.f(var1, var5);
               }
            }

            return true;
         }
      }
   }

   public boolean aL(net.minecraft.util.b var1) {
      return this.a(var1, Blocks.cOs.yz(), 3);
   }

   public boolean c(net.minecraft.util.b var1, boolean var2) {
      return FixedSoundEngine.destroyBlock(this, var1, var2);
   }

   public boolean d(net.minecraft.util.b var1, IBlockState var2) {
      return this.a(var1, var2, 3);
   }

   public void P(net.minecraft.util.b var1) {
      for (int var2 = 0; var2 < this.dGC.size(); var2++) {
         this.dGC.get(var2).P(var1);
      }
   }

   public void b(net.minecraft.util.b var1, Block var2) {
      if (this.dGF.axo() != ap.dHY) {
         this.c(var1, var2);
      }
   }

   public void x(int var1, int var2, int var3, int var4) {
      if (var3 > var4) {
         int var5 = var4;
         var4 = var3;
         var3 = var5;
      }

      if (!this.dGB.awR()) {
         for (int var6 = var3; var6 <= var4; var6++) {
            this.d(g.dFp, new net.minecraft.util.b(var1, var6, var2));
         }
      }

      this.f(var1, var3, var2, var1, var4, var2);
   }

   public void f(net.minecraft.util.b var1, net.minecraft.util.b var2) {
      this.f(var1.xf(), var1.xg(), var1.xj(), var2.xf(), var2.xg(), var2.xj());
   }

   public void f(int var1, int var2, int var3, int var4, int var5, int var6) {
      for (int var7 = 0; var7 < this.dGC.size(); var7++) {
         this.dGC.get(var7).f(var1, var2, var3, var4, var5, var6);
      }
   }

   public void c(net.minecraft.util.b var1, Block var2) {
      this.d(var1.arN(), var2);
      this.d(var1.arO(), var2);
      this.d(var1.arK(), var2);
      this.d(var1.arJ(), var2);
      this.d(var1.arL(), var2);
      this.d(var1.arM(), var2);
   }

   public void a(net.minecraft.util.b var1, Block var2, net.minecraft.util.ao var3) {
      if (var3 != net.minecraft.util.ao.dzK) {
         this.d(var1.arN(), var2);
      }

      if (var3 != net.minecraft.util.ao.dzL) {
         this.d(var1.arO(), var2);
      }

      if (var3 != net.minecraft.util.ao.dzG) {
         this.d(var1.arK(), var2);
      }

      if (var3 != net.minecraft.util.ao.dzH) {
         this.d(var1.arJ(), var2);
      }

      if (var3 != net.minecraft.util.ao.dzI) {
         this.d(var1.arL(), var2);
      }

      if (var3 != net.minecraft.util.ao.dzJ) {
         this.d(var1.arM(), var2);
      }
   }

   public void d(net.minecraft.util.b var1, Block var2) {
      if (!this.dGM) {
         IBlockState var3 = this.L(var1);

         try {
            var3.dg().a(this, var1, var3, var2);
         } catch (Throwable var7) {
            net.minecraft.crash.a var5 = net.minecraft.crash.a.a(var7, "Exception while updating neighbours");
            net.minecraft.crash.i var6 = var5.eb("Block being updated");
            var6.a("Source block type", new y(this, var2));
            net.minecraft.crash.i.a(var6, var1, var3);
            throw new cl(var5);
         }
      }
   }

   public boolean e(net.minecraft.util.b var1, Block var2) {
      return false;
   }

   public boolean aM(net.minecraft.util.b var1) {
      return this.aK(var1).aM(var1);
   }

   public boolean aN(net.minecraft.util.b var1) {
      if (var1.xg() >= this.awn()) {
         return this.aM(var1);
      } else {
         net.minecraft.util.b var2 = new net.minecraft.util.b(var1.xf(), this.awn(), var1.xj());
         if (!this.aM(var2)) {
            return false;
         } else {
            for (net.minecraft.util.b var4 = var2.arK(); var4.xg() > var1.xg(); var4 = var4.arK()) {
               Block var3 = this.L(var4).dg();
               if (var3.xK() > 0 && !var3.xO().Ah()) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public int aO(net.minecraft.util.b var1) {
      if (var1.xg() < 0) {
         return 0;
      } else {
         if (var1.xg() >= 256) {
            var1 = new net.minecraft.util.b(var1.xf(), 255, var1.xj());
         }

         return this.aK(var1).g(var1, 0);
      }
   }

   public int aP(net.minecraft.util.b var1) {
      return this.d(var1, true);
   }

   public int d(net.minecraft.util.b var1, boolean var2) {
      if (var1.xf() < -30000000 || var1.xj() < -30000000 || var1.xf() >= 30000000 || var1.xj() >= 30000000) {
         return 15;
      } else if (var2 && this.L(var1).dg().xN()) {
         int var8 = this.d(var1.arJ(), false);
         int var4 = this.d(var1.arO(), false);
         int var5 = this.d(var1.arN(), false);
         int var6 = this.d(var1.arM(), false);
         int var7 = this.d(var1.arL(), false);
         if (var4 > var8) {
            var8 = var4;
         }

         if (var5 > var8) {
            var8 = var5;
         }

         if (var6 > var8) {
            var8 = var6;
         }

         if (var7 > var8) {
            var8 = var7;
         }

         return var8;
      } else if (var1.xg() < 0) {
         return 0;
      } else {
         if (var1.xg() >= 256) {
            var1 = new net.minecraft.util.b(var1.xf(), 255, var1.xj());
         }

         net.minecraft.world.chunk.a var3 = this.aK(var1);
         return var3.g(var1, this.dGs);
      }
   }

   public net.minecraft.util.b aQ(net.minecraft.util.b var1) {
      int var2;
      if (var1.xf() >= -30000000 && var1.xj() >= -30000000 && var1.xf() < 30000000 && var1.xj() < 30000000) {
         if (this.e(var1.xf() >> 4, var1.xj() >> 4, true)) {
            var2 = this.aN(var1.xf() >> 4, var1.xj() >> 4).aW(var1.xf() & 15, var1.xj() & 15);
         } else {
            var2 = 0;
         }
      } else {
         var2 = this.awn() + 1;
      }

      return new net.minecraft.util.b(var1.xf(), var2, var1.xj());
   }

   public int aO(int var1, int var2) {
      if (var1 >= -30000000 && var2 >= -30000000 && var1 < 30000000 && var2 < 30000000) {
         if (!this.e(var1 >> 4, var2 >> 4, true)) {
            return 0;
         } else {
            net.minecraft.world.chunk.a var3 = this.aN(var1 >> 4, var2 >> 4);
            return var3.ayz();
         }
      } else {
         return this.awn() + 1;
      }
   }

   public int c(g var1, net.minecraft.util.b var2) {
      if (this.dGB.awR() && var1 == g.dFp) {
         return 0;
      } else {
         if (var2.xg() < 0) {
            var2 = new net.minecraft.util.b(var2.xf(), 0, var2.xj());
         }

         if (!this.aI(var2)) {
            return var1.dFr;
         } else if (!this.aJ(var2)) {
            return var1.dFr;
         } else if (this.L(var2).dg().xN()) {
            int var8 = this.b(var1, var2.arJ());
            int var4 = this.b(var1, var2.arO());
            int var5 = this.b(var1, var2.arN());
            int var6 = this.b(var1, var2.arM());
            int var7 = this.b(var1, var2.arL());
            if (var4 > var8) {
               var8 = var4;
            }

            if (var5 > var8) {
               var8 = var5;
            }

            if (var6 > var8) {
               var8 = var6;
            }

            if (var7 > var8) {
               var8 = var7;
            }

            return var8;
         } else {
            net.minecraft.world.chunk.a var3 = this.aK(var2);
            return var3.b(var1, var2);
         }
      }
   }

   public int b(g var1, net.minecraft.util.b var2) {
      if (var2.xg() < 0) {
         var2 = new net.minecraft.util.b(var2.xf(), 0, var2.xj());
      }

      if (!this.aI(var2)) {
         return var1.dFr;
      } else if (!this.aJ(var2)) {
         return var1.dFr;
      } else {
         net.minecraft.world.chunk.a var3 = this.aK(var2);
         return var3.b(var1, var2);
      }
   }

   public void a(g var1, net.minecraft.util.b var2, int var3) {
      if (this.aI(var2) && this.aJ(var2)) {
         net.minecraft.world.chunk.a var4 = this.aK(var2);
         var4.a(var1, var2, var3);
         this.Q(var2);
      }
   }

   public void Q(net.minecraft.util.b var1) {
      for (int var2 = 0; var2 < this.dGC.size(); var2++) {
         this.dGC.get(var2).Q(var1);
      }
   }

   @Override
   public int b(net.minecraft.util.b var1, int var2) {
      int var3 = this.c(g.dFp, var1);
      int var4 = this.c(g.dFq, var1);
      if (var4 < var2) {
         var4 = var2;
      }

      return var3 << 20 | var4 << 4;
   }

   public float aR(net.minecraft.util.b var1) {
      return this.dGB.awS()[this.aP(var1)];
   }

   @Override
   public IBlockState L(net.minecraft.util.b var1) {
      if (!this.aI(var1)) {
         return Blocks.cOs.yz();
      } else {
         net.minecraft.world.chunk.a var2 = this.aK(var1);
         return var2.L(var1);
      }
   }

   public boolean awd() {
      return this.dGs < 4;
   }

   public ce d(Vec3 var1, Vec3 var2) {
      return this.a(var1, var2, false, false, false);
   }

   public ce a(Vec3 var1, Vec3 var2, boolean var3) {
      return this.a(var1, var2, var3, false, false);
   }

   public ce a(Vec3 var1, Vec3 var2, boolean var3, boolean var4, boolean var5) {
      if (Double.isNaN(var1.dDW) || Double.isNaN(var1.dDX) || Double.isNaN(var1.dDY)) {
         return null;
      } else if (!Double.isNaN(var2.dDW) && !Double.isNaN(var2.dDX) && !Double.isNaN(var2.dDY)) {
         int var6 = bt.aI(var2.dDW);
         int var7 = bt.aI(var2.dDX);
         int var8 = bt.aI(var2.dDY);
         int var9 = bt.aI(var1.dDW);
         int var10 = bt.aI(var1.dDX);
         int var11 = bt.aI(var1.dDY);
         net.minecraft.util.b var12 = new net.minecraft.util.b(var9, var10, var11);
         IBlockState var13 = this.L(var12);
         Block var14 = var13.dg();
         if ((!var4 || var14.a(this, var12, var13) != null) && var14.a(var13, var3)) {
            ce var15 = var14.a(this, var12, var1, var2);
            if (var15 != null) {
               return var15;
            }
         }

         ce var43 = null;
         int var16 = 200;

         while (var16-- >= 0) {
            if (Double.isNaN(var1.dDW) || Double.isNaN(var1.dDX) || Double.isNaN(var1.dDY)) {
               return null;
            }

            if (var9 == var6 && var10 == var7 && var11 == var8) {
               return var5 ? var43 : null;
            }

            boolean var17 = true;
            boolean var18 = true;
            boolean var19 = true;
            double var20 = 999.0;
            double var22 = 999.0;
            double var24 = 999.0;
            if (var6 > var9) {
               var20 = (double)var9 + 1.0;
            } else if (var6 < var9) {
               var20 = (double)var9 + 0.0;
            } else {
               var17 = false;
            }

            if (var7 > var10) {
               var22 = (double)var10 + 1.0;
            } else if (var7 < var10) {
               var22 = (double)var10 + 0.0;
            } else {
               var18 = false;
            }

            if (var8 > var11) {
               var24 = (double)var11 + 1.0;
            } else if (var8 < var11) {
               var24 = (double)var11 + 0.0;
            } else {
               var19 = false;
            }

            double var26 = 999.0;
            double var28 = 999.0;
            double var30 = 999.0;
            double var32 = var2.dDW - var1.dDW;
            double var34 = var2.dDX - var1.dDX;
            double var36 = var2.dDY - var1.dDY;
            if (var17) {
               var26 = (var20 - var1.dDW) / var32;
            }

            if (var18) {
               var28 = (var22 - var1.dDX) / var34;
            }

            if (var19) {
               var30 = (var24 - var1.dDY) / var36;
            }

            if (var26 == -0.0) {
               var26 = -1.0E-4;
            }

            if (var28 == -0.0) {
               var28 = -1.0E-4;
            }

            if (var30 == -0.0) {
               var30 = -1.0E-4;
            }

            net.minecraft.util.ao var38;
            if (var26 < var28 && var26 < var30) {
               var38 = var6 > var9 ? net.minecraft.util.ao.dzK : net.minecraft.util.ao.dzL;
               var1 = new Vec3(var20, var1.dDX + var34 * var26, var1.dDY + var36 * var26);
            } else if (var28 < var30) {
               var38 = var7 > var10 ? net.minecraft.util.ao.dzG : net.minecraft.util.ao.dzH;
               var1 = new Vec3(var1.dDW + var32 * var28, var22, var1.dDY + var36 * var28);
            } else {
               var38 = var8 > var11 ? net.minecraft.util.ao.dzI : net.minecraft.util.ao.dzJ;
               var1 = new Vec3(var1.dDW + var32 * var30, var1.dDX + var34 * var30, var24);
            }

            var9 = bt.aI(var1.dDW) - (var38 == net.minecraft.util.ao.dzL ? 1 : 0);
            var10 = bt.aI(var1.dDX) - (var38 == net.minecraft.util.ao.dzH ? 1 : 0);
            var11 = bt.aI(var1.dDY) - (var38 == net.minecraft.util.ao.dzJ ? 1 : 0);
            var12 = new net.minecraft.util.b(var9, var10, var11);
            IBlockState var39 = this.L(var12);
            Block var40 = var39.dg();
            if (!var4 || var40.a(this, var12, var39) != null) {
               if (var40.a(var39, var3)) {
                  ce var41 = var40.a(this, var12, var1, var2);
                  if (var41 != null) {
                     return var41;
                  }
               } else {
                  var43 = new ce(cf.dCN, var1, var38, var12);
               }
            }
         }

         return var5 ? var43 : null;
      } else {
         return null;
      }
   }

   public void a(Entity var1, String var2, float var3, float var4) {
      for (int var5 = 0; var5 < this.dGC.size(); var5++) {
         this.dGC.get(var5).a(var2, var1.gW, var1.gX, var1.gY, var3, var4);
      }
   }

   public void a(EntityPlayer var1, String var2, float var3, float var4) {
      for (int var5 = 0; var5 < this.dGC.size(); var5++) {
         this.dGC.get(var5).a(var1, var2, var1.gW, var1.gX, var1.gY, var3, var4);
      }
   }

   public void a(double var1, double var3, double var5, String var7, float var8, float var9) {
      for (int var10 = 0; var10 < this.dGC.size(); var10++) {
         this.dGC.get(var10).a(var7, var1, var3, var5, var8, var9);
      }
   }

   public void a(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
   }

   public void a(net.minecraft.util.b var1, String var2) {
      for (int var3 = 0; var3 < this.dGC.size(); var3++) {
         this.dGC.get(var3).a(var2, var1);
      }
   }

   public void a(as var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.a(var1.atK(), var1.atM(), var2, var4, var6, var8, var10, var12, var14);
   }

   public void a(as var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      this.a(var1.atK(), var1.atM() | var2, var3, var5, var7, var9, var11, var13, var15);
   }

   private void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      for (int var16 = 0; var16 < this.dGC.size(); var16++) {
         this.dGC.get(var16).a(var1, var2, var3, var5, var7, var9, var11, var13, var15);
      }
   }

   public boolean az(Entity var1) {
      this.dGp.add(var1);
      return true;
   }

   public boolean H(Entity var1) {
      int var2 = bt.aI(var1.gW / 16.0);
      int var3 = bt.aI(var1.gY / 16.0);
      boolean var4 = var1.cvb;
      if (var1 instanceof EntityPlayer) {
         var4 = true;
      }

      if (!var4 && !this.e(var2, var3, true)) {
         return false;
      } else {
         if (var1 instanceof EntityPlayer var5) {
            this.dGo.add(var5);
            this.awu();
         }

         this.aN(var2, var3).aF(var1);
         this.dGi.add(var1);
         this.J(var1);
         return true;
      }
   }

   protected void J(Entity var1) {
      for (int var2 = 0; var2 < this.dGC.size(); var2++) {
         this.dGC.get(var2).J(var1);
      }
   }

   protected void K(Entity var1) {
      for (int var2 = 0; var2 < this.dGC.size(); var2++) {
         this.dGC.get(var2).K(var1);
      }
   }

   public void I(Entity var1) {
      if (var1.cuY != null) {
         var1.cuY.E(null);
      }

      if (var1.cva != null) {
         var1.E(null);
      }

      var1.Uf();
      if (var1 instanceof EntityPlayer) {
         this.dGo.remove(var1);
         this.awu();
         this.K(var1);
      }
   }

   public void aA(Entity var1) {
      var1.Uf();
      if (var1 instanceof EntityPlayer) {
         this.dGo.remove(var1);
         this.awu();
      }

      int var2 = var1.cwc;
      int var3 = var1.cwe;
      if (var1.cwb && this.e(var2, var3, true)) {
         this.aN(var2, var3).I(var1);
      }

      this.dGi.remove(var1);
      this.K(var1);
   }

   public void a(o var1) {
      this.dGC.add(var1);
   }

   public void b(o var1) {
      this.dGC.remove(var1);
   }

   public List<AxisAlignedBB> a(Entity var1, AxisAlignedBB var2) {
      ArrayList var3 = Lists.newArrayList();
      int var4 = bt.aI(var2.dwX);
      int var5 = bt.aI(var2.dxa + 1.0);
      int var6 = bt.aI(var2.dwY);
      int var7 = bt.aI(var2.dxb + 1.0);
      int var8 = bt.aI(var2.dwZ);
      int var9 = bt.aI(var2.dxc + 1.0);
      net.minecraft.world.border.c var10 = this.Th();
      boolean var11 = var1.Vf();
      boolean var12 = this.a(var10, var1);
      IBlockState var13 = Blocks.cOt.yz();
      net.minecraft.util.g var14 = new net.minecraft.util.g();

      for (int var15 = var4; var15 < var5; var15++) {
         for (int var16 = var8; var16 < var9; var16++) {
            if (this.aJ(var14.E(var15, 64, var16))) {
               for (int var17 = var6 - 1; var17 < var7; var17++) {
                  var14.E(var15, var17, var16);
                  if (var11 && var12) {
                     var1.aH(false);
                  } else if (!var11 && !var12) {
                     var1.aH(true);
                  }

                  IBlockState var18 = var13;
                  if (var10.bm(var14) || !var12) {
                     var18 = this.L(var14);
                  }

                  var18.dg().a(this, var14, var18, var2, var3, var1);
               }
            }
         }
      }

      double var20 = 0.25;
      if (var1 == aHu.bki) {
         List var21 = this.b(var1, var2.af(0.25, 0.25, 0.25));

         for (int var22 = 0; var22 < var21.size(); var22++) {
            if (var1.cuY != var21 && var1.cva != var21) {
               AxisAlignedBB var19 = ((Entity)var21.get(var22)).Jp();
               if (var19 != null && var19.q(var2)) {
                  var3.add(var19);
               }

               var19 = var1.W((Entity)var21.get(var22));
               if (var19 != null && var19.q(var2)) {
                  var3.add(var19);
               }
            }
         }
      }

      return var3;
   }

   public boolean a(net.minecraft.world.border.c var1, Entity var2) {
      double var3 = var1.axY();
      double var5 = var1.axZ();
      double var7 = var1.aya();
      double var9 = var1.ayb();
      if (var2.Vf()) {
         var3++;
         var5++;
         var7--;
         var9--;
      } else {
         var3--;
         var5--;
         var7++;
         var9++;
      }

      return var2.gW > var3 && var2.gW < var7 && var2.gY > var5 && var2.gY < var9;
   }

   public List<AxisAlignedBB> r(AxisAlignedBB var1) {
      ArrayList var2 = Lists.newArrayList();
      int var3 = bt.aI(var1.dwX);
      int var4 = bt.aI(var1.dxa + 1.0);
      int var5 = bt.aI(var1.dwY);
      int var6 = bt.aI(var1.dxb + 1.0);
      int var7 = bt.aI(var1.dwZ);
      int var8 = bt.aI(var1.dxc + 1.0);
      net.minecraft.util.g var9 = new net.minecraft.util.g();

      for (int var10 = var3; var10 < var4; var10++) {
         for (int var11 = var7; var11 < var8; var11++) {
            if (this.aJ(var9.E(var10, 64, var11))) {
               for (int var12 = var5 - 1; var12 < var6; var12++) {
                  var9.E(var10, var12, var11);
                  IBlockState var13;
                  if (var10 >= -30000000 && var10 < 30000000 && var11 >= -30000000 && var11 < 30000000) {
                     var13 = this.L(var9);
                  } else {
                     var13 = Blocks.cOz.yz();
                  }

                  var13.dg().a(this, var9, var13, var1, var2, null);
               }
            }
         }
      }

      return var2;
   }

   public int bR(float var1) {
      float var2 = this.bT(var1);
      float var3 = 1.0F - (bt.bB(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.5F);
      var3 = bt.I(var3, 0.0F, 1.0F);
      var3 = 1.0F - var3;
      var3 = (float)((double)var3 * (1.0 - (double)(this.ca(var1) * 5.0F) / 16.0));
      var3 = (float)((double)var3 * (1.0 - (double)(this.bY(var1) * 5.0F) / 16.0));
      var3 = 1.0F - var3;
      return (int)(var3 * 11.0F);
   }

   public float bS(float var1) {
      float var2 = this.bT(var1);
      float var3 = 1.0F - (bt.bB(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.2F);
      var3 = bt.I(var3, 0.0F, 1.0F);
      var3 = 1.0F - var3;
      var3 = (float)((double)var3 * (1.0 - (double)(this.ca(var1) * 5.0F) / 16.0));
      var3 = (float)((double)var3 * (1.0 - (double)(this.bY(var1) * 5.0F) / 16.0));
      return var3 * 0.8F + 0.2F;
   }

   public Vec3 i(Entity var1, float var2) {
      float var3 = this.bT(var2);
      float var4 = bt.bB(var3 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      var4 = bt.I(var4, 0.0F, 1.0F);
      int var5 = bt.aI(var1.gW);
      int var6 = bt.aI(var1.gX + (double)var1.getEyeHeight());
      int var7 = bt.aI(var1.gY);
      net.minecraft.util.b var8 = new net.minecraft.util.b(var5, var6, var7);
      net.minecraft.world.biome.j var9 = this.aF(var8);
      float var10 = var9.bi(var8);
      int var11 = var9.cc(var10);
      float var12 = (float)(var11 >> 16 & 0xFF) / 255.0F;
      float var13 = (float)(var11 >> 8 & 0xFF) / 255.0F;
      float var14 = (float)(var11 & 0xFF) / 255.0F;
      var12 *= var4;
      var13 *= var4;
      var14 *= var4;
      float var15 = this.ca(var2);
      if (var15 > 0.0F) {
         float var16 = (var12 * 0.3F + var13 * 0.59F + var14 * 0.11F) * 0.6F;
         float var17 = 1.0F - var15 * 0.75F;
         var12 = var12 * var17 + var16 * (1.0F - var17);
         var13 = var13 * var17 + var16 * (1.0F - var17);
         var14 = var14 * var17 + var16 * (1.0F - var17);
      }

      float var23 = this.bY(var2);
      if (var23 > 0.0F) {
         float var24 = (var12 * 0.3F + var13 * 0.59F + var14 * 0.11F) * 0.2F;
         float var18 = 1.0F - var23 * 0.75F;
         var12 = var12 * var18 + var24 * (1.0F - var18);
         var13 = var13 * var18 + var24 * (1.0F - var18);
         var14 = var14 * var18 + var24 * (1.0F - var18);
      }

      if (this.dGz > 0) {
         float var25 = (float)this.dGz - var2;
         if (var25 > 1.0F) {
            var25 = 1.0F;
         }

         var25 *= 0.45F;
         var12 = var12 * (1.0F - var25) + 0.8F * var25;
         var13 = var13 * (1.0F - var25) + 0.8F * var25;
         var14 = var14 * (1.0F - var25) + 1.0F * var25;
      }

      return new Vec3((double)var12, (double)var13, (double)var14);
   }

   public float bT(float var1) {
      return this.dGB.a(this.dGF.getWorldTime(), var1);
   }

   public int awe() {
      return this.dGB.J(this.dGF.getWorldTime());
   }

   public float awf() {
      return ac.dHa[this.dGB.J(this.dGF.getWorldTime())];
   }

   public float bU(float var1) {
      float var2 = this.bT(var1);
      return var2 * (float) Math.PI * 2.0F;
   }

   public Vec3 bV(float var1) {
      float var2 = this.bT(var1);
      float var3 = bt.bB(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      var3 = bt.I(var3, 0.0F, 1.0F);
      float var4 = (float)255L / 255.0F;
      float var5 = (float)255L / 255.0F;
      float var6 = (float)255L / 255.0F;
      float var7 = this.ca(var1);
      if (var7 > 0.0F) {
         float var8 = (var4 * 0.3F + var5 * 0.59F + var6 * 0.11F) * 0.6F;
         float var9 = 1.0F - var7 * 0.95F;
         var4 = var4 * var9 + var8 * (1.0F - var9);
         var5 = var5 * var9 + var8 * (1.0F - var9);
         var6 = var6 * var9 + var8 * (1.0F - var9);
      }

      var4 *= var3 * 0.9F + 0.1F;
      var5 *= var3 * 0.9F + 0.1F;
      var6 *= var3 * 0.85F + 0.15F;
      float var15 = this.bY(var1);
      if (var15 > 0.0F) {
         float var16 = (var4 * 0.3F + var5 * 0.59F + var6 * 0.11F) * 0.2F;
         float var10 = 1.0F - var15 * 0.95F;
         var4 = var4 * var10 + var16 * (1.0F - var10);
         var5 = var5 * var10 + var16 * (1.0F - var10);
         var6 = var6 * var10 + var16 * (1.0F - var10);
      }

      return new Vec3((double)var4, (double)var5, (double)var6);
   }

   public Vec3 bW(float var1) {
      float var2 = this.bT(var1);
      return this.dGB.B(var2, var1);
   }

   public net.minecraft.util.b aS(net.minecraft.util.b var1) {
      return this.aK(var1).aS(var1);
   }

   public net.minecraft.util.b aT(net.minecraft.util.b var1) {
      net.minecraft.world.chunk.a var2 = this.aK(var1);
      net.minecraft.util.b var3 = new net.minecraft.util.b(var1.xf(), var2.ayh() + 16, var1.xj());

      while (var3.xg() >= 0) {
         net.minecraft.util.b var4 = var3.arK();
         Material var5 = var2.bp(var4).xO();
         if (var5.Ak() && var5 != Material.bhV) {
            break;
         }

         var3 = var4;
      }

      return var3;
   }

   public float bX(float var1) {
      float var2 = this.bT(var1);
      float var3 = 1.0F - (bt.bB(var2 * (float) Math.PI * 2.0F) * 2.0F + 0.25F);
      var3 = bt.I(var3, 0.0F, 1.0F);
      return var3 * var3 * 0.5F;
   }

   public void a(net.minecraft.util.b var1, Block var2, int var3) {
   }

   public void a(net.minecraft.util.b var1, Block var2, int var3, int var4) {
   }

   public void b(net.minecraft.util.b var1, Block var2, int var3, int var4) {
   }

   public void awg() {
      this.dGJ.fb("entities");
      FullBrightModule var1 = this.e(FullBrightModule.class);
      if (var1 == null || !var1.isEnabled()) {
         this.dGz = Math.max(0, this.dGz - 1);
      }

      this.dGJ.fb("global");

      for (int var2 = 0; var2 < this.dGp.size(); var2++) {
         Entity var3 = this.dGp.get(var2);

         try {
            var3.aUE++;
            var3.ae++;
            var3.aY++;
            var3.cvN++;
            var3.abP++;
            var3.DY();
         } catch (Throwable var9) {
            net.minecraft.crash.a var5 = net.minecraft.crash.a.a(var9, "Ticking entity");
            net.minecraft.crash.i var6 = var5.eb("Entity being ticked");
            if (var3 == null) {
               var6.b("Entity", "~~NULL~~");
            } else {
               var3.a(var6);
            }

            throw new cl(var5);
         }

         if (var3.cvw) {
            this.dGp.remove(var2--);
         }
      }

      this.dGJ.fd("remove");
      this.dGi.removeAll(this.dGj);

      for (Entity var14 : this.dGj) {
         if (var14 != null) {
            int var4 = var14.cwc;
            int var23 = var14.cwe;
            if (var14.cwb && this.e(var4, var23, true)) {
               this.aN(var4, var23).I(var14);
            }
         }
      }

      for (Entity var15 : this.dGj) {
         this.K(var15);
      }

      this.dGj.clear();
      this.dGJ.fd("regular");

      for (Entity var16 : this.dGi) {
         if (var16 != null && aHu.bki != null) {
            this.aD(var16);
         }
      }

      this.dGJ.fd("blockEntities");
      this.dGR = true;
      Iterator var13 = this.dGl.iterator();

      for (Entity var20 : this.dGi) {
         if (var20 != null && aHu.bki != null) {
            if (var20 instanceof net.minecraft.entity.item.i) {
               var20.cvo = true;
            } else if (var20 != aHu.bki && !var20.isInvisible()) {
               var20.cvo = aep.t(var20);
               var20.cvI = aHu.bki.U(var20);
               if (var20.cvo) {
                  var20.cvp = 0;
               } else {
                  var20.cvp++;
               }
            } else {
               var20.cvo = false;
            }
         }
      }

      while (var13.hasNext()) {
         net.minecraft.tileentity.d var18 = (net.minecraft.tileentity.d)var13.next();
         if (!var18.aqD() && var18.aqA()) {
            net.minecraft.util.b var21 = var18.AN();
            if (this.aJ(var21) && this.dGS.bm(var21)) {
               try {
                  ((bi)var18).jR();
               } catch (Throwable var8) {
                  net.minecraft.crash.a var24 = net.minecraft.crash.a.a(var8, "Ticking block entity");
                  net.minecraft.crash.i var7 = var24.eb("Block entity being ticked");
                  var18.b(var7);
                  throw new cl(var24);
               }
            }
         }

         if (var18.aqD()) {
            var13.remove();
            this.dGk.remove(var18);
            if (this.aJ(var18.AN())) {
               this.aK(var18.AN()).aU(var18.AN());
            }
         }
      }

      this.dGR = false;
      if (!this.dGn.isEmpty()) {
         this.dGl.removeAll(this.dGn);
         this.dGk.removeAll(this.dGn);
         this.dGn.clear();
      }

      this.dGJ.fd("pendingBlockEntities");
      if (!this.dGm.isEmpty()) {
         for (net.minecraft.tileentity.d var22 : this.dGm) {
            if (!var22.aqD()) {
               if (!this.dGk.contains(var22)) {
                  this.f(var22);
               }

               if (this.aJ(var22.AN())) {
                  this.aK(var22.AN()).c(var22.AN(), var22);
               }

               this.P(var22.AN());
            }
         }

         this.dGm.clear();
      }

      this.dGJ.akh();
      this.dGJ.akh();
   }

   public boolean f(net.minecraft.tileentity.d var1) {
      boolean var2 = this.dGk.add(var1);
      if (var2 && var1 instanceof bi) {
         this.dGl.add(var1);
      }

      return var2;
   }

   public void g(Collection<net.minecraft.tileentity.d> var1) {
      if (this.dGR) {
         this.dGm.addAll(var1);
      } else {
         for (net.minecraft.tileentity.d var3 : var1) {
            this.dGk.add(var3);
            if (var3 instanceof bi) {
               this.dGl.add(var3);
            }
         }
      }
   }

   public void aB(Entity var1) {
      this.d(var1, true);
   }

   public void d(Entity var1, boolean var2) {
      int var3 = bt.aI(var1.gW);
      int var4 = bt.aI(var1.gY);
      byte var5 = 32;
      if (!var2 || this.a(var3 - 32, 0, var4 - 32, var3 + 32, 0, var4 + 32, true)) {
         var1.cvF = var1.cvC;
         var1.cvG = var1.cvD;
         var1.cvH = var1.cvE;
         var1.cvC = var1.gW;
         var1.cvD = var1.gX;
         var1.cvE = var1.gY;
         var1.cvh = var1.pn;
         var1.cvj = var1.po;
         if (var2 && var1.cwb) {
            var1.ae++;
            var1.aUE++;
            var1.cvM++;
            var1.cvN++;
            var1.abP++;
            var1.aY++;
            var1.cvO++;
            if (var1.alk.T(60L)) {
               var1.fX = true;
               var1.alk.aX();
            }

            if (var1.cww.T(60L)) {
               var1.cvl = true;
               var1.cww.aX();
            }

            if (var1.cva != null) {
               var1.UG();
            } else {
               var1.DY();
            }
         }

         this.dGJ.fb("chunkCheck");
         if (Double.isNaN(var1.gW) || Double.isInfinite(var1.gW)) {
            var1.gW = var1.cvC;
         }

         if (Double.isNaN(var1.gX) || Double.isInfinite(var1.gX)) {
            var1.gX = var1.cvD;
         }

         if (Double.isNaN(var1.gY) || Double.isInfinite(var1.gY)) {
            var1.gY = var1.cvE;
         }

         if (Double.isNaN((double)var1.po) || Double.isInfinite((double)var1.po)) {
            var1.po = var1.cvj;
         }

         if (Double.isNaN((double)var1.pn) || Double.isInfinite((double)var1.pn)) {
            var1.pn = var1.cvh;
         }

         int var6 = bt.aI(var1.gW / 16.0);
         int var7 = bt.aI(var1.gX / 16.0);
         int var8 = bt.aI(var1.gY / 16.0);
         if (!var1.cwb || var1.cwc != var6 || var1.cwd != var7 || var1.cwe != var8) {
            if (var1.cwb && this.e(var1.cwc, var1.cwe, true)) {
               this.aN(var1.cwc, var1.cwe).e(var1, var1.cwd);
            }

            if (this.e(var6, var8, true)) {
               var1.cwb = true;
               this.aN(var6, var8).aF(var1);
            } else {
               var1.cwb = false;
            }
         }

         this.dGJ.akh();
         if (var2 && var1.cwb && var1.cuY != null) {
            if (!var1.cuY.cvw && var1.cuY.cva == var1) {
               this.aB(var1.cuY);
            } else {
               var1.cuY.cva = null;
               var1.cuY = null;
            }
         }
      }
   }

   public boolean s(AxisAlignedBB var1) {
      return this.a(var1, null);
   }

   public boolean a(AxisAlignedBB var1, Entity var2) {
      List var3 = this.b(null, var1);

      for (int var4 = 0; var4 < var3.size(); var4++) {
         Entity var5 = (Entity)var3.get(var4);
         if (!var5.cvw && var5.cuX && var5 != var2 && (var2 == null || var2.cva != var5 && var2.cuY != var5)) {
            return false;
         }
      }

      return true;
   }

   public boolean t(AxisAlignedBB var1) {
      int var2 = bt.aI(var1.dwX);
      int var3 = bt.aI(var1.dxa);
      int var4 = bt.aI(var1.dwY);
      int var5 = bt.aI(var1.dxb);
      int var6 = bt.aI(var1.dwZ);
      int var7 = bt.aI(var1.dxc);
      net.minecraft.util.g var8 = new net.minecraft.util.g();

      for (int var9 = var2; var9 <= var3; var9++) {
         for (int var10 = var4; var10 <= var5; var10++) {
            for (int var11 = var6; var11 <= var7; var11++) {
               Block var12 = this.L(var8.E(var9, var10, var11)).dg();
               if (var12.xO() != Material.bhM) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean u(AxisAlignedBB var1) {
      int var2 = bt.aI(var1.dwX);
      int var3 = bt.aI(var1.dxa);
      int var4 = bt.aI(var1.dwY);
      int var5 = bt.aI(var1.dxb);
      int var6 = bt.aI(var1.dwZ);
      int var7 = bt.aI(var1.dxc);
      net.minecraft.util.g var8 = new net.minecraft.util.g();

      for (int var9 = var2; var9 <= var3; var9++) {
         for (int var10 = var4; var10 <= var5; var10++) {
            for (int var11 = var6; var11 <= var7; var11++) {
               Block var12 = this.L(var8.E(var9, var10, var11)).dg();
               if (var12.xO().Ah()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean v(AxisAlignedBB var1) {
      int var2 = bt.aI(var1.dwX);
      int var3 = bt.aI(var1.dxa + 1.0);
      int var4 = bt.aI(var1.dwY);
      int var5 = bt.aI(var1.dxb + 1.0);
      int var6 = bt.aI(var1.dwZ);
      int var7 = bt.aI(var1.dxc + 1.0);
      if (this.a(var2, var4, var6, var3, var5, var7, true)) {
         net.minecraft.util.g var8 = new net.minecraft.util.g();

         for (int var9 = var2; var9 < var3; var9++) {
            for (int var10 = var4; var10 < var5; var10++) {
               for (int var11 = var6; var11 < var7; var11++) {
                  Block var12 = this.L(var8.E(var9, var10, var11)).dg();
                  if (var12 == Blocks.cPt || var12 == Blocks.cOC || var12 == Blocks.cOD) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static int a(boolean var0, double var1) {
      return var0 ? bt.aL(var1) : bt.aI(var1 + 1.0);
   }

   private static Vec3 d(Vec3 var0, double var1) {
      return new Vec3(var0.dDW * var1, var0.dDX * var1, var0.dDY * var1);
   }

   public boolean a(AxisAlignedBB var1, Material var2, Entity var3, double var4) {
      boolean var6 = ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13);
      int var7 = bt.aI(var1.dwX);
      int var8 = a(var6, var1.dxa);
      int var9 = bt.aI(var1.dwY);
      int var10 = a(var6, var1.dxb);
      int var11 = bt.aI(var1.dwZ);
      int var12 = a(var6, var1.dxc);
      if (!this.a(var7, var9, var11, var8, var10, var12, true)) {
         return false;
      } else {
         boolean var13 = false;
         double var14 = 0.0;
         int var16 = 0;
         Vec3 var17 = new Vec3(0.0, 0.0, 0.0);
         net.minecraft.util.g var18 = new net.minecraft.util.g();

         for (int var19 = var7; var19 < var8; var19++) {
            for (int var20 = var9; var20 < var10; var20++) {
               for (int var21 = var11; var21 < var12; var21++) {
                  var18.E(var19, var20, var21);
                  IBlockState var22 = this.L(var18);
                  Block var23 = var22.dg();
                  if (var23.xO() == var2) {
                     double var24 = (double)((float)(var20 + 1) - BlockLiquid.bb(var22.b(BlockLiquid.bat)));
                     if (var6 ? var24 >= var1.dwY : (double)var10 >= var24) {
                        var13 = true;
                        var14 = Math.max(var24 - var1.dwY, var14);
                        Vec3 var26 = ((BlockLiquid)var23).n(this, var18);
                        if (var6 && var14 < 0.4) {
                           var26 = d(var26, var14);
                        }

                        var17 = var17.w(var26);
                        var16++;
                     }
                  }
               }
            }
         }

         if ((var6 ? Math.sqrt(var17.t(var17)) : var17.auE()) > 0.0 && var3.UY()) {
            if (var6 && var16 > 0) {
               double var28 = 1.0 / (double)var16;
               var17 = d(var17, var28);
            }

            if (!var6) {
               var17 = var17.auD();
            }

            var17 = d(var17, var4);
            if (var6) {
               double var29 = 0.003;
               double var30 = var29 * 1.5;
               if (Math.abs(var3.uf) < var29 && Math.abs(var3.uh) < var29 && Math.sqrt(var17.t(var17)) < var30) {
                  var17 = d(var17.auD(), var30);
               }
            }

            var3.uf = var3.uf + var17.dDW;
            var3.ug = var3.ug + var17.dDX;
            var3.uh = var3.uh + var17.dDY;
         }

         if (var2 == Material.bhT) {
            var3.cwx = var14;
         }

         if (var2 == Material.bhU) {
            var3.cwy = var14;
         }

         return var13;
      }
   }

   public boolean b(AxisAlignedBB var1, Material var2) {
      int var3 = bt.aI(var1.dwX);
      int var4 = bt.aI(var1.dxa + 1.0);
      int var5 = bt.aI(var1.dwY);
      int var6 = bt.aI(var1.dxb + 1.0);
      int var7 = bt.aI(var1.dwZ);
      int var8 = bt.aI(var1.dxc + 1.0);
      net.minecraft.util.g var9 = new net.minecraft.util.g();

      for (int var10 = var3; var10 < var4; var10++) {
         for (int var11 = var5; var11 < var6; var11++) {
            for (int var12 = var7; var12 < var8; var12++) {
               if (this.L(var9.E(var10, var11, var12)).dg().xO() == var2) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean c(AxisAlignedBB var1, Material var2) {
      int var3 = bt.aI(var1.dwX);
      int var4 = bt.aI(var1.dxa + 1.0);
      int var5 = bt.aI(var1.dwY);
      int var6 = bt.aI(var1.dxb + 1.0);
      int var7 = bt.aI(var1.dwZ);
      int var8 = bt.aI(var1.dxc + 1.0);
      net.minecraft.util.g var9 = new net.minecraft.util.g();

      for (int var10 = var3; var10 < var4; var10++) {
         for (int var11 = var5; var11 < var6; var11++) {
            for (int var12 = var7; var12 < var8; var12++) {
               IBlockState var13 = this.L(var9.E(var10, var11, var12));
               Block var14 = var13.dg();
               if (var14.xO() == var2) {
                  int var15 = var13.b(BlockLiquid.bat);
                  double var16 = (double)(var11 + 1);
                  if (var15 < 8) {
                     var16 = (double)(var11 + 1) - (double)var15 / 8.0;
                  }

                  if (var16 >= var1.dwY) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public h a(Entity var1, double var2, double var4, double var6, float var8, boolean var9) {
      return this.a(var1, var2, var4, var6, var8, false, var9);
   }

   public h a(Entity var1, double var2, double var4, double var6, float var8, boolean var9, boolean var10) {
      h var11 = new h(this, var1, var2, var4, var6, var8, var9, var10);
      var11.avP();
      var11.ct(true);
      return var11;
   }

   public float b(Vec3 var1, AxisAlignedBB var2) {
      double var3 = 1.0 / ((var2.dxa - var2.dwX) * 2.0 + 1.0);
      double var5 = 1.0 / ((var2.dxb - var2.dwY) * 2.0 + 1.0);
      double var7 = 1.0 / ((var2.dxc - var2.dwZ) * 2.0 + 1.0);
      double var9 = (1.0 - Math.floor(1.0 / var3) * var3) / 2.0;
      double var11 = (1.0 - Math.floor(1.0 / var7) * var7) / 2.0;
      if (var3 >= 0.0 && var5 >= 0.0 && var7 >= 0.0) {
         int var13 = 0;
         int var14 = 0;

         for (float var15 = 0.0F; var15 <= 1.0F; var15 = (float)((double)var15 + var3)) {
            for (float var16 = 0.0F; var16 <= 1.0F; var16 = (float)((double)var16 + var5)) {
               for (float var17 = 0.0F; var17 <= 1.0F; var17 = (float)((double)var17 + var7)) {
                  double var18 = var2.dwX + (var2.dxa - var2.dwX) * (double)var15;
                  double var20 = var2.dwY + (var2.dxb - var2.dwY) * (double)var16;
                  double var22 = var2.dwZ + (var2.dxc - var2.dwZ) * (double)var17;
                  if (this.d(new Vec3(var18 + var9, var20, var22 + var11), var1) == null) {
                     var13++;
                  }

                  var14++;
               }
            }
         }

         return (float)var13 / (float)var14;
      } else {
         return 0.0F;
      }
   }

   public boolean a(EntityPlayer var1, net.minecraft.util.b var2, net.minecraft.util.ao var3) {
      var2 = var2.x(var3);
      if (this.L(var2).dg() == Blocks.cPt) {
         this.b(var1, 1004, var2, 0);
         this.aL(var2);
         return true;
      } else {
         return false;
      }
   }

   public String awh() {
      return "All: " + this.dGi.size();
   }

   public String awi() {
      return this.dGD.HY();
   }

   @Override
   public net.minecraft.tileentity.d K(net.minecraft.util.b var1) {
      if (!this.aI(var1)) {
         return null;
      } else {
         net.minecraft.tileentity.d var2 = null;
         if (this.dGR) {
            for (int var3 = 0; var3 < this.dGm.size(); var3++) {
               net.minecraft.tileentity.d var4 = this.dGm.get(var3);
               if (!var4.aqD() && var4.AN().equals(var1)) {
                  var2 = var4;
                  break;
               }
            }
         }

         if (var2 == null) {
            var2 = this.aK(var1).a(var1, net.minecraft.world.chunk.e.dMv);
         }

         if (var2 == null) {
            for (int var5 = 0; var5 < this.dGm.size(); var5++) {
               net.minecraft.tileentity.d var6 = this.dGm.get(var5);
               if (!var6.aqD() && var6.AN().equals(var1)) {
                  var2 = var6;
                  break;
               }
            }
         }

         return var2;
      }
   }

   public void a(net.minecraft.util.b var1, net.minecraft.tileentity.d var2) {
      if (var2 != null && !var2.aqD()) {
         if (this.dGR) {
            var2.ap(var1);
            Iterator var3 = this.dGm.iterator();

            while (var3.hasNext()) {
               try {
                  net.minecraft.tileentity.d var4 = (net.minecraft.tileentity.d)var3.next();
                  if (var4.AN().equals(var1)) {
                     var4.aqE();
                     var3.remove();
                  }
               } catch (Exception var5) {
                  var5.printStackTrace();
               }
            }

            this.dGm.add(var2);
         } else {
            this.f(var2);
            this.aK(var1).c(var1, var2);
         }
      }
   }

   public void aU(net.minecraft.util.b var1) {
      net.minecraft.tileentity.d var2 = this.K(var1);
      if (var2 != null && this.dGR) {
         var2.aqE();
         this.dGm.remove(var2);
      } else {
         if (var2 != null) {
            this.dGm.remove(var2);
            this.dGk.remove(var2);
            this.dGl.remove(var2);
         }

         this.aK(var1).aU(var1);
      }
   }

   public void g(net.minecraft.tileentity.d var1) {
      this.dGn.add(var1);
   }

   public boolean aV(net.minecraft.util.b var1) {
      IBlockState var2 = this.L(var1);
      AxisAlignedBB var3 = var2.dg().a(this, var1, var2);
      return var3 != null && var3.arH() >= 1.0;
   }

   public static boolean v(l var0, net.minecraft.util.b var1) {
      IBlockState var2 = var0.L(var1);
      Block var3 = var2.dg();
      return var3.xO().isOpaque() && var3.xS()
         || (
            var3 instanceof BlockStairs
               ? var2.b(BlockStairs.bey) == BlockStairs$EnumHalf.beF
               : (
                  var3 instanceof BlockSlab
                     ? var2.b(BlockSlab.bem) == BlockSlab$EnumBlockHalf.ben
                     : var3 instanceof BlockHopper || var3 instanceof BlockSnow && var2.b(BlockSnow.ber) == 7
               )
         );
   }

   public boolean e(net.minecraft.util.b var1, boolean var2) {
      if (!this.aI(var1)) {
         return var2;
      } else {
         net.minecraft.world.chunk.a var3 = this.dGD.H(var1);
         if (var3.isEmpty()) {
            return var2;
         } else {
            Block var4 = this.L(var1).dg();
            return var4.xO().isOpaque() && var4.xS();
         }
      }
   }

   public void awj() {
      int var1 = this.bR(1.0F);
      if (var1 != this.dGs) {
         this.dGs = var1;
      }
   }

   public void j(boolean var1, boolean var2) {
      this.dGP = var1;
      this.dGQ = var2;
   }

   public void tick() {
      this.IC();
   }

   protected void awk() {
      if (this.dGF.aww()) {
         this.dGw = 1.0F;
         if (this.dGF.awv()) {
            this.dGy = 1.0F;
         }
      }
   }

   protected void IC() {
      if (!this.dGB.awR() && !this.dGM) {
         int var1 = this.dGF.aAx();
         if (var1 > 0) {
            this.dGF.iS(--var1);
            this.dGF.iQ(this.dGF.awv() ? 1 : 2);
            this.dGF.iR(this.dGF.aww() ? 1 : 2);
         }

         int var2 = this.dGF.aAf();
         if (var2 <= 0) {
            if (this.dGF.awv()) {
               this.dGF.iQ(this.dGA.nextInt(12000) + 3600);
            } else {
               this.dGF.iQ(this.dGA.nextInt(168000) + 12000);
            }
         } else {
            this.dGF.iQ(--var2);
            if (var2 <= 0) {
               this.dGF.cG(!this.dGF.awv());
            }
         }

         this.dGx = this.dGy;
         if (this.dGF.awv()) {
            this.dGy = (float)((double)this.dGy + 0.01);
         } else {
            this.dGy = (float)((double)this.dGy - 0.01);
         }

         this.dGy = bt.I(this.dGy, 0.0F, 1.0F);
         int var3 = this.dGF.aAg();
         if (var3 <= 0) {
            if (this.dGF.aww()) {
               this.dGF.iR(this.dGA.nextInt(12000) + 12000);
            } else {
               this.dGF.iR(this.dGA.nextInt(168000) + 12000);
            }
         } else {
            this.dGF.iR(--var3);
            if (var3 <= 0) {
               this.dGF.cH(!this.dGF.aww());
            }
         }

         this.dGv = this.dGw;
         if (this.dGF.aww()) {
            this.dGw = (float)((double)this.dGw + 0.01);
         } else {
            this.dGw = (float)((double)this.dGw - 0.01);
         }

         this.dGw = bt.I(this.dGw, 0.0F, 1.0F);
      }
   }

   protected void awl() {
      this.dGN.clear();
      this.dGJ.fb("buildList");

      for (int var1 = 0; var1 < this.dGo.size(); var1++) {
         EntityPlayer var2 = this.dGo.get(var1);
         int var3 = bt.aI(var2.gW / 16.0);
         int var4 = bt.aI(var2.gY / 16.0);
         int var5 = this.ID();

         for (int var6 = -var5; var6 <= var5; var6++) {
            for (int var7 = -var5; var7 <= var5; var7++) {
               this.dGN.add(new b(var6 + var3, var7 + var4));
            }
         }
      }

      this.dGJ.akh();
      if (this.dGO > 0) {
         this.dGO--;
      }

      this.dGJ.fb("playerCheckLight");
      if (!this.dGo.isEmpty()) {
         int var8 = this.dGA.nextInt(this.dGo.size());
         EntityPlayer var9 = this.dGo.get(var8);
         int var10 = bt.aI(var9.gW) + this.dGA.nextInt(11) - 5;
         int var11 = bt.aI(var9.gX) + this.dGA.nextInt(11) - 5;
         int var12 = bt.aI(var9.gY) + this.dGA.nextInt(11) - 5;
         this.aZ(new net.minecraft.util.b(var10, var11, var12));
      }

      this.dGJ.akh();
   }

   protected abstract int ID();

   protected void a(int var1, int var2, net.minecraft.world.chunk.a var3) {
      this.dGJ.fd("moodSound");
      if (this.dGO == 0 && !this.dGM) {
         this.dGt = this.dGt * 3 + 1013904223;
         int var4 = this.dGt >> 2;
         int var5 = var4 & 15;
         int var6 = var4 >> 8 & 15;
         int var7 = var4 >> 16 & 0xFF;
         net.minecraft.util.b var8 = new net.minecraft.util.b(var5, var7, var6);
         Block var9 = var3.bp(var8);
         var5 += var1;
         var6 += var2;
         if (var9.xO() == Material.bhM && this.aO(var8) <= this.dGA.nextInt(8) && this.b(g.dFp, var8) <= 0) {
            EntityPlayer var10 = this.o((double)var5 + 0.5, (double)var7 + 0.5, (double)var6 + 0.5, 8.0);
            if (var10 != null && var10.O((double)var5 + 0.5, (double)var7 + 0.5, (double)var6 + 0.5) > 4.0) {
               this.a((double)var5 + 0.5, (double)var7 + 0.5, (double)var6 + 0.5, "ambient.cave.cave", 0.7F, 0.8F + this.dGA.nextFloat() * 0.2F);
               this.dGO = this.dGA.nextInt(12000) + 6000;
            }
         }
      }

      this.dGJ.fd("checkLight");
      var3.ayr();
   }

   protected void IA() {
      this.awl();
   }

   public void a(Block var1, net.minecraft.util.b var2, Random var3) {
      this.dGh = true;
      var1.b(this, var2, this.L(var2), var3);
      this.dGh = false;
   }

   public boolean aW(net.minecraft.util.b var1) {
      return this.f(var1, false);
   }

   public boolean aX(net.minecraft.util.b var1) {
      return this.f(var1, true);
   }

   public boolean f(net.minecraft.util.b var1, boolean var2) {
      net.minecraft.world.biome.j var3 = this.aF(var1);
      float var4 = var3.bi(var1);
      if (var4 > 0.15F) {
         return false;
      } else {
         if (var1.xg() >= 0 && var1.xg() < 256 && this.b(g.dFq, var1) < 10) {
            IBlockState var5 = this.L(var1);
            Block var6 = var5.dg();
            if ((var6 == Blocks.cOB || var6 == Blocks.cOA) && var5.b(BlockLiquid.bat) == 0) {
               if (!var2) {
                  return true;
               }

               boolean var7 = this.aY(var1.arN()) && this.aY(var1.arO()) && this.aY(var1.arL()) && this.aY(var1.arM());
               return !var7;
            }
         }

         return false;
      }
   }

   private boolean aY(net.minecraft.util.b var1) {
      return this.L(var1).dg().xO() == Material.bhT;
   }

   public boolean g(net.minecraft.util.b var1, boolean var2) {
      net.minecraft.world.biome.j var3 = this.aF(var1);
      float var4 = var3.bi(var1);
      if (var4 > 0.15F) {
         return false;
      } else if (!var2) {
         return true;
      } else if (var1.xg() >= 0 && var1.xg() < 256 && this.b(g.dFq, var1) < 10) {
         Block var5 = this.L(var1).dg();
         return var5.xO() == Material.bhM && Blocks.cPZ.d(this, var1);
      } else {
         return false;
      }
   }

   public boolean aZ(net.minecraft.util.b var1) {
      boolean var2 = false;
      if (!this.dGB.awR()) {
         var2 |= this.d(g.dFp, var1);
      }

      return var2 | this.d(g.dFq, var1);
   }

   private int a(net.minecraft.util.b var1, g var2) {
      if (var2 == g.dFp && this.aM(var1)) {
         return 15;
      } else {
         Block var3 = this.L(var1).dg();
         int var4 = var2 == g.dFp ? 0 : var3.xM();
         int var5 = var3.xK();
         if (var5 >= 15 && var3.xM() > 0) {
            var5 = 1;
         }

         if (var5 < 1) {
            var5 = 1;
         }

         if (var5 >= 15) {
            return 0;
         } else if (var4 >= 14) {
            return var4;
         } else {
            for (net.minecraft.util.ao var9 : net.minecraft.util.ao.values()) {
               net.minecraft.util.b var10 = var1.x(var9);
               int var11 = this.b(var2, var10) - var5;
               if (var11 > var4) {
                  var4 = var11;
               }

               if (var4 >= 14) {
                  return var4;
               }
            }

            return var4;
         }
      }
   }

   public boolean d(g var1, net.minecraft.util.b var2) {
      if (!this.a(var2, 17, false)) {
         return false;
      } else {
         int var3 = 0;
         int var4 = 0;
         this.dGJ.fb("getBrightness");
         int var5 = this.b(var1, var2);
         int var6 = this.a(var2, var1);
         int var7 = var2.xf();
         int var8 = var2.xg();
         int var9 = var2.xj();
         if (var6 > var5) {
            this.dGT[var4++] = 133152;
         } else if (var6 < var5) {
            this.dGT[var4++] = 133152 | var5 << 18;

            while (var3 < var4) {
               int var10 = this.dGT[var3++];
               int var11 = (var10 & 63) - 32 + var7;
               int var12 = (var10 >> 6 & 63) - 32 + var8;
               int var13 = (var10 >> 12 & 63) - 32 + var9;
               int var14 = var10 >> 18 & 15;
               net.minecraft.util.b var15 = new net.minecraft.util.b(var11, var12, var13);
               int var16 = this.b(var1, var15);
               if (var16 == var14) {
                  this.a(var1, var15, 0);
                  if (var14 > 0) {
                     int var17 = bt.hN(var11 - var7);
                     int var18 = bt.hN(var12 - var8);
                     int var19 = bt.hN(var13 - var9);
                     if (var17 + var18 + var19 < 17) {
                        net.minecraft.util.g var20 = new net.minecraft.util.g();

                        for (net.minecraft.util.ao var24 : net.minecraft.util.ao.values()) {
                           int var25 = var11 + var24.att();
                           int var26 = var12 + var24.atu();
                           int var27 = var13 + var24.atv();
                           var20.E(var25, var26, var27);
                           int var28 = Math.max(1, this.L(var20).dg().xK());
                           var16 = this.b(var1, var20);
                           if (var16 == var14 - var28 && var4 < this.dGT.length) {
                              this.dGT[var4++] = var25 - var7 + 32 | var26 - var8 + 32 << 6 | var27 - var9 + 32 << 12 | var14 - var28 << 18;
                           }
                        }
                     }
                  }
               }
            }

            var3 = 0;
         }

         this.dGJ.akh();
         this.dGJ.fb("checkedPosition < toCheckCount");

         while (var3 < var4) {
            int var29 = this.dGT[var3++];
            int var30 = (var29 & 63) - 32 + var7;
            int var31 = (var29 >> 6 & 63) - 32 + var8;
            int var32 = (var29 >> 12 & 63) - 32 + var9;
            net.minecraft.util.b var33 = new net.minecraft.util.b(var30, var31, var32);
            int var34 = this.b(var1, var33);
            int var36 = this.a(var33, var1);
            if (var36 != var34) {
               this.a(var1, var33, var36);
               if (var36 > var34) {
                  int var37 = Math.abs(var30 - var7);
                  int var38 = Math.abs(var31 - var8);
                  int var39 = Math.abs(var32 - var9);
                  boolean var40 = var4 < this.dGT.length - 6;
                  if (var37 + var38 + var39 < 17 && var40) {
                     if (this.b(var1, var33.arN()) < var36) {
                        this.dGT[var4++] = var30 - 1 - var7 + 32 + (var31 - var8 + 32 << 6) + (var32 - var9 + 32 << 12);
                     }

                     if (this.b(var1, var33.arO()) < var36) {
                        this.dGT[var4++] = var30 + 1 - var7 + 32 + (var31 - var8 + 32 << 6) + (var32 - var9 + 32 << 12);
                     }

                     if (this.b(var1, var33.arK()) < var36) {
                        this.dGT[var4++] = var30 - var7 + 32 + (var31 - 1 - var8 + 32 << 6) + (var32 - var9 + 32 << 12);
                     }

                     if (this.b(var1, var33.arJ()) < var36) {
                        this.dGT[var4++] = var30 - var7 + 32 + (var31 + 1 - var8 + 32 << 6) + (var32 - var9 + 32 << 12);
                     }

                     if (this.b(var1, var33.arL()) < var36) {
                        this.dGT[var4++] = var30 - var7 + 32 + (var31 - var8 + 32 << 6) + (var32 - 1 - var9 + 32 << 12);
                     }

                     if (this.b(var1, var33.arM()) < var36) {
                        this.dGT[var4++] = var30 - var7 + 32 + (var31 - var8 + 32 << 6) + (var32 + 1 - var9 + 32 << 12);
                     }
                  }
               }
            }
         }

         this.dGJ.akh();
         return true;
      }
   }

   public boolean cu(boolean var1) {
      return false;
   }

   public List<s> a(net.minecraft.world.chunk.a var1, boolean var2) {
      return null;
   }

   public List<s> b(w var1, boolean var2) {
      return null;
   }

   public List<Entity> b(Entity var1, AxisAlignedBB var2) {
      return this.a(var1, var2, net.minecraft.util.ah.dyZ);
   }

   public List<Entity> a(Entity var1, AxisAlignedBB var2, Predicate<? super Entity> var3) {
      ArrayList var4 = Lists.newArrayList();
      int var5 = bt.aI((var2.dwX - 2.0) / 16.0);
      int var6 = bt.aI((var2.dxa + 2.0) / 16.0);
      int var7 = bt.aI((var2.dwZ - 2.0) / 16.0);
      int var8 = bt.aI((var2.dxc + 2.0) / 16.0);

      try {
         for (int var9 = var5; var9 <= var6; var9++) {
            for (int var10 = var7; var10 <= var8; var10++) {
               if (this.e(var9, var10, true)) {
                  this.aN(var9, var10).a(var1, var2, var4, var3);
               }
            }
         }

         return var4;
      } catch (Exception var11) {
         var11.printStackTrace();
         return var4;
      }
   }

   public <T extends Entity> List<T> a(Class<? extends T> var1, Predicate<? super T> var2) {
      ArrayList var3 = Lists.newArrayList();

      for (Entity var5 : this.dGi) {
         if (var1.isAssignableFrom(var5.getClass()) && var2.apply(var5)) {
            var3.add(var5);
         }
      }

      return var3;
   }

   public <T extends Entity> List<T> b(Class<? extends T> var1, Predicate<? super T> var2) {
      ArrayList var3 = Lists.newArrayList();

      for (Entity var5 : this.dGo) {
         if (var1.isAssignableFrom(var5.getClass()) && var2.apply(var5)) {
            var3.add(var5);
         }
      }

      return var3;
   }

   public <T extends Entity> List<T> a(Class<? extends T> var1, AxisAlignedBB var2) {
      return this.a(var1, var2, net.minecraft.util.ah.dyZ);
   }

   public <T extends Entity> List<T> a(Class<? extends T> var1, AxisAlignedBB var2, Predicate<? super T> var3) {
      int var4 = bt.aI((var2.dwX - 2.0) / 16.0);
      int var5 = bt.aI((var2.dxa + 2.0) / 16.0);
      int var6 = bt.aI((var2.dwZ - 2.0) / 16.0);
      int var7 = bt.aI((var2.dxc + 2.0) / 16.0);
      ArrayList var8 = Lists.newArrayList();

      for (int var9 = var4; var9 <= var5; var9++) {
         for (int var10 = var6; var10 <= var7; var10++) {
            if (this.e(var9, var10, true)) {
               this.aN(var9, var10).a(var1, var2, var8, var3);
            }
         }
      }

      return var8;
   }

   public <T extends Entity> T a(Class<? extends T> var1, AxisAlignedBB var2, T var3) {
      List var4 = this.a(var1, var2);
      Entity var5 = null;
      double var6 = Double.MAX_VALUE;

      for (int var8 = 0; var8 < var4.size(); var8++) {
         Entity var9 = (Entity)var4.get(var8);
         if (var9 != var3 && net.minecraft.util.ah.dyZ.apply(var9)) {
            double var10 = var3.U(var9);
            if (var10 <= var6) {
               var5 = var9;
               var6 = var10;
            }
         }
      }

      return (T)var5;
   }

   public Entity cn(int var1) {
      return this.dGq.hE(var1);
   }

   public ConcurrentLinkedQueue<Entity> awm() {
      return this.dGi;
   }

   public void b(net.minecraft.util.b var1, net.minecraft.tileentity.d var2) {
      if (this.aJ(var1)) {
         this.aK(var1).aym();
      }
   }

   public int r(Class<?> var1) {
      int var2 = 0;

      for (Entity var4 : this.dGi) {
         if ((!(var4 instanceof net.minecraft.entity.p) || !((net.minecraft.entity.p)var4).Wa()) && var1.isAssignableFrom(var4.getClass())) {
            var2++;
         }
      }

      return var2;
   }

   public void h(Collection<Entity> var1) {
      this.dGi.addAll(var1);

      for (Entity var3 : var1) {
         this.J(var3);
      }
   }

   public void i(Collection<Entity> var1) {
      this.dGj.addAll(var1);
   }

   public boolean a(Block var1, net.minecraft.util.b var2, boolean var3, net.minecraft.util.ao var4, Entity var5, ItemStack var6) {
      Block var7 = this.L(var2).dg();
      AxisAlignedBB var8 = var3 ? null : var1.a(this, var2, var1.yz());
      return (var8 == null || net.minecraft.client.d.BL().bki.cvK || this.a(var8, var5))
         && (var7.xO() == Material.bic && var1 == Blocks.cRx || var7.xO().Aq() && var1.a(this, var2, var4, var6));
   }

   public int awn() {
      return this.dGg;
   }

   public void id(int var1) {
      this.dGg = var1;
   }

   @Override
   public int i(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      IBlockState var3 = this.L(var1);
      return var3.dg().b(this, var1, var3, var2);
   }

   @Override
   public ap agZ() {
      return this.dGF.axo();
   }

   public int ba(net.minecraft.util.b var1) {
      int var2 = 0;
      var2 = Math.max(var2, this.i(var1.arK(), net.minecraft.util.ao.dzG));
      if (var2 >= 15) {
         return var2;
      } else {
         var2 = Math.max(var2, this.i(var1.arJ(), net.minecraft.util.ao.dzH));
         if (var2 >= 15) {
            return var2;
         } else {
            var2 = Math.max(var2, this.i(var1.arL(), net.minecraft.util.ao.dzI));
            if (var2 >= 15) {
               return var2;
            } else {
               var2 = Math.max(var2, this.i(var1.arM(), net.minecraft.util.ao.dzJ));
               if (var2 >= 15) {
                  return var2;
               } else {
                  var2 = Math.max(var2, this.i(var1.arN(), net.minecraft.util.ao.dzK));
                  return var2 >= 15 ? var2 : Math.max(var2, this.i(var1.arO(), net.minecraft.util.ao.dzL));
               }
            }
         }
      }
   }

   public boolean j(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      return this.k(var1, var2) > 0;
   }

   public int k(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      IBlockState var3 = this.L(var1);
      Block var4 = var3.dg();
      return var4.xQ() ? this.ba(var1) : var4.a(this, var1, var3, var2);
   }

   public boolean bb(net.minecraft.util.b var1) {
      return this.k(var1.arK(), net.minecraft.util.ao.dzG) > 0
         || this.k(var1.arJ(), net.minecraft.util.ao.dzH) > 0
         || this.k(var1.arL(), net.minecraft.util.ao.dzI) > 0
         || this.k(var1.arM(), net.minecraft.util.ao.dzJ) > 0
         || this.k(var1.arN(), net.minecraft.util.ao.dzK) > 0
         || this.k(var1.arO(), net.minecraft.util.ao.dzL) > 0;
   }

   public int bc(net.minecraft.util.b var1) {
      int var2 = 0;

      for (net.minecraft.util.ao var6 : net.minecraft.util.ao.values()) {
         int var7 = this.k(var1.x(var6), var6);
         if (var7 >= 15) {
            return 15;
         }

         if (var7 > var2) {
            var2 = var7;
         }
      }

      return var2;
   }

   public EntityPlayer f(Entity var1, double var2) {
      return this.o(var1.gW, var1.gX, var1.gY, var2);
   }

   public EntityPlayer o(double var1, double var3, double var5, double var7) {
      double var9 = -1.0;
      EntityPlayer var11 = null;

      for (int var12 = 0; var12 < this.dGo.size(); var12++) {
         EntityPlayer var13 = this.dGo.get(var12);
         if (net.minecraft.util.ah.dyZ.apply(var13)) {
            double var14 = var13.O(var1, var3, var5);
            if ((var7 < 0.0 || var14 < var7 * var7) && (var9 == -1.0 || var14 < var9)) {
               var9 = var14;
               var11 = var13;
            }
         }
      }

      return var11;
   }

   public boolean p(double var1, double var3, double var5, double var7) {
      for (int var9 = 0; var9 < this.dGo.size(); var9++) {
         EntityPlayer var10 = this.dGo.get(var9);
         if (net.minecraft.util.ah.dyZ.apply(var10)) {
            double var11 = var10.O(var1, var3, var5);
            if (var7 < 0.0 || var11 < var7 * var7) {
               return true;
            }
         }
      }

      return false;
   }

   public EntityPlayer gB(String var1) {
      for (int var2 = 0; var2 < this.dGo.size(); var2++) {
         EntityPlayer var3 = this.dGo.get(var2);
         if (var1.equals(var3.yH())) {
            return var3;
         }
      }

      return null;
   }

   public EntityPlayer n(UUID var1) {
      for (int var2 = 0; var2 < this.dGo.size(); var2++) {
         EntityPlayer var3 = this.dGo.get(var2);
         if (var1.equals(var3.UX())) {
            return var3;
         }
      }

      return null;
   }

   public void IB() {
   }

   public void awo() {
      this.dGE.awo();
   }

   public void I(long var1) {
      this.dGF.P(var1);
   }

   public long awp() {
      return this.dGF.awp();
   }

   public long getTotalWorldTime() {
      return this.dGF.aAc();
   }

   public long getWorldTime() {
      return this.dGF.getWorldTime();
   }

   public void o(long var1) {
      this.dGF.o(var1);
   }

   public net.minecraft.util.b awq() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(this.dGF.azZ(), this.dGF.aAa(), this.dGF.aAb());
      if (!this.Th().bm(var1)) {
         var1 = this.aQ(new net.minecraft.util.b(this.Th().getCenterX(), 0.0, this.Th().getCenterZ()));
      }

      return var1;
   }

   public void bd(net.minecraft.util.b var1) {
      this.dGF.bx(var1);
   }

   public void aC(Entity var1) {
      int var2 = bt.aI(var1.gW / 16.0);
      int var3 = bt.aI(var1.gY / 16.0);
      byte var4 = 2;

      for (int var5 = var2 - 2; var5 <= var2 + 2; var5++) {
         for (int var6 = var3 - 2; var6 <= var3 + 2; var6++) {
            this.aN(var5, var6);
         }
      }

      if (!this.dGi.contains(var1)) {
         this.dGi.add(var1);
      }
   }

   public boolean a(EntityPlayer var1, net.minecraft.util.b var2) {
      return true;
   }

   public void a(Entity var1, byte var2) {
   }

   public net.minecraft.world.chunk.h awr() {
      return this.dGD;
   }

   public void c(net.minecraft.util.b var1, Block var2, int var3, int var4) {
      var2.a(this, var1, this.L(var1), var3, var4);
   }

   public net.minecraft.world.storage.d aws() {
      return this.dGE;
   }

   public net.minecraft.world.storage.o awt() {
      return this.dGF;
   }

   public i SU() {
      return this.dGF.aAi();
   }

   public void awu() {
   }

   public float bY(float var1) {
      return (this.dGx + (this.dGy - this.dGx) * var1) * this.ca(var1);
   }

   public void bZ(float var1) {
      this.dGx = var1;
      this.dGy = var1;
   }

   public float ca(float var1) {
      return this.dGv + (this.dGw - this.dGv) * var1;
   }

   public void cb(float var1) {
      this.dGv = var1;
      this.dGw = var1;
   }

   public boolean awv() {
      return (double)this.bY(1.0F) > 0.9;
   }

   public boolean aww() {
      return (double)this.ca(1.0F) > 0.2;
   }

   public boolean be(net.minecraft.util.b var1) {
      if (!this.aww()) {
         return false;
      } else if (!this.aM(var1)) {
         return false;
      } else if (this.aS(var1).xg() > var1.xg()) {
         return false;
      } else {
         net.minecraft.world.biome.j var2 = this.aF(var1);
         return !var2.axI() && !this.g(var1, false) && var2.axJ();
      }
   }

   public boolean bf(net.minecraft.util.b var1) {
      net.minecraft.world.biome.j var2 = this.aF(var1);
      return var2.axK();
   }

   public net.minecraft.world.storage.h awx() {
      return this.dGH;
   }

   public void a(String var1, ah var2) {
      this.dGH.b(var1, var2);
   }

   public ah b(Class<? extends ah> var1, String var2) {
      return this.dGH.e(var1, var2);
   }

   public int gC(String var1) {
      return this.dGH.gC(var1);
   }

   public void d(int var1, net.minecraft.util.b var2, int var3) {
      for (int var4 = 0; var4 < this.dGC.size(); var4++) {
         this.dGC.get(var4).a(var1, var2, var3);
      }
   }

   public void e(int var1, net.minecraft.util.b var2, int var3) {
      this.b(null, var1, var2, var3);
   }

   public void b(EntityPlayer var1, int var2, net.minecraft.util.b var3, int var4) {
      try {
         for (int var5 = 0; var5 < this.dGC.size(); var5++) {
            this.dGC.get(var5).a(var1, var2, var3, var4);
         }
      } catch (Throwable var8) {
         net.minecraft.crash.a var6 = net.minecraft.crash.a.a(var8, "Playing level event");
         net.minecraft.crash.i var7 = var6.eb("Level event being played");
         var7.b("Block coordinates", net.minecraft.crash.i.Z(var3));
         var7.b("Event source", var1);
         var7.b("Event type", var2);
         var7.b("Event data", var4);
         throw new cl(var6);
      }
   }

   public int getHeight() {
      return 256;
   }

   public int awy() {
      return this.dGB.awR() ? 128 : 256;
   }

   public Random K(int var1, int var2, int var3) {
      long var4 = (long)var1 * 341873128712L + (long)var2 * 132897987541L + this.awt().awp() + (long)var3;
      this.dGA.setSeed(var4);
      return this.dGA;
   }

   public net.minecraft.util.b b(String var1, net.minecraft.util.b var2) {
      return this.awr().a(this, var1, var2);
   }

   @Override
   public boolean avz() {
      return false;
   }

   public double awz() {
      return 0.0;
   }

   public net.minecraft.crash.i d(net.minecraft.crash.a var1) {
      net.minecraft.crash.i var2 = var1.y("Affected level", 1);
      var2.b("Level name", this.dGF == null ? "????" : this.dGF.alZ());
      var2.a("All players", new z(this));
      var2.a("Chunk stats", new aa(this));

      try {
         this.dGF.c(var2);
      } catch (Throwable var4) {
         var2.a("Level Data Unobtainable", var4);
      }

      return var2;
   }

   public void b(int var1, net.minecraft.util.b var2, int var3) {
      for (int var4 = 0; var4 < this.dGC.size(); var4++) {
         o var5 = this.dGC.get(var4);
         var5.b(var1, var2, var3);
      }
   }

   public void c(int var1, net.minecraft.util.b var2, int var3) {
      for (int var4 = 0; var4 < this.dGC.size(); var4++) {
         o var5 = this.dGC.get(var4);
         var5.c(var1, var2, var3);
      }
   }

   public Calendar awA() {
      if (this.getTotalWorldTime() % 600L == 0L) {
         this.dGK.setTimeInMillis(MinecraftServer.amz());
      }

      return this.dGK;
   }

   public void a(double var1, double var3, double var5, double var7, double var9, double var11, net.minecraft.nbt.n var13) {
   }

   public net.minecraft.scoreboard.i Tp() {
      return this.dGL;
   }

   public void f(net.minecraft.util.b var1, Block var2) {
      for (net.minecraft.util.ao var4 : ar.dAj) {
         net.minecraft.util.b var5 = var1.x(var4);
         if (this.aJ(var5)) {
            IBlockState var6 = this.L(var5);
            if (Blocks.cRB.s(var6.dg())) {
               var6.dg().a(this, var5, var6, var2);
            } else if (var6.dg().xQ()) {
               var5 = var5.x(var4);
               var6 = this.L(var5);
               if (Blocks.cRB.s(var6.dg())) {
                  var6.dg().a(this, var5, var6, var2);
               }
            }
         }
      }
   }

   public e bg(net.minecraft.util.b var1) {
      long var2 = 0L;
      float var4 = 0.0F;
      if (this.aJ(var1)) {
         var4 = this.awf();
         var2 = this.aK(var1).ayA();
      }

      return new e(this.agY(), this.getWorldTime(), var2, var4);
   }

   public f agY() {
      return this.awt().agY();
   }

   public int awB() {
      return this.dGs;
   }

   public void ie(int var1) {
      this.dGs = var1;
   }

   public int awC() {
      return this.dGz;
   }

   public void kw_if(int var1) {
      this.dGz = var1;
   }

   public boolean awD() {
      return this.dGG;
   }

   public net.minecraft.village.e awE() {
      return this.dGI;
   }

   public net.minecraft.world.border.c Th() {
      return this.dGS;
   }

   public boolean aP(int var1, int var2) {
      net.minecraft.util.b var3 = this.awq();
      int var4 = var1 * 16 + 8 - var3.xf();
      int var5 = var2 * 16 + 8 - var3.xj();
      short var6 = 128;
      return var4 >= -128 && var4 <= 128 && var5 >= -128 && var5 <= 128;
   }

   public void aD(Entity var1) {
      if (var1.cva != null) {
         if (!var1.cva.cvw && var1.cva.cuY == var1) {
            return;
         }

         var1.cva.cuY = null;
         var1.cva = null;
      }

      this.dGJ.fb("tick");
      if (!var1.cvw) {
         try {
            this.aB(var1);
         } catch (Throwable var4) {
            var4.printStackTrace();
            ChatUtil.c("Exception when updating entity");
         }
      }

      this.dGJ.akh();
      this.dGJ.fb("remove");
      if (var1.cvw) {
         int var2 = var1.cwc;
         int var3 = var1.cwe;
         if (var1.cwb && this.e(var2, var3, true)) {
            this.aN(var2, var3).I(var1);
         }

         this.dGi.remove(var1);
         this.K(var1);
      }
   }
}
