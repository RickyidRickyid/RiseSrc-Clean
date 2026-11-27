package net.minecraft.network.login.client;

import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.util.ac;

public class b implements Packet<net.minecraft.network.login.b> {
   private byte[] dea = new byte[0];
   private byte[] deb = new byte[0];

   public b() {
   }

   public b(SecretKey var1, PublicKey var2, byte[] var3) {
      this.dea = ac.a(var2, var1.getEncoded());
      this.deb = ac.a(var2, var3);
   }

   @Override
   public void a(ak var1) {
      this.dea = var1.agf();
      this.deb = var1.agf();
   }

   @Override
   public void b(ak var1) {
      var1.k(this.dea);
      var1.k(this.deb);
   }

   public void a(net.minecraft.network.login.b var1) {
      var1.a(this);
   }

   public SecretKey a(PrivateKey var1) {
      return ac.a(var1, this.dea);
   }

   public byte[] b(PrivateKey var1) {
      return var1 == null ? this.deb : ac.b(var1, this.deb);
   }
}
