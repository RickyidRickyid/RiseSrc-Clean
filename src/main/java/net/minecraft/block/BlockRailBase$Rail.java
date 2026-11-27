package net.minecraft.block;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Objects;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockRailBase$Rail {
   private final World bcC;
   private final b bcD;
   private final BlockRailBase bcE;
   private IBlockState bcF;
   private final boolean bcG;
   private final List<b> bcH;

   public BlockRailBase$Rail(BlockRailBase var1, World var2, b var3, IBlockState var4) {
      this.bcI = var1;
      this.bcH = Lists.newArrayList();
      this.bcC = var2;
      this.bcD = var3;
      this.bcF = var4;
      this.bcE = (BlockRailBase)var4.dg();
      BlockRailBase$EnumRailDirection var5 = var4.b(var1.zB());
      this.bcG = this.bcE.bcn;
      this.a(var5);
   }

   private void a(BlockRailBase$EnumRailDirection var1) {
      this.bcH.clear();
      switch (var1) {
         case bco:
            this.bcH.add(this.bcD.arL());
            this.bcH.add(this.bcD.arM());
            break;
         case bcp:
            this.bcH.add(this.bcD.arN());
            this.bcH.add(this.bcD.arO());
            break;
         case bcq:
            this.bcH.add(this.bcD.arN());
            this.bcH.add(this.bcD.arO().arJ());
            break;
         case bcr:
            this.bcH.add(this.bcD.arN().arJ());
            this.bcH.add(this.bcD.arO());
            break;
         case bcs:
            this.bcH.add(this.bcD.arL().arJ());
            this.bcH.add(this.bcD.arM());
            break;
         case bct:
            this.bcH.add(this.bcD.arL());
            this.bcH.add(this.bcD.arM().arJ());
            break;
         case bcu:
            this.bcH.add(this.bcD.arO());
            this.bcH.add(this.bcD.arM());
            break;
         case bcv:
            this.bcH.add(this.bcD.arN());
            this.bcH.add(this.bcD.arM());
            break;
         case bcw:
            this.bcH.add(this.bcD.arN());
            this.bcH.add(this.bcD.arL());
            break;
         case bcx:
            this.bcH.add(this.bcD.arO());
            this.bcH.add(this.bcD.arL());
      }
   }

   private void zE() {
      for (int var1 = 0; var1 < this.bcH.size(); var1++) {
         BlockRailBase$Rail var2 = this.z(this.bcH.get(var1));
         if (var2 != null && var2.a(this)) {
            this.bcH.set(var1, var2.bcD);
         } else {
            this.bcH.remove(var1--);
         }
      }
   }

   private boolean y(b var1) {
      return BlockRailBase.P(this.bcC, var1) || BlockRailBase.P(this.bcC, var1.arJ()) || BlockRailBase.P(this.bcC, var1.arK());
   }

   private BlockRailBase$Rail z(b var1) {
      IBlockState var2 = this.bcC.L(var1);
      if (BlockRailBase.p(var2)) {
         BlockRailBase var8 = this.bcI;
         Objects.requireNonNull(this.bcI);
         return new BlockRailBase$Rail(var8, this.bcC, var1, var2);
      } else {
         b var3 = var1.arJ();
         var2 = this.bcC.L(var3);
         if (BlockRailBase.p(var2)) {
            BlockRailBase var7 = this.bcI;
            Objects.requireNonNull(this.bcI);
            return new BlockRailBase$Rail(var7, this.bcC, var3, var2);
         } else {
            var3 = var1.arK();
            var2 = this.bcC.L(var3);
            BlockRailBase$Rail var10000;
            if (BlockRailBase.p(var2)) {
               BlockRailBase var10002 = this.bcI;
               Objects.requireNonNull(this.bcI);
               var10000 = new BlockRailBase$Rail(var10002, this.bcC, var3, var2);
            } else {
               var10000 = null;
            }

            return var10000;
         }
      }
   }

   private boolean a(BlockRailBase$Rail var1) {
      return this.A(var1.bcD);
   }

   private boolean A(b var1) {
      for (int var2 = 0; var2 < this.bcH.size(); var2++) {
         b var3 = this.bcH.get(var2);
         if (var3.xf() == var1.xf() && var3.xj() == var1.xj()) {
            return true;
         }
      }

      return false;
   }

   protected int zF() {
      int var1 = 0;

      for (ao var3 : ar.dAj) {
         if (this.y(this.bcD.x(var3))) {
            var1++;
         }
      }

      return var1;
   }

   private boolean b(BlockRailBase$Rail var1) {
      return this.a(var1) || this.bcH.size() != 2;
   }

   void c(BlockRailBase$Rail var1) {
      this.bcH.add(var1.bcD);
      b var2 = this.bcD.arL();
      b var3 = this.bcD.arM();
      b var4 = this.bcD.arN();
      b var5 = this.bcD.arO();
      boolean var6 = this.A(var2);
      boolean var7 = this.A(var3);
      boolean var8 = this.A(var4);
      boolean var9 = this.A(var5);
      BlockRailBase$EnumRailDirection var10 = null;
      if (var6 || var7) {
         var10 = BlockRailBase$EnumRailDirection.bco;
      }

      if (var8 || var9) {
         var10 = BlockRailBase$EnumRailDirection.bcp;
      }

      if (!this.bcG) {
         if (var7 && var9 && !var6 && !var8) {
            var10 = BlockRailBase$EnumRailDirection.bcu;
         }

         if (var7 && var8 && !var6 && !var9) {
            var10 = BlockRailBase$EnumRailDirection.bcv;
         }

         if (var6 && var8 && !var7 && !var9) {
            var10 = BlockRailBase$EnumRailDirection.bcw;
         }

         if (var6 && var9 && !var7 && !var8) {
            var10 = BlockRailBase$EnumRailDirection.bcx;
         }
      }

      if (var10 == BlockRailBase$EnumRailDirection.bco) {
         if (BlockRailBase.P(this.bcC, var2.arJ())) {
            var10 = BlockRailBase$EnumRailDirection.bcs;
         }

         if (BlockRailBase.P(this.bcC, var3.arJ())) {
            var10 = BlockRailBase$EnumRailDirection.bct;
         }
      }

      if (var10 == BlockRailBase$EnumRailDirection.bcp) {
         if (BlockRailBase.P(this.bcC, var5.arJ())) {
            var10 = BlockRailBase$EnumRailDirection.bcq;
         }

         if (BlockRailBase.P(this.bcC, var4.arJ())) {
            var10 = BlockRailBase$EnumRailDirection.bcr;
         }
      }

      if (var10 == null) {
         var10 = BlockRailBase$EnumRailDirection.bco;
      }

      this.bcF = this.bcF.a(this.bcE.zB(), var10);
      this.bcC.a(this.bcD, this.bcF, 3);
   }

   private boolean B(b var1) {
      BlockRailBase$Rail var2 = this.z(var1);
      if (var2 == null) {
         return false;
      } else {
         var2.zE();
         return var2.b(this);
      }
   }

   public BlockRailBase$Rail c(boolean var1, boolean var2) {
      b var3 = this.bcD.arL();
      b var4 = this.bcD.arM();
      b var5 = this.bcD.arN();
      b var6 = this.bcD.arO();
      boolean var7 = this.B(var3);
      boolean var8 = this.B(var4);
      boolean var9 = this.B(var5);
      boolean var10 = this.B(var6);
      BlockRailBase$EnumRailDirection var11 = null;
      if ((var7 || var8) && !var9 && !var10) {
         var11 = BlockRailBase$EnumRailDirection.bco;
      }

      if ((var9 || var10) && !var7 && !var8) {
         var11 = BlockRailBase$EnumRailDirection.bcp;
      }

      if (!this.bcG) {
         if (var8 && var10 && !var7 && !var9) {
            var11 = BlockRailBase$EnumRailDirection.bcu;
         }

         if (var8 && var9 && !var7 && !var10) {
            var11 = BlockRailBase$EnumRailDirection.bcv;
         }

         if (var7 && var9 && !var8 && !var10) {
            var11 = BlockRailBase$EnumRailDirection.bcw;
         }

         if (var7 && var10 && !var8 && !var9) {
            var11 = BlockRailBase$EnumRailDirection.bcx;
         }
      }

      if (var11 == null) {
         if (var7 || var8) {
            var11 = BlockRailBase$EnumRailDirection.bco;
         }

         if (var9 || var10) {
            var11 = BlockRailBase$EnumRailDirection.bcp;
         }

         if (!this.bcG) {
            if (var1) {
               if (var8 && var10) {
                  var11 = BlockRailBase$EnumRailDirection.bcu;
               }

               if (var9 && var8) {
                  var11 = BlockRailBase$EnumRailDirection.bcv;
               }

               if (var10 && var7) {
                  var11 = BlockRailBase$EnumRailDirection.bcx;
               }

               if (var7 && var9) {
                  var11 = BlockRailBase$EnumRailDirection.bcw;
               }
            } else {
               if (var7 && var9) {
                  var11 = BlockRailBase$EnumRailDirection.bcw;
               }

               if (var10 && var7) {
                  var11 = BlockRailBase$EnumRailDirection.bcx;
               }

               if (var9 && var8) {
                  var11 = BlockRailBase$EnumRailDirection.bcv;
               }

               if (var8 && var10) {
                  var11 = BlockRailBase$EnumRailDirection.bcu;
               }
            }
         }
      }

      if (var11 == BlockRailBase$EnumRailDirection.bco) {
         if (BlockRailBase.P(this.bcC, var3.arJ())) {
            var11 = BlockRailBase$EnumRailDirection.bcs;
         }

         if (BlockRailBase.P(this.bcC, var4.arJ())) {
            var11 = BlockRailBase$EnumRailDirection.bct;
         }
      }

      if (var11 == BlockRailBase$EnumRailDirection.bcp) {
         if (BlockRailBase.P(this.bcC, var6.arJ())) {
            var11 = BlockRailBase$EnumRailDirection.bcq;
         }

         if (BlockRailBase.P(this.bcC, var5.arJ())) {
            var11 = BlockRailBase$EnumRailDirection.bcr;
         }
      }

      if (var11 == null) {
         var11 = BlockRailBase$EnumRailDirection.bco;
      }

      this.a(var11);
      this.bcF = this.bcF.a(this.bcE.zB(), var11);
      if (var2 || this.bcC.L(this.bcD) != this.bcF) {
         this.bcC.a(this.bcD, this.bcF, 3);

         for (int var12 = 0; var12 < this.bcH.size(); var12++) {
            BlockRailBase$Rail var13 = this.z(this.bcH.get(var12));
            if (var13 != null) {
               var13.zE();
               if (var13.b(this)) {
                  var13.c(this);
               }
            }
         }
      }

      return this;
   }

   public IBlockState zG() {
      return this.bcF;
   }
}
