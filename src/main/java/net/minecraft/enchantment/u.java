package net.minecraft.enchantment;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ad;
import net.minecraft.util.bt;

public class u extends a {
   private static final String[] cup = new String[]{"all", "fire", "fall", "explosion", "projectile"};
   private static final int[] cuq = new int[]{1, 10, 5, 5, 3};
   private static final int[] cur = new int[]{11, 8, 6, 8, 6};
   private static final int[] cus = new int[]{20, 12, 10, 12, 15};
   public final int cut;

   public u(int var1, ResourceLocation var2, int var3, int var4) {
      super(var1, var2, var3, z.cuv);
      this.cut = var4;
      if (var4 == 2) {
         this.ctW = z.cuw;
      }
   }

   @Override
   public int ei(int var1) {
      return cuq[this.cut] + (var1 - 1) * cur[this.cut];
   }

   @Override
   public int ej(int var1) {
      return this.ei(var1) + cus[this.cut];
   }

   @Override
   public int TQ() {
      return 4;
   }

   @Override
   public int a(int var1, ad var2) {
      if (var2.asP()) {
         return 0;
      } else {
         float var3 = (float)(6 + var1 * var1) / 3.0F;
         return this.cut == 0
            ? bt.bL(var3 * 0.75F)
            : (
               this.cut == 1 && var2.asW()
                  ? bt.bL(var3 * 1.25F)
                  : (
                     this.cut == 2 && var2 == ad.dyz
                        ? bt.bL(var3 * 2.5F)
                        : (this.cut == 3 && var2.asL() ? bt.bL(var3 * 1.5F) : (this.cut == 4 && var2.asJ() ? bt.bL(var3 * 1.5F) : 0))
                  )
            );
      }
   }

   @Override
   public String getName() {
      return "enchantment.protect." + cup[this.cut];
   }

   @Override
   public boolean a(a var1) {
      return !(var1 instanceof u var2) ? super.a(var1) : var2.cut != this.cut && (this.cut == 2 || var2.cut == 2);
   }

   public static int a(Entity var0, int var1) {
      int var2 = l.a(a.ctw.ctU, var0.UN());
      if (var2 > 0) {
         var1 -= bt.bL((float)var1 * (float)var2 * 0.15F);
      }

      return var1;
   }

   public static double c(Entity var0, double var1) {
      int var3 = l.a(a.cty.ctU, var0.UN());
      if (var3 > 0) {
         var1 -= (double)bt.aI(var1 * (double)((float)var3 * 0.15F));
      }

      return var1;
   }
}
