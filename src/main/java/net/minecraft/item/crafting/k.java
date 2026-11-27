package net.minecraft.item.crafting;

import net.minecraft.init.Items;
import net.minecraft.inventory.af;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

class k implements d {
   k() {
   }

   @Override
   public boolean c(af var1, World var2) {
      boolean var3 = false;

      for (int var4 = 0; var4 < var1.Zu(); var4++) {
         ItemStack var5 = var1.fi(var4);
         if (var5 != null && var5.bP() == Items.cVY) {
            if (var3) {
               return false;
            }

            if (net.minecraft.tileentity.h.aS(var5) >= 6) {
               return false;
            }

            var3 = true;
         }
      }

      return !var3 ? false : this.c(var1) != null;
   }

   @Override
   public ItemStack a(af var1) {
      ItemStack var2 = null;

      for (int var3 = 0; var3 < var1.Zu(); var3++) {
         ItemStack var4 = var1.fi(var3);
         if (var4 != null && var4.bP() == Items.cVY) {
            var2 = var4.aeS();
            var2.dap = 1;
            break;
         }
      }

      net.minecraft.tileentity.i var8 = this.c(var1);
      if (var8 != null) {
         int var9 = 0;

         for (int var5 = 0; var5 < var1.Zu(); var5++) {
            ItemStack var6 = var1.fi(var5);
            if (var6 != null && var6.bP() == Items.cUq) {
               var9 = var6.yP();
               break;
            }
         }

         net.minecraft.nbt.n var10 = var2.j("BlockEntityTag", true);
         net.minecraft.nbt.v var11 = null;
         if (var10.C("Patterns", 9)) {
            var11 = var10.D("Patterns", 10);
         } else {
            var11 = new net.minecraft.nbt.v();
            var10.b("Patterns", var11);
         }

         net.minecraft.nbt.n var7 = new net.minecraft.nbt.n();
         var7.R("Pattern", var8.aqP());
         var7.B("Color", var9);
         var11.a(var7);
      }

      return var2;
   }

   @Override
   public int afo() {
      return 10;
   }

   @Override
   public ItemStack afp() {
      return null;
   }

   @Override
   public ItemStack[] b(af var1) {
      ItemStack[] var2 = new ItemStack[var1.Zu()];

      for (int var3 = 0; var3 < var2.length; var3++) {
         ItemStack var4 = var1.fi(var3);
         if (var4 != null && var4.bP().aem()) {
            var2[var3] = new ItemStack(var4.bP().ael());
         }
      }

      return var2;
   }

   private net.minecraft.tileentity.i c(af var1) {
      for (net.minecraft.tileentity.i var5 : net.minecraft.tileentity.i.values()) {
         if (var5.aqR()) {
            boolean var6 = true;
            if (var5.aqS()) {
               boolean var7 = false;
               boolean var8 = false;

               for (int var9 = 0; var9 < var1.Zu() && var6; var9++) {
                  ItemStack var10 = var1.fi(var9);
                  if (var10 != null && var10.bP() != Items.cVY) {
                     if (var10.bP() == Items.cUq) {
                        if (var8) {
                           var6 = false;
                           break;
                        }

                        var8 = true;
                     } else {
                        if (var7 || !var10.aJ(var5.aqT())) {
                           var6 = false;
                           break;
                        }

                        var7 = true;
                     }
                  }
               }

               if (!var7) {
                  var6 = false;
               }
            } else if (var1.Zu() == var5.aqQ().length * var5.aqQ()[0].length()) {
               int var12 = -1;

               for (int var13 = 0; var13 < var1.Zu() && var6; var13++) {
                  int var14 = var13 / 3;
                  int var15 = var13 % 3;
                  ItemStack var11 = var1.fi(var13);
                  if (var11 != null && var11.bP() != Items.cVY) {
                     if (var11.bP() != Items.cUq) {
                        var6 = false;
                        break;
                     }

                     if (var12 != -1 && var12 != var11.yP()) {
                        var6 = false;
                        break;
                     }

                     if (var5.aqQ()[var14].charAt(var15) == ' ') {
                        var6 = false;
                        break;
                     }

                     var12 = var11.yP();
                  } else if (var5.aqQ()[var14].charAt(var15) != ' ') {
                     var6 = false;
                     break;
                  }
               }
            } else {
               var6 = false;
            }

            if (var6) {
               return var5;
            }
         }
      }

      return null;
   }
}
