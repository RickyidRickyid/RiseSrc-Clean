package net.minecraft.item;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.d;
import net.minecraft.world.World;

public class bc extends bg {
   private final boolean cZt;

   public bc(boolean var1) {
      super(0, 0.0F, false);
      this.cZt = var1;
   }

   @Override
   public int aE(ItemStack var1) {
      bd var2 = bd.aG(var1);
      return this.cZt && var2.aeF() ? var2.aeD() : var2.aeB();
   }

   @Override
   public float aF(ItemStack var1) {
      bd var2 = bd.aG(var1);
      return this.cZt && var2.aeF() ? var2.aeE() : var2.aeC();
   }

   @Override
   public String ar(ItemStack var1) {
      return bd.aG(var1) == bd.cZx ? "+0-1+2+3+13&4-4" : null;
   }

   @Override
   protected void d(ItemStack var1, World var2, EntityPlayer var3) {
      bd var4 = bd.aG(var1);
      if (var4 == bd.cZx) {
         var3.b(new d(net.minecraft.potion.a.dke.dkr, 1200, 3));
         var3.b(new d(net.minecraft.potion.a.dkc.dkr, 300, 2));
         var3.b(new d(net.minecraft.potion.a.djU.dkr, 300, 1));
      }

      super.d(var1, var2, var3);
   }

   @Override
   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      for (bd var7 : bd.values()) {
         if (!this.cZt || var7.aeF()) {
            var3.add(new ItemStack(this, 1, var7.yP()));
         }
      }
   }

   @Override
   public String ao(ItemStack var1) {
      bd var2 = bd.aG(var1);
      return this.yo() + "." + var2.yo() + "." + (this.cZt && var2.aeF() ? "cooked" : "raw");
   }
}
