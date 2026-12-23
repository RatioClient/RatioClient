package net.badlion.a;
import mc.*;

public enum Yv implements Df {
   ALL(LC.cW("All"), new Yw()),
   POPULAR(LC.cW("Popular"), new Yx()),
   PVP(LC.cW("PvP"), new Yy()),
   HYPIXEL(LC.cW("Hypixel"), new Yz()),
   VISUAL(LC.cW("Visual"), new YA());

   private final String name;
   private final net.badlion.clientcommon.util.co<gN> texture;

   private Yv(String var3, net.badlion.clientcommon.util.co<gN> var4) {
      this.name = var3;
      this.texture = var4;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   @Override
   public String getTexture() {
      return this.texture.get().nz();
   }
}
