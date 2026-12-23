package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class Au extends Aq<Au> {
   private MutableBoolean Yi;
   private net.badlion.clientcommon.util.cx<MutableBoolean> Ln;
   private final aND Yj = new aND(0.0F, 10.0F);
   private final aND Yk = new aND(0.0F, 10.0F);
   private boolean Yl;

   public Au() {
      this(new MutableBoolean(false));
   }

   public Au(MutableBoolean var1) {
      this(var1, null);
   }

   public Au(MutableBoolean var1, net.badlion.clientcommon.util.cx<MutableBoolean> var2) {
      this.Yi = var1;
      this.Ln = var2;
      float var3 = this.Yi.booleanValue() ? 1.0F : 0.0F;
      this.Yj.h(var3);
      this.Yj.g(var3);
      this.c(Kc.MOUSE_HOVER);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      gM var2 = this.nv();
      Jn var3 = var2.ot();
      this.Yj.update();
      this.Yk.update();
      byte var4 = 12;
      float var5 = this.width - var4;
      float var6 = this.height - var4;
      aCN var7 = var3.Jt().c(var3.Js(), this.Yj.bHo());
      aCN var8 = var3.Jd().c(var3.Jp(), this.Yk.bHo());
      aCN var9 = var3.Jq().c(var3.Jr(), this.Yk.bHo());
      aCN var10 = var8.c(var9, this.Yj.bHo());
      if (this.Yi instanceof net.badlion.clientcommon.util.az) {
         net.badlion.clientcommon.util.az var11 = (net.badlion.clientcommon.util.az)this.Yi;
         if (var11.bBu()) {
            if (this.Yi.booleanValue()) {
               var7 = var3.Ju();
            } else {
               var7 = var3.Jv();
            }

            var10 = var7;
         }
      }

      gI.b(this.x + var4 / 2.0F, this.y + var4 / 2.0F, var5, var6, var6 / 2.0F, var7);
      Jg var12 = new Jg(3.0F, var10, this.height / 2.0F + 1.0F);
      gI.a(this.x, this.y, this.width, this.height, var12);
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Yl = false;
      } else {
         this.Yl = this.H(var1, var2);
      }

      this.Yk.g(this.Yl ? 1.0F : 0.0F);
      return this.Yl;
   }

   @Override
   public void onClick() {
      this.Yi.setValue(this.Yi.isFalse());
      if (this.Ln != null) {
         this.Ln.update(this.Yi);
      }

      this.Yj.g(this.Yi.booleanValue() ? 1.0F : 0.0F);
   }

   public void L(MutableBoolean var1) {
      this.Yi = var1;
      this.Yj.g(this.Yi.booleanValue() ? 1.0F : 0.0F);
   }

   public Au f(net.badlion.clientcommon.util.cx<MutableBoolean> var1) {
      this.Ln = var1;
      return this;
   }

   public boolean tl() {
      return this.Yl;
   }
}
