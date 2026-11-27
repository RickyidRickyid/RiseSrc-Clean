package net.minecraft.tileentity;

import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ba;
import net.minecraft.util.bi;
import net.minecraft.util.bt;

public class u extends d implements bi, net.minecraft.world.m {
   public int cDd;
   public float dwd;
   public float dwe;
   public float dwf;
   public float dwg;
   public float dwh;
   public float dwi;
   public float dwj;
   public float dwk;
   public float dwl;
   private static final Random dwm = new Random();
   private String csv;

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      if (this.yI()) {
         var1.R("CustomName", this.csv);
      }
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      if (var1.C("CustomName", 8)) {
         this.csv = var1.eN("CustomName");
      }
   }

   @Override
   public void jR() {
      this.dwi = this.dwh;
      this.dwk = this.dwj;
      EntityPlayer var1 = this.bes.o((double)((float)this.bcD.xf() + 0.5F), (double)((float)this.bcD.xg() + 0.5F), (double)((float)this.bcD.xj() + 0.5F), 3.0);
      if (var1 != null) {
         double var2 = var1.gW - (double)((float)this.bcD.xf() + 0.5F);
         double var4 = var1.gY - (double)((float)this.bcD.xj() + 0.5F);
         this.dwl = (float)bt.z(var4, var2);
         this.dwh += 0.1F;
         if (this.dwh < 0.5F || dwm.nextInt(40) == 0) {
            float var6 = this.dwf;

            do {
               this.dwf = this.dwf + (float)(dwm.nextInt(4) - dwm.nextInt(4));
            } while (var6 == this.dwf);
         }
      } else {
         this.dwl += 0.02F;
         this.dwh -= 0.1F;
      }

      while (this.dwj >= (float) Math.PI) {
         this.dwj -= (float) (Math.PI * 2);
      }

      while (this.dwj < (float) -Math.PI) {
         this.dwj += (float) (Math.PI * 2);
      }

      while (this.dwl >= (float) Math.PI) {
         this.dwl -= (float) (Math.PI * 2);
      }

      while (this.dwl < (float) -Math.PI) {
         this.dwl += (float) (Math.PI * 2);
      }

      float var7 = this.dwl - this.dwj;

      while (var7 >= (float) Math.PI) {
         var7 -= (float) (Math.PI * 2);
      }

      while (var7 < (float) -Math.PI) {
         var7 += (float) (Math.PI * 2);
      }

      this.dwj += var7 * 0.4F;
      this.dwh = bt.I(this.dwh, 0.0F, 1.0F);
      this.cDd++;
      this.dwe = this.dwd;
      float var3 = (this.dwf - this.dwd) * 0.4F;
      float var9 = 0.2F;
      var3 = bt.I(var3, -0.2F, 0.2F);
      this.dwg = this.dwg + (var3 - this.dwg) * 0.9F;
      this.dwd = this.dwd + this.dwg;
   }

   @Override
   public String yH() {
      return this.yI() ? this.csv : "container.enchant";
   }

   @Override
   public boolean yI() {
      return this.csv != null && this.csv.length() > 0;
   }

   public void ev(String var1) {
      this.csv = var1;
   }

   @Override
   public ba yJ() {
      return (ba)(this.yI() ? new net.minecraft.util.s(this.yH()) : new net.minecraft.util.t(this.yH()));
   }

   @Override
   public net.minecraft.inventory.b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new net.minecraft.inventory.j(var1, this.bes, this.bcD);
   }

   @Override
   public String yK() {
      return "minecraft:enchanting_table";
   }
}
