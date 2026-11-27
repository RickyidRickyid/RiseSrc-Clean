package rip.vantage.network.handler;

import hackclient.rise.aef;
import hackclient.rise.ahn;
import hackclient.rise.aho;
import hackclient.rise.akm;
import hackclient.rise.aks;
import hackclient.rise.akt;
import hackclient.rise.aku;
import hackclient.rise.akv;
import hackclient.rise.akx;
import hackclient.rise.akz;
import hackclient.rise.ala;
import hackclient.rise.alb;
import hackclient.rise.alc;
import hackclient.rise.ald;
import hackclient.rise.gj;
import hackclient.rise.xf;
import java.awt.Color;
import java.util.HashMap;
import java.util.regex.Pattern;
import rip.vantage.commons.packet.impl.server.community.d;
import rip.vantage.commons.packet.impl.server.monitoring.h;
import rip.vantage.commons.packet.impl.server.protection.e;
import rip.vantage.commons.packet.impl.server.protection.f;
import rip.vantage.commons.packet.impl.server.protection.g;
import rip.vantage.commons.util.time.a;
import rise.local.config.ConfigRuntime;

public final class b implements rip.vantage.commons.handler.api.c {
   private final a eVC = new a();

   public void a(rip.vantage.commons.packet.impl.server.protection.b var1) {
   }

   public void a(f var1) {
      ConfigRuntime.MAIN_THREAD
         .execute(
            () -> {
               HashMap var1x = new HashMap();

               for (gj var3 : hackclient.rise.a.a.g().eh()) {
                  var3.setEnabled(false);
                  String var4 = var3.getModuleInfo().aliases()[0];
                  var1x.put(var4, var3);

                  for (ahn var8 : ahn.values()) {
                     String var9 = aho.a(var4, var8);
                     if (var9 != null && !var9.isEmpty() && !var9.equals(var4)) {
                        var1x.putIfAbsent(var9, var3);
                     }
                  }

                  String[] var27 = ConfigRuntime.moduleAliases(var3);
                  if (var27 != null) {
                     for (String var42 : var27) {
                        if (var42 != null && !var42.isEmpty()) {
                           var1x.putIfAbsent(var42, var3);
                        }
                     }
                  }

                  for (akt var35 : var3.getAllValues()) {
                     var35.m(var35.xu());
                  }
               }

               boolean var22 = false;

               for (String var32 : ConfigRuntime.splitConfig(var1.aKx(), "\n")) {
                  if (!var22) {
                     String[] var37 = ConfigRuntime.splitConfig(var32, "th_");
                     if (var37.length > 1) {
                        ConfigRuntime.onMainThread(() -> hackclient.rise.a.a.k().a(aef.valueOf(var37[1])));
                     }

                     var22 = true;
                  } else {
                     String var36 = ConfigRuntime.splitConfig(var32, "_")[0].trim();
                     if (var1x.containsKey(var36)) {
                        gj var40 = (gj)var1x.get(var36);
                        String var43 = ConfigRuntime.splitConfig(ConfigRuntime.splitConfig(var32, "_")[1], "_")[0];
                        String var12;
                        int var13;
                        switch (var43) {
                           case "e1":
                           case "kc":
                              continue;
                           default:
                              var12 = ConfigRuntime.splitConfig(ConfigRuntime.splitConfig(var32, "_" + Pattern.quote(var43) + "_")[1], "_")[0];
                              var13 = 0;
                        }

                        for (akt var15 : var40.getAllValues()) {
                           var13++;
                           String var16 = var15.getName()
                              + " in "
                              + (
                                 var15.xs() != null
                                    ? (
                                       var15.xs() instanceof gj
                                          ? ((gj)var15.xs()).getModuleInfo().aliases()[0] + " Module"
                                          : ((aks)var15.xs()).getName() + " Mode"
                                    )
                                    : "Unknown"
                              );
                           if (ConfigRuntime.containsDelimiter(var43, "*")) {
                              var16 = var15.getName() + "*" + var13;
                           }

                           if (var16.equalsIgnoreCase(var43)) {
                              if (var15 instanceof alb var52) {
                                 var52.cs(ConfigRuntime.splitConfig(var32, "_" + Pattern.quote(var12) + "_")[1]);
                              } else if (var15 instanceof aku var51) {
                                 var51.c(Boolean.parseBoolean(ConfigRuntime.splitConfig(var32, "_" + Pattern.quote(var12) + "_")[1]));
                              } else if (var15 instanceof ald var50) {
                                 if (ConfigRuntime.containsDelimiter(var32, "_" + Pattern.quote(var12) + "_")) {
                                    var50.n(ConfigRuntime.splitConfig(var32, "_" + Pattern.quote(var12) + "_")[1].replaceAll("<percentsign>", "%"));
                                 }
                              } else if (var15 instanceof alc var49) {
                                 var49.n(Double.parseDouble(ConfigRuntime.splitConfig(var32, "_" + Pattern.quote(var12) + "_")[1]));
                              } else if (var15 instanceof akv var48) {
                                 double var55 = Double.parseDouble(ConfigRuntime.splitConfig(var32, "_" + Pattern.quote(var12) + "_")[1]);
                                 switch (var12) {
                                    case "first":
                                       var48.n(var55);
                                       break;
                                    case "second":
                                       var48.a(var55);
                                 }
                              } else if (var15 instanceof akx var47) {
                                 Color var54 = (Color)var47.xq();
                                 int var56 = Integer.parseInt(ConfigRuntime.splitConfig(var32, "_" + Pattern.quote(var12) + "_")[1]);
                                 switch (var12) {
                                    case "red":
                                       var47.n(new Color(var56, var54.getGreen(), var54.getBlue(), var54.getAlpha()));
                                       break;
                                    case "green":
                                       var47.n(new Color(var54.getRed(), var56, var54.getBlue(), var54.getAlpha()));
                                       break;
                                    case "blue":
                                       var47.n(new Color(var54.getRed(), var54.getGreen(), var56, var54.getAlpha()));
                                       break;
                                    case "alpha":
                                       var47.n(new Color(var54.getRed(), var54.getGreen(), var54.getBlue(), var56));
                                 }
                              } else if (var15 instanceof akz var46) {
                                 double var53 = Double.parseDouble(ConfigRuntime.splitConfig(var32, "_" + Pattern.quote(var12) + "_")[1]);
                                 switch (var12) {
                                    case "positionX":
                                       var46.i(new akm(var53, var46.atb.y));
                                       var46.j(new akm(var53, var46.aws.y));
                                       break;
                                    case "positionY":
                                       var46.i(new akm(var46.atb.x, var53));
                                       var46.j(new akm(var46.aws.x, var53));
                                       break;
                                    case "scaleX":
                                       var46.o(new akm(var53, var46.aKs.y));
                                       break;
                                    case "scaleY":
                                       var46.o(new akm(var46.aKs.x, var53));
                                 }
                              } else if (var15 instanceof ala var17) {
                                 for (Object var19 : var17.xH()) {
                                    if (var19.toString().equalsIgnoreCase(ConfigRuntime.splitConfig(var32, "_" + Pattern.quote(var12) + "_")[1])) {
                                       var17.m(var19);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               for (String var33 : ConfigRuntime.splitConfig(var1.aKx(), "\n")) {
                  String var38 = ConfigRuntime.splitConfig(var33, "_")[0];
                  if (var1x.containsKey(var38)) {
                     gj var41 = (gj)var1x.get(var38);
                     String var44 = ConfigRuntime.splitConfig(ConfigRuntime.splitConfig(var33, "_")[1], "_")[0];
                     switch (var44) {
                        case "e1":
                           if (!(var41 instanceof xf)) {
                              var41.setEnabled(Boolean.parseBoolean(ConfigRuntime.splitConfig(var33, "_e1_")[1]));
                           }
                           break;
                        case "kc":
                           var41.setKey(Integer.parseInt(ConfigRuntime.splitConfig(var33, "_kc_")[1]));
                     }
                  }
               }
            }
         );
   }

   public void a(e var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.protection.a var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.management.a var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.community.b var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.community.c var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.protection.c var1) {
   }

   public void a(d var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.community.a var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.community.e var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.general.a var1) {
   }

   public void a(g var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.monitoring.a var1) {
   }

   public void a(h var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.monitoring.b var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.monitoring.d var1) {
   }

   public void b(rip.vantage.commons.packet.impl.server.monitoring.e var1) {
   }

   public void b(rip.vantage.commons.packet.impl.server.monitoring.f var1) {
   }

   public void b(rip.vantage.commons.packet.impl.server.monitoring.c var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.monitoring.g var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.protection.h var1) {
   }

   public void a(rip.vantage.commons.packet.impl.server.protection.d var1) {
   }
}
