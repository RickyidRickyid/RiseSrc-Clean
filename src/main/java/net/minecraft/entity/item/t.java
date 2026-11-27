package net.minecraft.entity.item;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.world.World;

public class t extends net.minecraft.entity.l {
   public u cGs;

   public t(World var1) {
      super(var1);
   }

   public t(World var1, net.minecraft.util.b var2, ao var3) {
      super(var1, var2);
      ArrayList var4 = Lists.newArrayList();

      for (u var8 : u.values()) {
         this.cGs = var8;
         this.t(var3);
         if (this.Vw()) {
            var4.add(var8);
         }
      }

      if (!var4.isEmpty()) {
         this.cGs = (u)var4.get(this.tc.nextInt(var4.size()));
      }

      this.t(var3);
   }

   public t(World var1, net.minecraft.util.b var2, ao var3, String var4) {
      this(var1, var2, var3);

      for (u var8 : u.values()) {
         if (var8.cGU.equals(var4)) {
            this.cGs = var8;
            break;
         }
      }

      this.t(var3);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      var1.R("Motive", this.cGs.cGU);
      super.d(var1);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      String var2 = var1.eN("Motive");

      for (u var6 : u.values()) {
         if (var6.cGU.equals(var2)) {
            this.cGs = var6;
         }
      }

      if (this.cGs == null) {
         this.cGs = u.cGt;
      }

      super.e(var1);
   }

   @Override
   public int Vx() {
      return this.cGs.cGV;
   }

   @Override
   public int Vy() {
      return this.cGs.cGW;
   }

   @Override
   public void ac(Entity var1) {
      if (this.bes.SU().gy("doEntityDrops")) {
         if (var1 instanceof EntityPlayer var2 && var2.cLJ.cNc) {
            return;
         }

         this.a(new ItemStack(Items.cTH), 0.0F);
      }
   }

   @Override
   public void b(double var1, double var3, double var5, float var7, float var8) {
      net.minecraft.util.b var9 = this.cwS.ai(var1 - this.gW, var3 - this.gX, var5 - this.gY);
      this.setPosition((double)var9.xf(), (double)var9.xg(), (double)var9.xj());
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      net.minecraft.util.b var11 = this.cwS.ai(var1 - this.gW, var3 - this.gX, var5 - this.gY);
      this.setPosition((double)var11.xf(), (double)var11.xg(), (double)var11.xj());
   }
}
