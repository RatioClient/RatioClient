package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class Ar extends Aq<Ar> {
   private final Function<Boolean, Boolean> Ye;
   private net.badlion.clientcommon.util.co<Boolean> Yf;
   public boolean value;
   private final boolean Yg;
   private net.badlion.clientcommon.util.cx<Boolean> Ln;

   public Ar(MutableBoolean var1) {
      this(var1, false);
   }

   public Ar(MutableBoolean var1, boolean var2) {
      this(new As(var1), var1.isTrue(), var2);
      this.bT("checkbox");
   }

   public Ar(Function<Boolean, Boolean> var1, boolean var2) {
      this(var1, var2, false);
   }

   public Ar(Function<Boolean, Boolean> var1, boolean var2, boolean var3) {
      this.Ye = var1;
      this.value = var2;
      this.bT("checkbox");
      this.Yg = var3;
   }

   @Override
   public void onClick() {
      boolean var1 = !this.value;
      Boolean var2 = (Boolean)this.Ye.apply(var1);
      if (var2 != null) {
         var1 = var2;
      }

      this.value = var1;
      if (this.Ln != null) {
         this.Ln.update(this.value);
      }
   }

   @Override
   public void a(IR var1) {
      boolean var2 = this.value;
      if (this.Yf != null) {
         var2 = this.Yf.get();
      }

      gM var3 = this.nv();
      if (!var2 || this.Yg) {
         String var4 = this.Yg ? gP.vb.nz() : gP.uZ.nz();
         if (db.jl.md(var4)) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            gI.a(this.x, this.y, this.width, this.height, var4);
         }
      }

      if (var2) {
         gI.b(this.x, this.y, this.width, this.height, 5.0F, var3.getColor());
         String var5 = this.Yg ? gP.vc.nz() : gP.va.nz();
         if (db.jl.md(var5)) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            gI.a(this.x, this.y, this.width, this.height, var5);
         }
      }
   }

   public boolean getValue() {
      return this.value;
   }

   public Ar f(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.Yf = var1;
      return this;
   }

   public Ar e(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.Ln = var1;
      return this;
   }
}
