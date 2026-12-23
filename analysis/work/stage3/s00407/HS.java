package net.badlion.a;
import mc.*;

public class HS extends zu<HS> {
   private final aAi ajU;

   public HS(aAi var1) {
      this.ajU = var1;
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      gI.a(this.x, this.y, this.width, this.height, 4.0F);
      WJ var2 = db.getInstance().fa().hz(this.ajU.getId());
      if (var2 != null) {
         JK var3 = gI.te.JN();
         if (var3.JV()) {
            aCN var4 = new aCN();
            var3.a(
               new JH(
                  this.x,
                  this.y,
                  gI.tc,
                  this.width,
                  this.height,
                  4.0F,
                  4.0F,
                  4.0F,
                  4.0F,
                  var4,
                  var4,
                  var4,
                  var4,
                  0.0F,
                  true,
                  var2,
                  null,
                  0.0F,
                  0.0F,
                  1.0F,
                  1.0F
               )
            );
         } else {
            db.minecraft.UM().q(var2);
            gI.b(this.x, this.y, 0.0F, 0.0F, this.width, this.height);
         }
      }
   }
}
