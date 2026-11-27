package net.optifine;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;

public class an {
   private Entity jN = null;
   private double efp = 0.0;
   private double Rp = -2.1474836E9F;
   private double dcx = -2.1474836E9F;
   private double Rq = -2.1474836E9F;
   private int efq = 0;
   private boolean efr = false;
   private long efs = 0L;
   private Set<net.minecraft.util.b> eft = new HashSet<>();
   private final net.minecraft.util.g efu = new net.minecraft.util.g();

   public an(Entity var1) {
      this.jN = var1;
      this.efp = (double)var1.getEyeHeight();
   }

   public void a(RenderGlobal var1) {
      if (net.minecraft.src.a.apN()) {
         long var2 = System.currentTimeMillis();
         if (var2 < this.efs + 500L) {
            return;
         }

         this.efs = var2;
      }

      double var38 = this.jN.gW - 0.5;
      double var4 = this.jN.gX - 0.5 + this.efp;
      double var6 = this.jN.gY - 0.5;
      int var8 = ao.aH(this.jN);
      double var9 = var38 - this.Rp;
      double var11 = var4 - this.dcx;
      double var13 = var6 - this.Rq;
      double var15 = 0.1;
      if (Math.abs(var9) > 0.1 || Math.abs(var11) > 0.1 || Math.abs(var13) > 0.1 || this.efq != var8) {
         this.Rp = var38;
         this.dcx = var4;
         this.Rq = var6;
         this.efq = var8;
         this.efr = false;
         net.minecraft.client.multiplayer.j var17 = var1.LM();
         if (var17 != null) {
            this.efu.E(bt.aI(var38), bt.aI(var4), bt.aI(var6));
            IBlockState var18 = var17.L(this.efu);
            Block var19 = var18.dg();
            this.efr = var19 == Blocks.cOB;
         }

         HashSet var39 = new HashSet();
         if (var8 > 0) {
            net.minecraft.util.ao var40 = (bt.aI(var38) & 15) >= 8 ? net.minecraft.util.ao.dzL : net.minecraft.util.ao.dzK;
            net.minecraft.util.ao var20 = (bt.aI(var4) & 15) >= 8 ? net.minecraft.util.ao.dzH : net.minecraft.util.ao.dzG;
            net.minecraft.util.ao var21 = (bt.aI(var6) & 15) >= 8 ? net.minecraft.util.ao.dzJ : net.minecraft.util.ao.dzI;
            net.minecraft.util.b var22 = new net.minecraft.util.b(var38, var4, var6);
            RenderChunk var23 = var1.R(var22);
            net.minecraft.util.b var24 = this.a(var23, var22, var40);
            RenderChunk var25 = var1.R(var24);
            net.minecraft.util.b var26 = this.a(var23, var22, var21);
            RenderChunk var27 = var1.R(var26);
            net.minecraft.util.b var28 = this.a(var25, var24, var21);
            RenderChunk var29 = var1.R(var28);
            net.minecraft.util.b var30 = this.a(var23, var22, var20);
            RenderChunk var31 = var1.R(var30);
            net.minecraft.util.b var32 = this.a(var31, var30, var40);
            RenderChunk var33 = var1.R(var32);
            net.minecraft.util.b var34 = this.a(var31, var30, var21);
            RenderChunk var35 = var1.R(var34);
            net.minecraft.util.b var36 = this.a(var33, var32, var21);
            RenderChunk var37 = var1.R(var36);
            this.a(var23, this.eft, var39);
            this.a(var25, this.eft, var39);
            this.a(var27, this.eft, var39);
            this.a(var29, this.eft, var39);
            this.a(var31, this.eft, var39);
            this.a(var33, this.eft, var39);
            this.a(var35, this.eft, var39);
            this.a(var37, this.eft, var39);
         }

         this.b(var1);
         this.eft = var39;
      }
   }

   private net.minecraft.util.b a(RenderChunk var1, net.minecraft.util.b var2, net.minecraft.util.ao var3) {
      return var1 != null ? var1.m(var3) : var2.d(var3, 16);
   }

   private void a(RenderChunk var1, Set<net.minecraft.util.b> var2, Set<net.minecraft.util.b> var3) {
      if (var1 != null) {
         CompiledChunk var4 = var1.Nr();
         if (var4 != null && !var4.isEmpty()) {
            var1.aq(true);
         }

         net.minecraft.util.b var5 = var1.yY();
         if (var2 != null) {
            var2.remove(var5);
         }

         if (var3 != null) {
            var3.add(var5);
         }
      }
   }

   public void b(RenderGlobal var1) {
      for (net.minecraft.util.b var3 : this.eft) {
         RenderChunk var4 = var1.R(var3);
         this.a(var4, null, null);
      }
   }

   public Entity dl() {
      return this.jN;
   }

   public double aBP() {
      return this.Rp;
   }

   public double aBQ() {
      return this.dcx;
   }

   public double aBR() {
      return this.Rq;
   }

   public int aBS() {
      return this.efq;
   }

   public boolean aBT() {
      return this.efr;
   }

   public double aBU() {
      return this.efp;
   }

   @Override
   public String toString() {
      return "Entity: " + this.jN + ", offsetY: " + this.efp;
   }
}
