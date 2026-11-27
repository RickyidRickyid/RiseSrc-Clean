package net.minecraft.network.play.server;

import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class v implements Packet<net.minecraft.network.play.a> {
   public int cuU;
   public byte dgl;
   public byte dgm;
   public byte dgn;
   public byte dfO;
   public byte dfP;
   public boolean aO;
   public boolean dgo;

   public v() {
   }

   public v(int var1) {
      this.cuU = var1;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public String toString() {
      return "Entity_" + super.toString();
   }

   public Entity l(World var1) {
      return var1.cn(this.cuU);
   }

   public byte ahD() {
      return this.dgl;
   }

   public byte ahE() {
      return this.dgm;
   }

   public byte ahF() {
      return this.dgn;
   }

   public byte ahj() {
      return this.dfO;
   }

   public byte ahk() {
      return this.dfP;
   }

   public boolean ahG() {
      return this.dgo;
   }

   public boolean ahH() {
      return this.aO;
   }

   @Generated
   public int getEntityId() {
      return this.cuU;
   }

   @Generated
   public boolean ahI() {
      return this.dgo;
   }
}
