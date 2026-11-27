package net.minecraft.util;

import java.io.OutputStream;
import java.io.PrintStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bp extends PrintStream {
   private static final Logger dBT = LogManager.getLogger();
   private final String dBU;

   public bp(String var1, OutputStream var2) {
      super(var2);
      this.dBU = var1;
   }

   @Override
   public void println(String var1) {
      this.gl(var1);
   }

   @Override
   public void println(Object var1) {
      this.gl(String.valueOf(var1));
   }

   private void gl(String var1) {
      StackTraceElement[] var2 = Thread.currentThread().getStackTrace();
      StackTraceElement var3 = var2[Math.min(3, var2.length)];
      dBT.info("[{}]@.({}:{}): {}", this.dBU, var3.getFileName(), var3.getLineNumber(), var1);
   }
}
