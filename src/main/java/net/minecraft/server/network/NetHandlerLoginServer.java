package net.minecraft.server.network;

import com.google.common.base.Charsets;
import com.mojang.authlib.GameProfile;
import java.security.PrivateKey;
import java.util.Arrays;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.SecretKey;
import net.minecraft.entity.player.e;
import net.minecraft.network.r;
import net.minecraft.network.login.b;
import net.minecraft.network.login.server.a;
import net.minecraft.network.login.server.c;
import net.minecraft.network.login.server.d;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ba;
import net.minecraft.util.bi;
import net.minecraft.util.s;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetHandlerLoginServer implements b, bi {
   private static final AtomicInteger dqB = new AtomicInteger(0);
   static final Logger dqC = LogManager.getLogger();
   private static final Random dqD = new Random();
   private final byte[] dqE = new byte[4];
   final MinecraftServer dqF;
   public final r dqG;
   NetHandlerLoginServer$LoginState dqH = NetHandlerLoginServer$LoginState.dqP;
   private int dqI;
   GameProfile dqJ;
   private final String dqK = "";
   SecretKey dqL;
   private e dqM;

   public NetHandlerLoginServer(MinecraftServer var1, r var2) {
      this.dqF = var1;
      this.dqG = var2;
      dqD.nextBytes(this.dqE);
   }

   @Override
   public void jR() {
      if (this.dqH == NetHandlerLoginServer$LoginState.dqS) {
         this.anv();
      } else if (this.dqH == NetHandlerLoginServer$LoginState.dqT) {
         e var1 = this.dqF.amq().m(this.dqJ.getId());
         if (var1 == null) {
            this.dqH = NetHandlerLoginServer$LoginState.dqS;
            this.dqF.amq().a(this.dqG, this.dqM);
            this.dqM = null;
         }
      }

      if (this.dqI++ == 600) {
         this.fO("Took too long to log in");
      }
   }

   public void fO(String var1) {
      try {
         dqC.info("Disconnecting " + this.anw() + ": " + var1);
         s var2 = new s(var1);
         this.dqG.B(new a(var2));
         this.dqG.i(var2);
      } catch (Exception var3) {
         dqC.error("Error whilst disconnecting player", (Throwable)var3);
      }
   }

   public void anv() {
      if (!this.dqJ.isComplete()) {
         this.dqJ = this.r(this.dqJ);
      }

      String var1 = this.dqF.amq().a(this.dqG.afN(), this.dqJ);
      if (var1 != null) {
         this.fO(var1);
      } else {
         this.dqH = NetHandlerLoginServer$LoginState.dqU;
         if (this.dqF.amI() >= 0 && !this.dqG.afO()) {
            this.dqG.a(new d(this.dqF.amI()), new NetHandlerLoginServer$1(this));
         }

         this.dqG.B(new c(this.dqJ));
         e var2 = this.dqF.amq().m(this.dqJ.getId());
         if (var2 != null) {
            this.dqH = NetHandlerLoginServer$LoginState.dqT;
            this.dqM = this.dqF.amq().g(this.dqJ);
         } else {
            this.dqF.amq().a(this.dqG, this.dqF.amq().g(this.dqJ));
         }
      }
   }

   @Override
   public void f(ba var1) {
      dqC.info(this.anw() + " lost connection: " + var1.asc());
   }

   public String anw() {
      return this.dqJ != null ? this.dqJ + " (" + this.dqG.afN().toString() + ")" : String.valueOf(this.dqG.afN());
   }

   @Override
   public void a(net.minecraft.network.login.client.a var1) {
      Validate.validState(this.dqH == NetHandlerLoginServer$LoginState.dqP, "Unexpected hello packet", new Object[0]);
      this.dqJ = var1.agw();
      if (this.dqF.amg() && !this.dqG.afO()) {
         this.dqH = NetHandlerLoginServer$LoginState.dqQ;
         this.dqG.B(new net.minecraft.network.login.server.b("", this.dqF.alV().getPublic(), this.dqE));
      } else {
         this.dqH = NetHandlerLoginServer$LoginState.dqS;
      }
   }

   @Override
   public void a(net.minecraft.network.login.client.b var1) {
      Validate.validState(this.dqH == NetHandlerLoginServer$LoginState.dqQ, "Unexpected key packet", new Object[0]);
      PrivateKey var2 = this.dqF.alV().getPrivate();
      if (!Arrays.equals(this.dqE, var1.b(var2))) {
         throw new IllegalStateException("Invalid nonce!");
      } else {
         this.dqL = var1.a(var2);
         this.dqH = NetHandlerLoginServer$LoginState.dqR;
         this.dqG.a(this.dqL);
         new NetHandlerLoginServer$2(this, "User Authenticator #" + dqB.incrementAndGet()).start();
      }
   }

   protected GameProfile r(GameProfile var1) {
      UUID var2 = UUID.nameUUIDFromBytes(("OfflinePlayer:" + var1.getName()).getBytes(Charsets.UTF_8));
      return new GameProfile(var2, var1.getName());
   }
}
