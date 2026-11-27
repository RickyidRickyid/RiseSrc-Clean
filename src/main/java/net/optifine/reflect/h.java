package net.optifine.reflect;

public class h {
   private String ewm = null;
   private boolean ewn = false;
   private Class cCl = null;

   public h(String var1) {
      this(var1, false);
   }

   public h(String var1, boolean var2) {
      this.ewm = var1;
      if (!var2) {
         Class var3 = this.aEl();
      }
   }

   public h(Class var1) {
      this.cCl = var1;
      this.ewm = var1.getName();
      this.ewn = true;
   }

   public Class aEl() {
      if (this.ewn) {
         return this.cCl;
      } else {
         this.ewn = true;

         try {
            this.cCl = Class.forName(this.ewm);
         } catch (ClassNotFoundException var2) {
            net.minecraft.src.a.co("(Reflector) Class not present: " + this.ewm);
         } catch (Throwable var3) {
            var3.printStackTrace();
         }

         return this.cCl;
      }
   }

   public boolean aEm() {
      return this.aEl() != null;
   }

   public String aEn() {
      return this.ewm;
   }

   public boolean F(Object var1) {
      return this.aEl() != null && this.aEl().isInstance(var1);
   }

   public j ix(String var1) {
      return new j(this, var1);
   }

   public m iy(String var1) {
      return new m(this, var1);
   }

   public m a(String var1, Class[] var2) {
      return new m(this, var1, var2);
   }

   public m a(String var1, Class[] var2, boolean var3) {
      return new m(this, var1, var2, var3);
   }
}
