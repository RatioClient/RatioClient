package net.badlion.a;
import mc.*;

public abstract class aEt extends aEn {
   public aEt(aNM var1, aDl var2) {
      super(var1, var2);
   }

   @Override
   protected aEA c(Vg var1, boolean var2) {
      aEA var3 = new aEA(this.bvB(), "blc/textures/cosmetics/bow/" + this.bvE().bru() + "/bow");
      if (var2) {
         boolean var4 = this.bvE().bHE() == aNT.LINEAR;
         db.jl.a(var3.key, var3.bvR(), var4, var4);
      }

      return var3;
   }

   @Override
   protected aEA ap(Vg var1) {
      return new aEA(this.bvB() + "-gui", "blc/textures/cosmetics/bow/" + this.bvE().bru() + "/bow-gui");
   }

   @Override
   public boolean aq(Vg var1) {
      return db.jl.md(this.bvB());
   }

   @Override
   protected void a(net.badlion.clientcommon.util.aV var1) {
      super.a(var1);
      if (db.getInstance().fr() == aBS.v1_7
         && var1 != net.badlion.clientcommon.util.aV.GUI
         && var1 != net.badlion.clientcommon.util.aV.PREVIEW
         && var1 != net.badlion.clientcommon.util.aV.NONE) {
         db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
         db.iW.s(0.0F, 0.0F, var1.isFirstPerson() ? 0.5F : 0.375F);
      }
   }

   @Override
   protected void bvH() {
      db.iW.A(-40.0F, 0.0F, 0.0F, 1.0F);
      db.iW.A(90.0F, 0.0F, 1.0F, 0.0F);
      db.iW.s(0.25F, 0.4F, 0.4F);
      db.iW.r(1.5F, 1.5F, 1.5F);
   }

   @Override
   protected void bvI() {
      db.iW.A(90.0F, 0.0F, 1.0F, 0.0F);
      db.iW.A(40.0F, 1.0F, 0.0F, 0.0F);
      db.iW.s(0.0F, 0.25F, 0.5F);
      db.iW.r(1.5F, 1.5F, 1.5F);
      db.iW.s(0.0F, 0.0F, db.getInstance().fr() == aBS.v1_7 ? 0.25F : -0.25F);
   }

   @Override
   protected void bvJ() {
      db.iW.s(0.0F, 0.35F, 0.5F);
      db.iW.r(1.5F, 1.5F, 1.5F);
   }

   @Override
   protected void bvK() {
      db.iW.s(0.0F, 2.25F, 0.0F);
      db.iW.A(225.0F, 1.0F, 0.0F, 0.0F);
      db.iW.r(2.25F, 2.25F, 2.25F);
   }

   @Override
   protected void c(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4) {
      this.a(var1, var2, var4);
      if (ais.bhn.shouldRenderGreenBow(var2, var3, true)) {
         aDC.cvy = true;
         this.bvF().a(0, true, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.F.bnN);
         aDC.cvy = false;
      } else {
         super.c(var1, var2, var3, var4);
      }
   }

   protected void a(UP var1, Vg var2, boolean var3) {
      int var4 = var1 != null ? this.a(var1, var2) : 0;
      float var5 = this.hW(var4) + this.bvE().bHA().bHV();
      aDl var6 = this.bvF().ly("string");
      if (db.jl.lZ(this.bvB())) {
         var6.hT(var4);
         if (var4 != 0) {
            if (var3) {
               db.iW.matrixMode(5888);
            }

            db.iW.aes();
            db.iW.s(0.0F, 0.0F, -var5);
            this.bvN();
            db.iW.aet();
            if (var3) {
               db.iW.matrixMode(5890);
            }
         }
      }
   }

   protected float hW(int var1) {
      float var2 = 0.625F;
      if (var1 == 1) {
         var2 = 0.5F;
      } else if (var1 == 2) {
         var2 = 0.3125F;
      } else if (var1 == 3) {
         var2 = 0.125F;
      }

      return var2;
   }

   private int a(UP var1, Vg var2) {
      ahV var3 = db.getInstance().fC().wr();
      if (var3 != null && var3.aBO() != null && var3.aBO().aBH().dP()) {
         var1 = (UP)db.minecraft.Vj();
      }

      if (var1.YH() > 0) {
         int var4 = var2.kC().a(var2, var1) - var1.YH();
         if (var4 >= 18) {
            return 3;
         }

         if (var4 > 13) {
            return 2;
         }

         if (var4 > 0) {
            return 1;
         }
      }

      return 0;
   }

   public void bvO() {
      if (db.getInstance().eY().a(this.c(null, true))) {
         this.bvP();
         this.bvN();
      }
   }

   protected abstract void bvN();

   protected void bvP() {
      aNO var1 = this.bvE().bHA();
      float var2 = var1.bHX();
      db.iW.A(-45.0F, 1.0F, 0.0F, 0.0F);
      db.iW.A(-90.0F, 0.0F, 1.0F, 0.0F);
      db.iW.r(11.734834F * var2, 11.734834F * var2, 11.734834F * var2);
      db.iW.s(0.0F, 0.0F, var1.bHW());
   }

   @Override
   public boolean bvD() {
      return super.bvD() && this.aq(null);
   }
}
