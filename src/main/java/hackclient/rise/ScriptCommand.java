package hackclient.rise;

import com.alan.clients.script.Script;
import com.alan.clients.script.ScriptManager;
import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class ScriptCommand extends Command {
   public ScriptCommand() {
      super("command.script.description", "script", "scripts", "js");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length < 2) {
         this.error("Valid actions are load, reload, unload, disablesecurity, folder and enablesecurity");
      } else {
         String var2 = var1[1].toLowerCase(Locale.getDefault());
         ScriptManager var3 = a.a.l();
         Script var4;
         if (var1.length > 3) {
            var4 = var3.getScript(var1[2]);
            if (var4 == null) {
               ChatUtil.b("command.script.notfound", var1[2]);
               return;
            }
         } else {
            var4 = null;
         }

         try {
            label109: {
               label108: {
                  label122: {
                     label125: {
                        label104: {
                           label103: {
                              label102: {
                                 byte var6 = -1;
                                 label101:
                                 switch (var2.hashCode()) {
                                    case -1829555672:
                                       if (var2.equals("disablesecurity")) {
                                          var6 = 3;
                                          break label109;
                                       }
                                       break label125;
                                    case -1268966290:
                                       if (!var2.equals("folder")) {
                                          break label125;
                                       }

                                       var6 = 7;
                                    default:
                                       switch (var6) {
                                          case 0:
                                             break label101;
                                          case 1:
                                             break label103;
                                          case 2:
                                             break label102;
                                          case 3:
                                             break label109;
                                          case 4:
                                             break label108;
                                          case 5:
                                          case 6:
                                             break label122;
                                          case 7:
                                             try {
                                                Desktop var7 = Desktop.getDesktop();
                                                File var8 = new File(String.valueOf(ScriptManager.SCRIPT_DIRECTORY));
                                                var7.open(var8);
                                                ChatUtil.b("command.script.folder");
                                             } catch (IOException | IllegalArgumentException var9) {
                                                ChatUtil.b("command.script.notfoundfolder");
                                             }

                                             return;
                                          default:
                                             break label125;
                                       }
                                    case -934641255:
                                       if (!var2.equals("reload")) {
                                          break label125;
                                       }

                                       boolean var16 = true;
                                       break label103;
                                    case -840442113:
                                       if (!var2.equals("unload")) {
                                          break label125;
                                       }

                                       var6 = 2;
                                       break label102;
                                    case 3327206:
                                       if (!var2.equals("load")) {
                                          break label125;
                                       }

                                       boolean var14 = false;
                                       break;
                                    case 1228368323:
                                       if (var2.equals("enablesecurity")) {
                                          var6 = 4;
                                          break label108;
                                       }
                                       break label125;
                                    case 1427818632:
                                       if (var2.equals("download")) {
                                          var6 = 5;
                                          break label122;
                                       }
                                       break label125;
                                    case 1957569947:
                                       if (var2.equals("install")) {
                                          var6 = 6;
                                          break label122;
                                       }
                                       break label125;
                                 }

                                 if (var4 == null) {
                                    var3.loadScripts();
                                 } else {
                                    var4.load();
                                 }
                                 break label104;
                              }

                              if (var4 == null) {
                                 var3.unloadScripts();
                              } else {
                                 var4.unload();
                              }
                              break label104;
                           }

                           a.a.l().reloadScripts();
                           a.a.v().aBe = new ConcurrentLinkedQueue<>();
                        }

                        ChatUtil.b("Successfully " + var2 + "ed " + (var4 == null ? "all scripts" : "\"" + var4.getName() + "\"") + ".");
                        return;
                     }

                     ChatUtil.b("command.script.unknownaction", "Valid actions are load, reload, unload, disablesecurity and enablesecurity");
                     return;
                  }

                  new Thread(() -> {
                     try {
                        HttpURLConnection var1x = (HttpURLConnection)new URL("http://165.22.2.247/getscript?id=" + var1[2]).openConnection();
                        var1x.addRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0");
                        var1x.addRequestProperty("rise", ">astolfo");
                        BufferedReader var2x = new BufferedReader(new InputStreamReader(var1x.getInputStream()));
                        ArrayList var4x = new ArrayList();

                        String var3x;
                        while ((var3x = var2x.readLine()) != null) {
                           var4x.add(var3x);
                        }

                        agg var5 = new agg(new File(ScriptManager.SCRIPT_DIRECTORY + File.separator + var1[2] + ".js"), agc.aKO, var1[2]);
                        var5.a(ScriptManager.SCRIPT_DIRECTORY + File.separator + var1[2] + ".js", var4x);
                        ChatUtil.b("Installed the Script!");
                        ChatUtil.b("Use .script reload, to reload scripts");
                     } catch (Throwable var6x) {
                        var6x.printStackTrace();
                     }
                  }).start();
                  return;
               }

               var3.setSecurityMeasures(true);
               ChatUtil.b("command.script.enablesecurity");
               return;
            }

            var3.setSecurityMeasures(false);
            ChatUtil.b("command.script.disablesecurity");
         } catch (Exception var10) {
            var10.printStackTrace();
            ChatUtil.b("Failed to " + var2 + " a script. Stacktrace printed.");
         }
      }
   }
}
