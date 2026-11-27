package net.minecraft.village;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.aa;
import net.minecraft.nbt.n;
import net.minecraft.nbt.v;
import net.minecraft.network.ak;

public class b extends ArrayList<a> {
   public b() {
   }

   public b(n var1) {
      this.H(var1);
   }

   public a a(ItemStack var1, ItemStack var2, int var3) {
      if (var3 > 0 && var3 < this.size()) {
         a var6 = this.get(var3);
         return this.h(var1, var6.auK())
               && (var2 == null && !var6.auM() || var6.auM() && this.h(var2, var6.auL()))
               && var1.dap >= var6.auK().dap
               && (!var6.auM() || var2.dap >= var6.auL().dap)
            ? var6
            : null;
      } else {
         for (int var4 = 0; var4 < this.size(); var4++) {
            a var5 = this.get(var4);
            if (this.h(var1, var5.auK())
               && var1.dap >= var5.auK().dap
               && (!var5.auM() && var2 == null || var5.auM() && this.h(var2, var5.auL()) && var2.dap >= var5.auL().dap)) {
               return var5;
            }
         }

         return null;
      }
   }

   private boolean h(ItemStack var1, ItemStack var2) {
      return ItemStack.e(var1, var2) && (!var2.aeV() || var1.aeV() && aa.a(var2.aeW(), var1.aeW(), false));
   }

   public void f(ak var1) {
      var1.writeByte((byte)(this.size() & 0xFF));

      for (int var2 = 0; var2 < this.size(); var2++) {
         a var3 = this.get(var2);
         var1.aO(var3.auK());
         var1.aO(var3.auN());
         ItemStack var4 = var3.auL();
         var1.writeBoolean(var4 != null);
         if (var4 != null) {
            var1.aO(var4);
         }

         var1.writeBoolean(var3.auR());
         var1.writeInt(var3.auO());
         var1.writeInt(var3.auP());
      }
   }

   public static b g(ak var0) {
      b var1 = new b();
      int var2 = var0.readByte() & 255;

      for (int var3 = 0; var3 < var2; var3++) {
         ItemStack var4 = var0.agm();
         ItemStack var5 = var0.agm();
         ItemStack var6 = null;
         if (var0.readBoolean()) {
            var6 = var0.agm();
         }

         boolean var7 = var0.readBoolean();
         int var8 = var0.readInt();
         int var9 = var0.readInt();
         a var10 = new a(var4, var6, var5, var8, var9);
         if (var7) {
            var10.auS();
         }

         var1.add(var10);
      }

      return var1;
   }

   public void H(n var1) {
      v var2 = var1.D("Recipes", 10);

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         n var4 = var2.gi(var3);
         this.add(new a(var4));
      }
   }

   public n auV() {
      n var1 = new n();
      v var2 = new v();

      for (int var3 = 0; var3 < this.size(); var3++) {
         a var4 = this.get(var3);
         var2.a(var4.auU());
      }

      var1.b("Recipes", var2);
      return var1;
   }
}
