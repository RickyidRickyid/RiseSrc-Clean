package hackclient.rise;

import com.google.gson.annotations.SerializedName;

public class afz {
   @SerializedName("id")
   private final String aKG;
   @SerializedName("state")
   private final String aKH;
   @SerializedName("url")
   private final String aKI;
   @SerializedName("variant")
   private final String aKJ;

   public afz(String var1, String var2, String var3, String var4) {
      this.aKG = var1;
      this.aKH = var2;
      this.aKI = var3;
      this.aKJ = var4;
   }

   public String tH() {
      return this.aKG;
   }

   public String tI() {
      return this.aKH;
   }

   public String nK() {
      return this.aKI;
   }

   public String tM() {
      return this.aKJ;
   }

   @Override
   public String toString() {
      return "DynamicSkin{id='" + this.aKG + "', state='" + this.aKH + "', url='" + this.aKI + "', variant='" + this.aKJ + "'}";
   }
}
