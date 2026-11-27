package hackclient.rise;

public final class ClipCommand extends Command {
   public ClipCommand() {
      super("command.clip.description", "clip", "vclip", "hclip");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length > 1 && !var1[1].isEmpty()) {
         label157: {
            label158: {
               String var2 = var1[0].toLowerCase();
               byte var3 = -1;
               label122:
               switch (var2.hashCode()) {
                  case 3056464:
                     if (!var2.equals("clip")) {
                        break label157;
                     }

                     var3 = 2;
                  default:
                     switch (var3) {
                        case 0:
                           break label122;
                        case 1:
                           break label158;
                        case 2:
                           if (var1.length <= 2 || var1[2].isEmpty()) {
                              this.error();
                              return;
                           }

                           label160: {
                              label161: {
                                 label162: {
                                    label163: {
                                       label164: {
                                          String var4 = var1[1];
                                          byte var5 = -1;
                                          label96:
                                          switch (var4.hashCode()) {
                                             case -838280297:
                                                if (var4.equals("upward")) {
                                                   boolean var29 = false;
                                                   break label160;
                                                }
                                                break;
                                             case -677145915:
                                                if (var4.equals("forward")) {
                                                   var5 = 7;
                                                   break label162;
                                                }
                                                break;
                                             case -216885316:
                                                if (var4.equals("upwards")) {
                                                   boolean var27 = true;
                                                   break label160;
                                                }
                                                break;
                                             case 3739:
                                                if (var4.equals("up")) {
                                                   var5 = 2;
                                                   break label160;
                                                }
                                                break;
                                             case 3015911:
                                                if (var4.equals("back")) {
                                                   var5 = 10;
                                                   break label163;
                                                }
                                                break;
                                             case 3089570:
                                                if (var4.equals("down")) {
                                                   var5 = 5;
                                                   break label161;
                                                }
                                                break;
                                             case 3317767:
                                                if (var4.equals("left")) {
                                                   var5 = 11;
                                                   break label164;
                                                }
                                                break;
                                             case 108511772:
                                                if (!var4.equals("right")) {
                                                   break;
                                                }

                                                var5 = 12;
                                             default:
                                                switch (var5) {
                                                   case 0:
                                                   case 1:
                                                   case 2:
                                                      break label160;
                                                   case 3:
                                                   case 4:
                                                   case 5:
                                                      break label161;
                                                   case 6:
                                                   case 7:
                                                      break label162;
                                                   case 8:
                                                   case 9:
                                                   case 10:
                                                      break label163;
                                                   case 11:
                                                      break label164;
                                                   case 12:
                                                      double var6 = Double.parseDouble(var1[2]);
                                                      double var8 = Math.toRadians((double)(aHu.bki.pn + 90.0F));
                                                      double var10 = Math.sin(var8) * var6;
                                                      double var12 = Math.cos(var8) * var6;
                                                      aHu.bki.setPosition(aHu.bki.gW - var10, aHu.bki.gX, aHu.bki.gY + var12);
                                                      ChatUtil.b("Clipped you right " + var6 + " blocks.");
                                                      return;
                                                   default:
                                                      break label96;
                                                }
                                             case 483313230:
                                                if (var4.equals("forwards")) {
                                                   var5 = 6;
                                                   break label162;
                                                }
                                                break;
                                             case 1322462741:
                                                if (var4.equals("downwards")) {
                                                   var5 = 4;
                                                   break label161;
                                                }
                                                break;
                                             case 1356771568:
                                                if (var4.equals("backwards")) {
                                                   var5 = 8;
                                                   break label163;
                                                }
                                                break;
                                             case 1428133406:
                                                if (var4.equals("downward")) {
                                                   var5 = 3;
                                                   break label161;
                                                }
                                                break;
                                             case 2121976803:
                                                if (var4.equals("backward")) {
                                                   var5 = 9;
                                                   break label163;
                                                }
                                          }

                                          this.error();
                                          return;
                                       }

                                       double var30 = Double.parseDouble(var1[2]);
                                       double var36 = Math.toRadians((double)(aHu.bki.pn - 90.0F));
                                       double var40 = Math.sin(var36) * var30;
                                       double var44 = Math.cos(var36) * var30;
                                       aHu.bki.setPosition(aHu.bki.gW - var40, aHu.bki.gX, aHu.bki.gY + var44);
                                       ChatUtil.b("Clipped you left " + var30 + " blocks.");
                                       return;
                                    }

                                    double var32 = Double.parseDouble(var1[2]);
                                    double var37 = Math.toRadians((double)aHu.bki.pn);
                                    double var41 = Math.sin(var37) * var32;
                                    double var45 = Math.cos(var37) * var32;
                                    aHu.bki.setPosition(aHu.bki.gW + var41, aHu.bki.gX, aHu.bki.gY - var45);
                                    ChatUtil.b("Clipped you back " + var32 + " blocks.");
                                    return;
                                 }

                                 double var33 = Double.parseDouble(var1[2]);
                                 double var38 = Math.toRadians((double)aHu.bki.pn);
                                 double var42 = Math.sin(var38) * var33;
                                 double var46 = Math.cos(var38) * var33;
                                 aHu.bki.setPosition(aHu.bki.gW - var42, aHu.bki.gX, aHu.bki.gY + var46);
                                 ChatUtil.b("Clipped you forward " + var33 + " blocks.");
                                 return;
                              }

                              double var31 = Double.parseDouble(var1[2]);
                              aHu.bki.setPosition(aHu.bki.gW, aHu.bki.gX - var31, aHu.bki.gY);
                              ChatUtil.b("Clipped you down " + var31 + " blocks.");
                              return;
                           }

                           double var34 = Double.parseDouble(var1[2]);
                           aHu.bki.setPosition(aHu.bki.gW, aHu.bki.gX + var34, aHu.bki.gY);
                           ChatUtil.b("Clipped you up " + var34 + " blocks.");
                           return;
                        default:
                           break label157;
                     }
                  case 99102648:
                     if (!var2.equals("hclip")) {
                        break label157;
                     }

                     boolean var15 = true;
                     break label158;
                  case 112031942:
                     if (!var2.equals("vclip")) {
                        break label157;
                     }

                     boolean var14 = false;
               }

               double var17 = Double.parseDouble(var1[1]);
               aHu.bki.setPosition(aHu.bki.gW, aHu.bki.gX + var17, aHu.bki.gY);
               ChatUtil.b("Clipped you " + (var17 > 0.0 ? "up" : "down") + " " + Math.abs(var17) + " blocks.");
               return;
            }

            double var16 = Double.parseDouble(var1[1]);
            double var35 = Math.toRadians((double)aHu.bki.pn);
            double var39 = Math.sin(var35) * var16;
            double var43 = Math.cos(var35) * var16;
            aHu.bki.setPosition(aHu.bki.gW - var39, aHu.bki.gX, aHu.bki.gY + var43);
            ChatUtil.b("Clipped you " + (var16 > 0.0 ? "forward" : "back") + " " + Math.abs(var16) + " blocks.");
            return;
         }

         this.error();
      } else {
         this.error(".clip <up/down/forward/back/left/right> <amount>");
      }
   }
}
