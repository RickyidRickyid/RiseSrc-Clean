package hackclient.rise;

import net.minecraft.util.s;
import org.lwjgl.input.Keyboard;

public final class BindCommand extends Command {
   public BindCommand() {
      super("command.bind.description", "bind", "binds", "keybind", "b");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 3) {
         p var2 = a.a.t().a(var1[1]);
         if (var2 == null) {
            ChatUtil.b("command.bind.invalidmodule");
            return;
         }

         int var3 = d(var1[2]);
         var2.setKey(var3);
         ChatUtil.b("Bound " + var2.getName() + " to " + b(var3) + ".");
         ChatUtil.b("Remember you can bind configs by doing .bind configname key");
      } else if (var1.length == 2 && var1[1].equalsIgnoreCase("list")) {
         ChatUtil.b("Displaying all active binds");
         a.a
            .t()
            .aP()
            .forEach(
               var1x -> {
                  if (var1x.getKey() != 0) {
                     String var2x = this.sj().sr().toString();
                     s var3x = new s(var2x + "> " + var1x.getAliases()[0] + "§f " + b(var1x.getKey()));
                     s var4 = new s("Click to remove " + var1x.getAliases()[0] + " bind");
                     var3x.asb()
                        .a(new net.minecraft.event.a(net.minecraft.event.b.cOa, ".bind " + var1x.getName().replace(" ", "") + " none"))
                        .a(new net.minecraft.event.c(net.minecraft.event.d.cOk, var4));
                     aHu.bki.a(var3x);
                  }
               }
            );
      } else {
         this.error(".bind <list/module/config> (KEY)");
      }
   }

   public static int d(String var0) {
      if (var0 == null) {
         return 0;
      } else {
         String var1 = var0.trim().toUpperCase();
         if (var1.isEmpty()) {
            return 0;
         } else {
            byte var3 = -1;
            label94:
            switch (var1.hashCode()) {
               case -2014950324:
                  if (var1.equals("MOUSE1")) {
                     var3 = 4;
                     return -100;
                  }
                  break;
               case -2014950323:
                  if (var1.equals("MOUSE2")) {
                     var3 = 8;
                     return -99;
                  }
                  break;
               case -2014950322:
                  if (var1.equals("MOUSE3")) {
                     var3 = 12;
                     return -98;
                  }
                  break;
               case -1717291789:
                  if (var1.equals("MIDDLECLICK")) {
                     var3 = 10;
                     return -98;
                  }
                  break;
               case -1707955184:
                  if (var1.equals("MIDDLEMOUSE")) {
                     var3 = 11;
                     return -98;
                  }
                  break;
               case -899096340:
                  if (var1.equals("RIGHTCLICK")) {
                     var3 = 6;
                     return -99;
                  }
                  break;
               case -889759735:
                  if (var1.equals("RIGHTMOUSE")) {
                     var3 = 7;
                     return -99;
                  }
                  break;
               case 76092:
                  if (var1.equals("MB1")) {
                     var3 = 5;
                     return -100;
                  }
                  break;
               case 76093:
                  if (var1.equals("MB2")) {
                     var3 = 9;
                     return -99;
                  }
                  break;
               case 76094:
                  if (!var1.equals("MB3")) {
                     break;
                  }

                  var3 = 13;
               default:
                  switch (var3) {
                     case 0:
                     case 1:
                        return 0;
                     case 2:
                     case 3:
                     case 4:
                     case 5:
                        return -100;
                     case 6:
                     case 7:
                     case 8:
                     case 9:
                        return -99;
                     case 10:
                     case 11:
                     case 12:
                     case 13:
                        return -98;
                     default:
                        break label94;
                  }
               case 2402104:
                  if (var1.equals("NONE")) {
                     boolean var10 = false;
                     return 0;
                  }
                  break;
               case 237052353:
                  if (var1.equals("LEFTCLICK")) {
                     var3 = 2;
                     return -100;
                  }
                  break;
               case 246388958:
                  if (var1.equals("LEFTMOUSE")) {
                     var3 = 3;
                     return -100;
                  }
                  break;
               case 424865381:
                  if (var1.equals("UNBOUND")) {
                     boolean var7 = true;
                     return 0;
                  }
            }

            if (var1.startsWith("MOUSE") || var1.startsWith("MB")) {
               String var4 = var1.startsWith("MOUSE") ? var1.substring(5) : var1.substring(2);

               try {
                  int var5 = Integer.parseInt(var4);
                  if (var5 >= 1) {
                     return var5 - 101;
                  }
               } catch (NumberFormatException var6) {
               }
            }

            return Keyboard.getKeyIndex(var1);
         }
      }
   }

   public static String b(int var0) {
      switch (var0) {
         case -100:
            return "Left Click";
         case -99:
            return "Right Click";
         case -98:
            return "Middle Click";
         default:
            String var1 = net.minecraft.client.settings.a.dY(var0);
            return var1 != null && !var1.trim().isEmpty() ? var1 : "NONE";
      }
   }

   public static String c(int var0) {
      if (var0 == 0) {
         return "NONE";
      } else if (var0 < 0) {
         return "MOUSE" + (var0 + 101);
      } else {
         String var1 = Keyboard.getKeyName(var0);
         return var1 != null && !var1.trim().isEmpty() ? var1.toUpperCase() : "NONE";
      }
   }
}
