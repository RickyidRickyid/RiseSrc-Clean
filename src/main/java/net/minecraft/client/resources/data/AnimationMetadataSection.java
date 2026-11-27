package net.minecraft.client.resources.data;

import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AnimationMetadataSection implements IMetadataSection {
   private final List<AnimationFrame> chU;
   private final int chV;
   private final int chW;
   private final int chX;
   private final boolean chY;

   public AnimationMetadataSection(List<AnimationFrame> var1, int var2, int var3, int var4, boolean var5) {
      this.chU = var1;
      this.chV = var2;
      this.chW = var3;
      this.chX = var4;
      this.chY = var5;
   }

   public int QK() {
      return this.chW;
   }

   public int QL() {
      return this.chV;
   }

   public int OR() {
      return this.chU.size();
   }

   public int QI() {
      return this.chX;
   }

   public boolean QM() {
      return this.chY;
   }

   private AnimationFrame dU(int var1) {
      return this.chU.get(var1);
   }

   public int dV(int var1) {
      AnimationFrame var2 = this.dU(var1);
      return var2.QH() ? this.chX : var2.QI();
   }

   public boolean dW(int var1) {
      return !this.chU.get(var1).QH();
   }

   public int dX(int var1) {
      return this.chU.get(var1).QJ();
   }

   public Set<Integer> QN() {
      HashSet var1 = Sets.newHashSet();

      for (AnimationFrame var3 : this.chU) {
         var1.add(var3.QJ());
      }

      return var1;
   }
}
