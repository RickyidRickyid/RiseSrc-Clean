package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.exceptions.InvalidCredentialsException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import java.math.BigInteger;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.minecraft.client.gui.bp;
import net.minecraft.util.ac;
import net.minecraft.util.ba;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class f implements net.minecraft.network.login.a {
   private static final Logger bIb = LogManager.getLogger();
   private final net.minecraft.client.d bIc;
   private final bp bId;
   final net.minecraft.network.r bIe;
   private GameProfile bIf;

   public f(net.minecraft.network.r var1, net.minecraft.client.d var2, bp var3) {
      this.bIe = var1;
      this.bIc = var2;
      this.bId = var3;
   }

   @Override
   public void a(net.minecraft.network.login.server.b var1) {
      SecretKey var2 = ac.asH();
      String var3 = var1.agy();
      PublicKey var4 = var1.agz();
      String var5 = new BigInteger(ac.a(var3, var4, var2)).toString(16);
      if (this.bIc.BQ() != null && this.bIc.BQ().Is()) {
         try {
            this.Cm().joinServer(this.bIc.BX().agw(), this.bIc.BX().auq(), var5);
         } catch (AuthenticationException var10) {
            bIb.warn("Couldn't connect to auth servers but will continue to join LAN");
         }
      } else {
         try {
            this.Cm().joinServer(this.bIc.BX().agw(), this.bIc.BX().auq(), var5);
         } catch (AuthenticationUnavailableException var7) {
            this.bIe.i(new net.minecraft.util.t("disconnect.loginFailedInfo", new net.minecraft.util.t("disconnect.loginFailedInfo.serversUnavailable")));
            return;
         } catch (InvalidCredentialsException var8) {
            this.bIe.i(new net.minecraft.util.t("disconnect.loginFailedInfo", new net.minecraft.util.t("disconnect.loginFailedInfo.invalidSession")));
            return;
         } catch (AuthenticationException var9) {
            this.bIe.i(new net.minecraft.util.t("disconnect.loginFailedInfo", var9.getMessage()));
            return;
         }
      }

      this.bIe.a(new net.minecraft.network.login.client.b(var2, var4, var1.agA()), new g(this, var2));
   }

   private MinecraftSessionService Cm() {
      return this.bIc.Cm();
   }

   @Override
   public void a(net.minecraft.network.login.server.c var1) {
      this.bIf = var1.agw();
      this.bIe.a(net.minecraft.network.a.dbW);
      this.bIe.b(new h(this.bIc, this.bId, this.bIe, this.bIf));
   }

   @Override
   public void f(ba var1) {
      this.bIc.a(new net.minecraft.client.gui.q(this.bId, "connect.failed", var1));
   }

   @Override
   public void a(net.minecraft.network.login.server.a var1) {
      this.bIe.i(var1.agx());
   }

   @Override
   public void a(net.minecraft.network.login.server.d var1) {
      if (!this.bIe.afO()) {
         this.bIe.gp(var1.agB());
      }
   }
}
