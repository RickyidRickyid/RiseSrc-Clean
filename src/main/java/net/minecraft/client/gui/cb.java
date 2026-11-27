package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.client.resources.ResourcePackListEntryDefault;
import net.minecraft.client.resources.ResourcePackListEntryFound;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.ResourcePackRepository$Entry;
import net.minecraft.util.cz;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.Sys;

public class cb extends bp {
   private static final Logger bvE = LogManager.getLogger();
   private final bp bvF;
   private List<ResourcePackListEntry> bvG;
   private List<ResourcePackListEntry> bvH;
   private bm bvI;
   private bo bvJ;
   private boolean bvK = false;

   public cb(bp var1) {
      this.bvF = var1;
   }

   @Override
   public void initGui() {
      this.buttonList.add(new as(2, this.width / 2 - 154, this.height - 48, I18n.b("resourcePack.openFolder")));
      this.buttonList.add(new as(1, this.width / 2 + 4, this.height - 48, I18n.b("gui.done")));
      if (!this.bvK) {
         this.bvG = Lists.newArrayList();
         this.bvH = Lists.newArrayList();
         ResourcePackRepository var1 = aHu.Ce();
         var1.Qt();
         ArrayList var2 = Lists.newArrayList(var1.Qu());
         var2.removeAll(var1.Qv());

         for (ResourcePackRepository$Entry var4 : var2) {
            this.bvG.add(new ResourcePackListEntryFound(this, var4));
         }

         for (ResourcePackRepository$Entry var6 : Lists.reverse(var1.Qv())) {
            this.bvH.add(new ResourcePackListEntryFound(this, var6));
         }

         this.bvH.add(new ResourcePackListEntryDefault(this));
      }

      this.bvI = new bm(aHu, 200, this.height, this.bvG);
      this.bvI.setSlotXBoundsFromLeft(this.width / 2 - 4 - 200);
      this.bvI.registerScrollButtons(7, 8);
      this.bvJ = new bo(aHu, 200, this.height, this.bvH);
      this.bvJ.setSlotXBoundsFromLeft(this.width / 2 + 4);
      this.bvJ.registerScrollButtons(7, 8);
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.bvJ.handleMouseInput();
      this.bvI.handleMouseInput();
   }

   public boolean a(ResourcePackListEntry var1) {
      return this.bvH.contains(var1);
   }

   public List<ResourcePackListEntry> b(ResourcePackListEntry var1) {
      return this.a(var1) ? this.bvH : this.bvG;
   }

   public List<ResourcePackListEntry> Gx() {
      return this.bvG;
   }

   public List<ResourcePackListEntry> Gy() {
      return this.bvH;
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 2) {
            File var2 = aHu.Ce().Qw();
            String var3 = var2.getAbsolutePath();
            if (net.minecraft.util.cy.auB() == cz.dDT) {
               try {
                  bvE.info(var3);
                  Runtime.getRuntime().exec(new String[]{"/usr/bin/open", var3});
                  return;
               } catch (IOException var9) {
                  bvE.error("Couldn't open file", (Throwable)var9);
               }
            } else if (net.minecraft.util.cy.auB() == cz.dDS) {
               String var4 = String.format("cmd.exe /C start \"Open file\" \"%s\"", var3);

               try {
                  Runtime.getRuntime().exec(var4);
                  return;
               } catch (IOException var8) {
                  bvE.error("Couldn't open file", (Throwable)var8);
               }
            }

            boolean var13 = false;

            try {
               Class var5 = Class.forName("java.awt.Desktop");
               Object var6 = var5.getMethod("getDesktop").invoke(null);
               var5.getMethod("browse", URI.class).invoke(var6, var2.toURI());
            } catch (Throwable var7) {
               bvE.error("Couldn't open link", var7);
               var13 = true;
            }

            if (var13) {
               bvE.info("Opening via system class!");
               Sys.openURL("file://" + var3);
            }
         } else if (var1.id == 1) {
            if (this.bvK) {
               ArrayList var10 = Lists.newArrayList();

               for (ResourcePackListEntry var14 : this.bvH) {
                  if (var14 instanceof ResourcePackListEntryFound) {
                     var10.add(((ResourcePackListEntryFound)var14).Qq());
                  }
               }

               Collections.reverse(var10);
               aHu.Ce().y(var10);
               aHu.aLB.cgi.clear();
               aHu.aLB.cjW.clear();

               for (ResourcePackRepository$Entry var15 : var10) {
                  aHu.aLB.cgi.add(var15.PY());
                  if (var15.QE() != 1) {
                     aHu.aLB.cjW.add(var15.PY());
                  }
               }

               aHu.aLB.Rw();
               aHu.Bl();
            }

            aHu.a(this.bvF);
         }
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.bvI.mouseClicked(var1, var2, var3);
      this.bvJ.mouseClicked(var1, var2, var3);
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      super.mouseReleased(var1, var2, var3);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawBackground(0);
      this.bvI.drawScreen(var1, var2, var3);
      this.bvJ.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, I18n.b("resourcePack.title"), this.width / 2, 16, 16777215);
      this.drawCenteredString(this.fontRendererObj, I18n.b("resourcePack.folderInfo"), this.width / 2 - 77, this.height - 26, 8421504);
      super.drawScreen(var1, var2, var3);
   }

   public void Gz() {
      this.bvK = true;
   }
}
