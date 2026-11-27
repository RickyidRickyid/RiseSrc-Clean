package net.minecraft.client.resources;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Set;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;

public interface IResourcePack {
   InputStream r(ResourceLocation var1);

   boolean s(ResourceLocation var1);

   Set<String> PT();

   <T extends IMetadataSection> T a(IMetadataSerializer var1, String var2);

   BufferedImage PQ();

   String PR();
}
