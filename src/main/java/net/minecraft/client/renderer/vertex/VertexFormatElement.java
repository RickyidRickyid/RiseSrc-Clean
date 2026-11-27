package net.minecraft.client.renderer.vertex;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class VertexFormatElement {
   private static final Logger cfC = LogManager.getLogger();
   private final VertexFormatElement$EnumType cfD;
   private final VertexFormatElement$EnumUsage cfE;
   private final int cfF;
   private final int cfG;

   public VertexFormatElement(int var1, VertexFormatElement$EnumType var2, VertexFormatElement$EnumUsage var3, int var4) {
      if (!this.a(var1, var3)) {
         cfC.warn("Multiple vertex elements of the same type other than UVs are not supported. Forcing type to UV.");
         this.cfE = VertexFormatElement$EnumUsage.cfV;
      } else {
         this.cfE = var3;
      }

      this.cfD = var2;
      this.cfF = var1;
      this.cfG = var4;
   }

   private final boolean a(int var1, VertexFormatElement$EnumUsage var2) {
      return var1 == 0 || var2 == VertexFormatElement$EnumUsage.cfV;
   }

   public final VertexFormatElement$EnumType PH() {
      return this.cfD;
   }

   public final VertexFormatElement$EnumUsage PI() {
      return this.cfE;
   }

   public final int PJ() {
      return this.cfG;
   }

   public final int PK() {
      return this.cfF;
   }

   @Override
   public String toString() {
      return this.cfG + "," + this.cfE.getDisplayName() + "," + this.cfD.getDisplayName();
   }

   public final int PL() {
      return this.cfD.getSize() * this.cfG;
   }

   public final boolean PM() {
      return this.cfE == VertexFormatElement$EnumUsage.cfS;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         VertexFormatElement var2 = (VertexFormatElement)var1;
         return this.cfG == var2.cfG && this.cfF == var2.cfF && this.cfD == var2.cfD && this.cfE == var2.cfE;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.cfD.hashCode();
      var1 = 31 * var1 + this.cfE.hashCode();
      var1 = 31 * var1 + this.cfF;
      return 31 * var1 + this.cfG;
   }
}
