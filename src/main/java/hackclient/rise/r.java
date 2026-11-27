package hackclient.rise;

import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.entity.Entity;

public class r {
   private final HashMap<Object, ArrayList<Integer>> bn = new HashMap<>();
   @EventLink
   public final dk<fh> bo = var1 -> this.clear();

   public void init() {
      a.a.e().b(this);
   }

   public boolean a(Entity var1) {
      for (ArrayList var3 : this.bn.values()) {
         if (var3.contains(var1.getEntityId())) {
            return true;
         }
      }

      return false;
   }

   public boolean a(Object var1, Entity var2) {
      return !this.bn.containsKey(var1) ? false : this.bn.get(var1).contains(var2.getEntityId());
   }

   public void b(Object var1, Entity var2) {
      int var3 = var2.getEntityId();
      if (!this.bn.containsKey(var1)) {
         this.bn.put(var1, new ArrayList<>());
      }

      ArrayList var4 = this.bn.get(var1);
      if (!var4.contains(var3)) {
         var4.add(var3);
      }
   }

   public void c(Object var1, Entity var2) {
      if (this.bn.containsKey(var1)) {
         ArrayList var3 = this.bn.get(var1);
         var3.remove(Integer.valueOf(var2.getEntityId()));
      }
   }

   public void clear() {
      this.bn.clear();
   }

   public void a(Object var1) {
      if (this.bn.containsKey(var1)) {
         this.bn.get(var1).clear();
      }
   }
}
