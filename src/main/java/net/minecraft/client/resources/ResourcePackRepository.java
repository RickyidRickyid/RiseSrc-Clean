package net.minecraft.client.resources;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.hash.Hashing;
import com.google.common.io.Files;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.client.d;
import net.minecraft.client.gui.cd;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.settings.a;
import net.minecraft.util.ay;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.comparator.LastModifiedFileComparator;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResourcePackRepository {
   private static final Logger cgS = LogManager.getLogger();
   private static final FileFilter cgT = new ResourcePackRepository$1();
   private final File cgU;
   public final IResourcePack cgV;
   private final File cgW;
   public final IMetadataSerializer cgX;
   private IResourcePack cgY;
   private final ReentrantLock cgZ = new ReentrantLock();
   private ListenableFuture<Object> cha;
   private List<ResourcePackRepository$Entry> chb = Lists.newArrayList();
   public List<ResourcePackRepository$Entry> chc = Lists.newArrayList();

   public ResourcePackRepository(File var1, File var2, IResourcePack var3, IMetadataSerializer var4, a var5) {
      this.cgU = var1;
      this.cgW = var2;
      this.cgV = var3;
      this.cgX = var4;
      this.Qr();
      this.Qt();
      Iterator var6 = var5.cgi.iterator();

      while (var6.hasNext()) {
         String var7 = (String)var6.next();

         for (ResourcePackRepository$Entry var9 : this.chb) {
            if (var9.PY().equals(var7)) {
               if (var9.QE() == 1 || var5.cjW.contains(var9.PY())) {
                  this.chc.add(var9);
                  break;
               }

               var6.remove();
               cgS.warn("Removed selected resource pack {} because it's no longer compatible", var9.PY());
            }
         }
      }
   }

   private void Qr() {
      if (this.cgU.exists()) {
         if (!this.cgU.isDirectory() && (!this.cgU.delete() || !this.cgU.mkdirs())) {
            cgS.warn("Unable to recreate resourcepack folder, it exists but is not a directory: " + this.cgU);
         }
      } else if (!this.cgU.mkdirs()) {
         cgS.warn("Unable to create resourcepack folder: " + this.cgU);
      }
   }

   private List<File> Qs() {
      return this.cgU.isDirectory() ? Arrays.asList(this.cgU.listFiles(cgT)) : Collections.emptyList();
   }

   public void Qt() {
      ArrayList var1 = Lists.newArrayList();

      for (File var3 : this.Qs()) {
         ResourcePackRepository$Entry var4 = new ResourcePackRepository$Entry(this, var3);
         if (!this.chb.contains(var4)) {
            try {
               var4.QA();
               var1.add(var4);
            } catch (Exception var6) {
               var1.remove(var4);
            }
         } else {
            int var5 = this.chb.indexOf(var4);
            if (var5 > -1 && var5 < this.chb.size()) {
               var1.add(this.chb.get(var5));
            }
         }
      }

      this.chb.removeAll(var1);

      for (ResourcePackRepository$Entry var8 : this.chb) {
         var8.QB();
      }

      this.chb = var1;
   }

   public List<ResourcePackRepository$Entry> Qu() {
      return ImmutableList.copyOf(this.chb);
   }

   public List<ResourcePackRepository$Entry> Qv() {
      return ImmutableList.copyOf(this.chc);
   }

   public void y(List<ResourcePackRepository$Entry> var1) {
      this.chc.clear();
      this.chc.addAll(var1);
   }

   public File Qw() {
      return this.cgU;
   }

   public ListenableFuture<Object> L(String var1, String var2) {
      String var3;
      if (var2.matches("^[a-f0-9]{40}$")) {
         var3 = var2;
      } else {
         var3 = "legacy";
      }

      File var4 = new File(this.cgW, var3);
      this.cgZ.lock();

      try {
         this.Qz();
         if (var4.exists() && var2.length() == 40) {
            try {
               String var5 = Hashing.sha1().hashBytes(Files.toByteArray(var4)).toString();
               if (var5.equals(var2)) {
                  return this.f(var4);
               }

               cgS.warn("File " + var4 + " had wrong hash (expected " + var2 + ", found " + var5 + "). Deleting it.");
               FileUtils.deleteQuietly(var4);
            } catch (IOException var15) {
               cgS.warn("File " + var4 + " couldn't be hashed. Deleting it.", (Throwable)var15);
               FileUtils.deleteQuietly(var4);
            }
         }

         this.Qx();
         cd var17 = new cd();
         Map var6 = d.Cw();
         d var7 = d.BL();
         Futures.getUnchecked(var7.f(new ResourcePackRepository$2(this, var7, var17)));
         SettableFuture var8 = SettableFuture.create();
         this.cha = ay.a(var4, var1, var6, 52428800, var17, var7.Cb());
         Futures.addCallback(this.cha, new ResourcePackRepository$3(this, var4, var8));
         return this.cha;
      } finally {
         this.cgZ.unlock();
      }
   }

   private void Qx() {
      ArrayList var1 = Lists.newArrayList(FileUtils.listFiles(this.cgW, TrueFileFilter.TRUE, null));
      Collections.sort(var1, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
      int var2 = 0;

      for (File var4 : var1) {
         if (var2++ >= 10) {
            cgS.info("Deleting old server resource pack " + var4.getName());
            FileUtils.deleteQuietly(var4);
         }
      }
   }

   public ListenableFuture<Object> f(File var1) {
      this.cgY = new FileResourcePack(var1);
      return d.BL().BM();
   }

   public IResourcePack Qy() {
      return this.cgY;
   }

   public void Qz() {
      this.cgZ.lock();

      try {
         if (this.cha != null) {
            this.cha.cancel(true);
         }

         this.cha = null;
         if (this.cgY != null) {
            this.cgY = null;
            d.BL().BM();
         }
      } finally {
         this.cgZ.unlock();
      }
   }
}
