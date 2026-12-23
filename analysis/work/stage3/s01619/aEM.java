package net.badlion.a;
import mc.*;

final class aEM extends aEJ.a<NH> {
   aEM(Class var1) {
      super(var1);
   }

   @Override
   public NH b(aFj var1) {
      aCX var2 = db.getInstance().eY();
      aCN var3 = var2.X(var1.Cf);
      return new Ok(var3);
   }
}
