package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.network.b;

public class df extends ai {
   private final aq byd;
   private final List<dd> bye = Lists.newArrayList();
   private final List<db> byf = Lists.newArrayList();
   private final aj byg = new dc();
   private int byh = -1;

   public df(aq var1, net.minecraft.client.d var2, int var3, int var4, int var5, int var6, int var7) {
      super(var2, var3, var4, var5, var6, var7);
      this.byd = var1;
   }

   @Override
   public aj bB(int var1) {
      if (var1 < this.bye.size()) {
         return this.bye.get(var1);
      } else {
         var1 -= this.bye.size();
         return var1 == 0 ? this.byg : this.byf.get(--var1);
      }
   }

   @Override
   protected int getSize() {
      return this.bye.size() + 1 + this.byf.size();
   }

   public void ca(int var1) {
      this.byh = var1;
   }

   @Override
   protected boolean isSelected(int var1) {
      return var1 == this.byh;
   }

   public int Hi() {
      return this.byh;
   }

   public void a(net.minecraft.client.multiplayer.h var1) {
      this.ca(-1);
      this.bye.clear();

      for (int var2 = 0; var2 < var1.Iy(); var2++) {
         this.bye.add(new dd(this.byd, var1.cl(var2)));
      }
   }

   public void q(List<b> var1) {
      this.byf.clear();

      for (b var3 : var1) {
         this.byf.add(new db(this.byd, var3));
      }
   }

   @Override
   protected int getScrollBarX() {
      return super.getScrollBarX() + 30;
   }

   @Override
   public int getListWidth() {
      return super.getListWidth() + 85;
   }
}
