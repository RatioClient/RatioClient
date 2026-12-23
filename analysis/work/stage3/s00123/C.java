package net.badlion.a;
import mc.*;

public class C extends avs {
   private final String identifier;
   private Jc dd;

   public C(String var1, Jc var2, int var3, int var4, int var5, int var6, int var7, String var8) {
      super(var3, var4, var5, var6, var7, var8);
      this.identifier = var1;
      this.dd = var2;
   }

   @Override
   public void a(ave var1, int var2, int var3) {
      super.a(var1, var2, var3);
      if (this.m && this.dd != null && db.getInstance().fu().R(this.identifier)) {
         net.badlion.clientcommon.hooks.m.a(this.dd, this.h, this.i, this.f, this.g);
      }
   }

   @Override
   public boolean c(ave var1, int var2, int var3) {
      boolean var4 = super.c(var1, var2, var3);
      if (var4 && this.dd != null && this.dd.Ii()) {
         db.getInstance().fu().S(this.identifier);
         this.dd = null;
      }

      return var4;
   }
}
