package net.badlion.a;
import mc.*;

public class aAy {
   private final aAu cqN;
   private final boolean cqH;
   private final aBo cqO;

   public aAy(aAu var1, boolean var2, aBo var3) {
      this.cqN = var1;
      this.cqH = var2;
      this.cqO = var3;
   }

   public aAu bpw() {
      return this.cqN;
   }

   public boolean bpx() {
      return this.cqH;
   }

   public aBo bpy() {
      return this.cqO;
   }

   public void cleanUp() {
      this.cqO.cleanUp();
   }
}
