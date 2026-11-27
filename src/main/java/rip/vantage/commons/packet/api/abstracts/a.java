package rip.vantage.commons.packet.api.abstracts;

public abstract class a implements rip.vantage.commons.packet.api.interfaces.a {
   private final byte eSs;

   public a(byte var1) {
      this.eSs = var1;
   }

   public byte afr() {
      return this.eSs;
   }
}
