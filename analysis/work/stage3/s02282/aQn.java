package net.badlion.a;
import mc.*;

public class aQn implements WL {
   private bls cXd;

   public aQn(bls var1) {
      this.cXd = var1;
   }

   @Override
   public String getProgramFilename() {
      return this.cXd.c().getProgramFilename();
   }

   @Override
   public boolean ew(String var1) {
      return this.cXd.c().a(var1) != null;
   }

   @Override
   public void a(String var1, float var2, float var3, float var4) {
      this.cXd.c().a(var1).a(var2, var3, var4);
   }

   @Override
   public void c(String var1, float var2, float var3) {
      this.cXd.c().a(var1).a(var2, var3);
   }

   @Override
   public void d(String var1, float var2) {
      this.cXd.c().a(var1).a(var2);
   }
}
