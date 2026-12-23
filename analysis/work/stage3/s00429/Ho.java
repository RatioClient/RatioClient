package net.badlion.a;
import mc.*;

public class Ho extends zu<Ho> {
   private final agB Np;
   private boolean ajb = true;

   public Ho(agB var1) {
      this.Np = var1;
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      if (this.ajb) {
         db.iW.adS();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.cw(this.Np.azo().aCd());
         gI.a(
            (int)this.x + 4,
            (int)this.y + 4,
            0.0F,
            -((int)this.height - 8),
            (int)this.width - 8,
            (int)this.height - 8,
            this.width - 8.0F,
            -(this.height - 8.0F)
         );
         db.iW.cw(0);
         this.Np.azo().clean();
      }
   }

   public void cu(boolean var1) {
      this.ajb = var1;
      this.Np.azo().fb(var1);
   }

   public boolean isShowing() {
      return this.ajb;
   }
}
