package net.badlion.a;
import mc.*;

public class Fz extends Ay<Fz> {
   private final nc GV;
   private final ayS GW;
   private final boolean GY;
   protected AJ<?> GU;
   protected AJ<?> agf;
   protected Ae<?> CF;

   public Fz(nc var1, ayS var2, String var3, boolean var4) {
      this.GV = var1;
      this.GW = var2;
      this.GY = var4;
      this.bT(var3 + "-mods-container-mod");
      this.d(var1);
   }

   protected void d(nc var1) {
      this.d(
         new zu[]{
            new zt().bT("lite-mods-container-anchor").d(new zu[]{new Ah(this.GW.getName()).bT("lite-mods-container-mod-text")}),
            this.CF = new Ae<Ae<Ae<Ae<?>>>>(this.GW.getIconTextureKey()).bT("lite-mods-container-mod-icon").bx(true).a(Ae.a.BOTH),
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

      if (this.GV instanceof nb) {
         ((nb)this.GV).a(this.GW);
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

      if (this.agf != null && this.GW.bnd() && var4 == this.agf.isHidden()) {
         this.agf.bj(!var4);
         this.agf.nL();
      }

      return super.d(var1, var2, var3);
   }

   protected zt sA() {
      zt var1 = new zt().bT("lite-mods-container-anchor");
      if (!this.GY) {
         var1.d(new zu[]{this.agf = new AJ<AJ<AJ<?>>>(gP.vk, gP.vk, false, () -> {
            qk var1x = new qk(LC.b("Warning"), LC.b("Are you sure you want to remove this mod group?"), LC.b("Confirm"), LC.b("Cancel"), var1xx -> {
               if (var1xx) {
                  this.GW.gQ(false);
                  this.GW.disable();
                  this.GV.sd();
                  this.GV.sa();
                  this.GV.sh();
                  db.getInstance().fJ().a(new aHI().a(aHH.a.SUCCESS).lM(LC.b("Mods")).lN(LC.b("Successfully removed mod group {0}", this.GW.getName())).byS());
               }
            });
            db.getInstance().fI().a(var1x, true);
         }).bT("mods-container-mod-delete").bj(true)});
      }

      var1.d(new zu[]{this.GU = new AJ<AJ<AJ<?>>>(gP.vy, gP.vx, this.GW.isFavorite(), () -> {
         this.GW.setFavorite(!this.GW.isFavorite());
         this.GV.sa();
         this.GV.sh();
      }).bT("mods-container-section-mod-favorite").bj(!this.GW.isFavorite())});
      return var1;
   }
}
