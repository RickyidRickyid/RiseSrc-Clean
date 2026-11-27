package net.optifine.http;

import java.util.LinkedHashMap;
import java.util.Map;

public class k {
   private int eoA = 0;
   private String eoB = null;
   private Map<String, String> enC = new LinkedHashMap<>();
   private byte[] eot = null;

   public k(int var1, String var2, Map var3, byte[] var4) {
      this.eoA = var1;
      this.eoB = var2;
      this.enC = var3;
      this.eot = var4;
   }

   public int aDQ() {
      return this.eoA;
   }

   public String aDR() {
      return this.eoB;
   }

   public Map aDN() {
      return this.enC;
   }

   public String ir(String var1) {
      return this.enC.get(var1);
   }

   public byte[] aDO() {
      return this.eot;
   }
}
