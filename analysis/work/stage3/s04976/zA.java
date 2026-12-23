package net.badlion.a;
import mc.*;

public class zA extends zu<zA> {
   private static final Ji Ww = new Ji(false, false, false, false);
   private final aCN Wx;
   private final aCN Wy;
   private final aCN Wz;
   private final aCN WA;

   public zA(aCN var1, aCN var2) {
      this(var1, var1, var2, var2);
   }

   public zA(aCN var1, aCN var2, aCN var3, aCN var4) {
      this.Wy = var1;
      this.Wx = var2;
      this.WA = var3;
      this.Wz = var4;
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      Ji var2 = this.nv().oe();
      if (var2 == null) {
         var2 = Ww;
      }

      gI.a(
         this.x,
         this.y,
         this.width,
         this.height,
         var2.IG(),
         var2.II(),
         var2.IH(),
         var2.IJ(),
         this.Wy,
         this.WA,
         this.Wz,
         this.Wx,
         false,
         false,
         null,
         null,
         0.0F,
         0.0F,
         1.0F,
         1.0F
      );
      super.a(var1);
   }
}
