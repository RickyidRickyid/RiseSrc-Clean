package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.settings.c;

public class aw extends ai {
   private final List<ax> btK = Lists.newArrayList();

   public aw(net.minecraft.client.d var1, int var2, int var3, int var4, int var5, int var6, c... var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.field_148163_i = false;

      for (byte var8 = 0; var8 < var7.length; var8 += 2) {
         c var9 = var7[var8];
         c var10 = var8 < var7.length - 1 ? var7[var8 + 1] : null;
         GuiButton var11 = this.a(var1, var2 / 2 - 155, 0, var9);
         GuiButton var12 = this.a(var1, var2 / 2 - 155 + 160, 0, var10);
         this.btK.add(new ax(var11, var12));
      }
   }

   private GuiButton a(net.minecraft.client.d var1, int var2, int var3, c var4) {
      if (var4 == null) {
         return null;
      } else {
         int var5 = var4.RJ();
         return (GuiButton)(var4.RH() ? new at(var5, var2, var3, var4) : new as(var5, var2, var3, var4, var1.aLB.c(var4)));
      }
   }

   public ax bG(int var1) {
      return this.btK.get(var1);
   }

   @Override
   protected int getSize() {
      return this.btK.size();
   }

   @Override
   public int getListWidth() {
      return 400;
   }

   @Override
   protected int getScrollBarX() {
      return super.getScrollBarX() + 32;
   }
}
