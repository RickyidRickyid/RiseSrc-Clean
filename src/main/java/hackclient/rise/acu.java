package hackclient.rise;

import com.alan.clients.script.ScriptManager;
import java.io.File;
import lombok.Generated;

public enum acu {
   aDt("https://199.247.6.233/getconfig?id=", agh.aKZ + File.separator, ".json"),
   aDu("https://199.247.6.233/getscript?id=", ScriptManager.SCRIPT_DIRECTORY + File.separator, ".js");

   private final String aDv;
   private final String aDw;
   private final String aDx;
   private static final acu[] aDy = rs();

   @Generated
   private acu(String var3, String var4, String var5) {
      this.aDv = var3;
      this.aDw = var4;
      this.aDx = var5;
   }

   @Generated
   public String nK() {
      return this.aDv;
   }

   @Generated
   public String rr() {
      return this.aDw;
   }

   @Generated
   public String getType() {
      return this.aDx;
   }

   private static acu[] rs() {
      return new acu[]{aDt, aDu};
   }
}
