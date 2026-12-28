package mc;
import java.util.Random;
import net.badlion.a.aQl;
import net.badlion.a.ais;

public class bis extends bjo<vo> {
   private static final jy a = new jy("textures/entity/enderman/enderman.png");
   private bbd e;
   private Random j = new Random();

   public bis(biu var1) {
      super(var1, new bbd(0.0F), 0.5F);
      this.e = (bbd)super.f;
      this.a(new bkw(this));
      this.a(new bkq(this));
   }

   public void a(vo var1, double var2, double var4, double var6, float var8, float var9) {
      this.e.a = var1.cm().c().t() != arm.a;
      this.e.b = var1.co();
      if (var1.co()) {
         double var10 = 0.02;
         var2 += this.j.nextGaussian() * var10;
         var6 += this.j.nextGaussian() * var10;
      }

      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected jy a(vo var1) {
      return ais.bhn.aGs() ? ((aQl)ais.bhn.aGt()).getResourceLocation() : a;
   }

   protected jy a(pk var1) {
      return this.a((vo)var1);
   }
}
