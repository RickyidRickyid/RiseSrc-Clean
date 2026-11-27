package hackclient.rise;

import java.awt.AWTException;
import java.awt.Image;
import java.awt.SystemTray;
import java.awt.Toolkit;
import java.awt.TrayIcon;

public class ahs {
   public static void a(aht var0, String var1, String var2) {
      try {
         SystemTray var3 = SystemTray.getSystemTray();
         Image var4 = Toolkit.getDefaultToolkit().createImage("icon.png");
         TrayIcon var5 = new TrayIcon(var4, "Tray Demo");
         var5.setImageAutoSize(true);
         var5.setToolTip("System tray icon demo");
         var3.add(var5);
         var5.displayMessage(var1, var2, var0.vr());
      } catch (AWTException var6) {
         var6.printStackTrace();
      }
   }
}
