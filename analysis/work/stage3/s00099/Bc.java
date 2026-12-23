package net.badlion.a;
import mc.*;

public class Bc extends Ab<Bc> implements Bb {
   private final net.badlion.clientcommon.util.cx<WY> Pk;
   private boolean Zt = false;
   private float Zu = 0.0F;

   public Bc(net.badlion.clientcommon.util.cx<WY> var1) {
      this.Pk = var1;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.MOUSE_HOVER});
      this.bT("color-picker-popup");

      for (WY var5 : WY.getColorValues()) {
         this.d(new zu[]{this.b(var5)});
      }

      this.Wg = false;
      this.g(10, true);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      return this.H(var1, var2);
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      return !var3 && this.H(var1, var2);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      if (this.Zt) {
         float var2 = this.Zu;
         gM var3 = this.nv();
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.aen();
         net.badlion.clientcommon.util.W.a(var3.op().Io().Ay());
         db.ja.a(4, Wf.a.POSITION);
         db.ja.A(this.x, var2 - 10.0F, 0.0).endVertex();
         db.ja.A(this.x - 10.0F, var2, 0.0).endVertex();
         db.ja.A(this.x, var2 + 10.0F, 0.0).endVertex();
         db.ja.RH();
         net.badlion.clientcommon.util.W.a(var3.getColor().Ay());
         db.ja.a(4, Wf.a.POSITION);
         db.ja.A(this.x, var2 - 8.0F, 0.0).endVertex();
         db.ja.A(this.x - 8.0F, var2, 0.0).endVertex();
         db.ja.A(this.x, var2 + 8.0F, 0.0).endVertex();
         db.ja.RH();
         db.iW.aei();
         db.iW.aem();
         db.iW.aea();
         db.iW.dg(7424);
      }
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
   }

   private Bf b(WY var1) {
      return new Bf(var1, this.Pk).bT("mc-color-picker-popup-color");
   }

   @Override
   public void forceUpdate() {
   }

   @Override
   public void bL(boolean var1) {
      this.Zt = var1;
   }

   @Override
   public void ax(float var1) {
      this.Zu = var1;
   }

   @Override
   public void Cx() {
      this.c(new yX(zc.RIGHT, 100L, 12));
      this.AY();
   }
}
