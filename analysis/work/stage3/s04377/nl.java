package net.badlion.a;
import mc.*;

public class nl extends FW {
   private AJ<?> GU;

   public nl(nc var1, Yq var2, net.badlion.clientcommon.util.bo var3) {
      this(false, var1, var2, var3);
   }

   public nl(boolean var1, nc var2, Yq var3, net.badlion.clientcommon.util.bo var4) {
      super(var2, var3, var4, db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue() ? "blc4-compact" : "blc4");
      if (var3 instanceof YL) {
         this.agY.bj(true);
      }

      if (var1) {
         this.x(this.GU);
         this.GU = null;
      }

      if (var3 instanceof ais && asw.isOnSkyblock()) {
         this.bV("skyblock-mod-glow");
         this.a(new Jc().a(Jd.NEW_USER));
      }
   }

   @Override
   protected void a(nc var1, net.badlion.clientcommon.util.bo var2, String var3, boolean var4, boolean var5) {
      this.d(
         new zu[]{
            new zt()
               .bT("lite-mods-container-anchor")
               .d(new zu[]{((Ah)new Ah(this.GR.getDisplayName()).bT("mods-container-mod-text")).bT(var3 + "-mods-container-mod-text")}),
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
            this.c(var2),
            new II(this.GR.getDescription()).a(IJ.a.MOUSE_BOTTOM)
         }
      );
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      boolean var4 = this.H(var1, var2);
      boolean var5 = this.getCategory().getName().equals("Favorites");
      if (this.GU != null && var4 == this.GU.isHidden()) {
         this.GU.bj(!var4 && !var5);
         this.GU.nL();
      }

      return super.d(var1, var2, var3);
   }

   protected zt c(net.badlion.clientcommon.util.bo var1) {
      String var2 = "blc4";
      if (db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
         var2 = var2 + "-compact";
      }

      zt var3 = new zt().bT(var2 + "-mods-container-anchor").d(new zu[]{this.agY = new Aw(this.enabled, var1x -> {
         this.GR.setEnabled(var1x.getValue());
         if (this.GV != null) {
            this.GV.sa();
            this.GV.sh();
         }
      }).bT(var2 + "-mods-container-mod-toggle"), this.GU = new AJ<AJ<AJ<?>>>(gP.vy, gP.vx, var1.getName().equals("Favorites"), () -> {
         var1.w(this.GR);
         String var2x = var1.getName().equals("Favorites") ? "Default" : "Favorites";
         net.badlion.clientcommon.util.bo var3x = db.getInstance().getWrapper().getActiveModProfile().getModCategories().my(var2x);
         var3x.u(this.GR);
         this.GR.setFavorite("Favorites".equals(var3x.getName()));
         this.GV.sa();
         this.GV.sh();
      }).bT(var2 + "-mods-container-mod-favorite").bj(!var1.getName().equals("Favorites"))});
      if (this.enabled.bBu()) {
         this.agY.y(new II(LC.translate(this.GR.getForceReason())).a(IJ.a.UP).cC(true));
      }

      return var3;
   }

   @Override
   protected void cQ() {
      super.cQ();
      if (this.dd != null && this.dd.Ii()) {
         db.getInstance().fu().S(this.Bp());
         this.a(null);
      }
   }
}
