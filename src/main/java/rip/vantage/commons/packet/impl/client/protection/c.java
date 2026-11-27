package rip.vantage.commons.packet.impl.client.protection;

import nl.Loader;
import nl.hidden.Hidden0;
import org.json.JSONObject;

public class c extends rip.vantage.commons.packet.api.abstracts.a {
   private final String eST;
   private final String eSU;
   private final String eSV;
   private final int eSW;

   public native String aKu();

   public c(String var1, String var2, String var3, int var4) {
      super((byte)1);
      this.eST = var1;
      this.eSV = var2;
      this.eSU = var3;
      this.eSW = var4;
   }

   public c(JSONObject var1) {
      super((byte)1);
      this.eST = var1.getString("a");
      this.eSV = var1.getString("b");
      this.eSW = var1.getInt("c");
      this.eSU = var1.getString("d");
   }

   @Override
   public native void a(rip.vantage.commons.handler.api.a var1);

   @Override
   public native String aKl();

   public native String bX();

   public native String aKv();

   public native int aKw();

   static {
      Loader.registerNativesForClass(7, c.class);
      Hidden0.special_clinit_7_90(c.class);
   }
}
