package net.minecraft.entity.ai.attributes;

import io.netty.util.internal.ThreadLocalRandom;
import java.util.UUID;
import net.minecraft.util.bt;
import org.apache.commons.lang3.Validate;

public class a {
   private final double cDR;
   private final int cDS;
   private final String cDT;
   private final UUID cDU;
   private boolean cDV = true;

   public a(String var1, double var2, int var4) {
      this(bt.h(ThreadLocalRandom.current()), var1, var2, var4);
   }

   public a(UUID var1, String var2, double var3, int var5) {
      this.cDU = var1;
      this.cDT = var2;
      this.cDR = var3;
      this.cDS = var5;
      Validate.notEmpty(var2, "Modifier name cannot be empty", new Object[0]);
      Validate.inclusiveBetween(0L, 2L, (long)var5, "Invalid operation");
   }

   public UUID Ya() {
      return this.cDU;
   }

   public String getName() {
      return this.cDT;
   }

   public int Yb() {
      return this.cDS;
   }

   public double Yc() {
      return this.cDR;
   }

   public boolean Yd() {
      return this.cDV;
   }

   public a aN(boolean var1) {
      this.cDV = var1;
      return this;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         a var2 = (a)var1;
         return this.cDU != null ? this.cDU.equals(var2.cDU) : var2.cDU == null;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.cDU != null ? this.cDU.hashCode() : 0;
   }

   @Override
   public String toString() {
      return "AttributeModifier{amount=" + this.cDR + ", operation=" + this.cDS + ", name='" + this.cDT + "', id=" + this.cDU + ", serialize=" + this.cDV + "}";
   }
}
