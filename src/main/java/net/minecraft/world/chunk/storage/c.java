package net.minecraft.world.chunk.storage;

import java.io.File;
import java.io.FilenameFilter;

class c implements FilenameFilter {
   c(b var1) {
   }

   @Override
   public boolean accept(File var1, String var2) {
      return var2.endsWith(".mcr");
   }
}
