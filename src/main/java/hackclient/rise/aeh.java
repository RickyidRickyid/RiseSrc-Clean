package hackclient.rise;

import com.google.gson.Gson;

public interface aeh {
   net.minecraft.client.d aHu = net.minecraft.client.d.BL();

   default a sx() {
      return a.a;
   }

   default gg u() {
      return this.sx().u();
   }

   default ClickGUI v() {
      return this.sx().v();
   }

   default gf b(gh var1) {
      return this.u().a(var1);
   }

   default gf b(gh var1, int var2) {
      return this.u().a(var1, var2);
   }

   default <T extends am> T d(Class<T> var1) {
      return this.sx().h().b(var1);
   }

   default aef sj() {
      return this.sx().k().sj();
   }

   default <T extends gj> T e(Class<T> var1) {
      return this.sx().g().c(var1);
   }

   default Gson A() {
      return this.sx().A();
   }

   default net.minecraft.client.d sy() {
      return net.minecraft.client.d.BL();
   }
}
