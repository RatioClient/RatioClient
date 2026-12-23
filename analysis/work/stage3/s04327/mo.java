package net.badlion.a;
import mc.*;

import org.joml.Vector2f;
import org.joml.Vector2i;
import org.joml.Vector2ic;

public class mo extends zu<mo> {
   private final awk Fw;
   private Vector2i Fx;
   private net.badlion.clientcommon.util.ac<Vector2ic> Fy;

   public mo(awk var1) {
      this.Fw = var1;
      this.a(new Kc[]{Kc.TICK, Kc.RENDER, Kc.MOUSE_SCROLL, Kc.MOUSE_CLICK, Kc.MOUSE_DOUBLE_CLICK});
      this.bo(true);
   }

   @Override
   public void a(IR var1) {
      boolean var2 = db.minecraft.cG(0);
      int var3 = db.minecraft.kY();
      int var4 = db.minecraft.kZ();
      if (this.Fx == null) {
         this.Fx = new Vector2i(var3, var4);
      }

      if (var2) {
         int var5 = var3 - this.Fx.x();
         int var6 = var4 - this.Fx.y();
         this.Fw.move(var5, var6);
         if (this.Fy != null) {
            this.Fy.accept(this.Fx);
         }
      }

      this.Fx.set(var3, var4);
      this.Fw.render((int)this.x, (int)this.y, (int)this.width, (int)this.height);
      super.a(var1);
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2)) {
         Vector2f var4 = this.Fw.b(new Vector2f((int)(var1 - this.x), (int)(var2 - this.y)), (int)this.width, (int)this.height);
         double var5 = Math.round(db.minecraft.UP().lP());
         axR var7 = new axR();
         var7.B(var4.x());
         var7.C(var5);
         var7.D(var4.y());
         var7.a(new axP());
         var7.bmo();
         var7.bmp()
            .a(
               var7.bmp().a(net.badlion.a.ayv.TYPE).equals("Singleplayer") ? net.badlion.a.ayv.WORLD_DIMENSION : net.badlion.a.ayv.SERVER_DIMENSION,
               this.Fw.bka()
            );
         db.getInstance().fI().a(new mn(var7), true);
      }

      return super.n(var1, var2, var3);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      return this.H(var1, var2);
   }

   @Override
   public boolean aj(int var1) {
      if (this.Fx == null) {
         this.Fx = new Vector2i(this.Bm(), this.Bn());
      }

      float var2 = var1 > 0 ? 1.1F : 0.9F;
      this.Fw.dz(this.Fw.bjX() * var2);
      return true;
   }

   @Override
   public void tick() {
      super.tick();
      this.Fw.bjY().update();
   }

   @Override
   public void rE() {
      super.rE();
      this.Fw.bjY().cleanUp();
   }

   public mo a(net.badlion.clientcommon.util.ac<Vector2ic> var1) {
      this.Fy = var1;
      return this;
   }
}
