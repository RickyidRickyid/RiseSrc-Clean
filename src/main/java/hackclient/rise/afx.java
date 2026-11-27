package hackclient.rise;

import com.google.gson.annotations.SerializedName;

public class afx {
   @SerializedName("id")
   private final String aKx;
   @SerializedName("state")
   private final String aKy;
   @SerializedName("url")
   private final String aKz;
   @SerializedName("alias")
   private final String aKA;

   public afx(String var1, String var2, String var3, String var4) {
      this.aKx = var1;
      this.aKy = var2;
      this.aKz = var3;
      this.aKA = var4;
   }

   public String tH() {
      return this.aKx;
   }

   public String tI() {
      return this.aKy;
   }

   public String nK() {
      return this.aKz;
   }

   public String tJ() {
      return this.aKA;
   }
}
