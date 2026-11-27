package net.minecraft.server.integrated;

import com.mojang.authlib.GameProfile;
import java.net.SocketAddress;
import net.minecraft.entity.player.e;
import net.minecraft.nbt.n;
import net.minecraft.server.management.ServerConfigurationManager;

public class IntegratedPlayerList extends ServerConfigurationManager {
   private n doJ;

   public IntegratedPlayerList(IntegratedServer var1) {
      super(var1);
      this.hg(10);
   }

   @Override
   protected void j(e var1) {
      if (var1.yH().equals(this.amJ().alW())) {
         this.doJ = new n();
         var1.b(this.doJ);
      }

      super.j(var1);
   }

   @Override
   public String a(SocketAddress var1, GameProfile var2) {
      return var2.getName().equalsIgnoreCase(this.amJ().alW()) && this.fJ(var2.getName()) != null ? "That name is already taken." : super.a(var1, var2);
   }

   public IntegratedServer amJ() {
      return (IntegratedServer)super.amL();
   }

   @Override
   public n amK() {
      return this.doJ;
   }
}
