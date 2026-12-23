package net.badlion.a;
import mc.*;

public class FU extends FT<FU> {
   private boolean agS;

   public FU(nc var1, Yq var2, net.badlion.clientcommon.util.bo var3, String var4) {
      super(var1, var2, var3, var4);
      YC var5 = db.getInstance().getModProfileManager();
      boolean var6 = false;
      boolean var7 = false;
      if (!db.getInstance().fu().a(var2)) {
         if (var2 instanceof net.badlion.clientcommon.mods.render.aB || var5.aok().containsKey(var2.getClass())) {
            var6 = true;
         } else if (var5.v((Class<? extends Yq>)var2.getClass()) && !db.getInstance().fu().c(var2)) {
            var7 = true;
         }
      }

      this.d(
         new zu[]{
            ((Ae)new Ae(var2.getIconTextureKey()).bT(var4 + "-mods-container-mod-icon")).bx(true).a(Ae.a.BOTH),
            new Ah(var2.getDisplayName()).bT(var4 + "-mods-container-mod-text"),
            this.agY = new Aw(this.enabled, new FV(this, var2, var1)).bT(var4 + "-mods-container-mod-toggle")
         }
      );
      if (var6 || var7) {
         this.bT("row-mods-container-mod-outline");
         this.c(Kc.TICK);
      }

      this.a(new Kc[]{Kc.MOUSE_CLICK, Kc.MOUSE_HOVER});
   }

   @Override
   public void tick() {
      if (!this.agS && db.getInstance().fu().a(this.GR)) {
         this.agS = true;
         this.bU("row-mods-container-mod-outline");
         this.nx();
      }
   }
}
