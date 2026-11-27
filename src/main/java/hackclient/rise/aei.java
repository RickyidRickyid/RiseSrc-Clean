package hackclient.rise;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;

public class aei<K, V> extends HashMap<K, V> implements Serializable {
   private final ArrayList<V> aHv = new ArrayList<>();

   public void g(V var1) {
      this.aHv.add((V)var1);
   }

   public ArrayList<V> sz() {
      ArrayList var1 = new ArrayList<>(super.values());
      var1.addAll(this.aHv);
      return var1;
   }

   public void h(V var1) {
      for (Entry var3 : this.entrySet()) {
         if (var3.getValue().equals(var1)) {
            this.remove(var3.getKey());
            break;
         }
      }

      this.aHv.remove(var1);
   }

   @Override
   public Collection values() {
      return this.sz();
   }
}
