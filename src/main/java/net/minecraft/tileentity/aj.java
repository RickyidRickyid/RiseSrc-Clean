package net.minecraft.tileentity;

import com.google.common.collect.Iterables;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.bf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ct;

public class aj extends d {
   private int dwU;
   private int dwV;
   private GameProfile dwW = null;

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      var1.a("SkullType", (byte)(this.dwU & 0xFF));
      var1.a("Rot", (byte)(this.dwV & 0xFF));
      if (this.dwW != null) {
         net.minecraft.nbt.n var2 = new net.minecraft.nbt.n();
         net.minecraft.nbt.aa.a(var2, this.dwW);
         var1.b("Owner", var2);
      }
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.dwU = var1.eH("SkullType");
      this.dwV = var1.eH("Rot");
      if (this.dwU == 3) {
         if (var1.C("Owner", 10)) {
            this.dwW = net.minecraft.nbt.aa.x(var1.eQ("Owner"));
         } else if (var1.C("ExtraType", 8)) {
            String var2 = var1.eN("ExtraType");
            if (!ct.cX(var2)) {
               this.dwW = new GameProfile(null, var2);
               this.arE();
            }
         }
      }
   }

   public GameProfile arD() {
      return this.dwW;
   }

   @Override
   public Packet aqC() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      this.b(var1);
      return new bf(this.bcD, 4, var1);
   }

   public void ho(int var1) {
      this.dwU = var1;
      this.dwW = null;
   }

   public void s(GameProfile var1) {
      this.dwU = 3;
      this.dwW = var1;
      this.arE();
   }

   private void arE() {
      this.dwW = t(this.dwW);
      this.Mi();
   }

   public static GameProfile t(GameProfile var0) {
      if (var0 != null && !ct.cX(var0.getName())) {
         if (var0.isComplete() && var0.getProperties().containsKey("textures")) {
            return var0;
         } else if (MinecraftServer.age() == null) {
            return var0;
         } else {
            GameProfile var1 = MinecraftServer.age().amE().fH(var0.getName());
            if (var1 == null) {
               return var0;
            } else {
               Property var2 = (Property)Iterables.getFirst(var1.getProperties().get("textures"), null);
               if (var2 == null) {
                  var1 = MinecraftServer.age().amC().fillProfileProperties(var1, true);
               }

               return var1;
            }
         }
      } else {
         return var0;
      }
   }

   public int arF() {
      return this.dwU;
   }

   public int arG() {
      return this.dwV;
   }

   public void hp(int var1) {
      this.dwV = var1;
   }
}
