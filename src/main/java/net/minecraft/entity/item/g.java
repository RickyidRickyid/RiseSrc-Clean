package net.minecraft.entity.item;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ad;
import net.minecraft.util.ao;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class g extends Entity {
   private IBlockState cFB;
   public int cFC;
   public boolean cFD = true;
   private boolean cFE;
   private boolean cFF;
   private int cFG = 40;
   private float cFH = 2.0F;
   public net.minecraft.nbt.n cFI;

   public g(World var1) {
      super(var1);
   }

   public g(World var1, double var2, double var4, double var6, IBlockState var8) {
      super(var1);
      this.cFB = var8;
      this.cuX = true;
      this.p(0.98F, 0.98F);
      this.setPosition(var2, var4, var6);
      this.uf = 0.0;
      this.ug = 0.0;
      this.uh = 0.0;
      this.aTq = var2;
      this.aTr = var4;
      this.aTs = var6;
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   @Override
   protected void Jm() {
   }

   @Override
   public boolean UA() {
      return !this.cvw;
   }

   @Override
   public void DY() {
      Block var1 = this.cFB.dg();
      if (var1.xO() == Material.bhM) {
         this.Uf();
      } else {
         this.aTq = this.gW;
         this.aTr = this.gX;
         this.aTs = this.gY;
         if (this.cFC++ == 0) {
            net.minecraft.util.b var2 = new net.minecraft.util.b(this);
            if (this.bes.L(var2).dg() == var1) {
               this.bes.aL(var2);
            } else if (!this.bes.dGM) {
               this.Uf();
               return;
            }
         }

         this.ug -= 0.04F;
         this.A(this.uf, this.ug, this.uh);
         this.uf *= 0.98F;
         this.ug *= 0.98F;
         this.uh *= 0.98F;
         if (!this.bes.dGM) {
            net.minecraft.util.b var8 = new net.minecraft.util.b(this);
            if (this.aO) {
               this.uf *= 0.7F;
               this.uh *= 0.7F;
               this.ug *= -0.5;
               if (this.bes.L(var8).dg() != Blocks.cPe) {
                  this.Uf();
                  if (!this.cFE) {
                     if (this.bes.a(var1, var8, true, net.minecraft.util.ao.dzH, null, null)
                        && !BlockFalling.C(this.bes, var8.arK())
                        && this.bes.a(var8, this.cFB, 3)) {
                        if (var1 instanceof BlockFalling) {
                           ((BlockFalling)var1).i(this.bes, var8);
                        }

                        if (this.cFI != null && var1 instanceof ITileEntityProvider) {
                           net.minecraft.tileentity.d var3 = this.bes.K(var8);
                           if (var3 != null) {
                              net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
                              var3.b(var4);

                              for (String var6 : this.cFI.afC()) {
                                 net.minecraft.nbt.g var7 = this.cFI.eE(var6);
                                 if (!var6.equals("x") && !var6.equals("y") && !var6.equals("z")) {
                                    var4.b(var6, var7.afs());
                                 }
                              }

                              var3.a(var4);
                              var3.Mi();
                           }
                        }
                     } else if (this.cFD && this.bes.SU().gy("doEntityDrops")) {
                        this.a(new ItemStack(var1, 1, var1.d(this.cFB)), 0.0F);
                     }
                  }
               }
            } else if (this.cFC > 100 && !this.bes.dGM && (var8.xg() < 1 || var8.xg() > 256) || this.cFC > 600) {
               if (this.cFD && this.bes.SU().gy("doEntityDrops")) {
                  this.a(new ItemStack(var1, 1, var1.d(this.cFB)), 0.0F);
               }

               this.Uf();
            }
         }
      }
   }

   @Override
   public void r(float var1, float var2) {
      Block var3 = this.cFB.dg();
      if (this.cFF) {
         int var4 = bt.bM(var1 - 1.0F);
         if (var4 > 0) {
            ArrayList var5 = Lists.newArrayList(this.bes.b(this, this.Ve()));
            boolean var6 = var3 == Blocks.cRx;
            ad var7 = var6 ? ad.dyE : ad.dyF;

            for (Entity var9 : var5) {
               var9.a(var7, (float)Math.min(bt.bL((float)var4 * this.cFH), this.cFG));
            }

            if (var6 && (double)this.tc.nextFloat() < 0.05F + (double)var4 * 0.05) {
               int var10 = this.cFB.b(BlockAnvil.aWq);
               if (++var10 > 2) {
                  this.cFE = true;
               } else {
                  this.cFB = this.cFB.a(BlockAnvil.aWq, var10);
               }
            }
         }
      }
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
      Block var2 = this.cFB != null ? this.cFB.dg() : Blocks.cOs;
      ResourceLocation var3 = Block.aVt.y(var2);
      var1.R("Block", var3 == null ? "" : var3.toString());
      var1.a("Data", (byte)var2.c(this.cFB));
      var1.a("Time", (byte)this.cFC);
      var1.o("DropItem", this.cFD);
      var1.o("HurtEntities", this.cFF);
      var1.a("FallHurtAmount", this.cFH);
      var1.B("FallHurtMax", this.cFG);
      if (this.cFI != null) {
         var1.b("TileEntityData", this.cFI);
      }
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
      int var2 = var1.eH("Data") & 255;
      if (var1.C("Block", 8)) {
         this.cFB = Block.ct(var1.eN("Block")).aM(var2);
      } else if (var1.C("TileID", 99)) {
         this.cFB = Block.aK(var1.eJ("TileID")).aM(var2);
      } else {
         this.cFB = Block.aK(var1.eH("Tile") & 255).aM(var2);
      }

      this.cFC = var1.eH("Time") & 255;
      Block var3 = this.cFB.dg();
      if (var1.C("HurtEntities", 99)) {
         this.cFF = var1.eR("HurtEntities");
         this.cFH = var1.eL("FallHurtAmount");
         this.cFG = var1.eJ("FallHurtMax");
      } else if (var3 == Blocks.cRx) {
         this.cFF = true;
      }

      if (var1.C("DropItem", 99)) {
         this.cFD = var1.eR("DropItem");
      }

      if (var1.C("TileEntityData", 10)) {
         this.cFI = var1.eQ("TileEntityData");
      }

      if (var3 == null || var3.xO() == Material.bhM) {
         this.cFB = Blocks.cOE.yz();
      }
   }

   public World YS() {
      return this.bes;
   }

   public void aW(boolean var1) {
      this.cFF = var1;
   }

   @Override
   public boolean UW() {
      return false;
   }

   @Override
   public void a(net.minecraft.crash.i var1) {
      super.a(var1);
      if (this.cFB != null) {
         Block var2 = this.cFB.dg();
         var1.b("Immitating block ID", Block.i(var2));
         var1.b("Immitating block data", var2.c(this.cFB));
      }
   }

   public IBlockState YT() {
      return this.cFB;
   }
}
