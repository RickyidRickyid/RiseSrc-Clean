package net.minecraft.item;

import net.minecraft.block.BlockDispenser;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class y extends Item {
   static final int[] cYU = new int[]{11, 16, 15, 13};
   public static final String[] cYV = new String[]{
      "minecraft:items/empty_armor_slot_helmet",
      "minecraft:items/empty_armor_slot_chestplate",
      "minecraft:items/empty_armor_slot_leggings",
      "minecraft:items/empty_armor_slot_boots"
   };
   private static final net.minecraft.dispenser.c cYW = new z();
   public final int cYX;
   public final int cYY;
   public final int cYZ;
   private final aa cZa;

   public y(aa var1, int var2, int var3) {
      this.cZa = var1;
      this.cYX = var3;
      this.cYZ = var2;
      this.cYY = var1.fY(var3);
      this.fW(var1.fX(var3));
      this.cYD = 1;
      this.d(net.minecraft.creativetab.a.ctd);
      BlockDispenser.aXn.b(this, cYW);
   }

   @Override
   public int e(ItemStack var1, int var2) {
      if (var2 > 0) {
         return 16777215;
      } else {
         int var3 = this.az(var1);
         if (var3 < 0) {
            var3 = 16777215;
         }

         return var3;
      }
   }

   @Override
   public int aeo() {
      return this.cZa.aew();
   }

   public aa aez() {
      return this.cZa;
   }

   public boolean ay(ItemStack var1) {
      return this.cZa == aa.cZb && var1.aeV() && var1.aeW().C("display", 10) && var1.aeW().eQ("display").C("color", 3);
   }

   public int az(ItemStack var1) {
      if (this.cZa != aa.cZb) {
         return -1;
      } else {
         net.minecraft.nbt.n var2 = var1.aeW();
         if (var2 != null) {
            net.minecraft.nbt.n var3 = var2.eQ("display");
            if (var3 != null && var3.C("color", 3)) {
               return var3.eJ("color");
            }
         }

         return 10511680;
      }
   }

   public void aA(ItemStack var1) {
      if (this.cZa == aa.cZb) {
         net.minecraft.nbt.n var2 = var1.aeW();
         if (var2 != null) {
            net.minecraft.nbt.n var3 = var2.eQ("display");
            if (var3.eG("color")) {
               var3.eS("color");
            }
         }
      }
   }

   public void f(ItemStack var1, int var2) {
      if (this.cZa != aa.cZb) {
         throw new UnsupportedOperationException("Can't dye non-leather!");
      } else {
         net.minecraft.nbt.n var3 = var1.aeW();
         if (var3 == null) {
            var3 = new net.minecraft.nbt.n();
            var1.u(var3);
         }

         net.minecraft.nbt.n var4 = var3.eQ("display");
         if (!var3.C("display", 10)) {
            var3.b("display", var4);
         }

         var4.B("color", var2);
      }
   }

   @Override
   public boolean b(ItemStack var1, ItemStack var2) {
      return this.cZa.aex() == var2.bP() || super.b(var1, var2);
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      int var4 = net.minecraft.entity.p.W(var1) - 1;
      ItemStack var5 = var3.eH(var4);
      if (var5 == null) {
         var3.c(var4, var1.aeS());
         var1.dap = 0;
      }

      return var1;
   }
}
