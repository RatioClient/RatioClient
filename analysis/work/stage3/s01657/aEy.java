package net.badlion.a;
import mc.*;

import org.joml.Vector3f;
import org.joml.Vector4f;

public class aEy extends aEr {
   private String key;
   private final aNM aAQ;
   private final aDl cxx;
   private aEA[] cxJ;

   public aEy(aNM var1, aDl var2) {
      this.aAQ = var1;
      this.cxx = var2;
      if (this.aAQ.bHH() != null) {
         this.cxJ = new aEA[this.aAQ.bHH().btO()];
      }
   }

   private aEA bvQ() {
      if (this.aAQ.bHH() == null) {
         return new aEA(this.bvB() + "_gui", "blc/textures/cosmetics/shield/shield_" + this.aAQ.bru() + "_gui");
      } else {
         for (int var1 = 0; var1 < this.aAQ.bHH().btO(); var1++) {
            if (this.cxJ[var1] == null) {
               String var2 = this.bvB() + "-" + var1 + "_gui";
               if (aCX.csB) {
                  this.cxJ[var1] = new aEA(this.bvB() + "_gui", "blc/textures/cosmetics/shield/" + this.aAQ.bru() + "/gui/shield_" + this.aAQ.bru(), var1);
               } else {
                  this.cxJ[var1] = new aEA(var2, "blc/textures/cosmetics/shield/" + this.aAQ.bru() + "/gui/shield_" + this.aAQ.bru() + "-" + var1, var1);
               }
            }
         }

         short var3 = 1;
         if (this.aAQ.bHH().btN()) {
            switch (this.aAQ.bru()) {
               case 1:
               case 6:
                  var3 = 100;
                  break;
               case 2:
                  var3 = 200;
            }
         }

         int var4 = this.ap(this.aAQ.bHH().btO(), this.aAQ.bHH().bHx() * var3);
         if (var4 < 0 || var4 >= this.cxJ.length) {
            var4 = 0;
         }

         return this.cxJ[var4];
      }
   }

   protected String bvB() {
      if (this.key == null) {
         this.key = db.getInstance().eY().a(this.aAQ);
      }

      return this.key;
   }

   protected int ap(int var1, int var2) {
      long var3 = this.ckq / var2;
      int var5 = var1 - 1;
      if (var5 == 0) {
         return 0;
      } else {
         int var6 = (int)(var3 % var5 + var5) % var5;
         if (var6 >= var1) {
            var6 = var1 - 1 - (var6 - (var1 - 1));
         }

         return var6;
      }
   }

   @Override
   public boolean a(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4, aCU var5) {
      if (!this.cxx.bum()) {
         return false;
      } else {
         aDg var6 = aDg.fromGlobalData(var5.bry());
         if (var6 == aDg.BACK) {
            return false;
         } else {
            this.a(var3);
            if (var3 != net.badlion.clientcommon.util.aV.GUI) {
               if (this.aAQ.bHR() && db.getInstance().fr().is1_17AndUp()) {
                  db.jc.adB();
               }

               if (!var4 && !db.getInstance().eY().Q(var5)) {
                  return false;
               }

               db.iW.adY();
               db.iW.adW();
               db.iW.adZ();
               db.iW.aes();
               db.iW.aei();
               aOg var7 = this.cxx.bup().bIw();
               if (var7 != null) {
                  double var8;
                  if (var6 == aDg.ARM) {
                     var8 = var7.bIK() * 2.0;
                  } else {
                     var8 = var7.bIL() * 2.0;
                  }

                  db.iW.y(var8, var8, var8);
               }

               if (var3 == net.badlion.clientcommon.util.aV.THIRD_PERSON_LEFT_HAND) {
                  db.iW.r(-1.0F, 1.0F, 1.0F);
               }

               boolean var11 = this.aAQ.bHO();
               int var9 = this.aAQ.bHP();
               if (var11 && var9 != 0) {
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               }

               aDC.cvy = true;
               this.cxx.a(0, true, var5);
               if (var11) {
                  aFG.c(var5, var9);
                  this.cxx.a(0, true, var5);
                  aFG.bvf();
               }

               aDC.cvy = false;
               aCZ var10 = var1.Zr();
               db.getInstance().eY().bso().a(var10, var5, this.aAQ.bHy(), aDg.ARM, var3, var1.YH() > 0);
               db.iW.aet();
            } else {
               if (!db.getInstance().eY().a(this.bvQ())) {
                  return false;
               }

               db.iW.adZ();
               db.iW.adT();
               gI.b(-1.0F, -1.0F, 0.0F, 0.0F, 2.0F, 2.0F);
            }

            return true;
         }
      }
   }

   @Override
   public boolean b(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4, aCU var5) {
      if (!this.cxx.bum()) {
         return false;
      } else {
         aDg var6 = aDg.fromGlobalData(var5.bry());
         if (var6 == aDg.BACK) {
            return false;
         } else if (var3 != net.badlion.clientcommon.util.aV.GUI) {
            return !var4 ? db.getInstance().eY().Q(var5) : true;
         } else {
            return db.getInstance().eY().a(this.bvQ());
         }
      }
   }

   @Override
   protected void a(net.badlion.clientcommon.util.aV var1) {
      aOg var2 = this.cxx.bup().bIw();
      aOf var3 = null;
      if (var1.isFirstPerson()) {
         db.iW.s(var1 == net.badlion.clientcommon.util.aV.FIRST_PERSON_RIGHT_HAND ? -2.0F : -1.33F, -2.0F, -1.0F);
         var3 = var2.bIM();
      } else if (var1.isThirdPerson()) {
         var3 = var2.bIN();
      }

      if (var2.bIR()) {
         db.iW.z(0.0, 0.0, -0.025);
      }

      if (var3 != null) {
         if (db.getInstance().fr() == aBS.v1_12) {
            db.iW.z(0.0, 0.0, -0.05);
         }

         Vector3f var4 = var3.bIH();
         if (var4 != null) {
            db.iW.s(var4.x, var4.y, var4.z);
         }

         Vector4f var5 = var3.bII();
         if (var5 != null && var5.w != 0.0F) {
            db.iW.A(var5.w, var5.x, var5.y, var5.z);
         }

         Vector3f var6 = var3.bIJ();
         if (var6 != null) {
            db.iW.r(var6.x, var6.y, var6.z);
         }
      }

      if (var1.isThirdPerson()) {
         if (db.getInstance().fr().is1_12AndUp()) {
            db.iW.s(0.0F, 0.0F, var2.bIP());
            if (!var2.bIR()) {
               db.iW.A(var2.bIO(), 0.0F, 5.0F, 0.0F);
            }
         }
      } else if (var1.isFirstPerson()) {
         db.iW.r(1.5F, 1.5F, 1.5F);
      } else if (var1 == net.badlion.clientcommon.util.aV.NONE) {
         db.iW.s(0.0F, 1.0F, 0.0F);
      } else if (var1 == net.badlion.clientcommon.util.aV.GUI) {
         if (db.getInstance().fr().is1_12AndUp()) {
            db.iW.r(2.0F, 2.0F, 1.0F);
         }

         db.iW.A(180.0F, 1.0F, 0.0F, 0.0F);
      }
   }

   @Override
   public void bvM() {
      aEA var1 = this.bvQ();
      if (this.aAQ.bHH() != null) {
         for (aEA var5 : this.cxJ) {
            db.jl.ad(var5.key, var5.bvR());
         }
      } else {
         db.jl.ad(var1.key, var1.bvR());
      }
   }
}
