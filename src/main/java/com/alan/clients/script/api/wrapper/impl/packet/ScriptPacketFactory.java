package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.a;
import net.minecraft.network.play.client.ab;
import net.minecraft.network.play.client.ac;
import net.minecraft.network.play.client.ad;
import net.minecraft.network.play.client.b;
import net.minecraft.network.play.client.c;
import net.minecraft.network.play.client.e;
import net.minecraft.network.play.client.f;
import net.minecraft.network.play.client.g;
import net.minecraft.network.play.client.h;
import net.minecraft.network.play.client.i;
import net.minecraft.network.play.client.k;
import net.minecraft.network.play.client.l;
import net.minecraft.network.play.client.m;
import net.minecraft.network.play.client.n;
import net.minecraft.network.play.client.p;
import net.minecraft.network.play.client.q;
import net.minecraft.network.play.client.r;
import net.minecraft.network.play.client.s;
import net.minecraft.network.play.client.t;
import net.minecraft.network.play.client.u;
import net.minecraft.network.play.client.v;
import net.minecraft.network.play.client.w;
import net.minecraft.network.play.client.x;
import net.minecraft.network.play.client.y;
import net.minecraft.network.play.client.z;
import net.minecraft.network.play.server.aa;
import net.minecraft.network.play.server.ae;
import net.minecraft.network.play.server.af;
import net.minecraft.network.play.server.ag;
import net.minecraft.network.play.server.ah;
import net.minecraft.network.play.server.aj;
import net.minecraft.network.play.server.al;
import net.minecraft.network.play.server.an;
import net.minecraft.network.play.server.ao;
import net.minecraft.network.play.server.ap;
import net.minecraft.network.play.server.aq;
import net.minecraft.network.play.server.ar;
import net.minecraft.network.play.server.as;
import net.minecraft.network.play.server.at;
import net.minecraft.network.play.server.au;
import net.minecraft.network.play.server.av;
import net.minecraft.network.play.server.aw;
import net.minecraft.network.play.server.ax;
import net.minecraft.network.play.server.ay;
import net.minecraft.network.play.server.az;
import net.minecraft.network.play.server.ba;
import net.minecraft.network.play.server.bb;
import net.minecraft.network.play.server.bc;
import net.minecraft.network.play.server.bd;
import net.minecraft.network.play.server.be;
import net.minecraft.network.play.server.bf;
import net.minecraft.network.play.server.bg;
import net.minecraft.network.play.server.bh;
import net.minecraft.network.play.server.bi;
import net.minecraft.network.play.server.bl;
import net.minecraft.network.play.server.bm;
import net.minecraft.network.play.server.bn;
import net.minecraft.network.play.server.bo;
import net.minecraft.network.play.server.bq;
import net.minecraft.network.play.server.br;
import net.minecraft.network.play.server.bs;
import net.minecraft.network.play.server.bt;
import net.minecraft.network.play.server.bu;
import net.minecraft.network.play.server.bv;
import net.minecraft.network.play.server.bx;
import net.minecraft.network.play.server.by;
import net.minecraft.network.play.server.ca;
import net.minecraft.network.play.server.cc;
import net.minecraft.network.play.server.cd;
import net.minecraft.network.play.server.ce;
import net.minecraft.network.play.server.cf;
import net.minecraft.network.play.server.d;
import net.minecraft.network.play.server.o;

public class ScriptPacketFactory {
   public static ScriptPacket<?> wrap(Packet<?> var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof a) {
         return new ScriptPacketKeepAlive((a)var0);
      } else if (var0 instanceof b) {
         return new ScriptPacketChatMessage((b)var0);
      } else if (var0 instanceof c) {
         return new ScriptPacketUseEntity((c)var0);
      } else if (var0 instanceof h) {
         return new ScriptPacketPosLook((h)var0);
      } else if (var0 instanceof g) {
         return new ScriptPacketLook((g)var0);
      } else if (var0 instanceof f) {
         return new ScriptPacketPosition((f)var0);
      } else if (var0 instanceof e) {
         return new ScriptPacketPlayer((e)var0);
      } else if (var0 instanceof i) {
         return new ScriptPacketDigging((i)var0);
      } else if (var0 instanceof k) {
         return new ScriptPacketBlockPlacement((k)var0);
      } else if (var0 instanceof l) {
         return new ScriptPacketHeldItem((l)var0);
      } else if (var0 instanceof m) {
         return new ScriptPacketAnimation((m)var0);
      } else if (var0 instanceof n) {
         return new ScriptPacketEntityAction((n)var0);
      } else if (var0 instanceof p) {
         return new ScriptPacketInput((p)var0);
      } else if (var0 instanceof q) {
         return new ScriptPacketCloseWindow((q)var0);
      } else if (var0 instanceof r) {
         return new ScriptPacketClickWindow((r)var0);
      } else if (var0 instanceof s) {
         return new ScriptPacketTransaction((s)var0);
      } else if (var0 instanceof t) {
         return new ScriptPacketCreativeAction((t)var0);
      } else if (var0 instanceof u) {
         return new ScriptPacketEnchantItem((u)var0);
      } else if (var0 instanceof v) {
         return new ScriptPacketUpdateSign((v)var0);
      } else if (var0 instanceof w) {
         return new ScriptPacketAbilities((w)var0);
      } else if (var0 instanceof x) {
         return new ScriptPacketTabComplete((x)var0);
      } else if (var0 instanceof y) {
         return new ScriptPacketClientSettings((y)var0);
      } else if (var0 instanceof z) {
         return new ScriptPacketClientStatus((z)var0);
      } else if (var0 instanceof ab) {
         return new ScriptPacketCustomPayload((ab)var0);
      } else if (var0 instanceof ac) {
         return new ScriptPacketSpectate((ac)var0);
      } else if (var0 instanceof ad) {
         return new ScriptPacketResourcePackStatus((ad)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.a) {
         return new ScriptPacketServerKeepAlive((net.minecraft.network.play.server.a)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.b) {
         return new ScriptPacketJoinGame((net.minecraft.network.play.server.b)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.c) {
         return new ScriptPacketChat((net.minecraft.network.play.server.c)var0);
      } else if (var0 instanceof d) {
         return new ScriptPacketTimeUpdate((d)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.e) {
         return new ScriptPacketEntityEquipment((net.minecraft.network.play.server.e)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.f) {
         return new ScriptPacketSpawnPosition((net.minecraft.network.play.server.f)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.g) {
         return new ScriptPacketUpdateHealth((net.minecraft.network.play.server.g)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.h) {
         return new ScriptPacketRespawn((net.minecraft.network.play.server.h)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.i) {
         return new ScriptPacketPlayerPosLook((net.minecraft.network.play.server.i)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.k) {
         return new ScriptPacketServerHeldItem((net.minecraft.network.play.server.k)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.l) {
         return new ScriptPacketUseBed((net.minecraft.network.play.server.l)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.m) {
         return new ScriptPacketServerAnimation((net.minecraft.network.play.server.m)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.n) {
         return new ScriptPacketSpawnPlayer((net.minecraft.network.play.server.n)var0);
      } else if (var0 instanceof o) {
         return new ScriptPacketCollectItem((o)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.p) {
         return new ScriptPacketSpawnObject((net.minecraft.network.play.server.p)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.q) {
         return new ScriptPacketSpawnMob((net.minecraft.network.play.server.q)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.r) {
         return new ScriptPacketSpawnPainting((net.minecraft.network.play.server.r)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.s) {
         return new ScriptPacketSpawnXPOrb((net.minecraft.network.play.server.s)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.t) {
         return new ScriptPacketVelocity((net.minecraft.network.play.server.t)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.u) {
         return new ScriptPacketDestroyEntities((net.minecraft.network.play.server.u)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.v) {
         return new ScriptPacketEntity((net.minecraft.network.play.server.v)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.z) {
         return new ScriptPacketEntityTeleport((net.minecraft.network.play.server.z)var0);
      } else if (var0 instanceof aa) {
         return new ScriptPacketEntityHeadLook((aa)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.ab) {
         return new ScriptPacketEntityStatus((net.minecraft.network.play.server.ab)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.ac) {
         return new ScriptPacketEntityAttach((net.minecraft.network.play.server.ac)var0);
      } else if (var0 instanceof net.minecraft.network.play.server.ad) {
         return new ScriptPacketEntityMetadata((net.minecraft.network.play.server.ad)var0);
      } else if (var0 instanceof ae) {
         return new ScriptPacketEntityEffect((ae)var0);
      } else if (var0 instanceof af) {
         return new ScriptPacketRemoveEntityEffect((af)var0);
      } else if (var0 instanceof ag) {
         return new ScriptPacketSetExperience((ag)var0);
      } else if (var0 instanceof ah) {
         return new ScriptPacketEntityProperties((ah)var0);
      } else if (var0 instanceof aj) {
         return new ScriptPacketChunkData((aj)var0);
      } else if (var0 instanceof al) {
         return new ScriptPacketMultiBlockChange((al)var0);
      } else if (var0 instanceof an) {
         return new ScriptPacketBlockChange((an)var0);
      } else if (var0 instanceof ao) {
         return new ScriptPacketBlockAction((ao)var0);
      } else if (var0 instanceof ap) {
         return new ScriptPacketBlockBreakAnim((ap)var0);
      } else if (var0 instanceof aq) {
         return new ScriptPacketMapChunkBulk((aq)var0);
      } else if (var0 instanceof ar) {
         return new ScriptPacketExplosion((ar)var0);
      } else if (var0 instanceof as) {
         return new ScriptPacketEffect((as)var0);
      } else if (var0 instanceof at) {
         return new ScriptPacketSoundEffect((at)var0);
      } else if (var0 instanceof au) {
         return new ScriptPacketParticles((au)var0);
      } else if (var0 instanceof av) {
         return new ScriptPacketChangeGameState((av)var0);
      } else if (var0 instanceof aw) {
         return new ScriptPacketSpawnGlobalEntity((aw)var0);
      } else if (var0 instanceof ax) {
         return new ScriptPacketOpenWindow((ax)var0);
      } else if (var0 instanceof ay) {
         return new ScriptPacketServerCloseWindow((ay)var0);
      } else if (var0 instanceof az) {
         return new ScriptPacketSetSlot((az)var0);
      } else if (var0 instanceof ba) {
         return new ScriptPacketWindowItems((ba)var0);
      } else if (var0 instanceof bb) {
         return new ScriptPacketWindowProperty((bb)var0);
      } else if (var0 instanceof bc) {
         return new ScriptPacketServerTransaction((bc)var0);
      } else if (var0 instanceof bd) {
         return new ScriptPacketServerUpdateSign((bd)var0);
      } else if (var0 instanceof be) {
         return new ScriptPacketMaps((be)var0);
      } else if (var0 instanceof bf) {
         return new ScriptPacketUpdateTileEntity((bf)var0);
      } else if (var0 instanceof bg) {
         return new ScriptPacketSignEditorOpen((bg)var0);
      } else if (var0 instanceof bh) {
         return new ScriptPacketStatistics((bh)var0);
      } else if (var0 instanceof bi) {
         return new ScriptPacketPlayerListItem((bi)var0);
      } else if (var0 instanceof bl) {
         return new ScriptPacketServerAbilities((bl)var0);
      } else if (var0 instanceof bm) {
         return new ScriptPacketServerTabComplete((bm)var0);
      } else if (var0 instanceof bn) {
         return new ScriptPacketScoreboardObjective((bn)var0);
      } else if (var0 instanceof bo) {
         return new ScriptPacketUpdateScore((bo)var0);
      } else if (var0 instanceof bq) {
         return new ScriptPacketDisplayScoreboard((bq)var0);
      } else if (var0 instanceof br) {
         return new ScriptPacketTeams((br)var0);
      } else if (var0 instanceof bs) {
         return new ScriptPacketServerCustomPayload((bs)var0);
      } else if (var0 instanceof bt) {
         return new ScriptPacketDisconnect((bt)var0);
      } else if (var0 instanceof bu) {
         return new ScriptPacketServerDifficulty((bu)var0);
      } else if (var0 instanceof bv) {
         return new ScriptPacketCombatEvent((bv)var0);
      } else if (var0 instanceof bx) {
         return new ScriptPacketCamera((bx)var0);
      } else if (var0 instanceof by) {
         return new ScriptPacketWorldBorder((by)var0);
      } else if (var0 instanceof ca) {
         return new ScriptPacketTitle((ca)var0);
      } else if (var0 instanceof cc) {
         return new ScriptPacketSetCompressionLevel((cc)var0);
      } else if (var0 instanceof cd) {
         return new ScriptPacketPlayerListHeaderFooter((cd)var0);
      } else if (var0 instanceof ce) {
         return new ScriptPacketResourcePackSend((ce)var0);
      } else {
         return (ScriptPacket<?>)(var0 instanceof cf ? new ScriptPacketUpdateEntityNBT((cf)var0) : new ScriptPacketFactory$ScriptPacketGeneric(var0));
      }
   }
}
