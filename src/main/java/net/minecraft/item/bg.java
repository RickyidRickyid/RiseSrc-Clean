package net.minecraft.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.d;
import net.minecraft.world.World;

public class bg extends Item {
   public final int cZH = 32;
   private final int cZI;
   private final float cZJ;
   private final boolean cZK;
   private boolean cZL;
   private int cZM;
   private int cZN;
   private int cZO;
   private float cZP;

   public bg(int var1, float var2, boolean var3) {
      this.cZI = var1;
      this.cZK = var3;
      this.cZJ = var2;
      this.d(net.minecraft.creativetab.a.ctb);
   }

   public bg(int var1, boolean var2) {
      this(var1, 0.6F, var2);
   }

   @Override
   public ItemStack b(ItemStack var1, World var2, EntityPlayer var3) {
      var1.dap--;
      var3.acK().a(this, var1);
      var2.a((Entity)var3, "random.burp", 0.5F, var2.dGA.nextFloat() * 0.1F + 0.9F);
      this.d(var1, var2, var3);
      var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
      return var1;
   }

   protected void d(ItemStack var1, World var2, EntityPlayer var3) {
      if (!var2.dGM && this.cZM > 0 && var2.dGA.nextFloat() < this.cZP) {
         var3.b(new d(this.cZM, this.cZN * 20, this.cZO));
      }
   }

   @Override
   public int aq(ItemStack var1) {
      return 32;
   }

   @Override
   public a ap(ItemStack var1) {
      return a.cXN;
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      if (var3.bK(this.cZL)) {
         var3.c(var1, this.aq(var1));
      }

      return var1;
   }

   public int aE(ItemStack var1) {
      return this.cZI;
   }

   public int aeH() {
      return this.cZM;
   }

   public float aF(ItemStack var1) {
      return this.cZJ;
   }

   public boolean aeI() {
      return this.cZK;
   }

   public bg a(int var1, int var2, int var3, float var4) {
      this.cZM = var1;
      this.cZN = var2;
      this.cZO = var3;
      this.cZP = var4;
      return this;
   }

   public bg aeJ() {
      this.cZL = true;
      return this;
   }
}
