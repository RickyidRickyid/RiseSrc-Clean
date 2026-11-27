package hackclient.rise;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.File;
import java.io.IOException;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

public class agq {
   private static final IResourceManager aMh = aeh.aHu.Cd();

   public static Font p(String var0, int var1) {
      try {
         return Font.createFont(0, aMh.v(new ResourceLocation(var0)).getInputStream()).deriveFont((float)var1);
      } catch (IOException | FontFormatException var2) {
         return null;
      }
   }

   public static Font q(String var0, int var1) {
      try {
         return Font.createFont(0, new File(var0)).deriveFont((float)var1);
      } catch (IOException | FontFormatException var2) {
         return null;
      }
   }
}
