package net.minecraft.command;

import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class h extends a {
   private static final Logger crk = LogManager.getLogger();
   private long crl;
   private int crm;

   @Override
   public String SJ() {
      return "debug";
   }

   @Override
   public int SE() {
      return 3;
   }

   @Override
   public String c(aw var1) {
      return "commands.debug.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 1) {
         throw new bo("commands.debug.usage");
      } else {
         if (var2[0].equals("start")) {
            if (var2.length != 1) {
               throw new bo("commands.debug.usage");
            }

            a(var1, this, "commands.debug.start", new Object[0]);
            MinecraftServer.age().amv();
            this.crl = MinecraftServer.amz();
            this.crm = MinecraftServer.age().amu();
         } else {
            if (!var2[0].equals("stop")) {
               throw new bo("commands.debug.usage");
            }

            if (var2.length != 1) {
               throw new bo("commands.debug.usage");
            }

            if (!MinecraftServer.age().dnR.dlk) {
               throw new n("commands.debug.notStarted");
            }

            long var3 = MinecraftServer.amz();
            int var5 = MinecraftServer.age().amu();
            long var6 = var3 - this.crl;
            int var8 = var5 - this.crm;
            this.a(var6, var8);
            MinecraftServer.age().dnR.dlk = false;
            a(var1, this, "commands.debug.stop", new Object[]{(float)var6 / 1000.0F, var8});
         }
      }
   }

   private void a(long var1, int var3) {
      File var4 = new File(MinecraftServer.age().fB("debug"), "profile-results-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + ".txt");
      var4.getParentFile().mkdirs();

      try {
         FileWriter var5 = new FileWriter(var4);
         var5.write(this.b(var1, var3));
         var5.close();
      } catch (Throwable var6) {
         crk.error("Could not save profiler results to " + var4, var6);
      }
   }

   private String b(long var1, int var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("---- Minecraft Profiler Results ----\n");
      var4.append("// ");
      var4.append(SL());
      var4.append("\n\n");
      var4.append("Time span: ").append(var1).append(" ms\n");
      var4.append("Tick span: ").append(var3).append(" ticks\n");
      var4.append("// This is approximately ")
         .append(String.format("%.2f", (float)var3 / ((float)var1 / 1000.0F)))
         .append(" ticks per second. It should be ")
         .append(20)
         .append(" ticks per second\n\n");
      var4.append("--- BEGIN PROFILE DUMP ---\n\n");
      this.a(0, "root", var4);
      var4.append("--- END PROFILE DUMP ---\n\n");
      return var4.toString();
   }

   private void a(int var1, String var2, StringBuilder var3) {
      List var4 = MinecraftServer.age().dnR.fc(var2);
      if (var4 != null && var4.size() >= 3) {
         for (int var5 = 1; var5 < var4.size(); var5++) {
            net.minecraft.profiler.e var6 = (net.minecraft.profiler.e)var4.get(var5);
            var3.append(String.format("[%02d] ", var1));

            for (int var7 = 0; var7 < var1; var7++) {
               var3.append(" ");
            }

            var3.append(var6.dlB).append(" - ").append(String.format("%.2f", var6.dlz)).append("%/").append(String.format("%.2f", var6.dlA)).append("%\n");
            if (!var6.dlB.equals("unspecified")) {
               try {
                  this.a(var1 + 1, var2 + "." + var6.dlB, var3);
               } catch (Exception var8) {
                  var3.append("[[ EXCEPTION ").append(var8).append(" ]]");
               }
            }
         }
      }
   }

   private static String SL() {
      String[] var0 = new String[]{
         "Shiny numbers!",
         "Am I not running fast enough? :(",
         "I'm working as hard as I can!",
         "Will I ever be good enough for you? :(",
         "Speedy. Zoooooom!",
         "Hello world",
         "40% better than a crash report.",
         "Now with extra numbers",
         "Now with less numbers",
         "Now with the same numbers",
         "You should add flames to things, it makes them go faster!",
         "Do you feel the need for... optimization?",
         "*cracks redstone whip*",
         "Maybe if you treated it better then it'll have more motivation to work faster! Poor server."
      };

      try {
         return var0[(int)(System.nanoTime() % (long)var0.length)];
      } catch (Throwable var2) {
         return "Witty comment unavailable :(";
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, new String[]{"start", "stop"}) : null;
   }
}
