package net.badlion.a;
import mc.*;

public class Ag<T extends Ag<?>> extends Ay<T> {
   private final wG XE;
   private wF Ek;

   public Ag(wG var1, wF var2) {
      this.bT("settings-container-settingscategory");
      this.XE = var1;
      this.Ek = var2;
      this.d(
         new zu[]{
            ((Ah)new Ah(var2.getName()).bT("mods-container-mod-text")).bT("smm-mods-container-mod-text"),
            ((Ae)((Ae)new Ae(var2.getTexture()).bT("mods-container-mod-icon")).bT("smm-mods-container-mod-icon")).bx(true).a(Ae.a.BOTH)
         }
      );
      this.a(new Kc[]{Kc.MOUSE_CLICK});
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2)) {
         this.XE.a(false, this.Ek);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   public wF BW() {
      return this.Ek;
   }
}
