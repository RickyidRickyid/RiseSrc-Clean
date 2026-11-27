package hackclient.rise;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.Window;
import java.awt.Window.Type;
import java.awt.event.InputMethodEvent;
import java.awt.event.KeyEvent;
import java.awt.im.InputContext;
import java.text.AttributedCharacterIterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.Display;

public final class agz {
   private static final agz aML = new agz();
   private volatile boolean OA;
   private volatile boolean dj;
   private Component aMM;
   private InputContext aMN;
   private final Queue<String> aMO = new ConcurrentLinkedQueue<>();
   private volatile String aMP = "";
   volatile int aMQ = 12;
   private volatile Frame aMR;
   private volatile Window aMS;

   public static agz uJ() {
      return aML;
   }

   private agz() {
   }

   public void uK() {
      if (!this.OA) {
         try {
            Canvas var1 = Display.getParent();
            if (var1 != null) {
               var1.enableInputMethods(true);
               var1.addInputMethodListener(new aha(this));
               this.aMM = var1;
               this.aMN = var1.getInputContext();
               this.OA = true;
               return;
            }
         } catch (Throwable var3) {
         }

         try {
            EventQueue.invokeAndWait(() -> {
               Frame var1x = new Frame();
               var1x.setUndecorated(true);
               var1x.setFocusableWindowState(false);
               var1x.setAutoRequestFocus(false);
               var1x.setType(Type.UTILITY);
               var1x.setLocation(-10000, -10000);
               var1x.setSize(1, 1);
               var1x.addNotify();
               Window var2x = new Window(var1x);
               var2x.setFocusableWindowState(false);
               var2x.setAutoRequestFocus(false);
               var2x.setAlwaysOnTop(true);

               try {
                  var2x.setBackground(new Color(0, 0, 0, 0));
               } catch (Throwable var4) {
               }

               ahb var3x = new ahb(this, var2x);
               var3x.setFocusable(false);
               var3x.enableInputMethods(true);
               var3x.setSize(1, 1);
               var2x.add(var3x);
               var2x.setSize(1, 1);
               var2x.addNotify();
               var3x.addNotify();
               var3x.addInputMethodListener(new ahd(this));
               this.aMR = var1x;
               this.aMS = var2x;
               this.aMM = var3x;
               this.aMN = var3x.getInputContext();
               this.OA = true;
               var2x.setVisible(false);
            });
         } catch (Throwable var2) {
            this.OA = false;
            this.aMM = null;
            this.aMN = null;
            this.aMR = null;
            this.aMS = null;
         }
      }
   }

   public void c(boolean var1) {
      this.dj = var1;
      if (!var1) {
         this.aMP = "";
      }

      if (this.OA) {
         Frame var2 = this.aMR;
         if (var2 == null && this.aMS != null) {
         }

         Window var3 = this.aMS;
         if (var3 != null) {
            try {
               EventQueue.invokeLater(() -> {
                  try {
                     var3.setVisible(var1);
                  } catch (Throwable var2x) {
                  }
               });
            } catch (Throwable var4) {
            }
         }
      }
   }

   public boolean uL() {
      String var1 = this.aMP;
      return var1 != null && !var1.isEmpty();
   }

   public String uM() {
      return this.aMP == null ? "" : this.aMP;
   }

   public void g(int var1, int var2, int var3) {
      if (var3 > 0) {
         this.aMQ = var3;
      }

      if (this.OA && this.dj) {
         Window var4 = this.aMS;
         if (var4 != null) {
            int var5 = uP() + var1;
            int var6 = uQ() + var2;

            try {
               EventQueue.invokeLater(() -> {
                  try {
                     var4.setLocation(var5, var6);
                     if (!var4.isVisible()) {
                        var4.setVisible(true);
                     }
                  } catch (Throwable var3x) {
                  }
               });
            } catch (Throwable var7) {
            }
         }
      }
   }

   public void a(int var1, char var2) {
      if (this.OA && this.dj) {
         if (this.aMN != null && this.aMM != null) {
            long var3 = System.currentTimeMillis();
            int var5 = uO();
            int var6 = b(var1, var2);
            KeyEvent var7 = new KeyEvent(this.aMM, 401, var3, var5, var6, '\uffff');
            this.aMN.dispatchEvent(var7);
            if (var2 != 0 && !Character.isISOControl(var2)) {
               KeyEvent var8 = new KeyEvent(this.aMM, 400, var3, var5, 0, var2);
               this.aMN.dispatchEvent(var8);
            }
         }
      }
   }

   public String uN() {
      String var1 = this.aMO.poll();
      if (var1 == null) {
         return null;
      } else {
         StringBuilder var2 = new StringBuilder(var1);

         String var3;
         while ((var3 = this.aMO.poll()) != null) {
            var2.append(var3);
         }

         return var2.toString();
      }
   }

   void a(InputMethodEvent var1) {
      AttributedCharacterIterator var2 = var1.getText();
      int var3 = var1.getCommittedCharacterCount();
      if (var2 == null) {
         this.aMP = "";
      } else {
         String var4 = a(var2);
         var3 = Math.max(0, Math.min(var3, var4.length()));
         if (var3 > 0) {
            String var5 = var4.substring(0, var3);
            if (!var5.isEmpty()) {
               this.aMO.add(var5);
            }
         }

         String var7 = var4.substring(var3);
         this.aMP = var7 == null ? "" : var7;
      }
   }

   static String a(AttributedCharacterIterator var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var2 = var0.first(); var2 != '\uffff'; var2 = var0.next()) {
         var1.append(var2);
      }

      return var1.toString();
   }

   private static int uO() {
      short var0 = 0;
      if (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54)) {
         var0 |= 64;
      }

      if (Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157)) {
         var0 |= 128;
      }

      if (Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184)) {
         var0 |= 512;
      }

      if (Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220)) {
         var0 |= 256;
      }

      return var0;
   }

   private static int b(int var0, char var1) {
      switch (var0) {
         case 1:
            return 27;
         case 14:
            return 8;
         case 15:
            return 9;
         case 28:
            return 10;
         case 57:
            return 32;
         case 200:
            return 38;
         case 203:
            return 37;
         case 205:
            return 39;
         case 208:
            return 40;
         default:
            if (var1 >= 'A' && var1 <= 'Z') {
               return 65 + (var1 - 65);
            } else if (var1 >= 'a' && var1 <= 'z') {
               return 65 + (var1 - 97);
            } else {
               return var1 >= 48 && var1 <= 57 ? 48 + (var1 - 48) : 0;
            }
      }
   }

   private static int uP() {
      try {
         return Display.getX();
      } catch (Throwable var0) {
         return 0;
      }
   }

   private static int uQ() {
      try {
         return Display.getY();
      } catch (Throwable var0) {
         return 0;
      }
   }
}
