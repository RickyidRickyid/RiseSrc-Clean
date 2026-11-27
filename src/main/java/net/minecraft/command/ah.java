package net.minecraft.command;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;

public class ah extends a {
   @Override
   public boolean a(aw var1) {
      return MinecraftServer.age().alX() || super.a(var1);
   }

   @Override
   public String SJ() {
      return "seed";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.seed.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      Object var3 = var1 instanceof EntityPlayer ? ((EntityPlayer)var1).bes : MinecraftServer.age().ha(0);
      var1.a(new net.minecraft.util.t("commands.seed.success", ((World)var3).awp()));
   }
}
