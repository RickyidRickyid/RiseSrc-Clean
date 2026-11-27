package hackclient.rise;

import com.sun.tools.attach.VirtualMachine;
import java.util.Arrays;

public final class abb extends aau {
   private static final String[] aAl = new String[]{"dump", "packetlog", "logger", "recaf", "jbyte", "bytecode", "decompile", "log"};

   public abb() {
      super(aav.aAe, false);
   }

   @Override
   public boolean oI() {
      return VirtualMachine.list().stream().anyMatch(var0 -> {
         String var1 = var0.displayName().toLowerCase().trim();
         return Arrays.stream(aAl).anyMatch(var1::contains);
      });
   }
}
