import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.DefaultListCellRenderer;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.DefaultCaret;
import rise.local.config.OnlineConfigDialog;
import rise.local.ui.LauncherTheme;
import rise.local.ui.Motion;
import rise.local.ui.MotionLabel;
import rise.local.ui.MotionPanel;

public final class RiseLocalLauncher {
   private final Path root;
   private final Path dataRoot;
   private final JFrame frame = new JFrame("Rise Launcher");
   private final JTextField username = new JTextField("User");
   private final JTextField javaPath = new JTextField();
   private final JTextField assetsPath = new JTextField();
   private final JComboBox<Integer> memory = new JComboBox<>(new Integer[]{2048, 3072, 4096, 6144, 8192});
   private final JCheckBox rawMouse = new JCheckBox("Raw mouse input", true);
   private final JTextArea log = new JTextArea();
   private final JLabel status = new MotionLabel("Ready");
   private final JButton launch = LauncherTheme.button("Launch Rise", true);
   private volatile Process game;
   private Path latestLog;
   private final Properties settings = new Properties();
   private JDialog logWindow;
   private JScrollPane logScroll;
   private final StringBuilder pendingLog = new StringBuilder();
   private final Timer logFlush = new Timer(50, var1x -> this.flushLog());
   private boolean logFlushQueued;
   private volatile boolean uiClosed;

   private RiseLocalLauncher(Path var1) throws Exception {
      this.root = var1;
      this.dataRoot = Paths.get(System.getProperty("rise.launcher.data", this.root.resolve("runtime").toString())).toAbsolutePath().normalize();
      this.loadSettings();
      this.frame.setDefaultCloseOperation(0);
      this.frame.setUndecorated(true);
      this.frame.setSize(800, 510);
      this.frame.setResizable(false);
      this.frame.setBackground(LauncherTheme.BACKGROUND);
      JPanel var2 = new JPanel(new BorderLayout());
      var2.setBackground(LauncherTheme.BACKGROUND);
      var2.setBorder(BorderFactory.createLineBorder(LauncherTheme.LINE));
      MotionPanel var3 = new MotionPanel(var2, 0);
      var3.setOpaque(true);
      var3.setBackground(LauncherTheme.BACKGROUND);
      this.frame.setContentPane(var3);
      JPanel var4 = LauncherTheme.panel(new BorderLayout());
      var4.setPreferredSize(new Dimension(800, 36));
      JPanel var5 = LauncherTheme.panel(new FlowLayout(2, 0, 0));
      var5.add(this.windowButton(false));
      var5.add(this.windowButton(true));
      var4.add(var5, "East");
      var2.add(var4, "North");
      MouseAdapter var6 = new MouseAdapter() {
         private Point point;

         @Override
         public void mousePressed(MouseEvent var1) {
            this.point = var1.getPoint();
         }

         @Override
         public void mouseDragged(MouseEvent var1) {
            Point var2 = var1.getLocationOnScreen();
            RiseLocalLauncher.this.frame.setLocation(var2.x - this.point.x, var2.y - this.point.y);
         }
      };
      var4.addMouseListener(var6);
      var4.addMouseMotionListener(var6);
      JPanel var7 = LauncherTheme.panel(new BorderLayout(0, 32));
      var7.setBorder(new EmptyBorder(8, 36, 30, 36));
      var2.add(var7, "Center");
      JLabel var8 = LauncherTheme.label("Rise", 40, LauncherTheme.TEXT);
      var8.setFont(var8.getFont().deriveFont(1));
      var7.add(MotionPanel.entrance(var8, 0), "North");
      JPanel var9 = LauncherTheme.panel(new GridBagLayout());
      GridBagConstraints var10 = new GridBagConstraints();
      var10.fill = 2;
      var10.anchor = 18;
      var10.gridx = 0;
      var10.gridy = 0;
      var10.weightx = 0.72;
      var10.insets = new Insets(0, 0, 9, 26);
      var9.add(LauncherTheme.label("Player name", 12, LauncherTheme.MUTED), var10);
      var10.gridx = 1;
      var10.weightx = 0.28;
      var10.insets = new Insets(0, 0, 9, 0);
      var9.add(LauncherTheme.label("Memory", 12, LauncherTheme.MUTED), var10);
      LauncherTheme.field(this.username);
      this.username.setFont(this.username.getFont().deriveFont(16.0F));
      var10.gridx = 0;
      var10.gridy = 1;
      var10.weightx = 0.72;
      var10.insets = new Insets(0, 0, 30, 26);
      var9.add(this.username, var10);
      this.memory.setPreferredSize(new Dimension(180, 46));
      this.memory.setBorder(BorderFactory.createLineBorder(LauncherTheme.LINE));
      this.memory.setFocusable(true);
      this.memory.setRenderer(new DefaultListCellRenderer() {
         @Override
         public Component getListCellRendererComponent(JList<?> var1, Object var2, int var3, boolean var4, boolean var5) {
            JLabel var6 = (JLabel)super.getListCellRendererComponent(var1, var2, var3, var4, var5);
            var6.setText(var2 == null ? "" : (Integer)var2 / 1024 + " GB");
            var6.setBorder(new EmptyBorder(10, 12, 10, 12));
            return var6;
         }
      });
      LauncherTheme.combo(this.memory);
      var10.gridx = 1;
      var10.weightx = 0.28;
      var10.insets = new Insets(0, 0, 30, 0);
      var9.add(this.memory, var10);
      JPanel var11 = LauncherTheme.panel(new BorderLayout(12, 9));
      var11.add(LauncherTheme.label("Config", 12, LauncherTheme.MUTED), "North");
      String var12 = Files.isRegularFile(this.dataRoot.resolve("game/Rise/configs/latest.json")) ? "Saved profile" : "Hypixel 1.8";
      var11.add(LauncherTheme.label(var12, 16, LauncherTheme.TEXT), "Center");
      JButton var13 = LauncherTheme.button("Configs", false);
      var13.addActionListener(var1x -> {
         try {
            new OnlineConfigDialog(this.frame, this.dataRoot.resolve("game")).setVisible(true);
         } catch (Exception var3x) {
            this.showError(var3x, "Configs");
         }
      });
      var11.add(var13, "East");
      var10.gridx = 0;
      var10.gridy = 2;
      var10.weightx = 0.72;
      var10.insets = new Insets(0, 0, 0, 26);
      var9.add(var11, var10);
      LauncherTheme.toggle(this.rawMouse);
      this.rawMouse.setBorder(new EmptyBorder(17, 0, 0, 0));
      this.rawMouse.setToolTipText("Applies on the next launch.");
      var10.gridx = 1;
      var10.weightx = 0.28;
      var10.insets = new Insets(0, 0, 0, 0);
      var9.add(this.rawMouse, var10);
      var10.gridx = 0;
      var10.gridy = 3;
      var10.gridwidth = 2;
      var10.weighty = 1.0;
      var9.add(Box.createVerticalGlue(), var10);
      var7.add(MotionPanel.entrance(var9, 35), "Center");
      this.log.setEditable(false);
      this.log.setLineWrap(true);
      this.log.setWrapStyleWord(true);
      this.log.setFont(this.log.getFont().deriveFont(12.0F));
      this.log.setMargin(new Insets(14, 14, 14, 14));
      ((DefaultCaret)this.log.getCaret()).setUpdatePolicy(1);
      JPanel var14 = LauncherTheme.panel(new BorderLayout(16, 16));
      var14.setBorder(new CompoundBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, LauncherTheme.LINE), new EmptyBorder(20, 0, 0, 0)));
      JPanel var15 = LauncherTheme.panel(new BorderLayout(0, 14));
      this.status.setText("Ready");
      this.status.setForeground(LauncherTheme.MUTED);
      this.status.setPreferredSize(new Dimension(440, 18));
      var15.add(this.status, "North");
      JPanel var16 = LauncherTheme.panel(new FlowLayout(0, 8, 0));
      var16.setBorder(new EmptyBorder(0, -8, 0, 0));
      JButton var17 = LauncherTheme.button("Settings", false);
      var17.addActionListener(var1x -> this.settingsDialog());
      var16.add(var17);
      JButton var18 = LauncherTheme.button("Game folder", false);
      var18.addActionListener(var1x -> this.open(this.dataRoot.resolve("game")));
      var16.add(var18);
      JButton var19 = LauncherTheme.button("Logs", false);
      var19.addActionListener(var1x -> this.logsDialog());
      var16.add(var19);
      var15.add(var16, "South");
      var14.add(var15, "West");
      this.launch.setFont(this.launch.getFont().deriveFont(1, 15.0F));
      this.launch.setPreferredSize(new Dimension(205, 58));
      JPanel var20 = LauncherTheme.panel(new BorderLayout());
      var20.setBorder(new EmptyBorder(16, 0, 0, 0));
      var20.add(this.launch, "South");
      var14.add(var20, "East");
      this.launch.addActionListener(var1x -> this.launch());
      var7.add(MotionPanel.entrance(var14, 70), "South");
      this.frame.getRootPane().setDefaultButton(this.launch);
      this.username
         .getDocument()
         .addDocumentListener(
            new DocumentListener() {
               @Override
               public void insertUpdate(DocumentEvent var1) {
                  this.validate();
               }

               @Override
               public void removeUpdate(DocumentEvent var1) {
                  this.validate();
               }

               @Override
               public void changedUpdate(DocumentEvent var1) {
                  this.validate();
               }

               private void validate() {
                  if (RiseLocalLauncher.this.username.getText().trim().matches("[A-Za-z0-9_]{1,16}")
                     && Boolean.TRUE.equals(RiseLocalLauncher.this.username.getClientProperty("rise.invalid"))) {
                     RiseLocalLauncher.this.username.putClientProperty("rise.invalid", Boolean.valueOf(false));
                     if (RiseLocalLauncher.this.game == null) {
                        RiseLocalLauncher.this.status.setText("Ready");
                     }
                  }
               }
            }
         );
      this.frame.addWindowListener(new WindowAdapter() {
         @Override
         public void windowOpened(WindowEvent var1) {
            RiseLocalLauncher.this.username.requestFocusInWindow();
            RiseLocalLauncher.this.username.selectAll();
         }

         @Override
         public void windowClosing(WindowEvent var1) {
            MotionPanel.close(RiseLocalLauncher.this.frame);
         }

         @Override
         public void windowClosed(WindowEvent var1) {
            RiseLocalLauncher.this.uiClosed = true;
            RiseLocalLauncher.this.logFlush.stop();

            try {
               RiseLocalLauncher.this.saveSettings();
            } catch (Exception var3) {
            }
         }
      });
      this.frame.setLocationRelativeTo(null);
      this.append("Rise " + ClientRelease.VERSION);
   }

   private JButton windowButton(final boolean var1) {
      JButton var2 = LauncherTheme.windowButton(new Icon() {
         @Override
         public int getIconWidth() {
            return 12;
         }

         @Override
         public int getIconHeight() {
            return 12;
         }

         @Override
         public void paintIcon(Component var1x, Graphics var2, int var3, int var4) {
            Graphics2D var5 = (Graphics2D)var2.create();
            var5.setColor(LauncherTheme.MUTED);
            var5.setStroke(new BasicStroke(1.2F));
            if (var1) {
               var5.drawLine(var3 + 2, var4 + 2, var3 + 10, var4 + 10);
               var5.drawLine(var3 + 10, var4 + 2, var3 + 2, var4 + 10);
            } else {
               var5.drawLine(var3 + 1, var4 + 8, var3 + 11, var4 + 8);
            }

            var5.dispose();
         }
      }, var1);
      var2.setPreferredSize(new Dimension(44, 34));
      var2.setToolTipText(var1 ? "Close" : "Minimize");
      var2.getAccessibleContext().setAccessibleName(var1 ? "Close" : "Minimize");
      var2.addActionListener(var2x -> {
         if (var1) {
            MotionPanel.close(this.frame);
         } else {
            this.frame.setState(1);
         }
      });
      return var2;
   }

   private void showError(Exception var1, String var2) {
      JOptionPane.showMessageDialog(this.frame, var1.getMessage(), var2, 0);
   }

   private void settingsDialog() {
      JDialog var1 = new JDialog(this.frame, "Settings", true);
      JPanel var2 = new JPanel(new GridBagLayout());
      var2.setBorder(new EmptyBorder(22, 24, 22, 24));
      GridBagConstraints var3 = new GridBagConstraints();
      var3.insets = new Insets(8, 0, 8, 12);
      var3.fill = 2;
      LauncherTheme.field(this.javaPath);
      LauncherTheme.field(this.assetsPath);
      JButton var4 = LauncherTheme.button("Browse", false);
      var4.addActionListener(var1x -> this.browse(this.javaPath, false));
      this.row(var2, var3, 0, "Java 21+", this.javaPath, var4);
      JButton var5 = LauncherTheme.button("Browse", false);
      var5.addActionListener(var1x -> this.browse(this.assetsPath, true));
      this.row(var2, var3, 1, "Assets", this.assetsPath, var5);
      var3.gridx = 0;
      var3.gridy = 2;
      var3.gridwidth = 3;
      var2.add(LauncherTheme.label(this.dataRoot.toString(), 11, LauncherTheme.MUTED), var3);
      JCheckBox var6 = new JCheckBox("Animations", Motion.enabled());
      LauncherTheme.toggle(var6);
      var6.addActionListener(var1x -> Motion.setEnabled(var6.isSelected()));
      var3.gridy = 3;
      var3.anchor = 17;
      var3.fill = 0;
      var2.add(var6, var3);
      JButton var7 = LauncherTheme.button("Done", true);
      var7.addActionListener(var2x -> {
         try {
            this.saveSettings();
            MotionPanel.close(var1);
         } catch (Exception var4x) {
            this.showError(var4x, "Settings");
         }
      });
      var3.gridy = 4;
      var3.anchor = 13;
      var3.fill = 0;
      var2.add(var7, var3);
      MotionPanel.install(var1, var2);
      var1.setSize(660, 320);
      var1.setResizable(false);
      var1.setLocationRelativeTo(this.frame);
      var1.setVisible(true);
   }

   private void logsDialog() {
      if (this.logWindow == null) {
         this.logWindow = new JDialog(this.frame, "Logs", false);
         JPanel var1 = new JPanel(new BorderLayout(0, 12));
         var1.setBorder(new EmptyBorder(16, 16, 16, 16));
         this.logScroll = LauncherTheme.scroll(this.log);
         var1.add(this.logScroll, "Center");
         JButton var2 = LauncherTheme.button("Open latest log", false);
         var2.addActionListener(var1x -> this.open(this.latestLog == null ? this.dataRoot.resolve("logs") : this.latestLog));
         var1.add(var2, "South");
         MotionPanel.install(this.logWindow, var1);
         this.logWindow.setSize(720, 400);
      }

      this.logWindow.setLocationRelativeTo(this.frame);
      this.logWindow.setVisible(true);
   }

   private void row(JPanel var1, GridBagConstraints var2, int var3, String var4, JComponent var5, JButton var6) {
      var2.gridy = var3;
      var2.gridx = 0;
      var2.gridwidth = 1;
      var2.weightx = 0.0;
      var1.add(new JLabel(var4), var2);
      var2.gridx = 1;
      var2.weightx = 1.0;
      var5.setPreferredSize(new Dimension(200, 44));
      var1.add(var5, var2);
      var2.gridx = 2;
      var2.weightx = 0.0;
      if (var6 != null) {
         var1.add(var6, var2);
      }
   }

   private void loadSettings() throws Exception {
      Path var1 = this.dataRoot.resolve("launcher.properties");
      if (!Files.exists(var1)) {
         var1 = this.root.resolve("launcher/settings.properties");
      }

      if (Files.exists(var1)) {
         try (InputStream var2 = Files.newInputStream(var1)) {
            this.settings.load(var2);
         }
      }

      this.username.setText(this.settings.getProperty("username", "User"));
      this.memory.setSelectedItem(Integer.valueOf(this.settings.getProperty("memory", "2048")));
      Motion.setEnabled(Boolean.parseBoolean(this.settings.getProperty("animations", "true")));
      this.rawMouse.setSelected(Boolean.parseBoolean(this.settings.getProperty("rawMouse", "true")));
      Path var8 = defaultJava(this.root);
      Path var3 = defaultAssets(this.root);
      String var4 = this.settings.getProperty("java", "bundled");
      String var5 = this.settings.getProperty("assets", "bundled");
      this.javaPath.setText(!var4.equals("bundled") && Files.isRegularFile(Paths.get(var4)) ? var4 : var8.toString());
      this.assetsPath.setText(!var5.equals("bundled") && Files.isRegularFile(Paths.get(var5).resolve("indexes/1.8.json")) ? var5 : var3.toString());
   }

   private void saveSettings() throws Exception {
      this.settings.setProperty("username", this.username.getText().trim());
      this.settings.setProperty("memory", this.memory.getSelectedItem().toString());
      this.settings.setProperty("rawMouse", Boolean.toString(this.rawMouse.isSelected()));
      this.settings.setProperty("animations", Boolean.toString(Motion.enabled()));
      this.settings.setProperty("java", Paths.get(this.javaPath.getText().trim()).equals(defaultJava(this.root)) ? "bundled" : this.javaPath.getText().trim());
      this.settings
         .setProperty("assets", Paths.get(this.assetsPath.getText().trim()).equals(defaultAssets(this.root)) ? "bundled" : this.assetsPath.getText().trim());
      Files.createDirectories(this.dataRoot);

      try (OutputStream var1 = Files.newOutputStream(this.dataRoot.resolve("launcher.properties"))) {
         this.settings.store(var1, "Rise local launcher");
      }
   }

   private void browse(JTextField var1, boolean var2) {
      JFileChooser var3 = new JFileChooser();
      var3.setFileSelectionMode(var2 ? 1 : 0);
      if (!var1.getText().isBlank()) {
         var3.setSelectedFile(new File(var1.getText()));
      }

      if (var3.showOpenDialog(this.frame) == 0) {
         var1.setText(var3.getSelectedFile().getAbsolutePath());
      }
   }

   private void open(Path var1) {
      try {
         Files.createDirectories(Files.isRegularFile(var1) ? var1.getParent() : var1);
         Desktop.getDesktop().open(var1.toFile());
      } catch (Exception var3) {
         this.append(var3.toString());
      }
   }

   private void append(String var1) {
      if (!this.uiClosed) {
         synchronized (this.pendingLog) {
            this.pendingLog.append(var1).append('\n');
            if (this.pendingLog.length() > 120000) {
               this.pendingLog.delete(0, this.pendingLog.length() - 60000);
            }

            if (!this.logFlushQueued) {
               this.logFlushQueued = true;
               SwingUtilities.invokeLater(() -> {
                  if (!this.uiClosed) {
                     this.logFlush.start();
                  }
               });
            }
         }
      }
   }

   private void flushLog() {
      String var1;
      synchronized (this.pendingLog) {
         var1 = this.pendingLog.toString();
         this.pendingLog.setLength(0);
         this.logFlushQueued = false;
      }

      this.logFlush.stop();
      boolean var5 = this.logScroll == null
         || this.logScroll.getVerticalScrollBar().getValue() + this.logScroll.getVerticalScrollBar().getVisibleAmount()
            >= this.logScroll.getVerticalScrollBar().getMaximum() - 8;
      this.log.append(var1);
      if (this.log.getDocument().getLength() > 120000) {
         this.log.replaceRange("", 0, 60000);
      }

      if (var5) {
         this.log.setCaretPosition(this.log.getDocument().getLength());
      }
   }

   private void launch() {
      String var1 = this.username.getText().trim();
      if (!var1.matches("[A-Za-z0-9_]{1,16}")) {
         this.username.putClientProperty("rise.invalid", Boolean.valueOf(true));
         this.username.requestFocusInWindow();
         this.status.setText("Use 1-16 letters, numbers or underscores.");
      } else {
         String var2 = this.javaPath.getText().trim();
         Path var3 = Paths.get(this.assetsPath.getText().trim());
         int var4 = (Integer)this.memory.getSelectedItem();
         boolean var5 = this.rawMouse.isSelected();

         try {
            this.saveSettings();
         } catch (Exception var7) {
            this.showError(var7, "Settings");
            return;
         }

         this.launch.setEnabled(false);
         LauncherTheme.busy(this.launch, true);
         this.launch.setText("Starting...");
         this.status.setText("Preparing Rise...");
         Thread var6 = new Thread(() -> {
            try {
               RiseLocalLauncher.RunningGame var6x = startClient(this.root, this.dataRoot, var3, var2, var1, var4, var5);
               this.game = var6x.process();
               this.latestLog = var6x.log();
               this.append("Launching " + var1 + " with " + var4 + " MiB. Log: " + this.latestLog.getFileName());
               SwingUtilities.invokeLater(() -> this.status.setText("Starting Rise..."));

               try (BufferedReader var7x = Files.newBufferedReader(this.latestLog, StandardCharsets.UTF_8)) {
                  while (true) {
                     String var8 = var7x.readLine();
                     if (var8 != null) {
                        this.append(var8);
                        if (var8.equals("[Launcher] Client ready.")) {
                           SwingUtilities.invokeLater(() -> {
                              LauncherTheme.busy(this.launch, false);
                              this.launch.setText("Running");
                              this.status.setText("Rise is running");
                           });
                        }
                     } else {
                        if (!this.game.isAlive()) {
                           break;
                        }

                        Thread.sleep(100L);
                     }
                  }
               }

               int var19 = this.game.waitFor();
               this.append("Client exited (" + var19 + ").");
               SwingUtilities.invokeLater(() -> this.status.setText(var19 == 0 ? "Ready to launch" : "Client exited with an error. Open the latest log."));
            } catch (Exception var17) {
               this.append(var17.toString());
               SwingUtilities.invokeLater(() -> {
                  this.status.setText("Launch failed");
                  JOptionPane.showMessageDialog(this.frame, var17.getMessage(), "Unable to launch", 0);
               });
            } finally {
               this.game = null;
               SwingUtilities.invokeLater(() -> {
                  LauncherTheme.busy(this.launch, false);
                  this.launch.setText("Launch Rise");
                  this.launch.setEnabled(true);
               });
            }
         }, "client-launcher");
         var6.setDaemon(true);
         var6.start();
      }
   }

   private static void require(Path var0, String var1) throws IOException {
      if (!Files.isRegularFile(var0)) {
         throw new IOException(var1 + " not found: " + var0);
      }
   }

   private static Path defaultJava(Path var0) {
      Path var1 = var0.resolve("runtime/java/bin/java.exe");
      return Files.isRegularFile(var1) ? var1 : Paths.get(System.getProperty("java.home"), "bin", "java.exe");
   }

   private static Path defaultAssets(Path var0) {
      Path var1 = var0.resolve("runtime/assets");
      String var2 = System.getenv("APPDATA");
      return !Files.isRegularFile(var1.resolve("indexes/1.8.json")) && var2 != null ? Paths.get(var2, ".minecraft", "assets") : var1;
   }

   private static RiseLocalLauncher.RunningGame startClient(Path var0, Path var1, Path var2, String var3, String var4, int var5, boolean var6) throws Exception {
      if (!var4.matches("[A-Za-z0-9_]{1,16}")) {
         throw new IOException("Invalid player name.");
      } else {
         require(Paths.get(var3), "Java executable");
         require(var0.resolve("launcher/offline-patches.jar"), "Local patch");
         require(var0.resolve("artifacts/client-restored.jar"), "Client JAR");
         require(var0.resolve("artifacts/libraries.jar"), "Libraries");
         require(var2.resolve("indexes/1.8.json"), "Minecraft 1.8 assets index");
         Process var7 = new ProcessBuilder(var3, "-version").redirectErrorStream(true).start();
         if (!var7.waitFor(8L, TimeUnit.SECONDS)) {
            var7.destroyForcibly();
            throw new IOException("Java version check timed out.");
         } else {
            String var8 = new String(var7.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            Matcher var9 = Pattern.compile("version \\\"(\\d+)").matcher(var8);
            if (var9.find() && Integer.parseInt(var9.group(1)) >= 21) {
               Path var10 = var0.resolve("runtime/natives");
               Path var11 = var1.resolve("game");
               Path var12 = var1.resolve("logs");
               Files.createDirectories(var11);
               Files.createDirectories(var12);
               require(var10.resolve("lwjgl64.dll"), "LWJGL native library");
               Path var13 = Paths.get(RiseLocalLauncher.class.getProtectionDomain().getCodeSource().getLocation().toURI());
               String var14 = String.join(
                  File.pathSeparator,
                  var0.resolve("launcher/offline-patches.jar").toString(),
                  var0.resolve("artifacts/client-restored.jar").toString(),
                  var13.toString(),
                  var0.resolve("artifacts/libraries.jar").toString()
               );
               ArrayList var15 = new ArrayList<>(
                  Arrays.asList(
                     var3,
                     "-Xmx" + var5 + "M",
                     "--enable-native-access=ALL-UNNAMED",
                     "-Drise.offline.username=" + var4,
                     "-Drise.rawMouse=" + var6,
                     "-Djava.library.path=" + var10,
                     "-cp",
                     var14,
                     "OfflineBootstrap",
                     "--gameDir",
                     var11.toString(),
                     "--assetsDir",
                     var2.toString(),
                     "--assetIndex",
                     "1.8",
                     "--width",
                     "1100",
                     "--height",
                     "700"
                  )
               );
               Path var16 = var12.resolve("client-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS")) + ".log");
               ProcessBuilder var17 = new ProcessBuilder(var15).directory(var11.toFile()).redirectErrorStream(true).redirectOutput(var16.toFile());
               String var18 = var17.environment().getOrDefault("PATH", "");
               var17.environment().put("PATH", var10 + File.pathSeparator + Paths.get(var3).getParent() + File.pathSeparator + var18);
               Process var19 = var17.start();
               return new RiseLocalLauncher.RunningGame(var19, var16);
            } else {
               throw new IOException("Rise requires Java 21 or newer.\n" + var8);
            }
         }
      }
   }

   private static void theme() throws Exception {
      LauncherTheme.install();
   }

   public static void main(String[] var0) throws Exception {
      Path var1 = Paths.get(RiseLocalLauncher.class.getProtectionDomain().getCodeSource().getLocation().toURI());
      Path var2 = Files.isDirectory(var1) ? var1 : var1.getParent();

      while (var2 != null && !Files.isRegularFile(var2.resolve("artifacts/client-restored.jar"))) {
         var2 = var2.getParent();
      }

      if (var2 == null) {
         throw new IOException("Place the launcher in the Rise project folder.");
      } else if (Arrays.asList(var0).contains("--launch-only")) {
         Path var5 = Paths.get(System.getProperty("rise.launcher.data", var2.resolve("runtime").toString()));
         RiseLocalLauncher.RunningGame var4 = startClient(
            var2,
            var5,
            defaultAssets(var2),
            defaultJava(var2).toString(),
            System.getProperty("rise.offline.username", "User"),
            2048,
            Boolean.parseBoolean(System.getProperty("rise.rawMouse", "true"))
         );
         System.out.println("Client PID " + var4.process().pid() + "; log " + var4.log());
      } else {
         Path var3 = var2;
         theme();
         SwingUtilities.invokeLater(() -> {
            try {
               (new RiseLocalLauncher(var3)).frame.setVisible(true);
            } catch (Exception var2x) {
               JOptionPane.showMessageDialog(null, var2x.toString());
            }
         });
      }
   }

   private static record RunningGame(Process process, Path log) {
   }
}
