package net.minecraft.client.resources.data;

class IMetadataSerializer$Registration<T extends IMetadataSection> {
   final IMetadataSectionSerializer<T> cie;
   final Class<T> cif;

   IMetadataSerializer$Registration(IMetadataSectionSerializer<T> var1, Class<T> var2, Class var3) {
      this.cie = var2;
      this.cif = var3;
   }
}
