package hackclient.rise;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import net.minecraft.util.s;

public final class ConfigCommand extends Command {
   public ConfigCommand() {
      super("command.config.description", "config", "configs", "cfg", "settings", "c");
   }

   @Override
   public void execute(String[] var1) {
      agh var2 = this.sx().p();
      String var3 = var1[1].toLowerCase();
      switch (var1.length) {
         case 2:
            label51: {
               byte var12 = -1;
               label50:
               switch (var3.hashCode()) {
                  case -1268966290:
                     if (!var3.equals("folder")) {
                        break;
                     }

                     var12 = 1;
                  default:
                     switch (var12) {
                        case 0:
                           break label51;
                        case 1:
                           try {
                              Desktop var14 = Desktop.getDesktop();
                              File var8 = new File(String.valueOf(agh.aKZ));
                              var14.open(var8);
                              ChatUtil.b("command.config.folder");
                           } catch (IOException | IllegalArgumentException var9) {
                              ChatUtil.b("command.config.notfound");
                           }

                           return;
                        default:
                           break label50;
                     }
                  case 3322014:
                     if (var3.equals("list")) {
                        boolean var13 = false;
                        break label51;
                     }
               }

               ChatUtil.b("command.config.actions");
               break;
            }

            ChatUtil.b("command.config.selectload");
            var2.update();
            var2.forEach(var1x -> {
               String var2x = var1x.tt().getName().replace(".json", "");
               String var3x = ".config load " + var2x;
               String var4x = this.sj().sr().toString();
               s var5 = new s(var4x + "> " + var2x);
               s var6x = new s(String.format(aho.cf("command.config.loadhover"), var2x));
               var5.asb().a(new net.minecraft.event.a(net.minecraft.event.b.cOa, var3x)).a(new net.minecraft.event.c(net.minecraft.event.d.cOk, var6x));
               aHu.bki.a(var5);
            });
            break;
         case 3:
            label72: {
               String var4;
               label67: {
                  var4 = var1[2];
                  byte var6 = -1;
                  label66:
                  switch (var3.hashCode()) {
                     case -1352294148:
                        if (!var3.equals("create")) {
                           break label72;
                        }

                        var6 = 2;
                     default:
                        switch (var6) {
                           case 0:
                              break label66;
                           case 1:
                           case 2:
                              break label67;
                           default:
                              break label72;
                        }
                     case 3327206:
                        if (!var3.equals("load")) {
                           break label72;
                        }

                        boolean var11 = false;
                        break;
                     case 3522941:
                        if (!var3.equals("save")) {
                           break label72;
                        }

                        boolean var10 = true;
                        break label67;
                  }

                  var2.update();
                  agg var7 = var2.bL(var4);
                  if (var7 != null) {
                     CompletableFuture.runAsync(() -> {
                        if (var7.tN()) {
                           ChatUtil.b("command.config.loaded", var4);
                           if (!var4.equalsIgnoreCase("latest")) {
                              ChatUtil.b("command.config.accident");
                           }

                           try {
                              aft.ts().bD(var4);
                           } catch (Throwable var2x) {
                           }
                        } else {
                           rip.vantage.network.core.a.aLC().aLL().sendMessage(new rip.vantage.commons.packet.impl.client.community.c(var4).aKl());
                        }
                     });
                  } else {
                     rip.vantage.network.core.a.aLC().aLL().sendMessage(new rip.vantage.commons.packet.impl.client.community.c(var4).aKl());
                  }
                  break;
               }

               if (var4.equalsIgnoreCase("latest")) {
                  ChatUtil.b("command.config.reserved");
                  return;
               }

               CompletableFuture.runAsync(() -> {
                  var2.d(var4, false);
                  ChatUtil.b("command.config.saved");
                  ChatUtil.b("command.config.reminder");
               });
               break;
            }

            ChatUtil.b("command.config.usage");
            break;
         default:
            ChatUtil.b("command.config.actions");
      }
   }
}
