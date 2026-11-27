package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;

public class s extends a {
   @Override
   public String SJ() {
      return "gamerule";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.gamerule.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      net.minecraft.world.i var3 = this.SU();
      String var4 = var2.length > 0 ? var2[0] : "";
      String var5 = var2.length > 1 ? c(var2, 1) : "";
      switch (var2.length) {
         case 0:
            var1.a(new net.minecraft.util.s(b(var3.avU())));
            break;
         case 1:
            if (!var3.gA(var4)) {
               throw new n("commands.gamerule.norule", var4);
            }

            String var6 = var3.gx(var4);
            var1.a(new net.minecraft.util.s(var4).gc(" = ").gc(var6));
            var1.a(ad.crH, var3.gz(var4));
            break;
         default:
            if (var3.a(var4, net.minecraft.world.k.dFL) && !"true".equals(var5) && !"false".equals(var5)) {
               throw new n("commands.generic.boolean.invalid", var5);
            }

            var3.Y(var4, var5);
            a(var3, var4);
            a(var1, this, "commands.gamerule.success", new Object[0]);
      }
   }

   public static void a(net.minecraft.world.i var0, String var1) {
      if ("reducedDebugInfo".equals(var1)) {
         byte var2 = (byte)(var0.gy(var1) ? 22 : 23);

         for (net.minecraft.entity.player.e var4 : MinecraftServer.age().amq().ann()) {
            var4.cMn.B(new net.minecraft.network.play.server.ab(var4, var2));
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      if (var2.length == 1) {
         return a(var2, this.SU().avU());
      } else {
         if (var2.length == 2) {
            net.minecraft.world.i var4 = this.SU();
            if (var4.a(var2[0], net.minecraft.world.k.dFL)) {
               return a(var2, new String[]{"true", "false"});
            }
         }

         return null;
      }
   }

   private net.minecraft.world.i SU() {
      return MinecraftServer.age().ha(0).SU();
   }
}
