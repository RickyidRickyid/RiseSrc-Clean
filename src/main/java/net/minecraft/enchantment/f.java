package net.minecraft.enchantment;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ac;
import net.minecraft.util.ResourceLocation;

public class f extends a {
   private static final String[] ctX = new String[]{"all", "undead", "arthropods"};
   private static final int[] ctY = new int[]{1, 5, 5};
   private static final int[] ctZ = new int[]{11, 8, 8};
   private static final int[] cua = new int[]{20, 20, 20};
   public final int cub;

   public f(int var1, ResourceLocation var2, int var3, int var4) {
      super(var1, var2, var3, z.cuA);
      this.cub = var4;
   }

   @Override
   public int ei(int var1) {
      return ctY[this.cub] + (var1 - 1) * ctZ[this.cub];
   }

   @Override
   public int ej(int var1) {
      return this.ei(var1) + cua[this.cub];
   }

   @Override
   public int TQ() {
      return 5;
   }

   @Override
   public float a(int var1, net.minecraft.entity.z var2) {
      return this.cub == 0
         ? (float)var1 * 1.25F
         : (
            this.cub == 1 && var2 == net.minecraft.entity.z.czn
               ? (float)var1 * 2.5F
               : (this.cub == 2 && var2 == net.minecraft.entity.z.czo ? (float)var1 * 2.5F : 0.0F)
         );
   }

   @Override
   public String getName() {
      return "enchantment.damage." + ctX[this.cub];
   }

   @Override
   public boolean a(a var1) {
      return !(var1 instanceof f);
   }

   @Override
   public boolean T(ItemStack var1) {
      return var1.bP() instanceof ac || super.T(var1);
   }

   @Override
   public void a(EntityLivingBase var1, Entity var2, int var3) {
      if (var2 instanceof EntityLivingBase var4 && this.cub == 2 && var4.WK() == net.minecraft.entity.z.czo) {
         int var5 = 20 + var1.Wn().nextInt(10 * var3);
         var4.b(new net.minecraft.potion.d(net.minecraft.potion.a.djN.dkr, var5, 3));
      }
   }
}
