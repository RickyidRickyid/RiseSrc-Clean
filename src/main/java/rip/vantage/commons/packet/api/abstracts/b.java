package rip.vantage.commons.packet.api.abstracts;

import rip.vantage.commons.packet.api.interfaces.c;

public abstract class b implements c {
   private final byte eSt;

   public b(byte var1) {
      this.eSt = var1;
   }

   public byte afr() {
      return this.eSt;
   }
}
