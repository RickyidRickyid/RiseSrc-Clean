import java.awt.Component;
import java.awt.Graphics;
import javax.swing.Icon;
import rise.local.ui.LauncherTheme;

class RiseLocalLauncher$3$1 implements Icon {
   RiseLocalLauncher$3$1(final <unrepresentable> param1) {
      this.this$1 = var1;
   }

   @Override
   public int getIconWidth() {
      return 10;
   }

   @Override
   public int getIconHeight() {
      return 6;
   }

   @Override
   public void paintIcon(Component var1, Graphics var2, int var3, int var4) {
      var2.setColor(LauncherTheme.MUTED);
      var2.drawLine(var3, var4, var3 + 4, var4 + 4);
      var2.drawLine(var3 + 4, var4 + 4, var3 + 8, var4);
   }
}
