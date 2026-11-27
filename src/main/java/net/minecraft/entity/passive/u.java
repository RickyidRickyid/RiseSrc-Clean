package net.minecraft.entity.passive;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.ai.ao;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.az;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class u extends b {
   private final net.minecraft.inventory.af cKn = new net.minecraft.inventory.af(new v(this), 2, 1);
   private static final Map<net.minecraft.item.b, float[]> cKo = Maps.newEnumMap(net.minecraft.item.b.class);
   private int cKp;
   private final net.minecraft.entity.ai.l cKq = new net.minecraft.entity.ai.l(this);

   public static float[] a(net.minecraft.item.b var0) {
      return cKo.get(var0);
   }

   public u(World var1) {
      super(var1);
      this.p(0.9F, 1.3F);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxn.a(0, new au(this));
      this.cxn.a(1, new ao(this, 1.25));
      this.cxn.a(2, new net.minecraft.entity.ai.aa(this, 1.0));
      this.cxn.a(3, new az(this, 1.1, Items.cTi, false));
      this.cxn.a(4, new net.minecraft.entity.ai.t(this, 1.1));
      this.cxn.a(5, this.cKq);
      this.cxn.a(6, new bd(this, 1.0));
      this.cxn.a(7, new be(this, EntityPlayer.class, 6.0F));
      this.cxn.a(8, new net.minecraft.entity.ai.z(this));
      this.cKn.g(0, new ItemStack(Items.cUq, 1, 0));
      this.cKn.g(1, new ItemStack(Items.cUq, 1, 0));
   }

   @Override
   protected void VR() {
      this.cKp = this.cKq.Xy();
      super.VR();
   }

   @Override
   public void DZ() {
      if (this.bes.dGM) {
         this.cKp = Math.max(0, this.cKp - 1);
      }

      super.DZ();
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(8.0);
      this.a(net.minecraft.entity.aj.czI).as(0.23F);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, new Byte((byte)0));
   }

   @Override
   protected void a(boolean var1, int var2) {
      if (!this.abV()) {
         this.a(new ItemStack(Item.I(Blocks.cPd), 1, this.abU().yP()), 0.0F);
      }

      int var3 = this.tc.nextInt(2) + 1 + this.tc.nextInt(1 + var2);

      for (int var4 = 0; var4 < var3; var4++) {
         if (this.isBurning()) {
            this.d(Items.cUH, 1);
         } else {
            this.d(Items.cUG, 1);
         }
      }
   }

   @Override
   protected Item VO() {
      return Item.I(Blocks.cPd);
   }

   @Override
   public void a(byte var1) {
      if (var1 == 10) {
         this.cKp = 40;
      } else {
         super.a(var1);
      }
   }

   public float bo(float var1) {
      return this.cKp <= 0
         ? 0.0F
         : (this.cKp >= 4 && this.cKp <= 36 ? 1.0F : (this.cKp < 4 ? ((float)this.cKp - var1) / 4.0F : -((float)(this.cKp - 40) - var1) / 4.0F));
   }

   public float bp(float var1) {
      if (this.cKp > 4 && this.cKp <= 36) {
         float var2 = ((float)(this.cKp - 4) - var1) / 32.0F;
         return (float) (Math.PI / 5) + 0.2199115F * bt.bx(var2 * 28.7F);
      } else {
         return this.cKp > 0 ? (float) (Math.PI / 5) : this.po / (180.0F / (float)Math.PI);
      }
   }

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (var2 != null && var2.bP() == Items.cUy && !this.abV() && !this.Vl()) {
         if (!this.bes.dGM) {
            this.bC(true);
            int var3 = 1 + this.tc.nextInt(3);

            for (int var4 = 0; var4 < var3; var4++) {
               net.minecraft.entity.item.i var5 = this.a(new ItemStack(Item.I(Blocks.cPd), 1, this.abU().yP()), 1.0F);
               var5.ug = var5.ug + (double)(this.tc.nextFloat() * 0.05F);
               var5.uf = var5.uf + (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.1F);
               var5.uh = var5.uh + (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.1F);
            }
         }

         var2.b(1, var1);
         this.a("mob.sheep.shear", 1.0F, 1.0F);
      }

      return super.q(var1);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.o("Sheared", this.abV());
      var1.a("Color", (byte)this.abU().yP());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.bC(var1.eR("Sheared"));
      this.b(net.minecraft.item.b.fS(var1.eH("Color")));
   }

   @Override
   protected String VN() {
      return "mob.sheep.say";
   }

   @Override
   protected String Wz() {
      return "mob.sheep.say";
   }

   @Override
   protected String WA() {
      return "mob.sheep.say";
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.sheep.step", 0.15F, 1.0F);
   }

   public net.minecraft.item.b abU() {
      return net.minecraft.item.b.fS(this.cvY.el(16) & 15);
   }

   public void b(net.minecraft.item.b var1) {
      byte var2 = this.cvY.el(16);
      this.cvY.b(16, (byte)(var2 & 240 | var1.yP() & 15));
   }

   public boolean abV() {
      return (this.cvY.el(16) & 16) != 0;
   }

   public void bC(boolean var1) {
      byte var2 = this.cvY.el(16);
      if (var1) {
         this.cvY.b(16, (byte)(var2 | 16));
      } else {
         this.cvY.b(16, (byte)(var2 & -17));
      }
   }

   public static net.minecraft.item.b d(Random var0) {
      int var1 = var0.nextInt(100);
      return var1 < 5
         ? net.minecraft.item.b.cYh
         : (
            var1 < 10
               ? net.minecraft.item.b.cXZ
               : (
                  var1 < 15
                     ? net.minecraft.item.b.cYa
                     : (var1 < 18 ? net.minecraft.item.b.cYe : (var0.nextInt(500) == 0 ? net.minecraft.item.b.cXY : net.minecraft.item.b.cXS))
               )
         );
   }

   public u h(net.minecraft.entity.h var1) {
      u var2 = (u)var1;
      u var3 = new u(this.bes);
      var3.b(this.a(this, var2));
      return var3;
   }

   @Override
   public void VJ() {
      this.bC(false);
      if (this.Vl()) {
         this.eB(60);
      }
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      var2 = super.a(var1, var2);
      this.b(d(this.bes.dGA));
      return var2;
   }

   private net.minecraft.item.b a(b var1, b var2) {
      int var3 = ((u)var1).abU().aea();
      int var4 = ((u)var2).abU().aea();
      this.cKn.fi(0).gf(var3);
      this.cKn.fi(1).gf(var4);
      ItemStack var5 = net.minecraft.item.crafting.a.afk().a(this.cKn, var1.bes);
      int var6;
      if (var5 != null && var5.bP() == Items.cUq) {
         var6 = var5.yP();
      } else {
         var6 = this.bes.dGA.nextBoolean() ? var3 : var4;
      }

      return net.minecraft.item.b.fR(var6);
   }

   @Override
   public float getEyeHeight() {
      return 0.95F * this.height;
   }

   static {
      cKo.put(net.minecraft.item.b.cXS, new float[]{1.0F, 1.0F, 1.0F});
      cKo.put(net.minecraft.item.b.cXT, new float[]{0.85F, 0.5F, 0.2F});
      cKo.put(net.minecraft.item.b.cXU, new float[]{0.7F, 0.3F, 0.85F});
      cKo.put(net.minecraft.item.b.cXV, new float[]{0.4F, 0.6F, 0.85F});
      cKo.put(net.minecraft.item.b.cXW, new float[]{0.9F, 0.9F, 0.2F});
      cKo.put(net.minecraft.item.b.cXX, new float[]{0.5F, 0.8F, 0.1F});
      cKo.put(net.minecraft.item.b.cXY, new float[]{0.95F, 0.5F, 0.65F});
      cKo.put(net.minecraft.item.b.cXZ, new float[]{0.3F, 0.3F, 0.3F});
      cKo.put(net.minecraft.item.b.cYa, new float[]{0.6F, 0.6F, 0.6F});
      cKo.put(net.minecraft.item.b.cYb, new float[]{0.3F, 0.5F, 0.6F});
      cKo.put(net.minecraft.item.b.cYc, new float[]{0.5F, 0.25F, 0.7F});
      cKo.put(net.minecraft.item.b.cYd, new float[]{0.2F, 0.3F, 0.7F});
      cKo.put(net.minecraft.item.b.cYe, new float[]{0.4F, 0.3F, 0.2F});
      cKo.put(net.minecraft.item.b.cYf, new float[]{0.4F, 0.5F, 0.2F});
      cKo.put(net.minecraft.item.b.cYg, new float[]{0.6F, 0.2F, 0.2F});
      cKo.put(net.minecraft.item.b.cYh, new float[]{0.1F, 0.1F, 0.1F});
   }
}
