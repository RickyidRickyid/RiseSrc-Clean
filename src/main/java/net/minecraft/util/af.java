package net.minecraft.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class af extends ad {
   protected Entity dyT;
   private boolean dyU = false;

   public af(String var1, Entity var2) {
      super(var1);
      this.dyT = var2;
   }

   public af atf() {
      this.dyU = true;
      return this;
   }

   public boolean atg() {
      return this.dyU;
   }

   @Override
   public Entity dl() {
      return this.dyT;
   }

   @Override
   public ba ad(EntityLivingBase var1) {
      ItemStack var2 = this.dyT instanceof EntityLivingBase ? ((EntityLivingBase)this.dyT).VW() : null;
      String var3 = "death.attack." + this.dyP;
      String var4 = var3 + ".item";
      return var2 != null && var2.aeZ() && cr.gq(var4) ? new t(var4, var1.yJ(), this.dyT.yJ(), var2.Ey()) : new t(var3, var1.yJ(), this.dyT.yJ());
   }

   @Override
   public boolean asZ() {
      return this.dyT != null && this.dyT instanceof EntityLivingBase && !(this.dyT instanceof EntityPlayer);
   }
}
