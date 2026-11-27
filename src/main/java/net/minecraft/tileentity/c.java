package net.minecraft.tileentity;

import net.minecraft.util.df;

public class c extends df {
   final net.minecraft.nbt.n dup;
   final String duq;

   public c(b var1, net.minecraft.nbt.n var2) {
      this(var1, var2.eQ("Properties"), var2.eN("Type"), var2.eJ("Weight"));
   }

   public c(b var1, net.minecraft.nbt.n var2, String var3) {
      this(var1, var2, var3, 1);
   }

   c(b var1, net.minecraft.nbt.n var2, String var3, int var4) {
      super(var4);
      if (var3.equals("Minecart")) {
         if (var2 != null) {
            var3 = net.minecraft.entity.item.m.fh(var2.eJ("Type")).getName();
         } else {
            var3 = "MinecartRideable";
         }
      }

      this.dup = var2;
      this.duq = var3;
   }

   public net.minecraft.nbt.n aqz() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      var1.b("Properties", this.dup);
      var1.R("Type", this.duq);
      var1.B("Weight", this.dEh);
      return var1;
   }
}
