package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;

public class j extends a {
   @Override
   public String SJ() {
      return "difficulty";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.difficulty.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length <= 0) {
         throw new bo("commands.difficulty.usage");
      } else {
         net.minecraft.world.f var3 = this.dT(var2[0]);
         MinecraftServer.age().b(var3);
         a(var1, this, "commands.difficulty.success", new Object[]{new net.minecraft.util.t(var3.avM())});
      }
   }

   protected net.minecraft.world.f dT(String var1) {
      return var1.equalsIgnoreCase("peaceful") || var1.equalsIgnoreCase("p")
         ? net.minecraft.world.f.dFh
         : (
            var1.equalsIgnoreCase("easy") || var1.equalsIgnoreCase("e")
               ? net.minecraft.world.f.dFi
               : (
                  !var1.equalsIgnoreCase("normal") && !var1.equalsIgnoreCase("n")
                     ? (!var1.equalsIgnoreCase("hard") && !var1.equalsIgnoreCase("h") ? net.minecraft.world.f.ib(h(var1, 0, 3)) : net.minecraft.world.f.dFk)
                     : net.minecraft.world.f.dFj
               )
         );
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, new String[]{"peaceful", "easy", "normal", "hard"}) : null;
   }
}
