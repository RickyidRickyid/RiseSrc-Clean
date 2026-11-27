package net.optifine;

import java.util.Properties;
import net.minecraft.util.ResourceLocation;

public class ak {
   private final String eeM;
   private final ResourceLocation[] eeN;
   private int bmu = 1;
   private int eeO = 64;
   private int eeP = 3;
   private int eeQ = 3;
   private int eeR = -2130706433;
   private int eeS = 16777215;
   private int eeT = 0;
   private int eeU = Integer.MIN_VALUE;

   public ak(String var1, Properties var2) {
      net.optifine.config.a var3 = new net.optifine.config.a("CustomPanorama");
      this.eeM = var1;
      this.eeN = new ResourceLocation[6];

      for (int var4 = 0; var4 < this.eeN.length; var4++) {
         this.eeN[var4] = new ResourceLocation(var1 + "/panorama_" + var4 + ".png");
      }

      this.bmu = var3.x(var2.getProperty("weight"), 1);
      this.eeO = var3.x(var2.getProperty("blur1"), 64);
      this.eeP = var3.x(var2.getProperty("blur2"), 3);
      this.eeQ = var3.x(var2.getProperty("blur3"), 3);
      this.eeR = net.optifine.config.a.O(var2.getProperty("overlay1.top"), -2130706433);
      this.eeS = net.optifine.config.a.O(var2.getProperty("overlay1.bottom"), 16777215);
      this.eeT = net.optifine.config.a.O(var2.getProperty("overlay2.top"), 0);
      this.eeU = net.optifine.config.a.O(var2.getProperty("overlay2.bottom"), Integer.MIN_VALUE);
   }

   public ResourceLocation[] aBG() {
      return this.eeN;
   }

   public int CX() {
      return this.bmu;
   }

   public int aBH() {
      return this.eeO;
   }

   public int aBI() {
      return this.eeP;
   }

   public int aBJ() {
      return this.eeQ;
   }

   public int aBK() {
      return this.eeR;
   }

   public int aBL() {
      return this.eeS;
   }

   public int aBM() {
      return this.eeT;
   }

   public int aBN() {
      return this.eeU;
   }

   @Override
   public String toString() {
      return this.eeM
         + ", weight: "
         + this.bmu
         + ", blur: "
         + this.eeO
         + " "
         + this.eeP
         + " "
         + this.eeQ
         + ", overlay: "
         + this.eeR
         + " "
         + this.eeS
         + " "
         + this.eeT
         + " "
         + this.eeU;
   }
}
