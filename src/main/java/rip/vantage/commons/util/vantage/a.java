package rip.vantage.commons.util.vantage;

import java.awt.Color;

public enum a {
   eVj("Rise", "63d0f9bc46ca6bf7ad9572b7", "§b", new Color(71, 148, 253)),
   eVk("Weed", "63d32b8e3012b50e9686dd39", "§2", new Color(70, 200, 70)),
   eVl("Prestige", "", "§1", new Color(79, 70, 229)),
   eVm("Monsoon", "63d106727842de723ada3bf0", "§3", new Color(32, 117, 171));

   private final String eVn;
   private final String eVo;
   private final String eVp;
   private final Color eVq;

   private a(String var3, String var4, String var5, Color var6) {
      this.eVn = var3;
      this.eVo = var4;
      this.eVp = var5;
      this.eVq = var6;
   }

   public String getDisplayName() {
      return this.eVn;
   }

   public String aLz() {
      return this.eVo;
   }

   public String aLA() {
      return this.eVp;
   }

   public Color oh() {
      return this.eVq;
   }
}
