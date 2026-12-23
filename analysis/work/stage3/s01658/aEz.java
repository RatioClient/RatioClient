package net.badlion.a;
import mc.*;

public class aEz extends aEn {
   public aEz(aNM var1, aDl var2) {
      super(var1, var2);
   }

   @Override
   protected aEA c(Vg var1, boolean var2) {
      String var3 = this.bvB();
      aNM var5 = this.bvE();
      int var6 = var5.bru();
      aEA var4;
      if (var1.m(aEp.cxB)) {
         var4 = new aEA(var3 + "-stone", "blc/textures/cosmetics/sword/" + var6 + "/stone");
      } else if (var1.m(aEp.bGt)) {
         var4 = new aEA(var3 + "-iron", "blc/textures/cosmetics/sword/" + var6 + "/iron");
      } else if (var1.m(aEp.cxC)) {
         var4 = new aEA(var3 + "-gold", "blc/textures/cosmetics/sword/" + var6 + "/gold");
      } else if (var1.m(aEp.cxD)) {
         var4 = new aEA(var3 + "-diamond", "blc/textures/cosmetics/sword/" + var6 + "/diamond");
      } else if (var1.m(aEp.cxE)) {
         var4 = new aEA(var3 + "-netherite", "blc/textures/cosmetics/sword/" + var6 + "/netherite");
      } else {
         var4 = new aEA(var3 + "-wood", "blc/textures/cosmetics/sword/" + var6 + "/wood");
      }

      if (var2) {
         boolean var7 = var5.bHE() == aNT.LINEAR;
         db.jl.a(var4.key, var4.bvR(), var7, var7);
      }

      return var4;
   }

   @Override
   protected aEA ap(Vg var1) {
      String var2 = this.bvB();
      int var3 = this.bvE().bru();
      if (var1.m(aEp.cxB)) {
         return new aEA(var2 + "-stone-gui", "blc/textures/cosmetics/sword/" + var3 + "/gui/stone");
      } else if (var1.m(aEp.bGt)) {
         return new aEA(var2 + "-iron-gui", "blc/textures/cosmetics/sword/" + var3 + "/gui/iron");
      } else if (var1.m(aEp.cxC)) {
         return new aEA(var2 + "-gold-gui", "blc/textures/cosmetics/sword/" + var3 + "/gui/gold");
      } else if (var1.m(aEp.cxD)) {
         return new aEA(var2 + "-diamond-gui", "blc/textures/cosmetics/sword/" + var3 + "/gui/diamond");
      } else {
         return var1.m(aEp.cxE)
            ? new aEA(var2 + "-netherite-gui", "blc/textures/cosmetics/sword/" + var3 + "/gui/netherite")
            : new aEA(var2 + "-wood-gui", "blc/textures/cosmetics/sword/" + var3 + "/gui/wood");
      }
   }

   @Override
   public boolean aq(Vg var1) {
      String var2 = this.bvB();
      if (var1.m(aEp.cxB)) {
         return db.jl.md(var2 + "-stone");
      } else if (var1.m(aEp.bGt)) {
         return db.jl.md(var2 + "-iron");
      } else if (var1.m(aEp.cxC)) {
         return db.jl.md(var2 + "-gold");
      } else if (var1.m(aEp.cxD)) {
         return db.jl.md(var2 + "-diamond");
      } else {
         return var1.m(aEp.cxE) ? db.jl.md(var2 + "-netherite") : db.jl.md(var2 + "-wood");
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
      db.iW.s(0.0F, 0.25F, 0.0F);
   }

   @Override
   protected void bvJ() {
      db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
      db.iW.s(0.0F, 1.0F, 0.0F);
   }

   @Override
   protected void bvK() {
      db.iW.s(0.0F, 2.35F, 0.0F);
      db.iW.A(225.0F, 1.0F, 0.0F, 0.0F);
      db.iW.y(2.5, 2.5, 2.5);
   }
}
