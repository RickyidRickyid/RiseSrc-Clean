package hackclient.rise;

import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBarrier;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockEndPortal;
import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLilyPad;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.BlockPistonExtension;
import net.minecraft.block.BlockPistonMoving;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockSnowBlock;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockWall;
import net.minecraft.block.BlockWeb;

public final class aij {
   private final ArrayList<ail> aRy = new ArrayList<>();
   private ArrayList<aim> aRz = new ArrayList<>();
   private final ArrayList<ail> aRA = new ArrayList<>();
   private final double aRB = 9.5;
   private final boolean aRC = true;
   private final aim aRD;
   private final aim aRE;
   private static final aim[] aRF = new aim[]{new aim(1.0, 0.0, 0.0), new aim(-1.0, 0.0, 0.0), new aim(0.0, 0.0, 1.0), new aim(0.0, 0.0, -1.0)};

   public aij(aim var1, aim var2) {
      this.aRD = var1.o(0.0, 0.0, 0.0).vR();
      this.aRE = var2.o(0.0, 0.0, 0.0).vR();
   }

   public ArrayList<aim> vK() {
      return this.aRz;
   }

   public void vL() {
      this.q(1000, 4);
   }

   public void q(int var1, int var2) {
      this.aRz.clear();
      this.aRy.clear();
      ArrayList var3 = new ArrayList();
      var3.add(this.aRD);
      this.aRy.add(new ail(this.aRD, null, var3, this.aRD.c(this.aRE), 0.0, 0.0));

      label51:
      for (int var4 = 0; var4 < var1; var4++) {
         this.aRy.sort(new aik());
         int var5 = 0;
         if (this.aRy.size() == 0) {
            break;
         }

         for (ail var7 : new ArrayList<>(this.aRy)) {
            if (++var5 <= var2) {
               this.aRy.remove(var7);
               this.aRA.add(var7);

               for (aim var11 : aRF) {
                  aim var12 = var7.vM().d(var11).vR();
                  if (a(var12, false) && this.a(var7, var12, 0.0)) {
                     break label51;
                  }
               }

               aim var13 = var7.vM().o(0.0, 1.0, 0.0).vR();
               if (a(var13, false) && this.a(var7, var13, 0.0)) {
                  break label51;
               }

               aim var14 = var7.vM().o(0.0, -1.0, 0.0).vR();
               if (a(var14, false) && this.a(var7, var14, 0.0)) {
                  break label51;
               }
               continue;
            }
         }
      }

      this.aRA.sort(new aik());
      this.aRz = this.aRA.get(0).vK();
   }

   public static boolean a(aim var0, boolean var1) {
      return a((int)var0.getX(), (int)var0.getY(), (int)var0.getZ(), var1);
   }

   public static boolean a(int var0, int var1, int var2, boolean var3) {
      net.minecraft.util.b var4 = new net.minecraft.util.b(var0, var1 - 1, var2);
      return !s(new net.minecraft.util.b(var0, var1, var2)) && !s(new net.minecraft.util.b(var0, var1 + 1, var2)) && (s(var4) || !var3) && t(var4);
   }

   private static boolean s(net.minecraft.util.b var0) {
      Block var1 = aiv.u(var0);
      return var1.isFullBlock()
         || var1 instanceof BlockSlab
         || var1 instanceof BlockStairs
         || var1 instanceof BlockCactus
         || var1 instanceof BlockChest
         || var1 instanceof BlockEnderChest
         || var1 instanceof BlockSkull
         || var1 instanceof BlockPane
         || var1 instanceof BlockFence
         || var1 instanceof BlockWall
         || var1 instanceof BlockGlass
         || var1 instanceof BlockPistonBase
         || var1 instanceof BlockPistonExtension
         || var1 instanceof BlockPistonMoving
         || var1 instanceof BlockStainedGlass
         || var1 instanceof BlockTrapDoor
         || var1 instanceof BlockEndPortalFrame
         || var1 instanceof BlockEndPortal
         || var1 instanceof BlockBed
         || var1 instanceof BlockWeb
         || var1 instanceof BlockBarrier
         || var1 instanceof BlockLadder
         || var1 instanceof BlockLeaves
         || var1 instanceof BlockSnow
         || var1 instanceof BlockSnowBlock
         || var1 instanceof BlockCarpet
         || var1 instanceof BlockDoor
         || var1 instanceof BlockVine
         || var1 instanceof BlockLilyPad;
   }

   private static boolean t(net.minecraft.util.b var0) {
      Block var1 = net.minecraft.client.d.BL().bkd.L(var0).dg();
      return !(var1 instanceof BlockFence) && !(var1 instanceof BlockWall);
   }

   public ail a(aim var1) {
      for (ail var3 : this.aRA) {
         if (var3.vM().getX() == var1.getX() && var3.vM().getY() == var1.getY() && var3.vM().getZ() == var1.getZ()) {
            return var3;
         }
      }

      for (ail var5 : this.aRy) {
         if (var5.vM().getX() == var1.getX() && var5.vM().getY() == var1.getY() && var5.vM().getZ() == var1.getZ()) {
            return var5;
         }
      }

      return null;
   }

   public boolean a(ail var1, aim var2, double var3) {
      ail var5 = this.a(var2);
      double var6 = var3;
      if (var1 != null) {
         var6 = var3 + var1.vQ();
      }

      if (var5 != null) {
         if (var5.vP() > var3) {
            ArrayList var9 = new ArrayList<>(var1.vK());
            var9.add(var2);
            var5.b(var2);
            var5.a(var1);
            var5.e(var9);
            var5.aa(var2.c(this.aRE));
            var5.ab(var3);
            var5.ac(var6);
         }
      } else {
         if (var2.getX() == this.aRE.getX() && var2.getY() == this.aRE.getY() && var2.getZ() == this.aRE.getZ() || var2.c(this.aRE) <= 9.5) {
            if (var1 != null) {
               this.aRz.clear();
               this.aRz = var1.vK();
               this.aRz.add(var2);
               return true;
            }

            return false;
         }

         ArrayList var8 = new ArrayList<>(var1.vK());
         var8.add(var2);
         this.aRy.add(new ail(var2, var1, var8, var2.c(this.aRE), var3, var6));
      }

      return false;
   }
}
