package hackclient.rise;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

public class afy {
   @SerializedName("id")
   private final int aKB;
   @SerializedName("name")
   private final String aKC;
   @SerializedName("uuid")
   private final String aKD;
   @SerializedName("skins")
   private final afz[] aKE;
   @SerializedName("capes")
   private final afx[] aKF;

   public afy(int var1, String var2, String var3, afz[] var4, afx[] var5) {
      this.aKB = var1;
      this.aKC = var2;
      this.aKD = var3;
      this.aKE = var4;
      this.aKF = var5;
   }

   public int getId() {
      return this.aKB;
   }

   public String getName() {
      return this.aKC;
   }

   public String sR() {
      return this.aKD;
   }

   public afz[] tK() {
      return this.aKE;
   }

   public afx[] tL() {
      return this.aKF;
   }

   @Override
   public String toString() {
      return "DynamicAccountResult{id="
         + this.aKB
         + ", name='"
         + this.aKC
         + "', uuid='"
         + this.aKD
         + "', skins="
         + Arrays.toString((Object[])this.aKE)
         + ", capes="
         + Arrays.toString((Object[])this.aKF)
         + "}";
   }
}
