package hackclient.rise;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import lombok.Generated;
import rise.local.config.ConfigRuntime;

public class agg extends aga implements p {
   private static final SimpleDateFormat aKX = new SimpleDateFormat("dd.MM.yyyy");
   private boolean aKY;
   private String gK;
   private int key;

   public agg(File var1, agc var2, String var3) {
      super(var1, var2);
      this.gK = var3;
   }

   public agg(File var1, agc var2) {
      super(var1, var2);
   }

   public boolean tN() {
      return ConfigRuntime.loadFile(this);
   }

   private static void e(JsonObject var0) {
      if (var0 != null) {
         for (gj var2 : a.a.g().eh()) {
            if (var2 != null && var2.getModuleInfo() != null) {
               String var3 = var2.getModuleInfo().aliases()[0];
               if (!var0.has(var3)) {
                  String var4 = null;

                  for (ahn var8 : ahn.values()) {
                     String var9 = aho.a(var3, var8);
                     if (var9 != null && !var9.equals(var3) && var0.has(var9)) {
                        var4 = var9;
                        break;
                     }
                  }

                  if (var4 != null) {
                     var0.add(var3, var0.get(var4));
                     var0.remove(var4);
                  }
               }
            }
         }
      }
   }

   public boolean tO() {
      try {
         this.tt().createNewFile();
         JsonObject var1 = b(this.aKY, true);
         FileWriter var2 = new FileWriter(this.tt());
         BufferedWriter var3 = new BufferedWriter(var2);
         this.A().toJson(var1, var3);
         var3.flush();
         var3.close();
         return true;
      } catch (IOException var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public static JsonObject b(boolean var0, boolean var1) {
      JsonObject var2 = new JsonObject();
      if (var1) {
         JsonObject var3 = new JsonObject();
         var3.addProperty("version", "6");
         var3.addProperty("creationDate", aKX.format(new Date()));
         var2.add("Metadata", var3);
      }

      for (gj var4 : a.a.g().eh()) {
         JsonObject var5 = new JsonObject();
         if (!(var4 instanceof ClickGUIModule)) {
            var5.addProperty("state", var4.isEnabled());
         }

         if (var0) {
            var5.addProperty("keyCode", var4.getKey());
         }

         for (Value var7 : var4.getAllValues()) {
            JsonObject var8 = new JsonObject();
            if (var7 instanceof BooleanModeValue var9) {
               if (var9.xq() == null) {
                  continue;
               }

               var8.addProperty("value", ((aks)var9.xq()).getName());
            } else if (var7 instanceof BooleanValue var12) {
               var8.addProperty("value", (Boolean)var12.xq());
            } else if (var7 instanceof NumberValue var13) {
               var8.addProperty("value", ((Number)var13.xq()).doubleValue());
            } else if (var7 instanceof StringValue var14) {
               String var10 = (String)var14.xq();
               var10 = var10.replace("%", "<percentsign>");
               var8.addProperty("value", var10);
            } else if (var7 instanceof BoundsNumberValue var15) {
               var8.addProperty("first", ((Number)var15.xq()).doubleValue());
               var8.addProperty("second", var15.xC().doubleValue());
            } else if (var7 instanceof ColorValue var16) {
               var8.addProperty("red", ((Color)var16.xq()).getRed());
               var8.addProperty("green", ((Color)var16.xq()).getGreen());
               var8.addProperty("blue", ((Color)var16.xq()).getBlue());
               var8.addProperty("alpha", ((Color)var16.xq()).getAlpha());
            } else if (var7 instanceof DragValue var17) {
               var8.addProperty("positionX", var17.atb.x);
               var8.addProperty("positionY", var17.atb.y);
               var8.addProperty("scaleX", var17.aKs.x);
               var8.addProperty("scaleY", var17.aKs.y);
            } else if (var7 instanceof ModeValue var18) {
               if (var18.xq() == null) {
                  continue;
               }

               var8.addProperty("value", var18.xq().toString());
            }

            String var19 = var7.xs() != null
               ? (var7.xs() instanceof gj ? ((gj)var7.xs()).getModuleInfo().aliases()[0] + " Module" : ((aks)var7.xs()).getName() + " Mode")
               : "Unknown";
            var5.add(var7.getName() + " in " + var19, var8);
         }

         var2.add(var4.getModuleInfo().aliases()[0], var5);
      }

      var2.addProperty("theme", a.a.k().sj().name());
      return var2;
   }

   public static JsonObject d(File var0) {
      if (var0 != null && var0.exists()) {
         try {
            JsonObject var3;
            try (
               FileReader var1 = new FileReader(var0);
               BufferedReader var2 = new BufferedReader(var1);
            ) {
               var3 = (JsonObject)a.a.A().fromJson(var2, JsonObject.class);
            }

            return var3;
         } catch (Throwable var9) {
            return null;
         }
      } else {
         return null;
      }
   }

   public void tV() {
      this.aKY = true;
   }

   public int getKey() {
      return this.key;
   }

   public void onKey() {
      this.tN();
   }

   public String[] getAliases() {
      return new String[]{this.getName()};
   }

   public String getName() {
      return this.gK;
   }

   @Generated
   public void setKey(int var1) {
      this.key = var1;
   }
}
