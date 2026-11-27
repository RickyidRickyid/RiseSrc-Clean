package hackclient.rise;

import net.minecraft.block.material.MapColor;
import net.minecraft.item.ItemStack;

class wv {
   private final ItemStack aph;
   private final String apj;
   private final String apk;
   private final double apl;
   private final double apm;
   private final MapColor apn;
   private final Vector3d apo;
   private final boolean app;
   private final boolean apq;

   wv(ItemStack var1, double var2, MapColor var4, Vector3d var5, boolean var6, boolean var7) {
      this.aph = var1;
      this.app = var6;
      this.apq = var7;
      if (var7) {
         this.apj = "Not Protected";
      } else if (var6) {
         this.apj = "Incomplete";
      } else {
         this.apj = var1.getDisplayName();
      }

      this.apl = var2;
      this.apm = Math.sqrt(var2);
      this.apn = var4;
      this.apo = var5;
      this.apk = v(this.apm);
   }

   private static String v(double var0) {
      double var2 = (double)Math.round(var0 * 10.0) / 10.0;
      return var2 + "m";
   }

   public ItemStack lN() {
      return this.aph;
   }

   public String lO() {
      return this.apj;
   }

   public double lG() {
      return this.apl;
   }

   public double lP() {
      return this.apm;
   }

   public MapColor lQ() {
      return this.apn;
   }

   public Vector3d lR() {
      return this.apo;
   }

   public boolean lS() {
      return this.app;
   }

   public boolean lT() {
      return this.apq;
   }

   public String lU() {
      return this.apk;
   }
}
