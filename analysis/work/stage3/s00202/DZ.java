package net.badlion.a;
import mc.*;

import java.util.UUID;

public class DZ extends zu<DZ> {
   private WJ WC;
   private UUID uuid;
   private aCN color;

   public DZ(WJ var1, aCN var2) {
      this.DH();
      this.WC = var1;
      this.color = var2;
   }

   public DZ(UUID var1, aCN var2) {
      this.DH();
      this.uuid = var1;
      this.color = var2;
   }

   private void DH() {
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      db.iW.adT();
      db.iW.adZ();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      float var2 = 64.0F;
      float var3 = db.getInstance().fr().equals(aBS.v1_7) ? 32.0F : 64.0F;
      Ji var4 = this.nv().oe();
      WJ var5 = this.WC;
      if (var5 == null && this.uuid != null) {
         var5 = db.getInstance().fo().Q(this.uuid);
         if (var5 != null) {
            this.WC = var5;
         }
      }

      if (var5 == null) {
         var5 = db.jl.eN();
      }

      gI.a(
         this.x,
         this.y,
         this.width,
         this.height,
         var4.IG(),
         var4.II(),
         var4.IH(),
         var4.IJ(),
         new aCN(),
         true,
         true,
         var5,
         null,
         8.0F / var2,
         8.0F / var3,
         16.0F / var2,
         16.0F / var3
      );
      gI.a(
         this.x,
         this.y,
         this.width,
         this.height,
         var4.IG(),
         var4.II(),
         var4.IH(),
         var4.IJ(),
         new aCN(),
         true,
         true,
         var5,
         null,
         40.0F / var2,
         8.0F / var3,
         48.0F / var2,
         16.0F / var3
      );
      if (this.color != null) {
         Jg var6 = this.nv().op();
         if (var6 != null) {
            Jg var7 = var6.Iv();
            var7.o(this.color);
            this.a(var7, var4);
         }
      }
   }

   public DZ m(aCN var1) {
      this.color = var1;
      return this;
   }
}
