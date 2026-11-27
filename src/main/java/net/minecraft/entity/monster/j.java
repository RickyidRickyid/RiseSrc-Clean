package net.minecraft.entity.monster;

import net.minecraft.block.Block;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class j extends aa {
   private int bKp = 0;
   private boolean cHB = false;

   public j(World var1) {
      super(var1);
      this.cxh = 3;
      this.p(0.4F, 0.3F);
      this.cxn.a(1, new net.minecraft.entity.ai.au(this));
      this.cxn.a(2, new net.minecraft.entity.ai.b(this, EntityPlayer.class, 1.0, false));
      this.cxn.a(3, new bd(this, 1.0));
      this.cxn.a(7, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(8, new net.minecraft.entity.ai.z(this));
      this.cxo.a(1, new net.minecraft.entity.ai.v(this, true));
      this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, EntityPlayer.class, true));
   }

   @Override
   public float getEyeHeight() {
      return 0.1F;
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(8.0);
      this.a(net.minecraft.entity.aj.czI).as(0.25);
      this.a(net.minecraft.entity.aj.czJ).as(2.0);
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   @Override
   protected String VN() {
      return "mob.silverfish.say";
   }

   @Override
   protected String Wz() {
      return "mob.silverfish.hit";
   }

   @Override
   protected String WA() {
      return "mob.silverfish.kill";
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.silverfish.step", 0.15F, 1.0F);
   }

   @Override
   protected Item VO() {
      return null;
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.bKp = var1.eJ("Lifetime");
      this.cHB = var1.eR("PlayerSpawned");
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("Lifetime", this.bKp);
      var1.o("PlayerSpawned", this.cHB);
   }

   @Override
   public void DY() {
      this.cxY = this.pn;
      super.DY();
   }

   public boolean ZV() {
      return this.cHB;
   }

   public void bc(boolean var1) {
      this.cHB = var1;
   }

   @Override
   public void DZ() {
      super.DZ();
      if (this.bes.dGM) {
         for (int var1 = 0; var1 < 2; var1++) {
            this.bes
               .a(
                  net.minecraft.util.as.dAK,
                  this.gW + (this.tc.nextDouble() - 0.5) * (double)this.width,
                  this.gX + this.tc.nextDouble() * (double)this.height,
                  this.gY + (this.tc.nextDouble() - 0.5) * (double)this.width,
                  (this.tc.nextDouble() - 0.5) * 2.0,
                  -this.tc.nextDouble(),
                  (this.tc.nextDouble() - 0.5) * 2.0
               );
         }
      } else {
         if (!this.Wa()) {
            this.bKp++;
         }

         if (this.bKp >= 2400) {
            this.Uf();
         }
      }
   }

   @Override
   protected boolean ZM() {
      return true;
   }

   @Override
   public boolean Vn() {
      if (super.Vn()) {
         EntityPlayer var1 = this.bes.f(this, 5.0);
         return var1 == null;
      } else {
         return false;
      }
   }

   @Override
   public net.minecraft.entity.z WK() {
      return net.minecraft.entity.z.czo;
   }
}
