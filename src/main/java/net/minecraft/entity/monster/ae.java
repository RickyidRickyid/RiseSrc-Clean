package net.minecraft.entity.monster;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class ae extends aa {
   private final ag cIg;

   public ae(World var1) {
      super(var1);
      this.p(0.4F, 0.3F);
      this.cxn.a(1, new net.minecraft.entity.ai.au(this));
      this.cxn.a(3, this.cIg = new ag(this));
      this.cxn.a(4, new net.minecraft.entity.ai.b(this, EntityPlayer.class, 1.0, false));
      this.cxn.a(5, new af(this));
      this.cxo.a(1, new net.minecraft.entity.ai.v(this, true));
      this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, EntityPlayer.class, true));
   }

   @Override
   public double Mv() {
      return 0.2;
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
      this.a(net.minecraft.entity.aj.czJ).as(1.0);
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
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         if (var1 instanceof net.minecraft.util.af || var1 == net.minecraft.util.ad.dyC) {
            this.cIg.aas();
         }

         return super.a(var1, var2);
      }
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
   public void DY() {
      this.cxY = this.pn;
      super.DY();
   }

   @Override
   public float ad(net.minecraft.util.b var1) {
      return this.bes.L(var1.arK()).dg() == Blocks.cOt ? 10.0F : super.ad(var1);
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
