package hackclient.rise;

import java.util.Comparator;

public class aik implements Comparator<ail> {
   public int a(ail var1, ail var2) {
      return (int)(var1.vO() + var1.vQ() - (var2.vO() + var2.vQ()));
   }

   @Override
   public int compare(ail var1, ail var2) {
      return this.a(var1, var2);
   }
}
