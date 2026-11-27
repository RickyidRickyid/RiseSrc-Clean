package rise.local.ui;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;

public final class LauncherTheme {
   public static final Color BACKGROUND = new Color(16, 18, 20);
   public static final Color SURFACE = new Color(25, 28, 31);
   public static final Color LINE = new Color(44, 49, 54);
   public static final Color TEXT = new Color(235, 238, 240);
   public static final Color MUTED = new Color(143, 152, 160);
   public static final Color ACCENT = new Color(151, 193, 248);

   private LauncherTheme() {
   }

   public static void install() throws Exception {
      UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());

      Font var0;
      try (InputStream var1 = LauncherTheme.class.getResourceAsStream("/Inter.ttf")) {
         if (var1 == null) {
            throw new IOException("Missing Inter font.");
         }

         var0 = Font.createFont(0, var1).deriveFont(13.0F);
      }

      for (Object var2 : new ArrayList<>(UIManager.getDefaults().keySet())) {
         if (UIManager.get(var2) instanceof Font) {
            UIManager.put(var2, new FontUIResource(var0));
         }
      }

      for (String var4 : new String[]{"Panel", "OptionPane", "Viewport", "ScrollPane"}) {
         UIManager.put(var4 + ".background", BACKGROUND);
      }

      for (String var16 : new String[]{"Label", "CheckBox", "RadioButton", "OptionPane", "MenuItem"}) {
         UIManager.put(var16 + ".foreground", TEXT);
      }

      for (String var17 : new String[]{"TextField", "TextArea", "Table", "List", "ComboBox"}) {
         UIManager.put(var17 + ".background", SURFACE);
         UIManager.put(var17 + ".foreground", TEXT);
         UIManager.put(var17 + ".selectionBackground", new Color(44, 68, 94));
         UIManager.put(var17 + ".selectionForeground", TEXT);
      }

      UIManager.put("TextField.caretForeground", TEXT);
      UIManager.put("Table.gridColor", LINE);
      UIManager.put("TableHeader.background", SURFACE);
      UIManager.put("TableHeader.foreground", MUTED);
      UIManager.put("ScrollBar.width", 9);
      UIManager.put("ScrollBar.thumb", LINE);
      UIManager.put("ScrollBar.track", BACKGROUND);
      UIManager.put("ComboBox.buttonBackground", SURFACE);
      UIManager.put("CheckBox.background", BACKGROUND);
      UIManager.put("ToolTip.background", SURFACE);
      UIManager.put("ToolTip.foreground", TEXT);
   }

   public static JPanel panel(LayoutManager var0) {
      JPanel var1 = new JPanel(var0);
      var1.setOpaque(false);
      return var1;
   }

   public static JLabel label(String var0, int var1, Color var2) {
      JLabel var3 = new JLabel(var0);
      var3.setFont(var3.getFont().deriveFont((float)var1));
      var3.setForeground(var2);
      return var3;
   }

   public static void field(JTextField var0) {
      var0.setBackground(SURFACE);
      var0.setForeground(TEXT);
      var0.setCaretColor(TEXT);
      if (var0.getClientProperty("rise.animatedField") == null) {
         final Motion.Tween var1 = new Motion.Tween(0.0, var1x -> var0.repaint());
         final Motion.Tween var2 = new Motion.Tween(0.0, var1x -> var0.repaint());
         final Motion.Tween var3 = new Motion.Tween(0.0, var1x -> var0.repaint());
         var0.setBorder(new AbstractBorder() {
            @Override
            public Insets getBorderInsets(Component var1x) {
               return new Insets(12, 14, 12, 14);
            }

            @Override
            public Insets getBorderInsets(Component var1x, Insets var2x) {
               var2x.set(12, 14, 12, 14);
               return var2x;
            }

            @Override
            public void paintBorder(Component var1x, Graphics var2x, int var3x, int var4, int var5, int var6) {
               Color var7 = LauncherTheme.mix(LauncherTheme.LINE, new Color(71, 81, 91), var2.value());
               var7 = LauncherTheme.mix(var7, LauncherTheme.ACCENT, var1.value() * 0.85);
               var2x.setColor(LauncherTheme.mix(var7, new Color(225, 121, 119), var3.value()));
               var2x.drawRect(var3x, var4, var5 - 1, var6 - 1);
            }
         });
         var0.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent var1x) {
               var1.to(1.0, 150);
            }

            @Override
            public void focusLost(FocusEvent var1x) {
               var1.to(0.0, 170);
            }
         });
         var0.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               var2.to(1.0, 130);
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               var2.to(0.0, 150);
            }
         });
         var0.addPropertyChangeListener("rise.invalid", var1x -> var3.to(Boolean.TRUE.equals(var1x.getNewValue()) ? 1.0 : 0.0, 150));
         var0.putClientProperty("rise.animatedField", Boolean.valueOf(true));
      }

      var0.setPreferredSize(new Dimension(300, 46));
   }

   public static JButton button(String var0, boolean var1) {
      return new LauncherTheme.FlatButton(var0, var1);
   }

   public static JButton windowButton(Icon var0, boolean var1) {
      LauncherTheme.FlatButton var2 = new LauncherTheme.FlatButton("", false);
      var2.setIcon(var0);
      var2.putClientProperty("rise.chrome", Boolean.valueOf(true));
      var2.putClientProperty("rise.danger", Boolean.valueOf(var1));
      var2.setBorder(new EmptyBorder(0, 0, 0, 0));
      return var2;
   }

   public static void busy(JButton var0, boolean var1) {
      var0.putClientProperty("rise.busy", Boolean.valueOf(var1));
   }

   public static Color mix(Color var0, Color var1, double var2) {
      double var4 = Math.max(0.0, Math.min(1.0, var2));
      return new Color(
         (int)Math.round((double)var0.getRed() + (double)(var1.getRed() - var0.getRed()) * var4),
         (int)Math.round((double)var0.getGreen() + (double)(var1.getGreen() - var0.getGreen()) * var4),
         (int)Math.round((double)var0.getBlue() + (double)(var1.getBlue() - var0.getBlue()) * var4)
      );
   }

   public static void toggle(final JCheckBox var0) {
      final Motion.Tween var1 = new Motion.Tween(var0.isSelected() ? 1.0 : 0.0, var1x -> var0.repaint());
      final Motion.Tween var2 = new Motion.Tween(0.0, var1x -> var0.repaint());
      Icon var3 = new Icon() {
         @Override
         public int getIconWidth() {
            return 32;
         }

         @Override
         public int getIconHeight() {
            return 19;
         }

         @Override
         public void paintIcon(Component var1x, Graphics var2x, int var3, int var4) {
            double var5 = var1.value();
            Graphics2D var7 = (Graphics2D)var2x.create();
            var7.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            var7.setColor(LauncherTheme.mix(LauncherTheme.mix(LauncherTheme.LINE, new Color(61, 70, 80), var2.value()), LauncherTheme.ACCENT, var5));
            var7.fillRoundRect(var3, var4, 32, 19, 19, 19);
            var7.setColor(LauncherTheme.mix(LauncherTheme.MUTED, LauncherTheme.BACKGROUND, var5));
            var7.fillOval(var3 + (int)Math.round(3.0 + 13.0 * var5), var4 + 3, 13, 13);
            if (var0.hasFocus()) {
               var7.setColor(LauncherTheme.mix(LauncherTheme.LINE, LauncherTheme.ACCENT, 0.7));
               var7.drawRoundRect(var3 - 2, var4 - 2, 36, 23, 22, 22);
            }

            var7.dispose();
         }
      };
      var0.setIcon(var3);
      var0.setSelectedIcon(var3);
      var0.setOpaque(false);
      var0.setFocusPainted(false);
      var0.setForeground(TEXT);
      var0.setIconTextGap(9);
      var0.setHorizontalTextPosition(2);
      var0.addItemListener(var2x -> var1.to(var0.isSelected() ? 1.0 : 0.0, 180));
      var0.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseEntered(MouseEvent var1) {
            var2.to(1.0, 120);
         }

         @Override
         public void mouseExited(MouseEvent var1) {
            var2.to(0.0, 150);
         }
      });
      var0.addFocusListener(new FocusAdapter() {
         @Override
         public void focusGained(FocusEvent var1) {
            var0.repaint();
         }

         @Override
         public void focusLost(FocusEvent var1) {
            var0.repaint();
         }
      });
   }

   public static void combo(JComboBox<?> var0) {
      final Motion.Tween var1 = new Motion.Tween(0.0, var1x -> var0.repaint());
      final Motion.Tween var2 = new Motion.Tween(0.0, var1x -> var0.repaint());
      var0.setBorder(new AbstractBorder() {
         @Override
         public Insets getBorderInsets(Component var1) {
            return new Insets(1, 1, 1, 1);
         }

         @Override
         public void paintBorder(Component var1, Graphics var2x, int var3, int var4, int var5, int var6) {
            var2x.setColor(LauncherTheme.mix(LauncherTheme.LINE, LauncherTheme.ACCENT, var2.value() * 0.85));
            var2x.drawRect(var3, var4, var5 - 1, var6 - 1);
         }
      });
      var0.addFocusListener(new FocusAdapter() {
         @Override
         public void focusGained(FocusEvent var1) {
            var2.to(1.0, 150);
         }

         @Override
         public void focusLost(FocusEvent var1) {
            var2.to(0.0, 170);
         }
      });
      var0.addPopupMenuListener(new PopupMenuListener() {
         @Override
         public void popupMenuWillBecomeVisible(PopupMenuEvent var1x) {
            var1.to(1.0, 160);
         }

         @Override
         public void popupMenuWillBecomeInvisible(PopupMenuEvent var1x) {
            var1.to(0.0, 160);
         }

         @Override
         public void popupMenuCanceled(PopupMenuEvent var1x) {
            var1.to(0.0, 160);
         }
      });
      var0.setUI(new BasicComboBoxUI() {
         @Override
         protected JButton createArrowButton() {
            JButton var1x = new JButton(new Icon() {
               @Override
               public int getIconWidth() {
                  return 10;
               }

               @Override
               public int getIconHeight() {
                  return 8;
               }

               @Override
               public void paintIcon(Component var1x, Graphics var2, int var3, int var4) {
                  Graphics2D var5 = (Graphics2D)var2.create();
                  var5.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                  var5.rotate(Math.PI * var1.value(), (double)(var3 + 4), (double)(var4 + 4));
                  var5.setColor(LauncherTheme.MUTED);
                  var5.setStroke(new BasicStroke(1.2F));
                  var5.drawLine(var3, var4 + 2, var3 + 4, var4 + 6);
                  var5.drawLine(var3 + 4, var4 + 6, var3 + 8, var4 + 2);
                  var5.dispose();
               }
            });
            var1x.setBorder(new EmptyBorder(0, 4, 0, 12));
            var1x.setBackground(LauncherTheme.SURFACE);
            var1x.setFocusPainted(false);
            return var1x;
         }

         @Override
         protected ComboPopup createPopup() {
            return new BasicComboPopup(this.comboBox) {
               private double alpha = 1.0;
               private final Motion.Tween reveal = new Motion.Tween(1.0, var1xx -> {
                  this.alpha = var1xx;
                  this.repaint();
               });

               @Override
               public void show() {
                  this.reveal.snap(0.0);
                  super.show();
                  this.reveal.to(1.0, 140);
               }

               @Override
               protected void paintChildren(Graphics var1x) {
                  Graphics2D var2 = (Graphics2D)var1x.create();
                  var2.setComposite(AlphaComposite.SrcOver.derive((float)this.alpha));
                  var2.translate(0.0, -4.0 * (1.0 - this.alpha));
                  super.paintChildren(var2);
                  var2.dispose();
               }
            };
         }
      });
   }

   public static JScrollPane scroll(JComponent var0) {
      JScrollPane var1 = new JScrollPane(var0);
      var1.setWheelScrollingEnabled(false);
      var1.setBorder(BorderFactory.createLineBorder(LINE));
      JScrollBar var2 = var1.getVerticalScrollBar();
      var2.setUnitIncrement(24);
      Motion.Tween var3 = new Motion.Tween(0.0, var1x -> var2.setValue((int)Math.round(var1x)));
      var1.addMouseWheelListener(
         var3x -> {
            if (var2.isVisible() && !var3x.isShiftDown()) {
               double var4 = var3x.getPreciseWheelRotation()
                  * (double)(var3x.getScrollType() == 1 ? var2.getBlockIncrement() : var2.getUnitIncrement() * var3x.getScrollAmount());
               double var6 = (Double)var1.getClientProperty("rise.scrollTarget") == null
                  ? (double)var2.getValue()
                  : (Double)var1.getClientProperty("rise.scrollTarget");
               if (Math.abs((double)var2.getValue() - var3.value()) > 2.0) {
                  var6 = (double)var2.getValue();
               }

               var6 = Math.max((double)var2.getMinimum(), Math.min((double)(var2.getMaximum() - var2.getVisibleAmount()), var6 + var4));
               if (Motion.activeCount() == 0 || Math.abs((double)var2.getValue() - var3.value()) > 2.0) {
                  var3.snap((double)var2.getValue());
               }

               var1.putClientProperty("rise.scrollTarget", Double.valueOf(var6));
               var3.to(var6, 150);
               var3x.consume();
            }
         }
      );
      var1.addHierarchyListener(var3x -> {
         if (!var1.isShowing()) {
            var3.snap((double)var2.getValue());
         }
      });
      return var1;
   }

   private static final class FlatButton extends JButton {
      private final boolean primary;
      private final Motion.Tween hover = new Motion.Tween(0.0, var1x -> this.repaint());
      private final Motion.Tween press = new Motion.Tween(0.0, var1x -> this.repaint());
      private final Motion.Tween focus = new Motion.Tween(0.0, var1x -> this.repaint());
      private final Motion.Tween disabled = new Motion.Tween(0.0, var1x -> this.repaint());
      private final Motion.Tween loading = new Motion.Tween(0.0, var1x -> this.repaint());
      private final Motion.Pulse spinner = new Motion.Pulse(this::repaint);

      FlatButton(String var1, boolean var2) {
         super(var1);
         this.primary = var2;
         this.setContentAreaFilled(false);
         this.setBorderPainted(false);
         this.setFocusPainted(false);
         this.setForeground(var2 ? LauncherTheme.BACKGROUND : LauncherTheme.TEXT);
         this.setCursor(Cursor.getPredefinedCursor(12));
         this.setBorder(new EmptyBorder(11, 16, 11, 16));
         this.setRolloverEnabled(true);
         this.getModel().addChangeListener(var1x -> {
            this.hover.to(this.getModel().isRollover() && this.isEnabled() ? 1.0 : 0.0, 150);
            this.press.to(this.getModel().isPressed() && this.getModel().isArmed() ? 1.0 : 0.0, this.getModel().isPressed() ? 75 : 160);
            this.disabled.to(this.isEnabled() ? 0.0 : 1.0, 170);
         });
         this.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent var1) {
               FlatButton.this.focus.to(1.0, 140);
            }

            @Override
            public void focusLost(FocusEvent var1) {
               FlatButton.this.focus.to(0.0, 160);
            }
         });
         this.addPropertyChangeListener("rise.busy", var1x -> {
            boolean var2x = Boolean.TRUE.equals(var1x.getNewValue());
            this.loading.to(var2x ? 1.0 : 0.0, 180);
            if (var2x && this.isShowing()) {
               this.spinner.start();
            } else {
               this.spinner.stop();
            }
         });
         this.addHierarchyListener(var1x -> {
            if (this.isShowing() && Boolean.TRUE.equals(this.getClientProperty("rise.busy"))) {
               this.spinner.start();
            } else if (!this.isShowing()) {
               this.spinner.stop();
            }
         });
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics2D var2 = (Graphics2D)var1.create();
         var2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         double var3 = this.press.value();
         double var5 = this.loading.value();
         double var7 = 1.0 - var3 * 0.025;
         var2.translate((double)this.getWidth() * (1.0 - var7) / 2.0, (double)this.getHeight() * (1.0 - var7) / 2.0);
         var2.scale(var7, var7);
         Color var9 = this.primary
            ? LauncherTheme.ACCENT
            : (Boolean.TRUE.equals(this.getClientProperty("rise.chrome")) ? LauncherTheme.BACKGROUND : LauncherTheme.SURFACE);
         Color var10 = this.primary
            ? new Color(174, 207, 250)
            : (Boolean.TRUE.equals(this.getClientProperty("rise.danger")) ? new Color(114, 42, 44) : new Color(34, 39, 44));
         Color var11 = LauncherTheme.mix(var9, var10, this.hover.value());
         var11 = LauncherTheme.mix(var11, this.primary ? new Color(122, 167, 226) : new Color(44, 49, 54), var3);
         var11 = LauncherTheme.mix(var11, new Color(57, 65, 73), this.disabled.value() * (var5 > 0.01 ? 0.35 : 1.0));
         var2.setColor(var11);
         var2.fillRoundRect(0, 0, this.getWidth(), this.getHeight(), 8, 8);
         if (this.focus.value() > 0.01) {
            var2.setColor(LauncherTheme.mix(var11, this.primary ? LauncherTheme.TEXT : LauncherTheme.ACCENT, this.focus.value()));
            var2.drawRoundRect(1, 1, this.getWidth() - 3, this.getHeight() - 3, 7, 7);
         }

         var2.translate(8.0 * var5, 0.0);
         super.paintComponent(var2);
         var2.translate(-8.0 * var5, 0.0);
         if (var5 > 0.01) {
            var2.setComposite(AlphaComposite.SrcOver.derive((float)var5));
            var2.setColor(this.primary ? LauncherTheme.BACKGROUND : LauncherTheme.TEXT);
            var2.setStroke(new BasicStroke(1.6F, 1, 1));
            int var12 = Motion.enabled() ? (int)(-360.0 * ((double)(System.nanoTime() / 1000000L % 900L) / 900.0)) : 90;
            var2.drawArc(16, (this.getHeight() - 12) / 2, 12, 12, var12, 265);
         }

         var2.dispose();
      }

      @Override
      public void removeNotify() {
         this.spinner.stop();
         this.hover.snap(0.0);
         this.press.snap(0.0);
         this.focus.snap(0.0);
         this.disabled.snap(this.isEnabled() ? 0.0 : 1.0);
         this.loading.snap(Boolean.TRUE.equals(this.getClientProperty("rise.busy")) ? 1.0 : 0.0);
         super.removeNotify();
      }
   }
}
