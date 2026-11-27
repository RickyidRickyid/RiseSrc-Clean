package hackclient.rise;

import java.awt.Color;
import lombok.Generated;

public final class zx {
   public gj cg;
   public Vector2d atb = new Vector2d(5000.0, 0.0);
   public Vector2d aws = new Vector2d(5000.0, 0.0);
   public float awt;
   public String awu = "";
   public float awv = 0.0F;
   public float aww;
   public Color apU = Color.WHITE;
   public String awx = "";
   public boolean awy = false;
   public String awz = "";
   public String awA = "";
   public boolean awB;

   public float ob() {
      return this.awv + this.aww;
   }

   public zx(gj var1) {
      this.cg = var1;
   }

   public boolean a(InterfaceModule var1) {
      if (this.dm() instanceof ClickGUIModule) {
         return false;
      } else if (!this.dm().getModuleInfo().allowDisable()) {
         return false;
      } else {
         String var2 = var1.mq().xq().getName();
         byte var3 = -1;
         switch (var2.hashCode()) {
            case 65921:
               if (var2.equals("All")) {
                  boolean var5 = false;
                  return true;
               }

               return true;
            case 672585770:
               if (!var2.equals("Only bound")) {
                  return true;
               } else {
                  var3 = 2;
               }
            default:
               switch (var3) {
                  case 0:
                     return true;
                  case 1:
                     return !this.dm().getModuleInfo().category().equals(Category.lj);
                  case 2:
                     return this.dm().getKey() != 0;
                  default:
                     return true;
               }
            case 1771450044:
               if (!var2.equals("Exclude render")) {
                  return true;
               } else {
                  boolean var4 = true;
                  return !this.dm().getModuleInfo().category().equals(Category.lj);
               }
         }
      }
   }

   @Generated
   public gj dm() {
      return this.cg;
   }

   @Generated
   public Vector2d oc() {
      return this.atb;
   }

   @Generated
   public Vector2d od() {
      return this.aws;
   }

   @Generated
   public float oe() {
      return this.awt;
   }

   @Generated
   public String getTag() {
      return this.awu;
   }

   @Generated
   public float of() {
      return this.awv;
   }

   @Generated
   public float og() {
      return this.aww;
   }

   @Generated
   public Color oh() {
      return this.apU;
   }

   @Generated
   public String oi() {
      return this.awx;
   }

   @Generated
   public boolean oj() {
      return this.awy;
   }

   @Generated
   public String getDisplayName() {
      return this.awz;
   }

   @Generated
   public String ok() {
      return this.awA;
   }

   @Generated
   public boolean ol() {
      return this.awB;
   }

   @Generated
   public void k(gj var1) {
      this.cg = var1;
   }

   @Generated
   public void i(Vector2d var1) {
      this.atb = var1;
   }

   @Generated
   public void j(Vector2d var1) {
      this.aws = var1;
   }

   @Generated
   public void s(float var1) {
      this.awt = var1;
   }

   @Generated
   public void an(String var1) {
      this.awu = var1;
   }

   @Generated
   public void t(float var1) {
      this.awv = var1;
   }

   @Generated
   public void u(float var1) {
      this.aww = var1;
   }

   @Generated
   public void b(Color var1) {
      this.apU = var1;
   }

   @Generated
   public void ao(String var1) {
      this.awx = var1;
   }

   @Generated
   public void y(boolean var1) {
      this.awy = var1;
   }

   @Generated
   public void ap(String var1) {
      this.awz = var1;
   }

   @Generated
   public void aq(String var1) {
      this.awA = var1;
   }

   @Generated
   public void z(boolean var1) {
      this.awB = var1;
   }
}
