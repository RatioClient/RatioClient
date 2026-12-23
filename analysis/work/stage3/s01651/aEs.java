package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.HashSet;

public class aEs extends aEt {
   protected aEA[] cxJ = new aEA[this.bvE().bHH().btO()];
   protected aEA[] cxK = new aEA[this.bvE().bHH().btO()];
   protected aCW cxL;

   public aEs(aNM var1, aDl var2) {
      super(var1, var2);
      this.cxL = new aCW(var1.bru(), var1.buI());
   }

   protected int ap(int var1, int var2) {
      int var3 = var1 * 2 - 1;
      int var4 = (int)(this.ckq / var2) % (var3 - 1);
      if (var4 >= var1) {
         var4 = var1 - 1 - (var4 - (var1 - 1));
      }

      return var4;
   }

   @Override
   protected aEA c(Vg var1, boolean var2) {
      HashSet var3 = new HashSet();
      String var4 = this.bvB();
      String var5 = "blc/textures/cosmetics/bow/" + this.bvE().bru() + "/bow";
      boolean var6 = this.bvE().bHE() == aNT.LINEAR;
      if (var2) {
         db.jl.a(var4, var5 + aCX.getExtension(), var6, var6);
      }

      var3.add(var4);

      for (int var7 = 0; var7 < this.bvE().bHH().btO(); var7++) {
         aEA var8 = this.cxJ[var7];
         if (!aCX.csB) {
            boolean var9 = false;
            if (var8 == null) {
               var4 = this.bvB() + "-" + var7;
               this.cxJ[var7] = var8 = new aEA(var4, var5 + "_" + var7, var7);
               var3.add(var4);
               var9 = true;
            } else {
               var3.add(this.cxJ[var7].key);
               if (!db.jl.md(var8.key)) {
                  var9 = true;
               }
            }

            if (var2 && var9) {
               db.jl.a(var8.key, var8.path + ".png", var6, var6);
            }
         } else {
            var4 = this.bvB() + "-anim";
            var3.add(var4);
            if (var8 == null) {
               this.cxJ[var7] = var8 = new aEA(var4, var5 + "-anim", var7);
            }

            if (var2 && !db.jl.md(var8.key)) {
               db.jl.a(var8.key, var8.bvR(), var6, var6);
            }
         }
      }

      db.getInstance().eY().a(this.cxL, var3);
      return super.c(var1, true);
   }

   @Override
   protected aEA ap(Vg var1) {
      if (!aCX.csB) {
         for (int var2 = 0; var2 < this.bvE().bHH().btO(); var2++) {
            if (this.cxK[var2] == null) {
               String var3 = this.bvB() + "-" + var2 + "-gui";
               this.cxK[var2] = new aEA(var3, "blc/textures/cosmetics/bow/" + this.bvE().bru() + "/bow_" + var2 + "-gui", var2);
            }
         }

         int var4 = this.ap(this.bvE().bHH().btO(), this.bvE().bHH().bHx());
         return this.cxK[var4];
      } else {
         return new aEA(this.bvB() + "-gui", "blc/textures/cosmetics/bow/" + this.bvE().bru() + "/bow-gui");
      }
   }

   @Override
   public boolean aq(Vg var1) {
      boolean var2 = true;
      boolean var3 = false;

      for (aEA var7 : this.cxJ) {
         if (var7 == null) {
            var3 = true;
            break;
         }

         if (!db.getInstance().eY().a(this.cxL, var7.key)) {
            var3 = true;
            break;
         }

         if (!db.jl.md(var7.key)) {
            var2 = false;
            break;
         }
      }

      if (var3) {
         var2 = false;
         Arrays.fill(this.cxJ, null);
         this.c(var1, true);
      }

      return var2;
   }

   @Override
   protected void c(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4) {
      if (!var4) {
         db.iW.adW();
      }

      this.a(var1, var2, var4);
      int var5 = this.ap(this.bvE().bHH().btO(), this.bvE().bHH().bHx());
      if (db.getInstance().eY().a(this.cxJ[var5])) {
         aDl var6 = this.bvF();
         if (ais.bhn.shouldRenderGreenBow(var2, var3, true)) {
            aDC.cvy = true;
            var6.a(var5, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.F.bnN);
            if (db.getInstance().eY().lw(this.bvB())) {
               var6.a(0, false, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.F.bnN);
            }

            aDC.cvy = false;
         } else {
            var6.hU(var5);
            if (db.getInstance().eY().lw(this.bvB())) {
               var6.t(0, false);
            }
         }
      }

      if (!var4) {
         db.iW.adV();
      }
   }

   @Override
   protected void bvN() {
      aDl var1 = this.bvF().ly("arrow_tail");
      aOb var2 = var1.bup().bIA();
      int var3 = this.ap(var2.btO(), var2.bHx());
      if (db.jl.lZ(this.cxJ[var3].key)) {
         var1.hT(var3);
         if (db.jl.lZ(this.bvB())) {
            this.bvF().ly("arrow").bun();
         }
      }
   }
}
