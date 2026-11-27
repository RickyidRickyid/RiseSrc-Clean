package hackclient.rise;

import java.util.ArrayList;

class sy extends ArrayList<aki<String, String, Boolean>> {
   final ClientSpoofer_LabyModMode acl;

   sy(ClientSpoofer_LabyModMode var1) {
      this.acl = var1;
      this.add(new aki<>("MC|Brand", "labymod", true));
      this.add(new aki<>("REGISTER", "labymod:neominecraft:intavelabymod3:main", false));
      this.add(new aki<>("labymod:neo", "{\"version\":\"" + this.acl.acj.xq() + "\"}", false));
      this.add(new aki<>("labymod3:main", "INFO{\"version\":\"" + this.acl.acj.xq() + "\"}", false));
      this.add(new aki<>("minecraft:intave", "L{\"legacySneakHeight\":false,\"legacyOldRange\":false,\"legacyOldSlowdown\":false}", false));
      this.add(new aki<>("minecraft:intave", "\nclientconfigL{\"legacySneakHeight\":false,\"legacyOldRange\":false,\"legacyOldSlowdown\":false}", false));
   }
}
