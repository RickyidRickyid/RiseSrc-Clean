package hackclient.rise;

import lombok.Generated;

public abstract class Command implements aeh {
   private final String description;
   private final String[] expressions;

   public Command(String var1, String... var2) {
      this.description = var1;
      this.expressions = var2;
   }

   public abstract void execute(String[] var1);

   protected final void error() {
      ChatUtil.b("§cInvalid command arguments.");
   }

   protected final void error(String var1) {
      this.error();
      ChatUtil.b("Correct Usage: " + var1);
   }

   @Generated
   public String getDescription() {
      return this.description;
   }

   @Generated
   public String[] getExpressions() {
      return this.expressions;
   }
}
