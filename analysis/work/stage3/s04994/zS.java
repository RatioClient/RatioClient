package net.badlion.a;
import mc.*;

public class zS extends zu<zS> {
   private final Wa Xf;
   private final WJ resourceLocation;
   private final net.badlion.clientcommon.util.cx<Wa> Xg;

   public zS(Wa var1, WJ var2, net.badlion.clientcommon.util.cx<Wa> var3) {
      this.Xf = var1;
      this.resourceLocation = var2;
      this.Xg = var3;
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      db.iW.aes();
      db.iW.s(this.width / 2.0F, this.height / 2.0F, 0.0F);
      db.iW.aev();
      db.iW.adY();
      db.iW.dM(true);
      db.iW.dd(514);
      db.iW.aei();
      db.minecraft.UM().q(this.resourceLocation);
      this.Xg.update(this.Xf);
      db.iW.aew();
      db.iW.aet();
   }
}
