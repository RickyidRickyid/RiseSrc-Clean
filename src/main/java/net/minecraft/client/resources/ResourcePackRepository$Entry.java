package net.minecraft.client.resources;

import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.an;
import org.apache.commons.io.IOUtils;

public class ResourcePackRepository$Entry {
   private final File chi;
   private IResourcePack chj;
   private PackMetadataSection chk;
   private BufferedImage chl;
   private ResourceLocation chm;

   ResourcePackRepository$Entry(ResourcePackRepository var1, File var2) {
      this.chn = var1;
      this.chi = var2;
   }

   public void QA() {
      this.chj = (IResourcePack)(this.chi.isDirectory() ? new FolderResourcePack(this.chi) : new FileResourcePack(this.chi));
      this.chk = this.chj.a(this.chn.cgX, "pack");

      try {
         this.chl = this.chj.PQ();
      } catch (IOException var2) {
      }

      if (this.chl == null) {
         this.chl = this.chn.cgV.PQ();
      }

      this.QB();
   }

   public void b(TextureManager var1) {
      if (this.chm == null) {
         this.chm = var1.a("texturepackicon", new DynamicTexture(this.chl));
      }

      var1.a(this.chm);
   }

   public void QB() {
      if (this.chj instanceof Closeable) {
         IOUtils.closeQuietly((Closeable)this.chj);
      }
   }

   public IResourcePack QC() {
      return this.chj;
   }

   public String PY() {
      return this.chj.PR();
   }

   public String QD() {
      return this.chk == null ? an.dzn + "Invalid pack.mcmeta (or missing 'pack' section)" : this.chk.QR().getFormattedText();
   }

   public int QE() {
      return this.chk.QS();
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1 || var1 instanceof ResourcePackRepository$Entry && this.toString().equals(var1.toString());
   }

   @Override
   public int hashCode() {
      return this.toString().hashCode();
   }

   @Override
   public String toString() {
      return String.format("%s:%s:%d", this.chi.getName(), this.chi.isDirectory() ? "folder" : "zip", this.chi.lastModified());
   }
}
