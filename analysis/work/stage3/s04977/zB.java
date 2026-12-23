package net.badlion.a;
import mc.*;

import java.util.UUID;

public class zB extends zu<zB> implements zd {
   private UUID uuid;
   private final boolean WB;
   private final net.badlion.clientcommon.util.b kf;
   private WJ WC;
   private float opacity = 1.0F;

   public zB(UUID var1) {
      this(var1, false);
   }

   public zB(UUID var1, boolean var2) {
      this.uuid = var1;
      this.WB = var2;
      this.kf = db.getInstance().fo();
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      if (this.WC == null) {
         this.WC = this.kf.Q(this.uuid);
      }

      if (this.WC != null) {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         float var2 = 64.0F;
         float var3 = db.getInstance().fr().equals(aBS.v1_7) ? 32.0F : 64.0F;
         Ji var4 = this.nv().oe();
         gI.a(
            this.x,
            this.y,
            this.width,
            this.height,
            var4.IG(),
            var4.II(),
            var4.IH(),
            var4.IJ(),
            new aCN().dL(this.opacity),
            true,
            true,
            this.WC,
            null,
            8.0F / var2,
            8.0F / var3,
            16.0F / var2,
            16.0F / var3
         );
         if (!this.WB || db.minecraft.getGameSettings().ahE().contains(UU.HAT)) {
            gI.a(
               this.x,
               this.y,
               this.width,
               this.height,
               var4.IG(),
               var4.II(),
               var4.IH(),
               var4.IJ(),
               new aCN().dL(this.opacity),
               true,
               true,
               this.WC,
               null,
               40.0F / var2,
               8.0F / var3,
               48.0F / var2,
               16.0F / var3
            );
         }
      }

      Jg var5 = this.nv().op();
      if (var5 != null) {
         if (this.opacity != 1.0) {
            var5 = var5.Iv();
            var5.o(new aCN().K(var5.Il()).dL(this.opacity));
         }

         this.a(var5, this.nv().oe());
      }
   }

   public zB c(UUID var1) {
      this.uuid = var1;
      this.WC = null;
      return this;
   }

   @Override
   public void setOpacity(float var1) {
      this.opacity = var1;
   }

   @Override
   public void As() {
      this.opacity = 1.0F;
   }
}
