package mc;
import net.badlion.client.Wrapper;
import mc.bgr.b;
import net.badlion.clientcommon.mods.render.f;

public class bkc<T extends pk> extends biv<T> {
   protected final zw a;
   private final bjh e;

   public bkc(biu var1, zw var2, bjh var3) {
      super(var1);
      this.a = var2;
      this.e = var3;
   }

   @Override
   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.b((float)var2, (float)var4, (float)var6);
      bfl.B();
      bfl.a(0.5F, 0.5F, 0.5F);
      f var10 = Wrapper.getInstance().getActiveModProfile().getAnimations();
      boolean var11 = var10.isEnabled() && var10.bcN().isTrue();
      if (var11) {
         bfl.b(180.0F - this.b.e, 0.0F, 1.0F, 0.0F);
         bfl.b(-this.b.f, 1.0F, 0.0F, 0.0F);
      } else {
         bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
         bfl.b(this.b.f, 1.0F, 0.0F, 0.0F);
      }

      this.a(bmh.g);
      zx var12 = this.d((T)var1);
      this.e.a(var12, eB.f);
      bfl.C();
      bfl.F();
      super.a((T)var1, var2, var4, var6, var8, var9);
   }

   public zx d(T var1) {
      return new zx(this.a, 1, 0);
   }

   @Override
   protected jy a(pk var1) {
      return bmh.g;
   }
}
