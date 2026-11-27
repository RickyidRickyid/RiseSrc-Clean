package net.minecraft.entity.monster;

import java.util.List;
import java.util.UUID;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class at extends aa implements net.minecraft.entity.ah {
   private static final UUID cID = UUID.fromString("5CD17E52-A79A-43D3-A529-90FDE04B181E");
   private static final net.minecraft.entity.ai.attributes.a cIE = new net.minecraft.entity.ai.attributes.a(cID, "Drinking speed penalty", -0.25, 0).aN(false);
   private static final Item[] cIF = new Item[]{Items.cUn, Items.cUs, Items.cTW, Items.cUV, Items.cUU, Items.cTb, Items.cSS, Items.cSS};
   private int cIG;

   public at(World var1) {
      super(var1);
      this.p(0.6F, 1.95F);
      this.cxn.a(1, new net.minecraft.entity.ai.au(this));
      this.cxn.a(2, new net.minecraft.entity.ai.a(this, 1.0, 60, 10.0F));
      this.cxn.a(2, new bd(this, 1.0));
      this.cxn.a(3, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(3, new net.minecraft.entity.ai.z(this));
      this.cxo.a(1, new net.minecraft.entity.ai.v(this, false));
      this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, EntityPlayer.class, true));
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.Ub().a(21, (byte)0);
   }

   @Override
   protected String VN() {
      return null;
   }

   @Override
   protected String Wz() {
      return null;
   }

   @Override
   protected String WA() {
      return null;
   }

   public void bj(boolean var1) {
      this.Ub().b(21, (byte)(var1 ? 1 : 0));
   }

   public boolean aay() {
      return this.Ub().el(21) == 1;
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(26.0);
      this.a(net.minecraft.entity.aj.czI).as(0.25);
   }

   @Override
   public void DZ() {
      if (!this.bes.dGM) {
         if (this.aay()) {
            if (this.cIG-- <= 0) {
               this.bj(false);
               ItemStack var5 = this.VW();
               this.c(0, null);
               if (var5 != null && var5.bP() == Items.cUT) {
                  List var6 = Items.cUT.aH(var5);
                  if (var6 != null) {
                     for (net.minecraft.potion.d var4 : var6) {
                        this.b(new net.minecraft.potion.d(var4));
                     }
                  }
               }

               this.a(net.minecraft.entity.aj.czI).d(cIE);
            }
         } else {
            short var1 = -1;
            if (this.tc.nextFloat() < 0.15F && this.c(Material.bhT) && !this.a(net.minecraft.potion.a.djY)) {
               var1 = 8237;
            } else if (this.tc.nextFloat() < 0.15F && this.isBurning() && !this.a(net.minecraft.potion.a.djX)) {
               var1 = 16307;
            } else if (this.tc.nextFloat() < 0.05F && this.getHealth() < this.getMaxHealth()) {
               var1 = 16341;
            } else if (this.tc.nextFloat() < 0.25F && this.VI() != null && !this.a(net.minecraft.potion.a.djM) && this.VI().U(this) > 121.0) {
               var1 = 16274;
            } else if (this.tc.nextFloat() < 0.25F && this.VI() != null && !this.a(net.minecraft.potion.a.djM) && this.VI().U(this) > 121.0) {
               var1 = 16274;
            }

            if (var1 > -1) {
               this.c(0, new ItemStack(Items.cUT, 1, var1));
               this.cIG = this.VW().aeT();
               this.bj(true);
               net.minecraft.entity.ai.attributes.e var2 = this.a(net.minecraft.entity.aj.czI);
               var2.d(cIE);
               var2.c(cIE);
            }
         }

         if (this.tc.nextFloat() < 7.5E-4F) {
            this.bes.a(this, (byte)15);
         }
      }

      super.DZ();
   }

   @Override
   public void a(byte var1) {
      if (var1 == 15) {
         for (int var2 = 0; var2 < this.tc.nextInt(35) + 10; var2++) {
            this.bes
               .a(
                  net.minecraft.util.as.dAD,
                  this.gW + this.tc.nextGaussian() * 0.13F,
                  this.Ve().dxb + 0.5 + this.tc.nextGaussian() * 0.13F,
                  this.gY + this.tc.nextGaussian() * 0.13F,
                  0.0,
                  0.0,
                  0.0
               );
         }
      } else {
         super.a(var1);
      }
   }

   @Override
   protected float d(net.minecraft.util.ad var1, float var2) {
      var2 = super.d(var1, var2);
      if (var1.dl() == this) {
         var2 = 0.0F;
      }

      if (var1.ata()) {
         var2 = (float)((double)var2 * 0.15);
      }

      return var2;
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(3) + 1;

      for (int var4 = 0; var4 < var3; var4++) {
         int var5 = this.tc.nextInt(3);
         Item var6 = cIF[this.tc.nextInt(cIF.length)];
         if (var2 > 0) {
            var5 += this.tc.nextInt(var2 + 1);
         }

         for (int var7 = 0; var7 < var5; var7++) {
            this.d(var6, 1);
         }
      }
   }

   @Override
   public void g(EntityLivingBase var1, float var2) {
      if (!this.aay()) {
         net.minecraft.entity.projectile.f var3 = new net.minecraft.entity.projectile.f(this.bes, this, 32732);
         double var4 = var1.gX + (double)var1.getEyeHeight() - 1.1F;
         var3.po -= -20.0F;
         double var6 = var1.gW + var1.uf - this.gW;
         double var8 = var4 - this.gX;
         double var10 = var1.gY + var1.uh - this.gY;
         float var12 = bt.aG(var6 * var6 + var10 * var10);
         if (var12 >= 8.0F && !var1.a(net.minecraft.potion.a.djN)) {
            var3.fL(32698);
         } else if (var1.getHealth() >= 8.0F && !var1.a(net.minecraft.potion.a.dke)) {
            var3.fL(32660);
         } else if (var12 <= 3.0F && !var1.a(net.minecraft.potion.a.dkd) && this.tc.nextFloat() < 0.25F) {
            var3.fL(32696);
         }

         var3.c(var6, var8 + (double)(var12 * 0.2F), var10, 0.75F, 8.0F);
         this.bes.H(var3);
      }
   }

   @Override
   public float getEyeHeight() {
      return 1.62F;
   }
}
