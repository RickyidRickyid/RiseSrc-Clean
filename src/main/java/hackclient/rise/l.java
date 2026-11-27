package hackclient.rise;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

public final class l {
   public static final Class<?>[] ak = new Class[]{j.class, i.class, g.class, h.class, f.class, k.class};
   private static final List<Constructor<?>> al = new ArrayList<>();

   public static List<d> a(m var0) {
      ArrayList var1 = new ArrayList();

      for (Constructor var3 : al) {
         try {
            var1.add((d)var3.newInstance(var0));
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }

      return var1;
   }

   public static void U() {
      for (Class var3 : ak) {
         try {
            al.add(var3.getConstructor(m.class));
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }
   }
}
