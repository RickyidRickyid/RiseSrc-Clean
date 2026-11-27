package net.minecraft.entity.monster;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ab extends au {
   private static final UUID cIb = UUID.fromString("49455A49-7EC5-45BA-B886-3B90B23A1718");
   private static final net.minecraft.entity.ai.attributes.a cIc = new net.minecraft.entity.ai.attributes.a(cIb, "Attacking speed boost", 0.05, 0).aN(false);
   private int cId;
   private int cIe;
   private UUID cIf;

   public ab(World var1) {
      super(var1);
      this.cvX = true;
   }

   @Override
   public void T(EntityLivingBase var1) {
      super.T(var1);
      if (var1 != null) {
         this.cIf = var1.UX();
      }
   }

   @Override
   protected void aaq() {
      this.cxo.a(1, new ac(this));
      this.cxo.a(2, new ad(this));
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(cIH).as(0.0);
      this.a(net.minecraft.entity.aj.czI).as(0.23F);
      this.a(net.minecraft.entity.aj.czJ).as(5.0);
   }

   @Override
   public void DY() {
      super.DY();
   }

   @Override
   protected void VR() {
      net.minecraft.entity.ai.attributes.e var1 = this.a(net.minecraft.entity.aj.czI);
      if (this.aar()) {
         if (!this.Vl() && !var1.b(cIc)) {
            var1.c(cIc);
         }

         this.cId--;
      } else if (var1.b(cIc)) {
         var1.d(cIc);
      }

      if (this.cIe > 0 && --this.cIe == 0) {
         this.a("mob.zombiepig.zpigangry", this.WL() * 2.0F, ((this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F) * 1.8F);
      }

      if (this.cId > 0 && this.cIf != null && this.Wo() == null) {
         EntityPlayer var2 = this.bes.n(this.cIf);
         this.T(var2);
         this.cyc = var2;
         this.cyd = this.Wp();
      }

      super.VR();
   }

   @Override
   public boolean Vn() {
      return this.bes.agY() != net.minecraft.world.f.dFh;
   }

   @Override
   public boolean VT() {
      return this.bes.a(this.Ve(), this) && this.bes.a(this, this.Ve()).isEmpty() && !this.bes.u(this.Ve());
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.a("Anger", (short)this.cId);
      if (this.cIf != null) {
         var1.R("HurtBy", this.cIf.toString());
      } else {
         var1.R("HurtBy", "");
      }
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cId = var1.eI("Anger");
      String var2 = var1.eN("HurtBy");
      if (var2.length() > 0) {
         this.cIf = UUID.fromString(var2);
         EntityPlayer var3 = this.bes.n(this.cIf);
         this.T(var3);
         if (var3 != null) {
            this.cyc = var3;
            this.cyd = this.Wp();
         }
      }
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         Entity var3 = var1.dl();
         if (var3 instanceof EntityPlayer) {
            this.ao(var3);
         }

         return super.a(var1, var2);
      }
   }

   void ao(Entity var1) {
      this.cId = 400 + this.tc.nextInt(400);
      this.cIe = this.tc.nextInt(40);
      if (var1 instanceof EntityLivingBase) {
         this.T((EntityLivingBase)var1);
      }
   }

   public boolean aar() {
      return this.cId > 0;
   }

   @Override
   protected String VN() {
      return "mob.zombiepig.zpig";
   }

   @Override
   protected String Wz() {
      return "mob.zombiepig.zpighurt";
   }

   @Override
   protected String WA() {
      return "mob.zombiepig.zpigdeath";
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(2 + var2);

      for (int var4 = 0; var4 < var3; var4++) {
         this.d(Items.cUN, 1);
      }

      var3 = this.tc.nextInt(2 + var2);

      for (int var6 = 0; var6 < var3; var6++) {
         this.d(Items.cUR, 1);
      }
   }

   @Override
   public boolean q(EntityPlayer var1) {
      return false;
   }

   @Override
   protected void WB() {
      this.d(Items.cSE, 1);
   }

   @Override
   protected void a(net.minecraft.world.e var1) {
      this.c(0, new ItemStack(Items.cSV));
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      super.a(var1, var2);
      this.bm(false);
      return var2;
   }
}
