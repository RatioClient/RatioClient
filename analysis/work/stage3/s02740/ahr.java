package net.badlion.a;
import mc.*;

public class ahr implements ahG {
   private final ahD bfu;
   private final ahD bfv;
   private ahy bff;

   @Override
   public ahD aBb() {
      return this.bfu;
   }

   @Override
   public ahD aBc() {
      return this.bfv;
   }

   @Override
   public ahy aBd() {
      return this.bff;
   }

   public ahr(ahD var1, ahD var2) {
      this.bfu = var1;
      this.bfv = var2;
   }

   public ahr(ahD var1, ahD var2, ahy var3) {
      this(var1, var2);
      this.b(var3);
   }

   @Override
   public void b(ahy var1) {
      if (this.bff != null) {
         this.bff.d(this);
      }

      this.bff = var1;
      if (this.bff != null) {
         this.bff.c(this);
      }
   }
}
