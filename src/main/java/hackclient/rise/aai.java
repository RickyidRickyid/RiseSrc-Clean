package hackclient.rise;

class aai extends BooleanModeValue {
   aai(TargetInfo_CreidaModernMode var1, String var2, aks var3) {
      super(var2, var3);
      this.add(new aks[]{new SubMode("Glass")});
      this.add(new aks[]{new SubMode("Tint")});
      this.add(new aks[]{new SubMode("Solid")});
      this.cr("Glass");
   }
}
