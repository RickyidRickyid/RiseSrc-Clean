package net.minecraft.entity.passive;

import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.at;
import net.minecraft.server.management.PreYggdrasilConverter;
import net.minecraft.util.as;
import net.minecraft.world.World;

public abstract class y extends b implements net.minecraft.entity.ad {
   protected at cKG = new at(this);

   public y(World var1) {
      super(var1);
      this.abB();
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, (byte)0);
      this.cvY.a(17, "");
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      if (this.Xl() == null) {
         var1.R("OwnerUUID", "");
      } else {
         var1.R("OwnerUUID", this.Xl());
      }

      var1.o("Sitting", this.abY());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      String var2 = "";
      if (var1.C("OwnerUUID", 8)) {
         var2 = var1.eN("OwnerUUID");
      } else {
         String var3 = var1.eN("Owner");
         var2 = PreYggdrasilConverter.fI(var3);
      }

      if (var2.length() > 0) {
         this.en(var2);
         this.bz(true);
      }

      this.cKG.aM(var1.eR("Sitting"));
      this.aM(var1.eR("Sitting"));
   }

   protected void bD(boolean var1) {
      as var2 = as.dAU;
      if (!var1) {
         var2 = as.dAx;
      }

      for (int var3 = 0; var3 < 7; var3++) {
         double var4 = this.tc.nextGaussian() * 0.02;
         double var6 = this.tc.nextGaussian() * 0.02;
         double var8 = this.tc.nextGaussian() * 0.02;
         this.bes
            .a(
               var2,
               this.gW + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
               this.gX + 0.5 + (double)(this.tc.nextFloat() * this.height),
               this.gY + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
               var4,
               var6,
               var8
            );
      }
   }

   @Override
   public void a(byte var1) {
      if (var1 == 7) {
         this.bD(true);
      } else if (var1 == 6) {
         this.bD(false);
      } else {
         super.a(var1);
      }
   }

   public boolean abX() {
      return (this.cvY.el(16) & 4) != 0;
   }

   public void bz(boolean var1) {
      byte var2 = this.cvY.el(16);
      if (var1) {
         this.cvY.b(16, (byte)(var2 | 4));
      } else {
         this.cvY.b(16, (byte)(var2 & -5));
      }

      this.abB();
   }

   protected void abB() {
   }

   public boolean abY() {
      return (this.cvY.el(16) & 1) != 0;
   }

   public void aM(boolean var1) {
      byte var2 = this.cvY.el(16);
      if (var1) {
         this.cvY.b(16, (byte)(var2 | 1));
      } else {
         this.cvY.b(16, (byte)(var2 & -2));
      }
   }

   @Override
   public String Xl() {
      return this.cvY.ep(17);
   }

   public void en(String var1) {
      this.cvY.b(17, var1);
   }

   public EntityLivingBase abZ() {
      try {
         UUID var1 = UUID.fromString(this.Xl());
         return var1 == null ? null : this.bes.n(var1);
      } catch (IllegalArgumentException var2) {
         return null;
      }
   }

   public boolean Z(EntityLivingBase var1) {
      return var1 == this.abZ();
   }

   public at aca() {
      return this.cKG;
   }

   public boolean b(EntityLivingBase var1, EntityLivingBase var2) {
      return true;
   }

   @Override
   public net.minecraft.scoreboard.l Wi() {
      if (this.abX()) {
         EntityLivingBase var1 = this.abZ();
         if (var1 != null) {
            return var1.Wi();
         }
      }

      return super.Wi();
   }

   @Override
   public boolean U(EntityLivingBase var1) {
      if (this.abX()) {
         EntityLivingBase var2 = this.abZ();
         if (var1 == var2) {
            return true;
         }

         if (var2 != null) {
            return var2.U(var1);
         }
      }

      return super.U(var1);
   }

   @Override
   public void b(net.minecraft.util.ad var1) {
      if (!this.bes.dGM && this.bes.SU().gy("showDeathMessages") && this.yI() && this.abZ() instanceof net.minecraft.entity.player.e) {
         this.abZ().a(this.WD().asB());
      }

      super.b(var1);
   }
}
