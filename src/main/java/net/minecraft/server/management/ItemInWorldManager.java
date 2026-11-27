package net.minecraft.server.management;

import hackclient.rise.aeh;
import hackclient.rise.bu;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.e;
import net.minecraft.inventory.ab;
import net.minecraft.item.ItemStack;
import net.minecraft.item.cp;
import net.minecraft.network.play.server.an;
import net.minecraft.network.play.server.bi;
import net.minecraft.network.play.server.bj;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.m;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.ai;
import net.minecraft.world.ao;
import net.minecraft.world.n;

public class ItemInWorldManager implements aeh {
   public World cBe;
   public e dpa;
   private ao bIG = ao.dHM;
   private boolean dpb;
   private int dpc;
   private b dpd = b.dxd;
   private int dpe;
   private boolean dpf;
   private b dpg = b.dxd;
   private int dph;
   private int dpi = -1;

   public ItemInWorldManager(World var1) {
      this.cBe = var1;
   }

   public void a(ao var1) {
      this.bIG = var1;
      var1.a(this.dpa.cLJ);
      this.dpa.Ee();
      this.dpa.cMo.amq().H(new bi(bj.dhP, this.dpa));
   }

   public ao IR() {
      return this.bIG;
   }

   public boolean amS() {
      return this.bIG.axs();
   }

   public boolean amT() {
      return this.bIG.amT();
   }

   public void b(ao var1) {
      if (this.bIG == ao.dHM) {
         this.bIG = var1;
      }

      this.a(this.bIG);
   }

   public void amU() {
      this.dpe++;
      if (this.dpf) {
         int var1 = this.dpe - this.dph;
         Block var2 = this.cBe.L(this.dpg).dg();
         if (var2.xO() == Material.bhM) {
            this.dpf = false;
         } else {
            float var3 = var2.a(this.dpa, this.dpa.bes, this.dpg) * (float)(var1 + 1);
            int var4 = (int)(var3 * 10.0F);
            if (var4 != this.dpi) {
               this.cBe.b(this.dpa.getEntityId(), this.dpg, var4);
               this.dpi = var4;
            }

            if (var3 >= 1.0F) {
               this.dpf = false;
               this.ao(this.dpg);
            }
         }
      } else if (this.dpb) {
         Block var5 = this.cBe.L(this.dpd).dg();
         if (var5.xO() == Material.bhM) {
            this.cBe.b(this.dpa.getEntityId(), this.dpd, -1);
            this.dpi = -1;
            this.dpb = false;
         } else {
            int var6 = this.dpe - this.dpc;
            float var7 = var5.a(this.dpa, this.dpa.bes, this.dpg) * (float)(var6 + 1);
            int var8 = (int)(var7 * 10.0F);
            if (var8 != this.dpi) {
               this.cBe.b(this.dpa.getEntityId(), this.dpd, var8);
               this.dpi = var8;
            }
         }
      }
   }

   public void h(b var1, net.minecraft.util.ao var2) {
      if (this.amT()) {
         if (!this.cBe.a(null, var1, var2)) {
            this.ao(var1);
         }
      } else {
         Block var3 = this.cBe.L(var1).dg();
         if (this.bIG.axr()) {
            if (this.bIG == ao.dHQ) {
               return;
            }

            if (!this.dpa.acM()) {
               ItemStack var4 = this.dpa.acA();
               if (var4 == null) {
                  return;
               }

               if (!var4.K(var3)) {
                  return;
               }
            }
         }

         this.cBe.a(null, var1, var2);
         this.dpc = this.dpe;
         float var6 = 1.0F;
         if (var3.xO() != Material.bhM) {
            var3.a(this.cBe, var1, (EntityPlayer)this.dpa);
            var6 = var3.a(this.dpa, this.dpa.bes, var1);
         }

         if (var3.xO() != Material.bhM && var6 >= 1.0F) {
            this.ao(var1);
         } else {
            this.dpb = true;
            this.dpd = var1;
            int var5 = (int)(var6 * 10.0F);
            this.cBe.b(this.dpa.getEntityId(), var1, var5);
            this.dpi = var5;
         }
      }
   }

   public void am(b var1) {
      if (var1.equals(this.dpd)) {
         int var2 = this.dpe - this.dpc;
         Block var3 = this.cBe.L(var1).dg();
         if (var3.xO() != Material.bhM) {
            float var4 = var3.a(this.dpa, this.dpa.bes, var1) * (float)(var2 + 1);
            if (var4 >= 0.7F) {
               this.dpb = false;
               this.cBe.b(this.dpa.getEntityId(), var1, -1);
               this.ao(var1);
            } else if (!this.dpf) {
               this.dpb = false;
               this.dpf = true;
               this.dpg = var1;
               this.dph = this.dpc;
            }
         }
      }
   }

   public void amV() {
      this.dpb = false;
      this.cBe.b(this.dpa.getEntityId(), this.dpd, -1);
   }

   private boolean an(b var1) {
      IBlockState var2 = this.cBe.L(var1);
      var2.dg().a(this.cBe, var1, var2, (EntityPlayer)this.dpa);
      boolean var3 = this.cBe.aL(var1);
      if (var3) {
         var2.dg().b(this.cBe, var1, var2);
      }

      return var3;
   }

   public boolean ao(b var1) {
      if (this.bIG.amT() && this.dpa.VW() != null && this.dpa.VW().bP() instanceof cp) {
         return false;
      } else {
         IBlockState var2 = this.cBe.L(var1);
         d var3 = this.cBe.K(var1);
         if (this.bIG.axr()) {
            if (this.bIG == ao.dHQ) {
               return false;
            }

            if (!this.dpa.acM()) {
               ItemStack var4 = this.dpa.acA();
               if (var4 == null) {
                  return false;
               }

               if (!var4.K(var2.dg())) {
                  return false;
               }
            }
         }

         this.cBe.b(this.dpa, 2001, var1, Block.a(var2));
         boolean var7 = this.an(var1);
         if (this.amT()) {
            this.dpa.cMn.B(new an(this.cBe, var1));
         } else {
            ItemStack var5 = this.dpa.acA();
            boolean var6 = this.dpa.F(var2.dg());
            if (var5 != null) {
               var5.a(this.cBe, var2.dg(), var1, this.dpa);
               if (var5.dap == 0) {
                  this.dpa.acB();
               }
            }

            if (var7 && var6) {
               var2.dg().a(this.cBe, this.dpa, var1, var2, var3);
            }
         }

         return var7;
      }
   }

   public boolean b(EntityPlayer var1, World var2, ItemStack var3) {
      if (this.bIG == ao.dHQ) {
         return false;
      } else {
         int var4 = var3.dap;
         int var5 = var3.yP();
         ItemStack var6 = var3.a(var2, var1);
         if (var6 != var3 || var6 != null && (var6.dap != var4 || var6.aeT() > 0 || var6.yP() != var5)) {
            ItemStack[] var10000 = var1.cLn.cMS;
            bu var10001 = this.d(bu.class);
            var10000[bu.bQ()] = var6;
            if (this.amT()) {
               var6.dap = var4;
               if (var6.aeP()) {
                  var6.gf(var5);
               }
            }

            if (var6.dap == 0) {
               var10000 = var1.cLn.cMS;
               var10001 = this.d(bu.class);
               var10000[bu.bQ()] = null;
            }

            if (!var1.isUsingItem()) {
               ((e)var1).d(var1.cLp);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public boolean a(EntityPlayer var1, World var2, ItemStack var3, b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (this.bIG == ao.dHQ) {
         d var13 = var2.K(var4);
         if (var13 instanceof n) {
            Block var14 = var2.L(var4).dg();
            n var15 = (n)var13;
            if (var15 instanceof m && var14 instanceof BlockChest) {
               var15 = ((BlockChest)var14).r(var2, var4);
            }

            if (var15 != null) {
               var1.a((ab)var15);
               return true;
            }
         } else if (var13 instanceof ab) {
            var1.a((ab)var13);
            return true;
         }

         return false;
      } else {
         if (!var1.isSneaking() || var1.VW() == null) {
            IBlockState var9 = var2.L(var4);
            if (var9.dg().a(var2, var4, var9, var1, var5, var6, var7, var8)) {
               return true;
            }
         }

         if (var3 == null) {
            return false;
         } else if (this.amT()) {
            int var12 = var3.yP();
            int var10 = var3.dap;
            boolean var11 = var3.a(var1, var2, var4, var5, var6, var7, var8);
            var3.gf(var12);
            var3.dap = var10;
            return var11;
         } else {
            return var3.a(var1, var2, var4, var5, var6, var7, var8);
         }
      }
   }

   public void e(ai var1) {
      this.cBe = var1;
   }
}
