package net.minecraft.network.status.server;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.network.ao;
import net.minecraft.network.ap;
import net.minecraft.network.aq;
import net.minecraft.network.ar;
import net.minecraft.network.as;
import net.minecraft.network.at;
import net.minecraft.util.ba;
import net.minecraft.util.bb;
import net.minecraft.util.v;
import net.minecraft.util.x;

public class a implements Packet<net.minecraft.network.status.a> {
   private static final Gson djh = new GsonBuilder()
      .registerTypeAdapter(ap.class, new aq())
      .registerTypeAdapter(ar.class, new as())
      .registerTypeAdapter(ao.class, new at())
      .registerTypeHierarchyAdapter(ba.class, new bb())
      .registerTypeHierarchyAdapter(v.class, new x())
      .registerTypeAdapterFactory(new net.minecraft.util.at())
      .create();
   private ao dji;

   public a() {
   }

   public a(ao var1) {
      this.dji = var1;
   }

   @Override
   public void a(ak var1) {
      this.dji = (ao)djh.fromJson(var1.gs(32767), ao.class);
   }

   @Override
   public void b(ak var1) {
      var1.eV(djh.toJson(this.dji));
   }

   public void a(net.minecraft.network.status.a var1) {
      var1.a(this);
   }

   public ao ajj() {
      return this.dji;
   }
}
