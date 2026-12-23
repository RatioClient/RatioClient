package net.badlion.a;
import mc.*;

public class Fd extends Ab<Fd> {
   private final aCL borderStyle;

   public Fd(aCL var1) {
      this.borderStyle = var1;
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      LH.a(Math.round(this.x), Math.round(this.x + this.width), Math.round(this.y), Math.round(this.y + this.height), this.borderStyle);
   }
}
