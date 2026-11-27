package net.minecraft.block.material;

public class MaterialLiquid extends Material {
   public MaterialLiquid(MapColor var1) {
      super(var1);
      this.Ap();
      this.At();
   }

   @Override
   public boolean Ah() {
      return true;
   }

   @Override
   public boolean Ak() {
      return false;
   }

   @Override
   public boolean Ai() {
      return false;
   }
}
