package com.alan.clients.script;

import com.alan.clients.script.util.ScriptHandler;
import hackclient.rise.a;
import java.io.File;
import java.nio.charset.Charset;
import javax.script.ScriptEngine;
import javax.script.ScriptException;
import lombok.Generated;
import org.apache.commons.io.FileUtils;

public final class Script {
   private final String name;
   private final String author;
   private final String version;
   private final String description;
   private String code;
   private final File sourceFile;
   private ScriptEngine engine;
   private ScriptHandler apiHandler;
   private boolean loaded;

   public Script(String var1, String var2, String var3, String var4, String var5) {
      this(var1, var2, var3, var4, var5, null);
   }

   public Script(String var1, String var2, String var3, String var4, File var5) {
      this(var1, var2, var3, var4, null, var5);
   }

   public Script(String var1, String var2, String var3, String var4, String var5, File var6) {
      this.name = var1;
      this.author = var2;
      this.version = var3;
      this.description = var4;
      this.code = var5;
      this.sourceFile = var6;
   }

   public void load() {
      try {
      try {
         if (this.loaded) {
            this.unload();
         }

         if (this.sourceFile != null) {
            this.code = FileUtils.readFileToString(this.sourceFile, (Charset)null);
         }

         if (this.code == null) {
            throw new ScriptException("Empty script");
         } else {
            this.engine = a.a.l().createEngine();
            this.apiHandler = new ScriptHandler();
            this.engine.put("script", this.apiHandler);
            this.engine.eval(this.code);
            this.call("onLoad");
            this.loaded = true;
         }
      } catch (ScriptException var2) {
         throw var2;
      } catch (Exception var3) {
         throw new ScriptException(var3);
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void unload() {
      try {
      try {
         this.call("onUnload");
      } catch (Exception var5) {
         throw new ScriptException(var5);
      } finally {
         a.a.v().pD();
         this.engine = null;
         this.apiHandler = null;
         this.loaded = false;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void reload() {
      if (this.loaded) {
         this.unload();
      }

      this.load();
   }

   private void call(String var1, Object... var2) {
      this.apiHandler.call(var1, var2);
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getAuthor() {
      return this.author;
   }

   @Generated
   public String getVersion() {
      return this.version;
   }

   @Generated
   public String getDescription() {
      return this.description;
   }

   @Generated
   public String getCode() {
      return this.code;
   }

   @Generated
   public File getSourceFile() {
      return this.sourceFile;
   }

   @Generated
   public ScriptEngine getEngine() {
      return this.engine;
   }

   @Generated
   public ScriptHandler getApiHandler() {
      return this.apiHandler;
   }

   @Generated
   public boolean isLoaded() {
      return this.loaded;
   }

   @Generated
   public void setCode(String var1) {
      this.code = var1;
   }

   @Generated
   public void setEngine(ScriptEngine var1) {
      this.engine = var1;
   }

   @Generated
   public void setApiHandler(ScriptHandler var1) {
      this.apiHandler = var1;
   }

   @Generated
   public void setLoaded(boolean var1) {
      this.loaded = var1;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Script var2)) {
         return false;
      } else if (this.isLoaded() != var2.isLoaded()) {
         return false;
      } else {
         String var3 = this.getName();
         String var4 = var2.getName();
         if (var3 == null ? var4 == null : var3.equals(var4)) {
            String var5 = this.getAuthor();
            String var6 = var2.getAuthor();
            if (var5 == null ? var6 == null : var5.equals(var6)) {
               String var7 = this.getVersion();
               String var8 = var2.getVersion();
               if (var7 == null ? var8 == null : var7.equals(var8)) {
                  String var9 = this.getDescription();
                  String var10 = var2.getDescription();
                  if (var9 == null ? var10 == null : var9.equals(var10)) {
                     String var11 = this.getCode();
                     String var12 = var2.getCode();
                     if (var11 == null ? var12 == null : var11.equals(var12)) {
                        File var13 = this.getSourceFile();
                        File var14 = var2.getSourceFile();
                        if (var13 == null ? var14 == null : var13.equals(var14)) {
                           ScriptEngine var15 = this.getEngine();
                           ScriptEngine var16 = var2.getEngine();
                           if (var15 == null ? var16 == null : var15.equals(var16)) {
                              ScriptHandler var17 = this.getApiHandler();
                              ScriptHandler var18 = var2.getApiHandler();
                              return var17 == null ? var18 == null : var17.equals(var18);
                           } else {
                              return false;
                           }
                        } else {
                           return false;
                        }
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + (this.isLoaded() ? 79 : 97);
      String var3 = this.getName();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      String var4 = this.getAuthor();
      var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      String var5 = this.getVersion();
      var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
      String var6 = this.getDescription();
      var2 = var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      String var7 = this.getCode();
      var2 = var2 * 59 + (var7 == null ? 43 : var7.hashCode());
      File var8 = this.getSourceFile();
      var2 = var2 * 59 + (var8 == null ? 43 : var8.hashCode());
      ScriptEngine var9 = this.getEngine();
      var2 = var2 * 59 + (var9 == null ? 43 : var9.hashCode());
      ScriptHandler var10 = this.getApiHandler();
      return var2 * 59 + (var10 == null ? 43 : var10.hashCode());
   }

   @Generated
   @Override
   public String toString() {
      return "Script(name="
         + this.getName()
         + ", author="
         + this.getAuthor()
         + ", version="
         + this.getVersion()
         + ", description="
         + this.getDescription()
         + ", code="
         + this.getCode()
         + ", sourceFile="
         + this.getSourceFile()
         + ", engine="
         + this.getEngine()
         + ", apiHandler="
         + this.getApiHandler()
         + ", loaded="
         + this.isLoaded()
         + ")";
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
