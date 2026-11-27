package net.minecraft.server.management;

import com.google.gson.JsonObject;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class BanEntry<T> extends UserListEntry<T> {
   public static final SimpleDateFormat doV = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
   protected final Date doW;
   protected final String doX;
   protected final Date doY;
   protected final String doZ;

   public BanEntry(T var1, Date var2, String var3, Date var4, String var5) {
      super((T)var1);
      this.doW = var2 == null ? new Date() : var2;
      this.doX = var3 == null ? "(Unknown)" : var3;
      this.doY = var4;
      this.doZ = var5 == null ? "Banned by an operator." : var5;
   }

   protected BanEntry(T var1, JsonObject var2) {
      super((T)var1, var2);

      Date var3;
      try {
         var3 = var2.has("created") ? doV.parse(var2.get("created").getAsString()) : new Date();
      } catch (ParseException var7) {
         var3 = new Date();
      }

      this.doW = var3;
      this.doX = var2.has("source") ? var2.get("source").getAsString() : "(Unknown)";

      Date var4;
      try {
         var4 = var2.has("expires") ? doV.parse(var2.get("expires").getAsString()) : null;
      } catch (ParseException var6) {
         var4 = null;
      }

      this.doY = var4;
      this.doZ = var2.has("reason") ? var2.get("reason").getAsString() : "Banned by an operator.";
   }

   public Date amP() {
      return this.doY;
   }

   public String amQ() {
      return this.doZ;
   }

   @Override
   boolean amR() {
      return this.doY != null && this.doY.before(new Date());
   }

   @Override
   protected void x(JsonObject var1) {
      var1.addProperty("created", doV.format(this.doW));
      var1.addProperty("source", this.doX);
      var1.addProperty("expires", this.doY == null ? "forever" : doV.format(this.doY));
      var1.addProperty("reason", this.doZ);
   }
}
