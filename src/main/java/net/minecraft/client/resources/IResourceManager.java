package net.minecraft.client.resources;

import java.util.List;
import java.util.Set;
import net.minecraft.util.ResourceLocation;

public interface IResourceManager {
   Set<String> PT();

   IResource v(ResourceLocation var1);

   List<IResource> w(ResourceLocation var1);
}
