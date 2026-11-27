package net.minecraft.entity.monster;

import com.google.common.collect.Sets;
import java.util.Set;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class e extends aa {
   private static final UUID cHs = UUID.fromString("020E0DFB-87AE-4653-9556-831010E291A0");
   static final net.minecraft.entity.ai.attributes.a cHt = new net.minecraft.entity.ai.attributes.a(cHs, "Attacking speed boost", 0.15F, 0).aN(false);
   static final Set<Block> cHu = Sets.newIdentityHashSet();
   boolean cHv;

   public e(World var1) {
      super(var1);
      this.p(0.6F, 2.9F);
      this.cvJ = 1.0F;
      this.cxn.a(0, new net.minecraft.entity.ai.au(this));
      this.cxn.a(2, new net.minecraft.entity.ai.b(this, 1.0, false));
      this.cxn.a(7, new bd(this, 1.0));
      this.cxn.a(8, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(8, new net.minecraft.entity.ai.z(this));
      this.cxn.a(10, new h(this));
      this.cxn.a(11, new i(this));
      this.cxo.a(1, new net.minecraft.entity.ai.v(this, false));
      this.cxo.a(2, new g(this));
      this.cxo.a(3, new net.minecraft.entity.ai.ag<>(this, j.class, 10, true, false, new f(this)));
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(40.0);
      this.a(net.minecraft.entity.aj.czI).as(0.3F);
      this.a(net.minecraft.entity.aj.czJ).as(7.0);
      this.a(net.minecraft.entity.aj.czG).as(64.0);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, new Short((short)0));
      this.cvY.a(17, new Byte((byte)0));
      this.cvY.a(18, new Byte((byte)0));
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      IBlockState var2 = this.ZT();
      var1.a("carried", (short)Block.i(var2.dg()));
      var1.a("carriedData", (short)var2.dg().c(var2));
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      IBlockState var2;
      if (var1.C("carried", 8)) {
         var2 = Block.ct(var1.eN("carried")).aM(var1.eI("carriedData") & '\uffff');
      } else {
         var2 = Block.aK(var1.eI("carried")).aM(var1.eI("carriedData") & '\uffff');
      }

      this.E(var2);
   }

   boolean y(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.cMT[3];
      if (var2 != null && var2.bP() == Item.I(Blocks.cQm)) {
         return false;
      } else {
         Vec3 var3 = var1.O(1.0F).auD();
         Vec3 var4 = new Vec3(this.gW - var1.gW, this.Ve().dwY + (double)(this.height / 2.0F) - (var1.gX + (double)var1.getEyeHeight()), this.gY - var1.gY);
         double var5 = var4.auE();
         var4 = var4.auD();
         double var7 = var3.t(var4);
         return var7 > 1.0 - 0.025 / var5 && var1.aj(this);
      }
   }

   @Override
   public float getEyeHeight() {
      return 2.55F;
   }

   @Override
   public void DZ() {
      if (this.bes.dGM) {
         for (int var1 = 0; var1 < 2; var1++) {
            this.bes
               .a(
                  net.minecraft.util.as.dAK,
                  this.gW + (this.tc.nextDouble() - 0.5) * (double)this.width,
                  this.gX + this.tc.nextDouble() * (double)this.height - 0.25,
                  this.gY + (this.tc.nextDouble() - 0.5) * (double)this.width,
                  (this.tc.nextDouble() - 0.5) * 2.0,
                  -this.tc.nextDouble(),
                  (this.tc.nextDouble() - 0.5) * 2.0
               );
         }
      }

      this.cyn = false;
      super.DZ();
   }

   @Override
   protected void VR() {
      if (this.Us()) {
         this.a(net.minecraft.util.ad.dyw, 1.0F);
      }

      if (this.ZU() && !this.cHv && this.tc.nextInt(100) == 0) {
         this.bb(false);
      }

      if (this.bes.awd()) {
         float var1 = this.ag(1.0F);
         if (var1 > 0.5F && this.bes.aM(new net.minecraft.util.b(this)) && this.tc.nextFloat() * 30.0F < (var1 - 0.4F) * 2.0F) {
            this.S(null);
            this.bb(false);
            this.cHv = false;
            this.ZS();
         }
      }

      super.VR();
   }

   protected boolean ZS() {
      double var1 = this.gW + (this.tc.nextDouble() - 0.5) * 64.0;
      double var3 = this.gX + (double)(this.tc.nextInt(64) - 32);
      double var5 = this.gY + (this.tc.nextDouble() - 0.5) * 64.0;
      return this.U(var1, var3, var5);
   }

   protected boolean an(Entity var1) {
      Vec3 var2 = new Vec3(this.gW - var1.gW, this.Ve().dwY + (double)(this.height / 2.0F) - var1.gX + (double)var1.getEyeHeight(), this.gY - var1.gY);
      var2 = var2.auD();
      double var3 = 16.0;
      double var5 = this.gW + (this.tc.nextDouble() - 0.5) * 8.0 - var2.dDW * 16.0;
      double var7 = this.gX + (double)(this.tc.nextInt(16) - 8) - var2.dDX * 16.0;
      double var9 = this.gY + (this.tc.nextDouble() - 0.5) * 8.0 - var2.dDY * 16.0;
      return this.U(var5, var7, var9);
   }

   protected boolean U(double var1, double var3, double var5) {
      double var7 = this.gW;
      double var9 = this.gX;
      double var11 = this.gY;
      this.gW = var1;
      this.gX = var3;
      this.gY = var5;
      boolean var13 = false;
      net.minecraft.util.b var14 = new net.minecraft.util.b(this.gW, this.gX, this.gY);
      if (this.bes.aJ(var14)) {
         boolean var15 = false;

         while (!var15 && var14.xg() > 0) {
            net.minecraft.util.b var16 = var14.arK();
            Block var17 = this.bes.L(var16).dg();
            if (var17.xO().Ak()) {
               var15 = true;
            } else {
               this.gX--;
               var14 = var16;
            }
         }

         if (var15) {
            super.S(this.gW, this.gX, this.gY);
            if (this.bes.a(this, this.Ve()).isEmpty() && !this.bes.u(this.Ve())) {
               var13 = true;
            }
         }
      }

      if (!var13) {
         this.setPosition(var7, var9, var11);
         return false;
      } else {
         short var28 = 128;

         for (int var29 = 0; var29 < 128; var29++) {
            double var30 = (double)var29 / 127.0;
            float var19 = (this.tc.nextFloat() - 0.5F) * 0.2F;
            float var20 = (this.tc.nextFloat() - 0.5F) * 0.2F;
            float var21 = (this.tc.nextFloat() - 0.5F) * 0.2F;
            double var22 = var7 + (this.gW - var7) * var30 + (this.tc.nextDouble() - 0.5) * (double)this.width * 2.0;
            double var24 = var9 + (this.gX - var9) * var30 + this.tc.nextDouble() * (double)this.height;
            double var26 = var11 + (this.gY - var11) * var30 + (this.tc.nextDouble() - 0.5) * (double)this.width * 2.0;
            this.bes.a(net.minecraft.util.as.dAK, var22, var24, var26, (double)var19, (double)var20, (double)var21);
         }

         this.bes.a(var7, var9, var11, "mob.endermen.portal", 1.0F, 1.0F);
         this.a("mob.endermen.portal", 1.0F, 1.0F);
         return true;
      }
   }

   @Override
   protected String VN() {
      return this.ZU() ? "mob.endermen.scream" : "mob.endermen.idle";
   }

   @Override
   protected String Wz() {
      return "mob.endermen.hit";
   }

   @Override
   protected String WA() {
      return "mob.endermen.death";
   }

   @Override
   protected Item VO() {
      return Items.cUO;
   }

   @Override
   protected void a(boolean var1, int var2) {
      Item var3 = this.VO();
      if (var3 != null) {
         int var4 = this.tc.nextInt(2 + var2);

         for (int var5 = 0; var5 < var4; var5++) {
            this.d(var3, 1);
         }
      }
   }

   public void E(IBlockState var1) {
      this.cvY.b(16, (short)(Block.a(var1) & 65535));
   }

   public IBlockState ZT() {
      return Block.aL(this.cvY.em(16) & '\uffff');
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         if (var1.dl() == null || !(var1.dl() instanceof j)) {
            if (!this.bes.dGM) {
               this.bb(true);
            }

            if (var1 instanceof net.minecraft.util.af && var1.dl() instanceof EntityPlayer) {
               if (var1.dl() instanceof net.minecraft.entity.player.e && ((net.minecraft.entity.player.e)var1.dl()).cMp.amT()) {
                  this.bb(false);
               } else {
                  this.cHv = true;
               }
            }

            if (var1 instanceof net.minecraft.util.ag) {
               this.cHv = false;

               for (int var4 = 0; var4 < 64; var4++) {
                  if (this.ZS()) {
                     return true;
                  }
               }

               return false;
            }
         }

         boolean var3 = super.a(var1, var2);
         if (var1.asN() && this.tc.nextInt(10) != 0) {
            this.ZS();
         }

         return var3;
      }
   }

   public boolean ZU() {
      return this.cvY.el(18) > 0;
   }

   public void bb(boolean var1) {
      this.cvY.b(18, (byte)(var1 ? 1 : 0));
   }

   static {
      cHu.add(Blocks.cOu);
      cHu.add(Blocks.cOv);
      cHu.add(Blocks.cOE);
      cHu.add(Blocks.cOF);
      cHu.add(Blocks.cPf);
      cHu.add(Blocks.cPg);
      cHu.add(Blocks.cPh);
      cHu.add(Blocks.cPi);
      cHu.add(Blocks.cPo);
      cHu.add(Blocks.cQc);
      cHu.add(Blocks.cQd);
      cHu.add(Blocks.cQm);
      cHu.add(Blocks.cQC);
      cHu.add(Blocks.cQO);
   }
}
