package net.minecraft.world;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.as;
import net.minecraft.util.bt;

public class h {
   private final boolean dFt;
   private final boolean dFu;
   private final Random dFv = new Random();
   private final World dFw;
   private final double dFx;
   private final double dFy;
   private final double dFz;
   private final Entity dFA;
   private final float dFB;
   private final List<net.minecraft.util.b> dFC = Lists.newArrayList();
   private final Map<EntityPlayer, Vec3> dFD = Maps.newHashMap();

   public h(World var1, Entity var2, double var3, double var5, double var7, float var9, List<net.minecraft.util.b> var10) {
      this(var1, var2, var3, var5, var7, var9, false, true, var10);
   }

   public h(World var1, Entity var2, double var3, double var5, double var7, float var9, boolean var10, boolean var11, List<net.minecraft.util.b> var12) {
      this(var1, var2, var3, var5, var7, var9, var10, var11);
      this.dFC.addAll(var12);
   }

   public h(World var1, Entity var2, double var3, double var5, double var7, float var9, boolean var10, boolean var11) {
      this.dFw = var1;
      this.dFA = var2;
      this.dFB = var9;
      this.dFx = var3;
      this.dFy = var5;
      this.dFz = var7;
      this.dFt = var10;
      this.dFu = var11;
   }

   public void avP() {
      HashSet var1 = Sets.newHashSet();
      byte var2 = 16;

      for (int var3 = 0; var3 < 16; var3++) {
         for (int var4 = 0; var4 < 16; var4++) {
            for (int var5 = 0; var5 < 16; var5++) {
               if (var3 == 0 || var3 == 15 || var4 == 0 || var4 == 15 || var5 == 0 || var5 == 15) {
                  double var6 = (double)((float)var3 / 15.0F * 2.0F - 1.0F);
                  double var8 = (double)((float)var4 / 15.0F * 2.0F - 1.0F);
                  double var10 = (double)((float)var5 / 15.0F * 2.0F - 1.0F);
                  double var12 = Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
                  var6 /= var12;
                  var8 /= var12;
                  var10 /= var12;
                  float var14 = this.dFB * (0.7F + this.dFw.dGA.nextFloat() * 0.6F);
                  double var15 = this.dFx;
                  double var17 = this.dFy;
                  double var19 = this.dFz;

                  for (float var21 = 0.3F; var14 > 0.0F; var14 -= 0.22500001F) {
                     net.minecraft.util.b var22 = new net.minecraft.util.b(var15, var17, var19);
                     IBlockState var23 = this.dFw.L(var22);
                     if (var23.dg().xO() != Material.bhM) {
                        float var24 = this.dFA != null ? this.dFA.a(this, this.dFw, var22, var23) : var23.dg().B(null);
                        var14 -= (var24 + 0.3F) * 0.3F;
                     }

                     if (var14 > 0.0F && (this.dFA == null || this.dFA.a(this, this.dFw, var22, var23, var14))) {
                        var1.add(var22);
                     }

                     var15 += var6 * 0.3F;
                     var17 += var8 * 0.3F;
                     var19 += var10 * 0.3F;
                  }
               }
            }
         }
      }

      this.dFC.addAll(var1);
      float var30 = this.dFB * 2.0F;
      int var31 = bt.aI(this.dFx - (double)var30 - 1.0);
      int var32 = bt.aI(this.dFx + (double)var30 + 1.0);
      int var34 = bt.aI(this.dFy - (double)var30 - 1.0);
      int var7 = bt.aI(this.dFy + (double)var30 + 1.0);
      int var36 = bt.aI(this.dFz - (double)var30 - 1.0);
      int var9 = bt.aI(this.dFz + (double)var30 + 1.0);
      List var38 = this.dFw.b(this.dFA, new AxisAlignedBB((double)var31, (double)var34, (double)var36, (double)var32, (double)var7, (double)var9));
      Vec3 var11 = new Vec3(this.dFx, this.dFy, this.dFz);

      for (int var39 = 0; var39 < var38.size(); var39++) {
         Entity var13 = (Entity)var38.get(var39);
         if (!var13.Vi()) {
            double var40 = var13.getDistance(this.dFx, this.dFy, this.dFz) / (double)var30;
            if (var40 <= 1.0) {
               double var16 = var13.gW - this.dFx;
               double var18 = var13.gX + (double)var13.getEyeHeight() - this.dFy;
               double var20 = var13.gY - this.dFz;
               double var44 = (double)bt.aG(var16 * var16 + var18 * var18 + var20 * var20);
               if (var44 != 0.0) {
                  var16 /= var44;
                  var18 /= var44;
                  var20 /= var44;
                  double var45 = (double)this.dFw.b(var11, var13.Ve());
                  double var26 = (1.0 - var40) * var45;
                  var13.a(net.minecraft.util.ad.b(this), (float)((int)((var26 * var26 + var26) / 2.0 * 8.0 * (double)var30 + 1.0)));
                  double var28 = net.minecraft.enchantment.u.c(var13, var26);
                  var13.uf += var16 * var28;
                  var13.ug += var18 * var28;
                  var13.uh += var20 * var28;
                  if (var13 instanceof EntityPlayer && !((EntityPlayer)var13).cLJ.cMZ) {
                     this.dFD.put((EntityPlayer)var13, new Vec3(var16 * var26, var18 * var26, var20 * var26));
                  }
               }
            }
         }
      }
   }

   public void ct(boolean var1) {
      this.dFw.a(this.dFx, this.dFy, this.dFz, "random.explode", 4.0F, (1.0F + (this.dFw.dGA.nextFloat() - this.dFw.dGA.nextFloat()) * 0.2F) * 0.7F);
      if (this.dFB >= 2.0F && this.dFu) {
         this.dFw.a(as.dAo, this.dFx, this.dFy, this.dFz, 1.0, 0.0, 0.0);
      } else {
         this.dFw.a(as.dAn, this.dFx, this.dFy, this.dFz, 1.0, 0.0, 0.0);
      }

      if (this.dFu) {
         for (net.minecraft.util.b var3 : this.dFC) {
            Block var4 = this.dFw.L(var3).dg();
            if (var1) {
               double var5 = (double)((float)var3.xf() + this.dFw.dGA.nextFloat());
               double var7 = (double)((float)var3.xg() + this.dFw.dGA.nextFloat());
               double var9 = (double)((float)var3.xj() + this.dFw.dGA.nextFloat());
               double var11 = var5 - this.dFx;
               double var13 = var7 - this.dFy;
               double var15 = var9 - this.dFz;
               double var17 = (double)bt.aG(var11 * var11 + var13 * var13 + var15 * var15);
               var11 /= var17;
               var13 /= var17;
               var15 /= var17;
               double var19 = 0.5 / (var17 / (double)this.dFB + 0.1);
               var19 *= (double)(this.dFw.dGA.nextFloat() * this.dFw.dGA.nextFloat() + 0.3F);
               var11 *= var19;
               var13 *= var19;
               var15 *= var19;
               this.dFw.a(as.dAm, (var5 + this.dFx * 1.0) / 2.0, (var7 + this.dFy * 1.0) / 2.0, (var9 + this.dFz * 1.0) / 2.0, var11, var13, var15);
               this.dFw.a(as.dAx, var5, var7, var9, var11, var13, var15);
            }

            if (var4.xO() != Material.bhM) {
               if (var4.a(this)) {
                  var4.a(this.dFw, var3, this.dFw.L(var3), 1.0F / this.dFB, 0);
               }

               this.dFw.a(var3, Blocks.cOs.yz(), 3);
               var4.a(this.dFw, var3, this);
            }
         }
      }

      if (this.dFt) {
         for (net.minecraft.util.b var22 : this.dFC) {
            if (this.dFw.L(var22).dg().xO() == Material.bhM && this.dFw.L(var22.arK()).dg().isFullBlock() && this.dFv.nextInt(3) == 0) {
               this.dFw.d(var22, Blocks.cPt.yz());
            }
         }
      }
   }

   public Map<EntityPlayer, Vec3> avQ() {
      return this.dFD;
   }

   public EntityLivingBase avR() {
      return this.dFA == null
         ? null
         : (
            this.dFA instanceof net.minecraft.entity.item.v
               ? ((net.minecraft.entity.item.v)this.dFA).ZI()
               : (this.dFA instanceof EntityLivingBase ? (EntityLivingBase)this.dFA : null)
         );
   }

   public void avS() {
      this.dFC.clear();
   }

   public List<net.minecraft.util.b> aib() {
      return this.dFC;
   }
}
