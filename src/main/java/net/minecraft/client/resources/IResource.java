package net.minecraft.client.resources;

import java.io.InputStream;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.util.ResourceLocation;

public interface IResource {
   ResourceLocation PW();

   InputStream getInputStream();

   boolean PX();

   <T extends IMetadataSection> T dA(String var1);

   String PY();
}
