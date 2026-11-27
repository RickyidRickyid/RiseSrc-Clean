package hackclient.rise;

import java.awt.event.InputMethodEvent;
import java.awt.event.InputMethodListener;

class aha implements InputMethodListener {
   final agz aMT;

   aha(agz var1) {
      this.aMT = var1;
   }

   public void b(InputMethodEvent var1) {
      try {
         this.aMT.a(var1);
      } finally {
         var1.consume();
      }
   }

   public void c(InputMethodEvent var1) {
   }

   @Override
   public void inputMethodTextChanged(InputMethodEvent var1) {
      this.b(var1);
   }

   @Override
   public void caretPositionChanged(InputMethodEvent var1) {
      this.c(var1);
   }
}
