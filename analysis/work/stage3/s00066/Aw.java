package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class Aw extends Aq<Aw> {
   private static final aCN Yq = new aCN(-10429344);
   private static final aCN Yr = new aCN(-2342848);
   protected final aND Ys;
   protected final aND Yt;
   private net.badlion.clientcommon.util.cx<MutableBoolean> Ln;
   private MutableBoolean Yi;
   private boolean Yl;
   private net.badlion.clientcommon.util.co<Boolean> Yu;

   public Aw(MutableBoolean var1) {
      this(var1, null);
   }

   public Aw(MutableBoolean var1, net.badlion.clientcommon.util.cx<MutableBoolean> var2) {
      this.Yi = var1;
      this.Ln = var2;
      this.Ys = new aND(this.Yi.booleanValue() ? 1.0F : 0.0F, 15.0F);
      this.Yt = new aND(0.0F, 10.0F);
      this.c(Kc.MOUSE_HOVER);
      this.c(Kc.TICK);
      this.bT("toggle-switch");
   }

   @Override
   public void onClick() {
      if (!(this.Yi instanceof net.badlion.clientcommon.util.az) || !((net.badlion.clientcommon.util.az)this.Yi).bBu()) {
         this.Yi.setValue(!this.Yi.getValue());
         if (this.Ln != null) {
            this.Ln.update(this.Yi);
         }

         this.Ys.g(this.Yi.booleanValue() ? 1.0F : 0.0F);
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.Yu != null) {
         boolean var1 = this.Yu.get();
         if (this.Yi.booleanValue() != var1) {
            this.Yi.setValue(var1);
            this.Ys.g(var1 ? 1.0F : 0.0F);
         }
      }
   }

   @Override
   public void a(IR var1) {
      float var2 = (int)(this.height / 7.0F);
      float var3 = this.x;
      float var4 = this.y;
      boolean var5 = false;
      boolean var6 = this.Yi.booleanValue();
      aCN var7 = null;
      if (this.Yi instanceof net.badlion.clientcommon.util.az) {
         net.badlion.clientcommon.util.az var8 = (net.badlion.clientcommon.util.az)this.Yi;
         if (var8.bBu()) {
            var5 = true;
            if (var6) {
               var7 = Yq;
            } else {
               var7 = Yr;
            }
         }
      }

      this.Ys.update();
      this.Yt.update();
      float var16 = var3 + var2 + Math.round((this.width - this.height) * this.Ys.bHo());
      gM var9 = this.nv();
      Jo var10 = var9.ou();
      if (var10.Jx() == Aw.a.ROUNDED) {
         aCN var11 = var5 ? var7 : var10.Ic().c(var10.JA(), this.Ys.bHo());
         if (var10.Jc() == null) {
            gI.b(var3, var4, this.width, this.height, this.height / 2.0F, var11);
         } else {
            net.badlion.clientcommon.util.W.a(var10.Ic().Ay());
            db.jl.a(var10.Jc());
            gI.c(var3, var4, this.width, this.height, this.height / 2.0F);
         }

         if (var10.Jy() == null) {
            gI.b(var16, var4 + var2, this.height - var2 * 2.0F, this.height - var2 * 2.0F, (this.height - var2 * 2.0F) / 2.0F, var10.HQ());
            float var12 = this.Ys.bHo();
            gI.a(var16, var4 + var2, this.height - var2 * 2.0F, this.height - var2 * 2.0F, var11.c(aCN.csq, 1.0F - var12), gP.wj);
            gI.a(var16, var4 + var2, this.height - var2 * 2.0F, this.height - var2 * 2.0F, var11.c(aCN.csq, var12), gP.wk);
         } else {
            net.badlion.clientcommon.util.W.a(var10.HQ().Ay());
            db.jl.a(var10.Jy());
            gI.c(var16, var4 + var2 * 2.0F, this.height - var2 * 2.0F, this.height - var2 * 2.0F, (this.height - var2 * 2.0F) / 2.0F);
         }

         aCN var17 = new aCN().K(var10.Jz()).dL(0.0F);
         aCN var13 = new aCN().K(var10.Jz());
         float var14 = 2.0F;
         Jg var15 = new Jg(var14, var17.c(var13, this.Yt.bHo()), this.height / 2.0F);
         gI.a(var3, var4, this.width, this.height, var15);
      } else if (var10.Jx() == Aw.a.SQUARE) {
         if (var10.Jc() == null) {
            gI.a(var3 + var2, var4, this.width - var2 * 2.0F, this.height, var5 ? var7 : (this.Yi.getValue() ? new aCN(-8484673) : new aCN(-9275779)), 1.0F);
         } else {
            net.badlion.clientcommon.util.W.a(var10.Ic().Ay());
            db.jl.a(var10.Jc());
            gI.a(var3 + var2, var4, 0.0F, 0.0F, this.width - var2 * 2.0F, this.height, 32.0F, 32.0F);
            gI.c(var3 + var2, var4, this.width - var2 * 2.0F, this.height, 1.0F, new aCN(-16777216));
         }

         if (var10.Jy() == null) {
            gI.a(var16, var4, this.height - var2 * 2.0F, this.height, new aCN(-1), 1.0F);
         } else {
            net.badlion.clientcommon.util.W.a(var10.HQ().Ay());
            db.jl.a(var10.Jy());
            gI.a(var16, var4, 0.0F, 0.0F, this.height - var2 * 2.0F, this.height, this.height - var2 * 2.0F, this.height);
            gI.c(var16, var4, this.height - var2 * 2.0F, this.height, 1.0F, new aCN(-1));
         }
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Yl = false;
      } else {
         this.Yl = this.H(var1, var2);
      }

      this.Yt.g(this.Yl ? 1.0F : 0.0F);
      return this.Yl;
   }

   public void c(net.badlion.clientcommon.util.cx<MutableBoolean> var1) {
      this.Ln = var1;
   }

   public void L(MutableBoolean var1) {
      this.Yi = var1;
      this.Ys.g(this.Yi.booleanValue() ? 1.0F : 0.0F);
   }

   public MutableBoolean BZ() {
      return this.Yi;
   }

   public boolean tl() {
      return this.Yl;
   }

   public Aw g(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.Yu = var1;
      return this;
   }

   public static enum a {
      ROUNDED,
      SQUARE;
   }
}
