package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.bf;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.bi;

public class j extends aa implements net.minecraft.inventory.ab, bi {
   public static final net.minecraft.potion.a[][] dvx = new net.minecraft.potion.a[][]{
      {net.minecraft.potion.a.djM, net.minecraft.potion.a.djO},
      {net.minecraft.potion.a.djW, net.minecraft.potion.a.djT},
      {net.minecraft.potion.a.djQ},
      {net.minecraft.potion.a.djV}
   };
   private final List<k> dvy = Lists.newArrayList();
   private long dvz;
   private float dvA;
   private boolean dvB;
   private int dvC = -1;
   private int dvD;
   private int dvE;
   private ItemStack dvF;
   private String csv;

   @Override
   public void jR() {
      if (this.bes.getTotalWorldTime() % 80L == 0L) {
         this.aqV();
      }
   }

   public void aqV() {
      this.aqX();
      this.aqW();
   }

   private void aqW() {
      if (this.dvB && this.dvC > 0 && !this.bes.dGM && this.dvD > 0) {
         double var1 = (double)(this.dvC * 10 + 10);
         byte var3 = 0;
         if (this.dvC >= 4 && this.dvD == this.dvE) {
            var3 = 1;
         }

         int var4 = this.bcD.xf();
         int var5 = this.bcD.xg();
         int var6 = this.bcD.xj();
         AxisAlignedBB var7 = new AxisAlignedBB((double)var4, (double)var5, (double)var6, (double)(var4 + 1), (double)(var5 + 1), (double)(var6 + 1))
            .af(var1, var1, var1)
            .ae(0.0, (double)this.bes.getHeight(), 0.0);
         List var8 = this.bes.a(EntityPlayer.class, var7);

         for (EntityPlayer var10 : var8) {
            var10.b(new net.minecraft.potion.d(this.dvD, 180, var3, true, true));
         }

         if (this.dvC >= 4 && this.dvD != this.dvE && this.dvE > 0) {
            for (EntityPlayer var12 : var8) {
               var12.b(new net.minecraft.potion.d(this.dvE, 180, 0, true, true));
            }
         }
      }
   }

   private void aqX() {
      int var1 = this.dvC;
      int var2 = this.bcD.xf();
      int var3 = this.bcD.xg();
      int var4 = this.bcD.xj();
      this.dvC = 0;
      this.dvy.clear();
      this.dvB = true;
      k var5 = new k(net.minecraft.entity.passive.u.a(net.minecraft.item.b.cXS));
      this.dvy.add(var5);
      boolean var6 = true;
      net.minecraft.util.g var7 = new net.minecraft.util.g();

      for (int var8 = var3 + 1; var8 < 256; var8++) {
         IBlockState var9 = this.bes.L(var7.E(var2, var8, var4));
         float[] var10;
         if (var9.dg() == Blocks.cRY) {
            var10 = net.minecraft.entity.passive.u.a(var9.b(BlockStainedGlass.bev));
         } else {
            if (var9.dg() != Blocks.cRZ) {
               if (var9.dg().xK() >= 15 && var9.dg() != Blocks.cOz) {
                  this.dvB = false;
                  this.dvy.clear();
                  break;
               }

               var5.ara();
               continue;
            }

            var10 = net.minecraft.entity.passive.u.a(var9.b(BlockStainedGlassPane.bew));
         }

         if (!var6) {
            var10 = new float[]{(var5.arb()[0] + var10[0]) / 2.0F, (var5.arb()[1] + var10[1]) / 2.0F, (var5.arb()[2] + var10[2]) / 2.0F};
         }

         if (Arrays.equals(var10, var5.arb())) {
            var5.ara();
         } else {
            var5 = new k(var10);
            this.dvy.add(var5);
         }

         var6 = false;
      }

      if (this.dvB) {
         for (int var14 = 1; var14 <= 4; this.dvC = var14++) {
            int var16 = var3 - var14;
            if (var16 < 0) {
               break;
            }

            boolean var18 = true;

            for (int var11 = var2 - var14; var11 <= var2 + var14 && var18; var11++) {
               for (int var12 = var4 - var14; var12 <= var4 + var14; var12++) {
                  Block var13 = this.bes.L(new net.minecraft.util.b(var11, var16, var12)).dg();
                  if (var13 != Blocks.cRl && var13 != Blocks.cPj && var13 != Blocks.cPz && var13 != Blocks.cPk) {
                     var18 = false;
                     break;
                  }
               }
            }

            if (!var18) {
               break;
            }
         }

         if (this.dvC == 0) {
            this.dvB = false;
         }
      }

      if (!this.bes.dGM && this.dvC == 4 && var1 < this.dvC) {
         for (EntityPlayer var17 : this.bes
            .a(
               EntityPlayer.class,
               new AxisAlignedBB((double)var2, (double)var3, (double)var4, (double)var2, (double)(var3 - 4), (double)var4).af(10.0, 5.0, 10.0)
            )) {
            var17.a(net.minecraft.stats.b.dsz);
         }
      }
   }

   public List<k> aqY() {
      return this.dvy;
   }

   public float aqZ() {
      if (!this.dvB) {
         return 0.0F;
      } else {
         int var1 = (int)(this.bes.getTotalWorldTime() - this.dvz);
         this.dvz = this.bes.getTotalWorldTime();
         if (var1 > 1) {
            this.dvA -= (float)var1 / 40.0F;
            if (this.dvA < 0.0F) {
               this.dvA = 0.0F;
            }
         }

         this.dvA += 0.025F;
         if (this.dvA > 1.0F) {
            this.dvA = 1.0F;
         }

         return this.dvA;
      }
   }

   @Override
   public Packet aqC() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      this.b(var1);
      return new bf(this.bcD, 3, var1);
   }

   @Override
   public double aqB() {
      return 65536.0;
   }

   private int hl(int var1) {
      if (var1 >= 0 && var1 < net.minecraft.potion.a.djJ.length && net.minecraft.potion.a.djJ[var1] != null) {
         net.minecraft.potion.a var2 = net.minecraft.potion.a.djJ[var1];
         return var2 != net.minecraft.potion.a.djM
               && var2 != net.minecraft.potion.a.djO
               && var2 != net.minecraft.potion.a.djW
               && var2 != net.minecraft.potion.a.djT
               && var2 != net.minecraft.potion.a.djQ
               && var2 != net.minecraft.potion.a.djV
            ? 0
            : var1;
      } else {
         return 0;
      }
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.dvD = this.hl(var1.eJ("Primary"));
      this.dvE = this.hl(var1.eJ("Secondary"));
      this.dvC = var1.eJ("Levels");
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      var1.B("Primary", this.dvD);
      var1.B("Secondary", this.dvE);
      var1.B("Levels", this.dvC);
   }

   @Override
   public int Zu() {
      return 1;
   }

   @Override
   public ItemStack fi(int var1) {
      return var1 == 0 ? this.dvF : null;
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (var1 != 0 || this.dvF == null) {
         return null;
      } else if (var2 >= this.dvF.dap) {
         ItemStack var3 = this.dvF;
         this.dvF = null;
         return var3;
      } else {
         this.dvF.dap -= var2;
         return new ItemStack(this.dvF.bP(), var2, this.dvF.yP());
      }
   }

   @Override
   public ItemStack fj(int var1) {
      if (var1 == 0 && this.dvF != null) {
         ItemStack var2 = this.dvF;
         this.dvF = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      if (var1 == 0) {
         this.dvF = var2;
      }
   }

   @Override
   public String yH() {
      return this.yI() ? this.csv : "container.beacon";
   }

   @Override
   public boolean yI() {
      return this.csv != null && this.csv.length() > 0;
   }

   public void setName(String var1) {
      this.csv = var1;
   }

   @Override
   public int Zv() {
      return 1;
   }

   @Override
   public boolean v(EntityPlayer var1) {
      return this.bes.K(this.bcD) == this && var1.O((double)this.bcD.xf() + 0.5, (double)this.bcD.xg() + 0.5, (double)this.bcD.xj() + 0.5) <= 64.0;
   }

   @Override
   public void w(EntityPlayer var1) {
   }

   @Override
   public void x(EntityPlayer var1) {
   }

   @Override
   public boolean h(int var1, ItemStack var2) {
      return var2.bP() == Items.cVi || var2.bP() == Items.cSC || var2.bP() == Items.cSE || var2.bP() == Items.cSD;
   }

   @Override
   public String yK() {
      return "minecraft:beacon";
   }

   @Override
   public net.minecraft.inventory.b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new net.minecraft.inventory.c(var1, this);
   }

   @Override
   public int cx(int var1) {
      switch (var1) {
         case 0:
            return this.dvC;
         case 1:
            return this.dvD;
         case 2:
            return this.dvE;
         default:
            return 0;
      }
   }

   @Override
   public void M(int var1, int var2) {
      switch (var1) {
         case 0:
            this.dvC = var2;
            break;
         case 1:
            this.dvD = this.hl(var2);
            break;
         case 2:
            this.dvE = this.hl(var2);
      }
   }

   @Override
   public int Js() {
      return 3;
   }

   @Override
   public void clear() {
      this.dvF = null;
   }

   @Override
   public boolean aE(int var1, int var2) {
      if (var1 == 1) {
         this.aqV();
         return true;
      } else {
         return super.aE(var1, var2);
      }
   }
}
