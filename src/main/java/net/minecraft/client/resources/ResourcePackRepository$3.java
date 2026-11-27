package net.minecraft.client.resources;

import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;

class ResourcePackRepository$3 implements FutureCallback<Object> {
   ResourcePackRepository$3(ResourcePackRepository var1, File var2, SettableFuture var3) {
      this.chh = var1;
      this.chf = var2;
      this.chg = var3;
   }

   public void onSuccess(Object var1) {
      this.chh.f(this.chf);
      this.chg.set(null);
   }

   public void onFailure(Throwable var1) {
      this.chg.setException(var1);
   }
}
