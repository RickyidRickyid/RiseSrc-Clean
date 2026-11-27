package rise.local.ui;

import java.awt.AlphaComposite;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.Objects;
import javax.swing.JLabel;

public final class MotionLabel extends JLabel {
   private double amount = 1.0;
   private final Motion.Tween fade = new Motion.Tween(1.0, var1x -> {
      this.amount = var1x;
      this.repaint();
   });

   public MotionLabel(String var1) {
      super(var1);
   }

   @Override
   public void setText(String var1) {
      if (!Objects.equals(var1, this.getText())) {
         super.setText(var1);
         if (this.fade != null && this.isShowing()) {
            this.fade.snap(0.0);
            this.fade.to(1.0, 160);
         }
      }
   }

   @Override
   protected void paintComponent(Graphics var1) {
      Graphics2D var2 = (Graphics2D)var1.create();
      float var3 = var2.getComposite() instanceof AlphaComposite var4 ? var4.getAlpha() : 1.0F;
      var2.setComposite(AlphaComposite.SrcOver.derive(var3 * (float)this.amount));
      var2.translate(0.0, 3.0 * (1.0 - this.amount));
      super.paintComponent(var2);
      var2.dispose();
   }

   @Override
   public void removeNotify() {
      this.fade.snap(1.0);
      super.removeNotify();
   }
}
