package net.minecraft.scoreboard;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.an;

public interface b {
   Map<String, b> dmF = Maps.newHashMap();
   b dmG = new e("dummy");
   b dmH = new e("trigger");
   b dmI = new e("deathCount");
   b dmJ = new e("playerKillCount");
   b dmK = new e("totalKillCount");
   b dmL = new f("health");
   b[] dmM = new b[]{
      new a("teamkill.", an.dzb),
      new a("teamkill.", an.dzc),
      new a("teamkill.", an.dzd),
      new a("teamkill.", an.dze),
      new a("teamkill.", an.dzf),
      new a("teamkill.", an.dzg),
      new a("teamkill.", an.dzh),
      new a("teamkill.", an.dzi),
      new a("teamkill.", an.dzj),
      new a("teamkill.", an.dzk),
      new a("teamkill.", an.dzl),
      new a("teamkill.", an.dzm),
      new a("teamkill.", an.dzn),
      new a("teamkill.", an.dzo),
      new a("teamkill.", an.dzp),
      new a("teamkill.", an.dzq)
   };
   b[] dmN = new b[]{
      new a("killedByTeam.", an.dzb),
      new a("killedByTeam.", an.dzc),
      new a("killedByTeam.", an.dzd),
      new a("killedByTeam.", an.dze),
      new a("killedByTeam.", an.dzf),
      new a("killedByTeam.", an.dzg),
      new a("killedByTeam.", an.dzh),
      new a("killedByTeam.", an.dzi),
      new a("killedByTeam.", an.dzj),
      new a("killedByTeam.", an.dzk),
      new a("killedByTeam.", an.dzl),
      new a("killedByTeam.", an.dzm),
      new a("killedByTeam.", an.dzn),
      new a("killedByTeam.", an.dzo),
      new a("killedByTeam.", an.dzp),
      new a("killedByTeam.", an.dzq)
   };

   String getName();

   int H(List<EntityPlayer> var1);

   boolean akT();

   c akU();
}
