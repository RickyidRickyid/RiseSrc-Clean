package net.minecraft.client.resources;

import com.google.gson.JsonParseException;
import java.io.IOException;
import net.minecraft.client.gui.cb;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.an;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResourcePackListEntryDefault extends ResourcePackListEntry {
   private static final Logger cgO = LogManager.getLogger();
   private final IResourcePack cgP = this.cgL.Ce().cgV;
   private final ResourceLocation cgQ;

   public ResourcePackListEntryDefault(cb var1) {
      super(var1);

      DynamicTexture var2;
      try {
         var2 = new DynamicTexture(this.cgP.PQ());
      } catch (IOException var4) {
         var2 = TextureUtil.cdA;
      }

      this.cgQ = this.cgL.Cc().a("texturepackicon", var2);
   }

   @Override
   protected int Qh() {
      return 1;
   }

   @Override
   protected String Qi() {
      try {
         PackMetadataSection var1 = this.cgP.a(this.cgL.Ce().cgX, "pack");
         if (var1 != null) {
            return var1.QR().getFormattedText();
         }
      } catch (JsonParseException var2) {
         cgO.error("Couldn't load metadata info", (Throwable)var2);
      } catch (IOException var3) {
         cgO.error("Couldn't load metadata info", (Throwable)var3);
      }

      return an.dzn + "Missing pack.mcmeta :(";
   }

   @Override
   protected boolean Qm() {
      return false;
   }

   @Override
   protected boolean Qn() {
      return false;
   }

   @Override
   protected boolean Qo() {
      return false;
   }

   @Override
   protected boolean Qp() {
      return false;
   }

   @Override
   protected String Qj() {
      return "Default";
   }

   @Override
   protected void Qk() {
      this.cgL.Cc().a(this.cgQ);
   }

   @Override
   protected boolean Ql() {
      return false;
   }
}
