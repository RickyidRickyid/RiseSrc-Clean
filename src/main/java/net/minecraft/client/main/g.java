package net.minecraft.client.main;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

class g extends Authenticator {
   g(String var1, String var2) {
      this.bBD = var1;
      this.bBE = var2;
   }

   @Override
   protected PasswordAuthentication getPasswordAuthentication() {
      return new PasswordAuthentication(this.bBD, this.bBE.toCharArray());
   }
}
