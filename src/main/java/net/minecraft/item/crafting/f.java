package net.minecraft.item.crafting;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.init.Items;
import net.minecraft.inventory.af;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ar;
import net.minecraft.world.World;

public class f implements d {
   private ItemStack daL;

   @Override
   public boolean c(af var1, World var2) {
      this.daL = null;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;

      for (int var9 = 0; var9 < var1.Zu(); var9++) {
         ItemStack var10 = var1.fi(var9);
         if (var10 != null) {
            if (var10.bP() == Items.cTb) {
               var4++;
            } else if (var10.bP() == Items.cVw) {
               var6++;
            } else if (var10.bP() == Items.cUq) {
               var5++;
            } else if (var10.bP() == Items.cUe) {
               var3++;
            } else if (var10.bP() == Items.cUn) {
               var7++;
            } else if (var10.bP() == Items.cSC) {
               var7++;
            } else if (var10.bP() == Items.cVf) {
               var8++;
            } else if (var10.bP() == Items.cTa) {
               var8++;
            } else if (var10.bP() == Items.cUR) {
               var8++;
            } else {
               if (var10.bP() != Items.cVr) {
                  return false;
               }

               var8++;
            }
         }
      }

      var7 = var7 + var5 + var8;
      if (var4 > 3 || var3 > 1) {
         return false;
      } else if (var4 >= 1 && var3 == 1 && var7 == 0) {
         this.daL = new ItemStack(Items.cVv);
         if (var6 > 0) {
            net.minecraft.nbt.n var18 = new net.minecraft.nbt.n();
            net.minecraft.nbt.n var22 = new net.minecraft.nbt.n();
            net.minecraft.nbt.v var26 = new net.minecraft.nbt.v();

            for (int var27 = 0; var27 < var1.Zu(); var27++) {
               ItemStack var29 = var1.fi(var27);
               if (var29 != null && var29.bP() == Items.cVw && var29.aeV() && var29.aeW().C("Explosion", 10)) {
                  var26.a(var29.aeW().eQ("Explosion"));
               }
            }

            var22.b("Explosions", var26);
            var22.a("Flight", (byte)var4);
            var18.b("Fireworks", var22);
            this.daL.u(var18);
         }

         return true;
      } else if (var4 == 1 && var3 == 0 && var6 == 0 && var5 > 0 && var8 <= 1) {
         this.daL = new ItemStack(Items.cVw);
         net.minecraft.nbt.n var17 = new net.minecraft.nbt.n();
         net.minecraft.nbt.n var21 = new net.minecraft.nbt.n();
         byte var25 = 0;
         ArrayList var12 = Lists.newArrayList();

         for (int var13 = 0; var13 < var1.Zu(); var13++) {
            ItemStack var14 = var1.fi(var13);
            if (var14 != null) {
               if (var14.bP() == Items.cUq) {
                  var12.add(ar.cZs[var14.yP() & 15]);
               } else if (var14.bP() == Items.cUn) {
                  var21.o("Flicker", true);
               } else if (var14.bP() == Items.cSC) {
                  var21.o("Trail", true);
               } else if (var14.bP() == Items.cVf) {
                  var25 = 1;
               } else if (var14.bP() == Items.cTa) {
                  var25 = 4;
               } else if (var14.bP() == Items.cUR) {
                  var25 = 2;
               } else if (var14.bP() == Items.cVr) {
                  var25 = 3;
               }
            }
         }

         int[] var28 = new int[var12.size()];

         for (int var30 = 0; var30 < var28.length; var30++) {
            var28[var30] = (Integer)var12.get(var30);
         }

         var21.a("Colors", var28);
         var21.a("Type", var25);
         var17.b("Explosion", var21);
         this.daL.u(var17);
         return true;
      } else if (var4 == 0 && var3 == 0 && var6 == 1 && var5 > 0 && var5 == var7) {
         ArrayList var16 = Lists.newArrayList();

         for (int var19 = 0; var19 < var1.Zu(); var19++) {
            ItemStack var11 = var1.fi(var19);
            if (var11 != null) {
               if (var11.bP() == Items.cUq) {
                  var16.add(ar.cZs[var11.yP() & 15]);
               } else if (var11.bP() == Items.cVw) {
                  this.daL = var11.aeS();
                  this.daL.dap = 1;
               }
            }
         }

         int[] var20 = new int[var16.size()];

         for (int var23 = 0; var23 < var20.length; var23++) {
            var20[var23] = (Integer)var16.get(var23);
         }

         if (this.daL != null && this.daL.aeV()) {
            net.minecraft.nbt.n var24 = this.daL.aeW().eQ("Explosion");
            if (var24 == null) {
               return false;
            } else {
               var24.a("FadeColors", var20);
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public ItemStack a(af var1) {
      return this.daL.aeS();
   }

   @Override
   public int afo() {
      return 10;
   }

   @Override
   public ItemStack afp() {
      return this.daL;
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
}
