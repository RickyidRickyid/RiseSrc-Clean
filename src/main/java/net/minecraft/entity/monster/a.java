package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class a extends aa {
   private float cHi = 0.5F;
   private int cHj;

   public a(World var1) {
      super(var1);
      this.cvX = true;
      this.cxh = 10;
      this.cxn.a(4, new b(this));
      this.cxn.a(5, new net.minecraft.entity.ai.ae(this, 1.0));
      this.cxn.a(7, new bd(this, 1.0));
      this.cxn.a(8, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(8, new net.minecraft.entity.ai.z(this));
      this.cxo.a(1, new net.minecraft.entity.ai.v(this, true));
      this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, EntityPlayer.class, true));
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czJ).as(6.0);
      this.a(net.minecraft.entity.aj.czI).as(0.23F);
      this.a(net.minecraft.entity.aj.czG).as(48.0);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, new Byte((byte)0));
   }

   @Override
   protected String VN() {
      return "mob.blaze.breathe";
   }

   @Override
   protected String Wz() {
      return "mob.blaze.hit";
   }

   @Override
   protected String WA() {
      return "mob.blaze.death";
   }

   @Override
   public int af(float var1) {
      return 15728880;
   }

   @Override
   public float ag(float var1) {
      return 1.0F;
   }

   @Override
   public void DZ() {
      if (!this.aO && this.ug < 0.0) {
         this.ug *= 0.6;
      }

      if (this.bes.dGM) {
         if (this.tc.nextInt(24) == 0 && !this.Uq()) {
            this.bes.a(this.gW + 0.5, this.gX + 0.5, this.gY + 0.5, "fire.fire", 1.0F + this.tc.nextFloat(), this.tc.nextFloat() * 0.7F + 0.3F, false);
         }

         for (int var1 = 0; var1 < 2; var1++) {
            this.bes
               .a(
                  net.minecraft.util.as.dAy,
                  this.gW + (this.tc.nextDouble() - 0.5) * (double)this.width,
                  this.gX + this.tc.nextDouble() * (double)this.height,
                  this.gY + (this.tc.nextDouble() - 0.5) * (double)this.width,
                  0.0,
                  0.0,
                  0.0
               );
         }
      }

      super.DZ();
   }

   @Override
   protected void VR() {
      if (this.Us()) {
         this.a(net.minecraft.util.ad.dyw, 1.0F);
      }

      this.cHj--;
      if (this.cHj <= 0) {
         this.cHj = 100;
         this.cHi = 0.5F + (float)this.tc.nextGaussian() * 3.0F;
      }

      EntityLivingBase var1 = this.VI();
      if (var1 != null && var1.gX + (double)var1.getEyeHeight() > this.gX + (double)this.getEyeHeight() + (double)this.cHi) {
         this.ug = this.ug + (0.3F - this.ug) * 0.3F;
         this.cwg = true;
      }

      super.VR();
   }

   @Override
   public void r(float var1, float var2) {
   }

   @Override
   protected Item VO() {
      return Items.cUP;
   }

   @Override
   public boolean isBurning() {
      return this.ZL();
   }

   @Override
   protected void a(boolean var1, int var2) {
      if (var1) {
         int var3 = this.tc.nextInt(2 + var2);

         for (int var4 = 0; var4 < var3; var4++) {
            this.d(Items.cUP, 1);
         }
      }
   }

   public boolean ZL() {
      return (this.cvY.el(16) & 1) != 0;
   }

   public void ba(boolean var1) {
      byte var2 = this.cvY.el(16);
      if (var1) {
         var2 = (byte)(var2 | 1);
      } else {
         var2 = (byte)(var2 & -2);
      }

      this.cvY.b(16, var2);
   }

   @Override
   protected boolean ZM() {
      return true;
   }
}
