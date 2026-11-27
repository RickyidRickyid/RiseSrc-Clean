package net.minecraft.item;

import com.google.common.collect.Multimap;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cp extends Item {
   public final float daB;
   private final v daC;

   public cp(v var1) {
      this.daC = var1;
      this.cYD = 1;
      this.fW(var1.aes());
      this.d(net.minecraft.creativetab.a.ctd);
      this.daB = 4.0F + var1.aeu();
   }

   public float aeu() {
      return this.daC.aeu();
   }

   @Override
   public float a(ItemStack var1, Block var2) {
      if (var2 == Blocks.cOY) {
         return 15.0F;
      } else {
         Material var3 = var2.xO();
         return var3 != Material.bhW && var3 != Material.bhX && var3 != Material.bih && var3 != Material.bhV && var3 != Material.bio ? 1.0F : 1.5F;
      }
   }

   @Override
   public boolean a(ItemStack var1, EntityLivingBase var2, EntityLivingBase var3) {
      var1.b(1, var3);
      return true;
   }

   @Override
   public boolean a(ItemStack var1, World var2, Block var3, net.minecraft.util.b var4, EntityLivingBase var5) {
      if ((double)var3.b(var2, var4) != 0.0) {
         var1.b(2, var5);
      }

      return true;
   }

   @Override
   public boolean aei() {
      return true;
   }

   @Override
   public a ap(ItemStack var1) {
      return a.cXP;
   }

   @Override
   public int aq(ItemStack var1) {
      return 72000;
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      var3.c(var1, this.aq(var1));
      return var1;
   }

   @Override
   public boolean F(Block var1) {
      return var1 == Blocks.cOY;
   }

   @Override
   public int aeo() {
      return this.daC.aew();
   }

   public String afj() {
      return this.daC.toString();
   }

   @Override
   public boolean b(ItemStack var1, ItemStack var2) {
      return this.daC.aex() == var2.bP() || super.b(var1, var2);
   }

   @Override
   public Multimap<String, net.minecraft.entity.ai.attributes.a> aer() {
      Multimap var1 = super.aer();
      var1.put(net.minecraft.entity.aj.czJ.Ye(), new net.minecraft.entity.ai.attributes.a(cYA, "Weapon modifier", (double)this.daB, 0));
      return var1;
   }
}
