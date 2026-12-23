package net.badlion.a;
import mc.*;

public class Bh extends Bg {
   public Bh(AZ var1) {
      super(var1);
      this.progress = var1.Cu();
   }

   @Override
   public void renderBackground() {
      db.iW.dg(7425);
      db.iW.aen();
      float var1 = this.height / 6.0F;
      float var2 = 0.0F;
      byte var3 = 4;
      aCN var4 = new aCN(-65536);
      gI.a(
         this.x,
         this.y + var2,
         this.width,
         var1,
         var3,
         0.0F,
         var3,
         0.0F,
         var4,
         new aCN(1.0F, 1.0F, 0.0F, 1.0F),
         new aCN(1.0F, 1.0F, 0.0F, 1.0F),
         var4,
         false,
         false,
         null,
         null,
         -1.0F,
         -1.0F,
         -1.0F,
         -1.0F
      );
      var2 += var1;
      this.a(new aCN(1.0F, 1.0F, 0.0F, 1.0F), new aCN(0.0F, 1.0F, 0.0F, 1.0F), var2, var1);
      var2 += var1;
      this.a(new aCN(0.0F, 1.0F, 0.0F, 1.0F), new aCN(0.0F, 1.0F, 1.0F, 1.0F), var2, var1);
      var2 += var1;
      this.a(new aCN(0.0F, 1.0F, 1.0F, 1.0F), new aCN(0.0F, 0.0F, 1.0F, 1.0F), var2, var1);
      var2 += var1;
      this.a(new aCN(0.0F, 0.0F, 1.0F, 1.0F), new aCN(1.0F, 0.0F, 1.0F, 1.0F), var2, var1);
      var2 += var1;
      gI.a(
         this.x,
         this.y + var2,
         this.width,
         var1,
         0.0F,
         var3,
         0.0F,
         var3,
         new aCN(1.0F, 0.0F, 1.0F, 1.0F),
         var4,
         var4,
         new aCN(1.0F, 0.0F, 1.0F, 1.0F),
         false,
         false,
         null,
         null,
         -1.0F,
         -1.0F,
         -1.0F,
         -1.0F
      );
   }

   private void a(aCN var1, aCN var2, float var3, float var4) {
      gI.a(this.x, this.y + var3, this.width, var4, 0.0F, 0.0F, 0.0F, 0.0F, var1, var2, var2, var1, false, false, null, null, -1.0F, -1.0F, -1.0F, -1.0F);
   }

   @Override
   public void Cz() {
      this.ZA.au((float)Math.min(this.progress, 0.99));
   }
}
