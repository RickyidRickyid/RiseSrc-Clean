package net.minecraft.inventory;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ba;

public class ad implements ab {
   private String cXe;
   private final int cXf;
   private final ItemStack[] cXg;
   private List<aa> cXh;
   private boolean cXi;

   public ad(String var1, boolean var2, int var3) {
      this.cXe = var1;
      this.cXi = var2;
      this.cXf = var3;
      this.cXg = new ItemStack[var3];
   }

   public ad(ba var1, int var2) {
      this(var1.asc(), true, var2);
   }

   public void a(aa var1) {
      if (this.cXh == null) {
         this.cXh = Lists.newArrayList();
      }

      this.cXh.add(var1);
   }

   public void b(aa var1) {
      this.cXh.remove(var1);
   }

   @Override
   public ItemStack fi(int var1) {
      return var1 >= 0 && var1 < this.cXg.length ? this.cXg[var1] : null;
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (this.cXg[var1] != null) {
         if (this.cXg[var1].dap <= var2) {
            ItemStack var4 = this.cXg[var1];
            this.cXg[var1] = null;
            this.Mi();
            return var4;
         } else {
            ItemStack var3 = this.cXg[var1].ge(var2);
            if (this.cXg[var1].dap == 0) {
               this.cXg[var1] = null;
            }

            this.Mi();
            return var3;
         }
      } else {
         return null;
      }
   }

   public ItemStack ak(ItemStack var1) {
      ItemStack var2 = var1.aeS();

      for (int var3 = 0; var3 < this.cXf; var3++) {
         ItemStack var4 = this.fi(var3);
         if (var4 == null) {
            this.g(var3, var2);
            this.Mi();
            return null;
         }

         if (ItemStack.e(var4, var2)) {
            int var5 = Math.min(this.Zv(), var4.aeN());
            int var6 = Math.min(var2.dap, var5 - var4.dap);
            if (var6 > 0) {
               var4.dap += var6;
               var2.dap -= var6;
               if (var2.dap <= 0) {
                  this.Mi();
                  return null;
               }
            }
         }
      }

      if (var2.dap != var1.dap) {
         this.Mi();
      }

      return var2;
   }

   @Override
   public ItemStack fj(int var1) {
      if (this.cXg[var1] != null) {
         ItemStack var2 = this.cXg[var1];
         this.cXg[var1] = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      this.cXg[var1] = var2;
      if (var2 != null && var2.dap > this.Zv()) {
         var2.dap = this.Zv();
      }

      this.Mi();
   }

   @Override
   public int Zu() {
      return this.cXf;
   }

   @Override
   public String yH() {
      return this.cXe;
   }

   @Override
   public boolean yI() {
      return this.cXi;
   }

   public void ev(String var1) {
      this.cXi = true;
      this.cXe = var1;
   }

   @Override
   public ba yJ() {
      return (ba)(this.yI() ? new net.minecraft.util.s(this.yH()) : new net.minecraft.util.t(this.yH()));
   }

   @Override
   public int Zv() {
      return 64;
   }

   @Override
   public void Mi() {
      if (this.cXh != null) {
         for (int var1 = 0; var1 < this.cXh.size(); var1++) {
            this.cXh.get(var1).a(this);
         }
      }
   }

   @Override
   public boolean v(EntityPlayer var1) {
      return true;
   }

   @Override
   public void w(EntityPlayer var1) {
   }

   @Override
   public void x(EntityPlayer var1) {
   }

   @Override
   public boolean h(int var1, ItemStack var2) {
      return true;
   }

   @Override
   public int cx(int var1) {
      return 0;
   }

   @Override
   public void M(int var1, int var2) {
   }

   @Override
   public int Js() {
      return 0;
   }

   @Override
   public void clear() {
      for (int var1 = 0; var1 < this.cXg.length; var1++) {
         this.cXg[var1] = null;
      }
   }
}
