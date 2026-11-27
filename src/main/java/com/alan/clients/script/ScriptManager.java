package com.alan.clients.script;

import com.alan.clients.script.util.ScriptClassFilter;
import hackclient.rise.ChatUtil;
import hackclient.rise.EventLink;
import hackclient.rise.a;
import hackclient.rise.aeh;
import hackclient.rise.agb;
import hackclient.rise.cg;
import hackclient.rise.dk;
import hackclient.rise.fh;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.script.Bindings;
import javax.script.ScriptEngine;
import javax.script.ScriptException;
import lombok.Generated;
import org.apache.commons.io.FileUtils;
import org.openjdk.nashorn.api.scripting.ClassFilter;
import org.openjdk.nashorn.api.scripting.NashornScriptEngineFactory;

public final class ScriptManager implements aeh {
   public static final File SCRIPT_DIRECTORY = new File(agb.aKM, "scripts");
   private static final FilenameFilter SCRIPT_FILE_FILTER = (var0, var1) -> var1.toLowerCase(Locale.ENGLISH).endsWith(".js");
   private static final ClassFilter SCRIPT_CLASS_FILTER = new ScriptClassFilter();
   private NashornScriptEngineFactory engineFactory;
   private Bindings globalBindings;
   private boolean securityMeasures = true;
   private final List<Script> scripts = new ArrayList<>();
   @EventLink
   public final dk<fh> onWorldChange = var1 -> this.loadBindings();

   public void init() {
      this.unloadScripts();
      this.engineFactory = new NashornScriptEngineFactory();
      this.loadBindings();

      try {
         this.loadScripts();
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      a.a.e().b(this);
   }

   public Script getScript(String var1) {
      return this.scripts.stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findAny().orElse(null);
   }

   public void loadScripts() {
      this.loadScriptFiles();
      this.scripts.removeIf(var0 -> {
         try {
            var0.load();
            return false;
         } catch (Exception var2) {
            var2.printStackTrace();
            ChatUtil.d("");
            ChatUtil.b("Syntax error!");
            ChatUtil.d("");
            ChatUtil.b(var2.getMessage());
            ChatUtil.d("");
            return true;
         }
      });
   }

   public void loadBindings() {
      this.globalBindings = new ScriptManager$1(this);
   }

   public void reloadScripts() {
      System.out.println("Reloaded Scripts");
      this.unloadScripts();

      try {
         this.loadScriptFiles();
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      this.scripts.removeIf(var0 -> {
         try {
            var0.reload();
            return false;
         } catch (Exception var2x) {
            var2x.printStackTrace();
            ChatUtil.d("");
            ChatUtil.b("Syntax error!");
            ChatUtil.d("");
            ChatUtil.b(var2x.getMessage());
            ChatUtil.d("");
            return true;
         }
      });
   }

   public void unloadScripts() {
      this.scripts.forEach(var0 -> {
         try {
            var0.unload();
         } catch (Exception var2) {
            var2.printStackTrace();
            cg.e("Script \"" + var0.getName() + "\" unloaded incorrectly", "More details have been printed in a stacktrace.");
         }
      });
      this.scripts.clear();
   }

   public void setSecurityMeasures(boolean var1) {
      this.securityMeasures = var1;
      this.init();
   }

   private void loadScriptFiles() {
      try {
      if (!SCRIPT_DIRECTORY.exists()) {
         SCRIPT_DIRECTORY.mkdirs();
      }

      for (File var4 : Objects.requireNonNull(SCRIPT_DIRECTORY.listFiles(SCRIPT_FILE_FILTER))) {
         if (var4.canRead()) {
            String var5 = this.getName(var4);
            boolean var6 = this.scripts.stream().anyMatch(var1 -> var1.getName().equals(var5));
            if (!var6) {
               Script var7 = this.parseScript(FileUtils.readFileToString(var4, (Charset)null), var4);
               this.scripts.add(var7);
            }
         }
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public ScriptEngine createEngine() {
      ScriptEngine var1 = this.isSecurityMeasures() ? this.engineFactory.getScriptEngine(SCRIPT_CLASS_FILTER) : this.engineFactory.getScriptEngine();
      var1.setBindings(this.globalBindings, 200);
      return var1;
   }

   public Script parseScript(String var1, File var2) {
      String var3 = "Unknown author";
      String var4 = "Unknown version";
      String var5 = "No description provided";
      boolean var6 = false;

      for (String var10 : var1.split("\n")) {
         var10 = var10.trim();
         if (var10.startsWith("//@")) {
            String var13;
            label49: {
               label48: {
                  String var11 = var10.substring(3).trim();
                  String var12 = var11.toLowerCase(Locale.ENGLISH).split(" ")[0];
                  var13 = var11.substring(var12.length()).trim();
                  byte var15 = -1;
                  switch (var12.hashCode()) {
                     case -1724546052:
                        if (!var12.equals("description")) {
                           continue;
                        }

                        var15 = 2;
                        break;
                     case -1406328437:
                        if (!var12.equals("author")) {
                           continue;
                        }

                        boolean var18 = false;
                        break label49;
                     case 351608024:
                        if (!var12.equals("version")) {
                           continue;
                        }

                        boolean var17 = true;
                        break label48;
                     case 2043491329:
                        if (!var12.equals("nosecurity")) {
                           continue;
                        }

                        var15 = 3;
                     default:
                        switch (var15) {
                           case 0:
                              break label49;
                           case 1:
                              break label48;
                           case 2:
                              break;
                           case 3:
                              var6 = true;
                           default:
                              continue;
                        }
                  }

                  var5 = var13;
                  continue;
               }

               var4 = var13;
               continue;
            }

            var3 = var13;
         }
      }

      if (var6 && this.securityMeasures) {
         throw new IllegalStateException("Script requires no security measures!");
      } else {
         return new Script(this.getName(var2), var3, var4, var5, var1, var2);
      }
   }

   private String getName(File var1) {
      return var1.getName().replace(".js", "");
   }

   @Generated
   public NashornScriptEngineFactory getEngineFactory() {
      return this.engineFactory;
   }

   @Generated
   public Bindings getGlobalBindings() {
      return this.globalBindings;
   }

   @Generated
   public boolean isSecurityMeasures() {
      return this.securityMeasures;
   }

   @Generated
   public List<Script> getScripts() {
      return this.scripts;
   }

   @Generated
   public dk<fh> getOnWorldChange() {
      return this.onWorldChange;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
