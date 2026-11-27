package net.minecraft.world.gen.structure;

class cd extends cl {
   cd(Class var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public boolean iK(int var1) {
      return super.iK(var1) && var1 > 4;
   }
}
