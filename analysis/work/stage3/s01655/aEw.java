package net.badlion.a;
import mc.*;

import java.util.HashSet;

public class aEw extends aEz {
   protected int frames;
   protected int delay;
   protected aCW cxL;

   public aEw(aNM var1, aDl var2) {
      super(var1, var2);
      this.frames = var1.bHH().btO();
      this.delay = var1.bHH().bHx();
      this.cxL = new aCW(var1.bru(), var1.buI());
   }

   private boolean lE(String var1) {
      boolean var2 = true;
      if (!aCX.csB) {
         for (int var3 = 0; var3 < this.frames; var3++) {
            String var4 = this.bvB() + "-" + var1 + "-" + var3;
            if (!db.jl.md(var4)) {
               var2 = false;
               break;
            }
         }
      } else {
         var2 = db.jl.md(this.bvB() + "-" + var1);
      }

      return var2;
   }

   protected int ap(int var1, int var2) {
      return (int)(this.ckq / var2 % var1);
   }

   @Override
   public boolean aq(Vg var1) {
      if (var1.m(aEp.cxB)) {
         return this.lE("stone");
      } else if (var1.m(aEp.bGt)) {
         return this.lE("iron");
      } else if (var1.m(aEp.cxC)) {
         return this.lE("gold");
      } else if (var1.m(aEp.cxD)) {
         return this.lE("diamond");
      } else {
         return var1.m(aEp.cxE) ? this.lE("netherite") : this.lE("wood");
      }
   }

   @Override
   protected aEA c(Vg var1, boolean var2) {
      HashSet var3 = new HashSet();
      int var4 = this.ap(this.frames, this.delay);
      aEA var5 = super.c(var1, false);
      var3.add(var5.key);
      if (!aCX.csB) {
         var5 = new aEA(var5.key + "-" + var4, var5.path + "_" + var4);
      } else {
         var5 = new aEA(var5.key, var5.path, var4);
      }

      var3.add(var5.key);
      if (var2) {
         boolean var6 = this.bvE().bHE() == aNT.LINEAR;
         db.jl.a(var5.key, var5.bvR(), var6, var6);
      }

      db.getInstance().eY().a(this.cxL, var3);
      return var5;
   }

   @Override
   protected aEA ap(Vg var1) {
      int var2 = this.ap(this.frames, this.delay);
      aEA var3 = super.ap(var1);
      return !aCX.csB ? new aEA(var3.key, var3.path + "_" + var2) : new aEA(var3.key, var3.path, var2);
   }

   @Override
   protected void c(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4) {
      if (!var4) {
         db.iW.adW();
      }

      aOb var5 = this.bvF().bup().bIA();
      if (var5 != null) {
         this.bvF().hT(this.ap(var5.btO(), var5.bHx()));
      } else {
         this.bvF().bun();
      }

      if (!var4) {
         db.iW.adV();
      }
   }

   @Override
   protected void bvH() {
      db.iW.A(-60.0F, 0.0F, 0.0F, 1.0F);
      db.iW.A(-90.0F, 0.0F, 1.0F, 0.0F);
      db.iW.s(0.0F, 0.25F, -0.25F);
   }

   @Override
   protected void bvI() {
      db.iW.A(-90.0F, 0.0F, 1.0F, 0.0F);
      db.iW.A(-45.0F, 1.0F, 0.0F, 0.0F);
      db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
      db.iW.s(0.0F, 0.25F, 0.0F);
   }

   @Override
   protected void bvJ() {
      db.iW.s(0.0F, 1.0F, 0.0F);
   }

   @Override
   protected void bvK() {
      db.iW.s(0.0F, 2.35F, 0.0F);
      db.iW.A(225.0F, 1.0F, 0.0F, 0.0F);
      db.iW.y(2.5, 2.5, 2.5);
   }

   @Override
   public boolean bvD() {
      return this.bvF().bum();
   }
}
