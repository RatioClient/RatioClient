package net.badlion.a;
import mc.*;

public class FW extends FT<FW> {
   protected Ab<?> aha;
   protected Ae<?> CF;

   public FW(Yq var1, net.badlion.clientcommon.util.bo var2, String var3) {
      this(null, var1, var2, var3);
   }

   public FW(nc var1, Yq var2, net.badlion.clientcommon.util.bo var3, String var4) {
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

      if (var6 || var7) {
         this.c(Kc.TICK);
      }

      if (var1 == null) {
         yM var8 = db.getInstance().fI().r(nc.rb());
         if (var8 instanceof nc) {
            var1 = (nc)var8;
         }
      }

      this.a(var1, var3, var4, var6, var7);
   }

   protected void a(nc var1, net.badlion.clientcommon.util.bo var2, String var3, boolean var4, boolean var5) {
      boolean var6 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowModFavoriteButtons().booleanValue();
      AJ var7 = null;
      if (var6) {
         var7 = (AJ)new AJ(gP.vy, gP.vx, var2.getName().equals("Favorites"), new FX(this, var2)).bT("mods-container-mod-favorite");
      }

      this.d(
         new zu[]{
            ((Ah)new Ah(this.GR.getDisplayName()).bT("mods-container-mod-text")).bT(var3 + "-mods-container-mod-text"),
            !var4 && !var5
               ? null
               : (
                  this.aha = new Ab<Ab<Ab<?>>>()
                     .bT("mods-container-mod-text-new-container")
                     .d(new zu[]{new Ah(var4 ? LC.b("New") : LC.b("Updated")).bT("mods-container-mod-text-new")})
               ),
            this.CF = new Ae<Ae<Ae<Ae<Ae<Ae<?>>>>>>(this.GR.getIconTextureKey())
               .bT("mods-container-mod-icon")
               .bT(var3 + "-mods-container-mod-icon")
               .bx(true)
               .a(Ae.a.BOTH)
               .O(!var4 && !var5 ? 0.0F : -15.0F),
            new zt()
               .bT("mods-container-new-toggle-anchor")
               .d(new zu[]{var7, this.agY = new Aw(this.enabled, new FY(this, var1)).bT("mods-container-mod-toggle").bT(var3 + "-mods-container-mod-toggle")}),
            new II(this.GR.getDescription()).a(IJ.a.MOUSE_BOTTOM)
         }
      );
      if (var6) {
         this.agY.R(24.0F);
      } else {
         this.agY.od();
      }
   }

   @Override
   public void tick() {
      if (this.aha != null && db.getInstance().fu().a(this.GR)) {
         this.aha.rE();
         this.x(this.aha);
         this.aha = null;
         this.CF.O(0.0F);
         this.Bl();
      }
   }
}
