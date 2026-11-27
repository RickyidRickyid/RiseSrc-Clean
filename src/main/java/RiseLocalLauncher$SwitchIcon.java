import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.AbstractButton;
import javax.swing.Icon;
import rise.local.ui.LauncherTheme;

final class RiseLocalLauncher$SwitchIcon implements Icon {
   private RiseLocalLauncher$SwitchIcon() {
   }

   @Override
   public int getIconWidth() {
      return 32;
   }

   @Override
   public int getIconHeight() {
      return 19;
   }

   @Override
   public void paintIcon(Component var1, Graphics var2, int var3, int var4) {
      boolean var5 = ((AbstractButton)var1).isSelected();
      Graphics2D var6 = (Graphics2D)var2.create();
      var6.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      var6.setColor(var5 ? LauncherTheme.ACCENT : LauncherTheme.LINE);
      var6.fillRoundRect(var3, var4, 32, 19, 19, 19);
      var6.setColor(var5 ? LauncherTheme.BACKGROUND : LauncherTheme.MUTED);
      var6.fillOval(var3 + (var5 ? 16 : 3), var4 + 3, 13, 13);
      var6.dispose();
   }
}
