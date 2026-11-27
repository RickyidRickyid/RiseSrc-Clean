package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class s extends a {
   protected s(int var1, ResourceLocation var2, int var3, z var4) {
      super(var1, var2, var3, var4);
      if (var4 == z.cuB) {
         this.ee("lootBonusDigger");
      } else if (var4 == z.cuC) {
         this.ee("lootBonusFishing");
      } else {
         this.ee("lootBonus");
      }
   }

   @Override
   public int ei(int var1) {
      return 15 + (var1 - 1) * 9;
   }

   @Override
   public int ej(int var1) {
      return super.ei(var1) + 50;
   }

   @Override
   public int TQ() {
      return 3;
   }

   @Override
   public boolean a(a var1) {
      return super.a(var1) && var1.ctU != ctL.ctU;
   }
}
