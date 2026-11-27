package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.util.List;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import net.minecraft.src.a;
import net.optifine.reflect.g;
import net.optifine.shaders.z;
import org.lwjgl.opengl.GL11;

public class WorldVertexBufferUploader {
   public void b(WorldRenderer var1) {
      if (var1.Mo() > 0) {
         if (var1.Mp() == 7 && a.apW()) {
            var1.Mx();
         }

         VertexFormat var2 = var1.Mn();
         int var3 = var2.PF();
         ByteBuffer var4 = var1.Mm();
         List var5 = var2.Nb();
         boolean var6 = g.esY.aEm();
         boolean var7 = g.esZ.aEm();

         for (int var8 = 0; var8 < var5.size(); var8++) {
            VertexFormatElement var9 = (VertexFormatElement)var5.get(var8);
            VertexFormatElement$EnumUsage var10 = var9.PI();
            if (var6) {
               g.a(var10, g.esY, var2, var8, var3, var4);
            } else {
               int var11 = var9.PH().PN();
               int var12 = var9.PK();
               var4.position(var2.dT(var8));
               switch (var10) {
                  case cfS:
                     GL11.glVertexPointer(var9.PJ(), var11, var3, var4);
                     GL11.glEnableClientState(32884);
                     break;
                  case cfV:
                     OpenGlHelper.df(OpenGlHelper.bQg + var12);
                     GL11.glTexCoordPointer(var9.PJ(), var11, var3, var4);
                     GL11.glEnableClientState(32888);
                     OpenGlHelper.df(OpenGlHelper.bQg);
                     break;
                  case cfU:
                     GL11.glColorPointer(var9.PJ(), var11, var3, var4);
                     GL11.glEnableClientState(32886);
                     break;
                  case cfT:
                     GL11.glNormalPointer(var11, var3, var4);
                     GL11.glEnableClientState(32885);
               }
            }
         }

         if (var1.Mq()) {
            var1.Mr();
         } else if (a.aps()) {
            z.a(var1.Mp(), 0, var1.Mo(), var1);
         } else {
            GL11.glDrawArrays(var1.Mp(), 0, var1.Mo());
         }

         int var13 = 0;

         for (int var14 = var5.size(); var13 < var14; var13++) {
            VertexFormatElement var15 = (VertexFormatElement)var5.get(var13);
            VertexFormatElement$EnumUsage var16 = var15.PI();
            if (var7) {
               g.a(var16, g.esZ, var2, var13, var3, var4);
            } else {
               int var17 = var15.PK();
               switch (var16) {
                  case cfS:
                     GL11.glDisableClientState(32884);
                     break;
                  case cfV:
                     OpenGlHelper.df(OpenGlHelper.bQg + var17);
                     GL11.glDisableClientState(32888);
                     OpenGlHelper.df(OpenGlHelper.bQg);
                     break;
                  case cfU:
                     GL11.glDisableClientState(32886);
                     GlStateManager.KJ();
                     break;
                  case cfT:
                     GL11.glDisableClientState(32885);
               }
            }
         }
      }

      var1.aX();
   }
}
