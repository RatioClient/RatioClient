package net.badlion.a;
import mc.*;

public abstract class FT<T extends FT<?>> extends Ay<T> {
   protected nc GV;
   protected final Yq GR;
   private net.badlion.clientcommon.util.bo GS;
   protected final net.badlion.clientcommon.util.az enabled;
   protected Aw agY;

   public FT(nc var1, Yq var2, net.badlion.clientcommon.util.bo var3, String var4) {
      this.bT(var4 + "-mods-container-mod");
      this.GV = var1;
      this.GR = var2;
      this.GS = var3;
      this.enabled = new net.badlion.clientcommon.util.az(var2.isEnabled());
      if (var2.isForceDisabled()) {
         this.enabled.Z(false);
      } else if (var2.isForceEnabled()) {
         this.enabled.Z(true);
      }

      this.a(new Kc[]{Kc.MOUSE_CLICK});
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2) && (this.agY.isHidden() || !this.agY.H(var1, var2))) {
         if (this.GV == null) {
            yM var4 = db.getInstance().fI().k(nc.rb());
            if (var4 instanceof nc) {
               this.GV = (nc)var4;
            }
         }

         yM var5;
         if (this.GR instanceof Yp && (var5 = ((Yp)this.GR).CU()) != null) {
            db.getInstance().fI().o(nc.rb());
            db.getInstance().fI().c(var5, true);
         } else {
            this.cQ();
         }

         this.qa();
         db.getInstance().fI().o(net.badlion.a.ne.class);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   private void qa() {
      db.getInstance().fn().a(No.CLIENT_INSIDE_MODS_OPEN, new Np().d("openedModName", this.GR.getName()).Qr());
   }

   protected void cQ() {
      this.GV.e(this.GR, "");
   }

   public Yq sy() {
      return this.GR;
   }

   public net.badlion.clientcommon.util.bo getCategory() {
      return this.GS;
   }

   public void e(net.badlion.clientcommon.util.bo var1) {
      this.GS = var1;
   }
}
