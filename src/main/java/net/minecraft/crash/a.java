package net.minecraft.crash;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import net.minecraft.util.cl;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class a {
   private static final Logger csz = LogManager.getLogger();
   private final String csA;
   private final Throwable csB;
   private final i csC = new i(this, "System Details");
   private final List<i> csD = Lists.newArrayList();
   private File csE;
   private boolean csF = true;
   private StackTraceElement[] csG = new StackTraceElement[0];
   private boolean csH = false;

   public a(String var1, Throwable var2) {
      this.csA = var1;
      this.csB = var2;
      this.Tr();
   }

   private void Tr() {
      this.csC.a("Minecraft Version", new b(this));
      this.csC.a("Operating System", new c(this));
      this.csC.a("Java Version", new d(this));
      this.csC.a("Java VM Version", new e(this));
      this.csC.a("Memory", new f(this));
      this.csC.a("JVM Flags", new g(this));
      this.csC.a("IntCache", new h(this));
      if (net.optifine.reflect.g.ero.aEm()) {
         Object var1 = net.optifine.reflect.g.g(net.optifine.reflect.g.ers);
         net.optifine.reflect.g.f(var1, net.optifine.reflect.g.ero, this, this.csC);
      }
   }

   public String getDescription() {
      return this.csA;
   }

   public Throwable Ts() {
      return this.csB;
   }

   public void a(StringBuilder var1) {
      if ((this.csG == null || this.csG.length <= 0) && this.csD.size() > 0) {
         this.csG = (StackTraceElement[])ArrayUtils.subarray(this.csD.get(0).Tx(), 0, 1);
      }

      if (this.csG != null && this.csG.length > 0) {
         var1.append("-- Head --\n");
         var1.append("Stacktrace:\n");

         for (StackTraceElement var5 : this.csG) {
            var1.append("\t").append("at ").append(var5.toString());
            var1.append("\n");
         }

         var1.append("\n");
      }

      for (i var7 : this.csD) {
         var7.b(var1);
         var1.append("\n\n");
      }

      this.csC.b(var1);
   }

   public String Tt() {
      StringWriter var1 = null;
      PrintWriter var2 = null;
      Object var3 = this.csB;
      if (var3.getMessage() == null) {
         if (var3 instanceof NullPointerException) {
            var3 = new NullPointerException(this.csA);
         } else if (var3 instanceof StackOverflowError) {
            var3 = new StackOverflowError(this.csA);
         } else if (var3 instanceof OutOfMemoryError) {
            var3 = new OutOfMemoryError(this.csA);
         }

         var3.setStackTrace(this.csB.getStackTrace());
      }

      String var4 = var3.toString();

      try {
         var1 = new StringWriter();
         var2 = new PrintWriter(var1);
         var3.printStackTrace(var2);
         var4 = var1.toString();
      } finally {
         IOUtils.closeQuietly(var1);
         IOUtils.closeQuietly(var2);
      }

      return var4;
   }

   public String Tu() {
      if (!this.csH) {
         this.csH = true;
         net.optifine.n.a(this, this.csC);
      }

      StringBuilder var1 = new StringBuilder();
      var1.append("---- Minecraft Crash Report ----\n");
      net.optifine.reflect.g.g(net.optifine.reflect.g.eqA, var1);
      net.optifine.reflect.g.g(net.optifine.reflect.g.eqE, var1);
      var1.append("// ");
      var1.append(Tw());
      var1.append("\n\n");
      var1.append("Time: ");
      var1.append(new SimpleDateFormat().format(new Date()));
      var1.append("\n");
      var1.append("Description: ");
      var1.append(this.csA);
      var1.append("\n\n");
      var1.append(this.Tt());
      var1.append("\n\nA detailed walkthrough of the error, its code path and all known details is as follows:\n");

      for (int var2 = 0; var2 < 87; var2++) {
         var1.append("-");
      }

      var1.append("\n\n");
      this.a(var1);
      return var1.toString();
   }

   public File tt() {
      return this.csE;
   }

   public boolean g(File var1) {
      if (this.csE != null) {
         return false;
      } else {
         if (var1.getParentFile() != null) {
            var1.getParentFile().mkdirs();
         }

         try {
            FileWriter var2 = new FileWriter(var1);
            var2.write(this.Tu());
            var2.close();
            this.csE = var1;
            return true;
         } catch (Throwable var3) {
            csz.error("Could not save crash report to " + var1, var3);
            return false;
         }
      }
   }

   public i Tv() {
      return this.csC;
   }

   public i eb(String var1) {
      return this.y(var1, 1);
   }

   public i y(String var1, int var2) {
      i var3 = new i(this, var1);
      if (this.csF) {
         int var4 = var3.ef(var2);
         StackTraceElement[] var5 = this.csB.getStackTrace();
         StackTraceElement var6 = null;
         StackTraceElement var7 = null;
         int var8 = var5.length - var4;
         if (var5 != null && 0 <= var8 && var8 < var5.length) {
            var6 = var5[var8];
            if (var5.length + 1 - var4 < var5.length) {
               var7 = var5[var5.length + 1 - var4];
            }
         }

         this.csF = var3.a(var6, var7);
         if (var4 > 0 && !this.csD.isEmpty()) {
            i var9 = this.csD.get(this.csD.size() - 1);
            var9.eg(var4);
         } else if (var5 != null && var5.length >= var4 && 0 <= var8 && var8 < var5.length) {
            this.csG = new StackTraceElement[var8];
            System.arraycopy(var5, 0, this.csG, 0, this.csG.length);
         } else {
            this.csF = false;
         }
      }

      this.csD.add(var3);
      return var3;
   }

   private static String Tw() {
      String[] var0 = new String[]{
         "Who set us up the TNT?",
         "Everything's going to plan. No, really, that was supposed to happen.",
         "Uh... Did I do that?",
         "Oops.",
         "Why did you do that?",
         "I feel sad now :(",
         "My bad.",
         "I'm sorry, Dave.",
         "I let you down. Sorry :(",
         "On the bright side, I bought you a teddy bear!",
         "Daisy, daisy...",
         "Oh - I know what I did wrong!",
         "Hey, that tickles! Hehehe!",
         "I blame Dinnerbone.",
         "You should try our sister game, Minceraft!",
         "Don't be sad. I'll do better next time, I promise!",
         "Don't be sad, have a hug! <3",
         "I just don't know what went wrong :(",
         "Shall we play a game?",
         "Quite honestly, I wouldn't worry myself about that.",
         "I bet Cylons wouldn't have this problem.",
         "Sorry :(",
         "Surprise! Haha. Well, this is awkward.",
         "Would you like a cupcake?",
         "Hi. I'm Minecraft, and I'm a crashaholic.",
         "Ooh. Shiny.",
         "This doesn't make any sense!",
         "Why is it breaking :(",
         "Don't do that.",
         "Ouch. That hurt :(",
         "You're mean.",
         "This is a token for 1 free hug. Redeem at your nearest Mojangsta: [~~HUG~~]",
         "There are four lights!",
         "But it works on my machine."
      };

      try {
         return var0[(int)(System.nanoTime() % (long)var0.length)];
      } catch (Throwable var2) {
         return "Witty comment unavailable :(";
      }
   }

   public static a a(Throwable var0, String var1) {
      a var2;
      if (var0 instanceof cl) {
         var2 = ((cl)var0).aul();
      } else {
         var2 = new a(var1, var0);
      }

      return var2;
   }
}
