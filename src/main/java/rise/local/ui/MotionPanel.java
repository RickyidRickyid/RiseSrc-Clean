package rise.local.ui;

import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Window;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.RootPaneContainer;

public final class MotionPanel extends JPanel {
   private double amount = 1.0;
   private final int distance;
   private final Motion.Tween motion = new Motion.Tween(1.0, var1x -> {
      this.amount = var1x;
      this.repaint();
   });

   public MotionPanel(JComponent var1, int var2) {
      super(new BorderLayout());
      this.distance = var2;
      this.setOpaque(false);
      this.add(var1, "Center");
   }

   public void reveal(int var1) {
      this.motion.snap(0.0);
      this.motion.to(1.0, 220, var1, null);
   }

   public void dismiss(Runnable var1) {
      this.motion.to(0.0, 120, 0, var1);
   }

   public void refresh() {
      if (this.motion.value() > 0.98) {
         this.motion.snap(0.65);
      }

      this.motion.to(1.0, 140);
   }

   public static MotionPanel entrance(JComponent var0, int var1) {
      MotionPanel var2 = new MotionPanel(var0, 8);
      var2.motion.snap(0.0);
      var2.addHierarchyListener(var2x -> {
         if ((var2x.getChangeFlags() & 4L) != 0L && var2.isShowing()) {
            var2.reveal(var1);
         }
      });
      return var2;
   }

   @Override
   protected void paintChildren(Graphics var1) {
      Graphics2D var2 = (Graphics2D)var1.create();
      float var3 = var2.getComposite() instanceof AlphaComposite var4 ? var4.getAlpha() : 1.0F;
      var2.setComposite(AlphaComposite.SrcOver.derive(var3 * (float)Math.max(0.0, Math.min(1.0, this.amount))));
      var2.translate(0.0, (double)this.distance * (1.0 - this.amount));
      super.paintChildren(var2);
      var2.dispose();
   }

   @Override
   public void removeNotify() {
      this.motion.snap(1.0);
      super.removeNotify();
   }

   public static void install(final JDialog var0, JComponent var1) {
      final MotionPanel var2 = new MotionPanel(var1, 8);
      var2.setOpaque(true);
      var2.setBackground(LauncherTheme.BACKGROUND);
      var2.motion.snap(0.0);
      var0.setContentPane(var2);
      var0.setDefaultCloseOperation(0);
      var0.addComponentListener(new ComponentAdapter() {
         @Override
         public void componentShown(ComponentEvent var1) {
            var2.reveal(0);
         }
      });
      var0.addWindowListener(new WindowAdapter() {
         @Override
         public void windowClosing(WindowEvent var1) {
            MotionPanel.close(var0);
         }
      });
      var0.getRootPane().registerKeyboardAction(var1x -> close(var0), KeyStroke.getKeyStroke("ESCAPE"), 2);
   }

   public static void close(Window var0) {
      if (!(var0 instanceof RootPaneContainer var1) || !(var1.getContentPane() instanceof MotionPanel var2)) {
         var0.dispose();
         return;
      }

      if (!Boolean.TRUE.equals(var2.getClientProperty("rise.closing"))) {
         var2.putClientProperty("rise.closing", Boolean.valueOf(true));
         var2.dismiss(() -> {
            var2.putClientProperty("rise.closing", Boolean.valueOf(false));
            var0.dispose();
         });
      }
   }
}
