package net.minecraft.client.resources;

import net.minecraft.client.gui.cb;

public class ResourcePackListEntryFound extends ResourcePackListEntry {
   private final ResourcePackRepository$Entry cgR;

   public ResourcePackListEntryFound(cb var1, ResourcePackRepository$Entry var2) {
      super(var1);
      this.cgR = var2;
   }

   @Override
   protected void Qk() {
      this.cgR.b(this.cgL.Cc());
   }

   @Override
   protected int Qh() {
      return this.cgR.QE();
   }

   @Override
   protected String Qi() {
      return this.cgR.QD();
   }

   @Override
   protected String Qj() {
      return this.cgR.PY();
   }

   public ResourcePackRepository$Entry Qq() {
      return this.cgR;
   }
}
