package net.badlion.a;
import mc.*;

public class FZ<T extends FZ<?>> extends Ay<T> {
   private final nc ahc;
   private final Ys agJ;
   private final FN ahd;

   public FZ(Ys var1, nc var2, FN var3, boolean var4) {
      this.bT("settings-container-settingscategory");
      this.agJ = var1;
      this.ahc = var2;
      this.ahd = var3;
      this.d(
         new zu[]{
            new Ah(var3.mq()).bT("mods-container-mod-text settings-container-text"),
            var4
               ? ((Ab)new Ab().bT("mods-container-mod-text-new-container")).d(new zu[]{new Ah(LC.b("New Features")).bT("mods-container-mod-text-new")})
               : null,
            ((Ae)new Ae(var3.getTextureKey()).bT("mods-container-mod-icon")).bx(true).a(Ae.a.BOTH)
         }
      );
      this.a(new Kc[]{Kc.MOUSE_CLICK});
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2)) {
         this.agJ.setCurrentCategoryShown(this.ahd.mq());
         this.ahc.d(this.agJ);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   public FN EN() {
      return this.ahd;
   }
}
