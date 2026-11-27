package hackclient.rise;

import java.util.HashMap;
import java.util.Map;

public class ComponentManager {
   public Map<Class<am>, am> bx = new HashMap<>();
   private static int Oo0o00000O00;
   private static boolean oO00O0OO0ooO;

   public void a(am var1) {
      this.bx.put((Class<am>)var1.getClass(), var1);
   }

   public static void b(Class var0, am var1) {
      a.a.e().b(var1);
   }

   public <T extends am> T b(Class<T> var1) {
      return (T)this.bx.get(var1);
   }

   public static void a(Class var0, am var1) {
      var1.aT();
   }

   public void init() {
      this.a(new an());
      this.a(new ao());
      this.a(new aq());
      this.a(new ar());
      this.a(new ax());
      this.a(new aw());
      this.a(new ay());
      this.a(new az());
      this.a(new ba());
      this.a(new bb());
      this.a(new bc());
      this.a(new be());
      this.a(new bg());
      this.a(new bi());
      this.a(new bj());
      this.a(new bl());
      this.a(new bm());
      this.a(new bs());
      this.a(new bt());
      this.a(new bu());
      this.a(new cf());
      this.a(new cg());
      this.a(new bf());
      this.a(new ch());
      this.a(new ci());
      this.a(new cj());
      this.a(new cl());
      this.a(new cw());
      this.a(new cy());
      this.a(new cz());
      this.a(new db());
      this.a(new dc());
      this.a(new bd());
      this.a(new bv());
      this.a(new ap());
      this.a(new bk());
      this.a(new cx());
      this.a(new df());
      this.a(new de());
      this.a(new dd());
      this.a(new ca());
      this.a(new da());
      this.a(new bo());
      this.a(new bq());
      this.a(new cu());
      this.bx.forEach(ComponentManager::b);
      this.bx.forEach(ComponentManager::a);
   }
}
