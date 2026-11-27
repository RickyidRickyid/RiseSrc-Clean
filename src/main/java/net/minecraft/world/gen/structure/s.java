package net.minecraft.world.gen.structure;

public class s extends net.minecraft.world.ah {
   private net.minecraft.nbt.n djd = new net.minecraft.nbt.n();

   public s(String var1) {
      super(var1);
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      this.djd = var1.eQ("Features");
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      var1.b("Features", this.djd);
   }

   public void a(net.minecraft.nbt.n var1, int var2, int var3) {
      this.djd.b(bo(var2, var3), var1);
   }

   public static String bo(int var0, int var1) {
      return "[" + var0 + "," + var1 + "]";
   }

   public net.minecraft.nbt.n aeW() {
      return this.djd;
   }
}
