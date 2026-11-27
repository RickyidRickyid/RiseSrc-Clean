package net.minecraft.world;

import net.minecraft.server.MinecraftServer;

public class al extends ai {
   private final ai dHD;

   public al(MinecraftServer var1, net.minecraft.world.storage.d var2, int var3, ai var4, net.minecraft.profiler.d var5) {
      super(var1, var2, new net.minecraft.world.storage.a(var4.awt()), var3, var5);
      this.dHD = var4;
      var4.Th().a(new am(this));
   }

   @Override
   protected void axd() {
   }

   @Override
   public World awa() {
      this.dGH = this.dHD.awx();
      this.dGL = this.dHD.Tp();
      String var1 = net.minecraft.village.e.a(this.dGB);
      net.minecraft.village.e var2 = (net.minecraft.village.e)this.dGH.e(net.minecraft.village.e.class, var1);
      if (var2 == null) {
         this.dGI = new net.minecraft.village.e(this);
         this.dGH.b(var1, this.dGI);
      } else {
         this.dGI = var2;
         this.dGI.o(this);
      }

      return this;
   }
}
