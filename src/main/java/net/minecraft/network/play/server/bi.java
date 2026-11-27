package net.minecraft.network.play.server;

import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.List;
import net.minecraft.network.Packet;

public class bi implements Packet<net.minecraft.network.play.a> {
   private bj dhM;
   private final List<bk> dhN = Lists.newArrayList();

   public bi() {
   }

   public bi(bj var1, net.minecraft.entity.player.e... var2) {
      this.dhM = var1;

      for (net.minecraft.entity.player.e var6 : var2) {
         this.dhN.add(new bk(this, var6.IQ(), var6.aW, var6.cMp.IR(), var6.adk()));
      }
   }

   public bi(bj var1, Iterable<net.minecraft.entity.player.e> var2) {
      this.dhM = var1;

      for (net.minecraft.entity.player.e var4 : var2) {
         this.dhN.add(new bk(this, var4.IQ(), var4.aW, var4.cMp.IR(), var4.adk()));
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dhM = var1.k(bj.class);
      int var2 = var1.agi();

      for (int var3 = 0; var3 < var2; var3++) {
         GameProfile var4 = null;
         int var5 = 0;
         net.minecraft.world.ao var6 = null;
         net.minecraft.util.ba var7 = null;
         switch (this.dhM) {
            case dhO:
               var4 = new GameProfile(var1.agk(), var1.gs(16));
               int var8 = var1.agi();
               int var9 = 0;

               for (; var9 < var8; var9++) {
                  String var10 = var1.gs(32767);
                  String var11 = var1.gs(32767);
                  if (var1.readBoolean()) {
                     var4.getProperties().put(var10, new Property(var10, var11, var1.gs(32767)));
                  } else {
                     var4.getProperties().put(var10, new Property(var10, var11));
                  }
               }

               var6 = net.minecraft.world.ao.ii(var1.agi());
               var5 = var1.agi();
               if (var1.readBoolean()) {
                  var7 = var1.agh();
               }
               break;
            case dhP:
               var4 = new GameProfile(var1.agk(), null);
               var6 = net.minecraft.world.ao.ii(var1.agi());
               break;
            case dhQ:
               var4 = new GameProfile(var1.agk(), null);
               var5 = var1.agi();
               break;
            case dhR:
               var4 = new GameProfile(var1.agk(), null);
               if (var1.readBoolean()) {
                  var7 = var1.agh();
               }
               break;
            case dhS:
               var4 = new GameProfile(var1.agk(), null);
         }

         this.dhN.add(new bk(this, var4, var5, var6, var7));
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.b(this.dhM);
      var1.gr(this.dhN.size());

      for (bk var3 : this.dhN) {
         switch (this.dhM) {
            case dhO:
               var1.i(var3.agw().getId());
               var1.eV(var3.agw().getName());
               var1.gr(var3.agw().getProperties().size());

               for (Property var5 : var3.agw().getProperties().values()) {
                  var1.eV(var5.getName());
                  var1.eV(var5.getValue());
                  if (var5.hasSignature()) {
                     var1.writeBoolean(true);
                     var1.eV(var5.getSignature());
                  } else {
                     var1.writeBoolean(false);
                  }
               }

               var1.gr(var3.aiC().axq());
               var1.gr(var3.aG());
               if (var3.yJ() == null) {
                  var1.writeBoolean(false);
               } else {
                  var1.writeBoolean(true);
                  var1.j(var3.yJ());
               }
               break;
            case dhP:
               var1.i(var3.agw().getId());
               var1.gr(var3.aiC().axq());
               break;
            case dhQ:
               var1.i(var3.agw().getId());
               var1.gr(var3.aG());
               break;
            case dhR:
               var1.i(var3.agw().getId());
               if (var3.yJ() == null) {
                  var1.writeBoolean(false);
               } else {
                  var1.writeBoolean(true);
                  var1.j(var3.yJ());
               }
               break;
            case dhS:
               var1.i(var3.agw().getId());
         }
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.b(this);
   }

   public List<bk> aiz() {
      return this.dhN;
   }

   public bj aiA() {
      return this.dhM;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("action", this.dhM).add("entries", this.dhN).toString();
   }
}
