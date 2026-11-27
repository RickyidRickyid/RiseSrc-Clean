package hackclient.rise;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class ajl implements aeh {
   private static final IResourceManager aUa = aHu.Cd();

   public static int H(String var0, String var1) {
      String var2 = cp(var0);
      String var3 = cp(var1);
      if (var0 != null && var1 != null) {
         int var4 = GL20.glCreateShader(35632);
         int var5 = GL20.glCreateShader(35633);
         GL20.glShaderSource(var4, var2);
         GL20.glShaderSource(var5, var3);
         GL20.glCompileShader(var4);
         GL20.glCompileShader(var5);
         if (!aE(var4)) {
            return -1;
         } else if (!aE(var5)) {
            return -1;
         } else {
            int var6 = GL20.glCreateProgram();
            GL20.glAttachShader(var6, var4);
            GL20.glAttachShader(var6, var5);
            GL20.glValidateProgram(var6);
            GL20.glLinkProgram(var6);
            GL20.glDeleteShader(var4);
            GL20.glDeleteShader(var5);
            return var6;
         }
      } else {
         System.out.println("An error occurred whilst creating shader");
         System.out.println("Fragment: " + var2 == null);
         System.out.println("Vertex: " + var3 == null);
         return -1;
      }
   }

   private static boolean aE(int var0) {
      boolean var1 = GL20.glGetShaderi(var0, 35713) == 1;
      if (var1) {
         return true;
      } else {
         String var2 = GL20.glGetShaderInfoLog(var0, 8192);
         System.out.println("\nError while compiling shader: ");
         System.out.println("-------------------------------");
         System.out.println(var2);
         return false;
      }
   }

   public static String cp(String var0) {
      try {
         InputStream var1 = aUa.v(new ResourceLocation("rise/shader/" + var0)).getInputStream();
         InputStreamReader var2 = new InputStreamReader(var1);
         BufferedReader var3 = new BufferedReader(var2);
         String var4 = "";

         String var5;
         try {
            while ((var5 = var3.readLine()) != null) {
               var4 = var4 + var5 + System.lineSeparator();
            }
         } catch (IOException var6) {
         }

         return var4;
      } catch (Exception var7) {
         System.out.println("An error occurred while getting a shader resource");
         var7.printStackTrace();
         return null;
      }
   }

   public static void c(ScaledResolution var0) {
      if (!net.minecraft.client.d.BL().aLB.cmt) {
         float var1 = (float)var0.Hc();
         float var2 = (float)var0.Hd();
         GL11.glBegin(7);
         GL11.glTexCoord2f(0.0F, 1.0F);
         GL11.glVertex2f(0.0F, 0.0F);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex2f(0.0F, var2);
         GL11.glTexCoord2f(1.0F, 0.0F);
         GL11.glVertex2f(var1, var2);
         GL11.glTexCoord2f(1.0F, 1.0F);
         GL11.glVertex2f(var1, 0.0F);
         GL11.glEnd();
      }
   }
}
