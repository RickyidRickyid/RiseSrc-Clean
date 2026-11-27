package net.minecraft.client.resources;

import java.util.UUID;
import net.minecraft.util.ResourceLocation;

public class DefaultPlayerSkin {
   private static final ResourceLocation cgd = new ResourceLocation("textures/entity/steve.png");
   private static final ResourceLocation cge = new ResourceLocation("textures/entity/alex.png");

   public static ResourceLocation PS() {
      return cgd;
   }

   public static ResourceLocation e(UUID var0) {
      return g(var0) ? cge : cgd;
   }

   public static String f(UUID var0) {
      return g(var0) ? "slim" : "default";
   }

   private static boolean g(UUID var0) {
      return (var0.hashCode() & 1) == 1;
   }
}
