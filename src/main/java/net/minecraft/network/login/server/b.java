package net.minecraft.network.login.server;

import java.security.PublicKey;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.util.ac;

public class b implements Packet<net.minecraft.network.login.a> {
   private String ded;
   private PublicKey dee;
   private byte[] def;

   public b() {
   }

   public b(String var1, PublicKey var2, byte[] var3) {
      this.ded = var1;
      this.dee = var2;
      this.def = var3;
   }

   @Override
   public void a(ak var1) {
      this.ded = var1.gs(20);
      this.dee = ac.l(var1.agf());
      this.def = var1.agf();
   }

   @Override
   public void b(ak var1) {
      var1.eV(this.ded);
      var1.k(this.dee.getEncoded());
      var1.k(this.def);
   }

   public void a(net.minecraft.network.login.a var1) {
      var1.a(this);
   }

   public String agy() {
      return this.ded;
   }

   public PublicKey agz() {
      return this.dee;
   }

   public byte[] agA() {
      return this.def;
   }
}
