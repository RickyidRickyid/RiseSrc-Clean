package net.minecraft.client.resources;

import java.io.File;
import java.io.FileFilter;

class ResourcePackRepository$1 implements FileFilter {
   @Override
   public boolean accept(File var1) {
      boolean var2 = var1.isFile() && var1.getName().endsWith(".zip");
      boolean var3 = var1.isDirectory() && new File(var1, "pack.mcmeta").isFile();
      return var2 || var3;
   }
}
