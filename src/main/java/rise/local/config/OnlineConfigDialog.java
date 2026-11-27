package rise.local.config;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SwingWorker;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import rise.local.ui.LauncherTheme;
import rise.local.ui.Motion;
import rise.local.ui.MotionLabel;
import rise.local.ui.MotionPanel;

public final class OnlineConfigDialog extends JDialog {
   private volatile OnlineConfigRepository repository;
   private final Path cache;
   private final Path exports;
   private final DefaultTableModel model = new DefaultTableModel(new String[]{"Config", "Server", "Updated"}, 0) {
      @Override
      public boolean isCellEditable(int var1, int var2) {
         return false;
      }
   };
   private final JTable table = new JTable(this.model);
   private final TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(this.model);
   private final JLabel status = new MotionLabel("Loading configs...");
   private final JButton update = LauncherTheme.button("Update", false);
   private final JButton save = LauncherTheme.button("Download selected", true);
   private final MotionPanel results;
   private final Motion.Tween selection = new Motion.Tween(1.0, var1x -> this.table.repaint());
   private final List<OnlineConfigRepository.Entry> rows = new ArrayList<>();

   public OnlineConfigDialog(JFrame var1, Path var2) throws Exception {
      super(var1, "Configs", false);
      this.exports = var2.resolve("Rise/configs");
      this.cache = var2.resolve("Rise/online-configs");
      this.setSize(740, 490);
      this.setMinimumSize(new Dimension(640, 400));
      this.setLocationRelativeTo(var1);
      JPanel var3 = new JPanel(new BorderLayout(12, 16));
      var3.setBorder(new EmptyBorder(20, 22, 18, 22));
      MotionPanel.install(this, var3);
      JPanel var4 = new JPanel(new BorderLayout(12, 8));
      var4.add(LauncherTheme.label("Search", 13, LauncherTheme.MUTED), "West");
      final JTextField var5 = new JTextField();
      LauncherTheme.field(var5);
      var5.setToolTipText("Search by config name or server");
      var4.add(var5, "Center");
      var3.add(var4, "North");
      this.table.setRowSorter(this.sorter);
      this.table.setRowHeight(29);
      this.table.setSelectionMode(0);
      this.table.getTableHeader().setReorderingAllowed(false);
      this.table
         .setDefaultRenderer(
            Object.class,
            new DefaultTableCellRenderer() {
               @Override
               public Component getTableCellRendererComponent(JTable var1, Object var2, boolean var3, boolean var4, int var5, int var6) {
                  Component var7 = super.getTableCellRendererComponent(var1, var2, var3, false, var5, var6);
                  var7.setBackground(
                     var3 ? LauncherTheme.mix(LauncherTheme.SURFACE, new Color(44, 68, 94), OnlineConfigDialog.this.selection.value()) : LauncherTheme.SURFACE
                  );
                  return var7;
               }
            }
         );
      this.table.getSelectionModel().addListSelectionListener(var1x -> {
         if (!var1x.getValueIsAdjusting()) {
            this.selection.snap(0.0);
            this.selection.to(1.0, 140);
         }
      });
      this.results = new MotionPanel(LauncherTheme.scroll(this.table), 0);
      var3.add(this.results, "Center");
      var5.getDocument().addDocumentListener(new DocumentListener() {
         @Override
         public void insertUpdate(DocumentEvent var1) {
            this.filter();
         }

         @Override
         public void removeUpdate(DocumentEvent var1) {
            this.filter();
         }

         @Override
         public void changedUpdate(DocumentEvent var1) {
            this.filter();
         }

         private void filter() {
            String var1 = var5.getText().trim();
            OnlineConfigDialog.this.sorter.setRowFilter(var1.isEmpty() ? null : RowFilter.regexFilter("(?i)" + Pattern.quote(var1)));
            OnlineConfigDialog.this.results.refresh();
         }
      });
      JPanel var6 = new JPanel(new BorderLayout(8, 10));
      JPanel var7 = new JPanel(new FlowLayout(0, 8, 0));
      var7.add(this.update);
      this.save.addActionListener(var1x -> this.download());
      var7.add(this.save);
      this.save.setEnabled(false);
      this.update.setPreferredSize(new Dimension(94, 40));
      JButton var8 = LauncherTheme.button("Config folder", false);
      var8.addActionListener(var1x -> {
         try {
            Files.createDirectories(this.exports);
            Desktop.getDesktop().open(this.exports.toFile());
         } catch (Exception var3x) {
            this.status.setText(var3x.getMessage());
         }
      });
      var7.add(var8);
      var6.add(var7, "North");
      var6.add(this.status, "South");
      var3.add(var6, "South");
      this.update.addActionListener(var1x -> this.refresh());
      this.refresh();
   }

   private void showCatalog() {
      if (this.repository != null) {
         String var1 = this.table.getSelectedRow() < 0 ? null : this.rows.get(this.table.convertRowIndexToModel(this.table.getSelectedRow())).file();
         this.rows.clear();
         this.model.setRowCount(0);
         OnlineConfigRepository.Catalog var2 = this.repository.catalog();
         if (var2 != null) {
            this.rows.addAll(var2.entries());
            this.rows.sort(Comparator.comparing(OnlineConfigRepository.Entry::name, String.CASE_INSENSITIVE_ORDER));

            for (OnlineConfigRepository.Entry var4 : this.rows) {
               this.model.addRow(new Object[]{var4.name(), var4.ip(), var4.updated()});
            }

            if (var1 != null) {
               for (int var5 = 0; var5 < this.rows.size(); var5++) {
                  if (this.rows.get(var5).file().equals(var1)) {
                     int var6 = this.table.convertRowIndexToView(var5);
                     if (var6 >= 0) {
                        this.table.setRowSelectionInterval(var6, var6);
                     }
                  }
               }
            }

            this.save.setEnabled(true);
            this.results.refresh();
            this.status.setText(this.rows.size() + " configs");
            this.status.setForeground(LauncherTheme.MUTED);
         }
      }
   }

   private void refresh() {
      this.update.setEnabled(false);
      LauncherTheme.busy(this.update, true);
      this.status.setText(this.repository == null ? "Loading configs..." : "Checking for updates...");
      (new SwingWorker<Void, OnlineConfigRepository.Catalog>() {
            protected Void doInBackground() throws Exception {
               if (OnlineConfigDialog.this.repository == null) {
                  OnlineConfigDialog.this.repository = new OnlineConfigRepository(OnlineConfigDialog.this.cache);
               }

               if (OnlineConfigDialog.this.repository.catalog() != null) {
                  this.publish(new OnlineConfigRepository.Catalog[]{OnlineConfigDialog.this.repository.catalog()});
               }

               OnlineConfigDialog.this.repository.refresh();
               OnlineConfigDialog.this.repository.exportAll(OnlineConfigDialog.this.exports);
               return null;
            }

            @Override
            protected void process(List<OnlineConfigRepository.Catalog> var1) {
               if (OnlineConfigDialog.this.isDisplayable()) {
                  OnlineConfigDialog.this.showCatalog();
               }
            }

            @Override
            protected void done() {
               OnlineConfigDialog.this.update.setEnabled(true);
               LauncherTheme.busy(OnlineConfigDialog.this.update, false);
               if (OnlineConfigDialog.this.isDisplayable()) {
                  try {
                     this.get();
                     OnlineConfigDialog.this.showCatalog();
                  } catch (Exception var2) {
                     OnlineConfigDialog.this.showCatalog();
                     OnlineConfigDialog.this.status
                        .setText(
                           OnlineConfigDialog.this.repository != null && OnlineConfigDialog.this.repository.catalog() != null
                              ? "Using saved configs"
                              : "Unable to load configs"
                        );
                     OnlineConfigDialog.this.status.setToolTipText(var2.getCause() == null ? var2.getMessage() : var2.getCause().getMessage());
                  }
               }
            }
         })
         .execute();
   }

   private void download() {
      int var1 = this.table.getSelectedRow();
      if (var1 < 0) {
         this.status.setText("Select a config first.");
      } else {
         final OnlineConfigRepository.Entry var2 = this.rows.get(this.table.convertRowIndexToModel(var1));
         this.save.setEnabled(false);
         LauncherTheme.busy(this.save, true);
         this.status.setText("Saving " + var2.name() + "...");
         (new SwingWorker<Path, Void>() {
            protected Path doInBackground() throws Exception {
               return OnlineConfigDialog.this.repository.export(var2.name(), OnlineConfigDialog.this.exports);
            }

            @Override
            protected void done() {
               OnlineConfigDialog.this.save.setEnabled(true);
               LauncherTheme.busy(OnlineConfigDialog.this.save, false);
               if (OnlineConfigDialog.this.isDisplayable()) {
                  try {
                     OnlineConfigDialog.this.status.setText("Saved " + this.get().getFileName());
                  } catch (Exception var2x) {
                     OnlineConfigDialog.this.status.setText("Download failed");
                     OnlineConfigDialog.this.status.setToolTipText(var2x.getMessage());
                  }
               }
            }
         }).execute();
      }
   }
}
