package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.ai.ao;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.az;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class e extends b {
   public e(World var1) {
      super(var1);
      this.p(0.9F, 1.3F);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxn.a(0, new au(this));
      this.cxn.a(1, new ao(this, 2.0));
      this.cxn.a(2, new net.minecraft.entity.ai.aa(this, 1.0));
      this.cxn.a(3, new az(this, 1.25, Items.cTi, false));
      this.cxn.a(4, new net.minecraft.entity.ai.t(this, 1.25));
      this.cxn.a(5, new bd(this, 1.0));
      this.cxn.a(6, new be(this, EntityPlayer.class, 6.0F));
      this.cxn.a(7, new net.minecraft.entity.ai.z(this));
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(10.0);
      this.a(net.minecraft.entity.aj.czI).as(0.2F);
   }

   @Override
   protected String VN() {
      return "mob.cow.say";
   }

   @Override
   protected String Wz() {
      return "mob.cow.hurt";
   }

   @Override
   protected String WA() {
      return "mob.cow.hurt";
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.cow.step", 0.15F, 1.0F);
   }

   @Override
   protected float WL() {
      return 0.4F;
   }

   @Override
   protected Item VO() {
      return Items.cTZ;
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(3) + this.tc.nextInt(1 + var2);

      for (int var4 = 0; var4 < var3; var4++) {
         this.d(Items.cTZ, 1);
      }

      var3 = this.tc.nextInt(3) + 1 + this.tc.nextInt(1 + var2);

      for (int var6 = 0; var6 < var3; var6++) {
         if (this.isBurning()) {
            this.d(Items.cUD, 1);
         } else {
            this.d(Items.cUC, 1);
         }
      }
   }

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (var2 != null && var2.bP() == Items.cTQ && !var1.cLJ.cNc && !this.Vl()) {
         if (var2.dap-- == 1) {
            var1.cLn.g(var1.cLn.cMU, new ItemStack(Items.cUa));
         } else if (!var1.cLn.ah(new ItemStack(Items.cUa))) {
            var1.d(new ItemStack(Items.cUa, 1, 0), false);
         }

         return true;
      } else {
         return super.q(var1);
      }
   }

   public e c(net.minecraft.entity.h var1) {
      return new e(this.bes);
   }

   @Override
   public float getEyeHeight() {
      return this.height;
   }
}
