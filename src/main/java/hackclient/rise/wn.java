package hackclient.rise;

class wn extends BooleanModeValue {
   wn(AmbienceModule var1, String var2, gj var3) {
      super(var2, var3);
      this.add(new aks[]{new SubMode("Unchanged")});
      this.add(new aks[]{new SubMode("Clear")});
      this.add(new aks[]{new SubMode("Rain")});
      this.add(new aks[]{new SubMode("Heavy Snow")});
      this.add(new aks[]{new SubMode("Light Snow")});
      this.add(new aks[]{new SubMode("Nether Particles")});
      this.cr("Unchanged");
   }
}
