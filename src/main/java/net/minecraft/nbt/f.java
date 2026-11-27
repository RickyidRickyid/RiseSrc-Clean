package net.minecraft.nbt;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.util.regex.Pattern;

class f extends c {
   private static final Pattern dbf = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[d|D]");
   private static final Pattern dbg = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[f|F]");
   private static final Pattern dbh = Pattern.compile("[-+]?[0-9]+[b|B]");
   private static final Pattern dbi = Pattern.compile("[-+]?[0-9]+[l|L]");
   private static final Pattern dbj = Pattern.compile("[-+]?[0-9]+[s|S]");
   private static final Pattern dbk = Pattern.compile("[-+]?[0-9]+");
   private static final Pattern dbl = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+");
   private static final Splitter dbm = Splitter.on(',').omitEmptyStrings();
   protected String dbn;

   public f(String var1, String var2) {
      this.dbc = var1;
      this.dbn = var2;
   }

   @Override
   public g afq() {
      try {
         if (dbf.matcher(this.dbn).matches()) {
            return new q(Double.parseDouble(this.dbn.substring(0, this.dbn.length() - 1)));
         }

         if (dbg.matcher(this.dbn).matches()) {
            return new s(Float.parseFloat(this.dbn.substring(0, this.dbn.length() - 1)));
         }

         if (dbh.matcher(this.dbn).matches()) {
            return new l(Byte.parseByte(this.dbn.substring(0, this.dbn.length() - 1)));
         }

         if (dbi.matcher(this.dbn).matches()) {
            return new w(Long.parseLong(this.dbn.substring(0, this.dbn.length() - 1)));
         }

         if (dbj.matcher(this.dbn).matches()) {
            return new y(Short.parseShort(this.dbn.substring(0, this.dbn.length() - 1)));
         }

         if (dbk.matcher(this.dbn).matches()) {
            return new t(Integer.parseInt(this.dbn));
         }

         if (dbl.matcher(this.dbn).matches()) {
            return new q(Double.parseDouble(this.dbn));
         }

         if (this.dbn.equalsIgnoreCase("true") || this.dbn.equalsIgnoreCase("false")) {
            return new l((byte)(Boolean.parseBoolean(this.dbn) ? 1 : 0));
         }
      } catch (NumberFormatException var6) {
         this.dbn = this.dbn.replaceAll("\\\\\"", "\"");
         return new z(this.dbn);
      }

      if (this.dbn.startsWith("[") && this.dbn.endsWith("]")) {
         String var7 = this.dbn.substring(1, this.dbn.length() - 1);
         String[] var8 = (String[])Iterables.toArray(dbm.split(var7), String.class);

         try {
            int[] var3 = new int[var8.length];

            for (int var4 = 0; var4 < var8.length; var4++) {
               var3[var4] = Integer.parseInt(var8[var4].trim());
            }

            return new u(var3);
         } catch (NumberFormatException var5) {
            return new z(this.dbn);
         }
      } else {
         if (this.dbn.startsWith("\"") && this.dbn.endsWith("\"")) {
            this.dbn = this.dbn.substring(1, this.dbn.length() - 1);
         }

         this.dbn = this.dbn.replaceAll("\\\\\"", "\"");
         StringBuilder var1 = new StringBuilder();

         for (int var2 = 0; var2 < this.dbn.length(); var2++) {
            if (var2 < this.dbn.length() - 1 && this.dbn.charAt(var2) == '\\' && this.dbn.charAt(var2 + 1) == '\\') {
               var1.append('\\');
               var2++;
            } else {
               var1.append(this.dbn.charAt(var2));
            }
         }

         return new z(var1.toString());
      }
   }
}
