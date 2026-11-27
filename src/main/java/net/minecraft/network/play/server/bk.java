package net.minecraft.network.play.server;

import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;

public class bk {
   private final int dhU;
   private final net.minecraft.world.ao dhV;
   private final GameProfile dhW;
   private net.minecraft.util.ba bIM;

   public bk(bi var1, GameProfile var2, int var3, net.minecraft.world.ao var4, net.minecraft.util.ba var5) {
      this.dhW = var2;
      this.dhU = var3;
      this.dhV = var4;
      this.bIM = var5;
   }

   public GameProfile agw() {
      return this.dhW;
   }

   public int aG() {
      return this.dhU;
   }

   public net.minecraft.world.ao aiC() {
      return this.dhV;
   }

   public net.minecraft.util.ba yJ() {
      return this.bIM;
   }

   public void g(net.minecraft.util.ba var1) {
      this.bIM = var1;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this)
         .add("latency", this.dhU)
         .add("gameMode", this.dhV)
         .add("profile", this.dhW)
         .add("displayName", this.bIM == null ? null : net.minecraft.util.bb.q(this.bIM))
         .toString();
   }
}
