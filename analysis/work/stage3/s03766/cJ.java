package net.badlion.a;
import mc.*;

public class cJ extends net.badlion.clientcommon.util.l {
   private awz ir;

   public void a(awz var1, String var2, int var3) {
      if (this.ip == null) {
         this.ip = var2;
         this.port = var3;
         this.cCS = var2;
         this.cCT = var3;
         this.ir = var1;
      }
   }

   @Override
   protected void t(String var1) {
      this.ir.setMessage(var1);
   }

   @Override
   protected void d(String var1, boolean var2) {
      Object var3;
      if (var2) {
         var3 = new fb("disconnect.genericReason", var1);
      } else {
         var3 = new fa(var1);
      }

      ((eu)var3).b().a(a.m);
      this.ir.setError(new axh(this.ir.i, "connect.failed", (eu)var3));
   }
}
