package net.badlion.a;
import mc.*;

public class nm extends Ay<nm> {
   private final nc GV;
   private final ayS GW;
   protected AJ<?> GU;
   protected Ae<?> CF;

   public nm(nc var1, ayS var2) {
      this.GV = var1;
      this.GW = var2;
      String var3 = "blc4-mods-container-mod-section";
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
         var3 = "blc4-compact-mods-container-mod-section";
      }

      this.bT(var3);
      this.d(var1);
   }

   protected void d(nc var1) {
      String var2 = "blc4";
      if (db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
         var2 = var2 + "-compact";
      }

      this.d(
         new zu[]{
            new zt()
               .bT("lite-mods-container-anchor")
               .d(new zu[]{((Ah)new Ah(this.GW.getName()).bT("mods-container-mod-text")).bT(var2 + "-mods-container-mod-text")}),
            this.CF = new Ae<Ae<Ae<Ae<Ae<?>>>>>(this.GW.getIconTextureKey())
               .bT("mods-container-mod-icon")
               .bT(var2 + "-mods-container-mod-icon")
               .bx(true)
               .a(Ae.a.BOTH),
            this.sA()
         }
      );
   }

   @Override
   public void onClick() {
      if (this.GV instanceof mW) {
         ((mW)this.GV).a(this.GW);
      }

      if (this.GV instanceof oU) {
         ((oU)this.GV).a(this.GW);
      }

      if (this.GV instanceof np) {
         ((np)this.GV).a(this.GW);
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      boolean var4 = this.H(var1, var2);
      boolean var5 = this.GW.isFavorite();
      boolean var6 = var4 || var5;
      if (this.GU != null && var6 == this.GU.isHidden()) {
         this.GU.bj(!var6);
         this.GU.nL();
      }

      return super.d(var1, var2, var3);
   }

   protected zt sA() {
      String var1 = "blc4";
      if (db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
         var1 = var1 + "-compact";
      }

      return new zt().bT(var1 + "-mods-container-anchor").d(new zu[]{this.GU = new AJ<AJ<AJ<?>>>(gP.vy, gP.vx, this.GW.isFavorite(), () -> {
         this.GW.setFavorite(!this.GW.isFavorite());
         this.GV.sa();
         this.GV.sh();
      }).bT(var1 + "-mods-container-mod-favorite").bj(!this.GW.isFavorite())});
   }
}
