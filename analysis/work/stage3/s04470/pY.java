package net.badlion.a;
import mc.*;

public class pY extends qH {
   private final Ak KV;
   private final Ab<?> KW;
   private final AI<?> KX;
   private final AO<?> KY;
   private boolean KZ = false;
   private boolean success = false;
   private zp Bf;
   private String text;
   private String password;
   private boolean La = false;
   private boolean Lb = false;

   public pY(Ak var1) {
      this.KV = var1;
      pZ var2 = new pZ(this);
      qa var3 = new qa(this);
      qc var4 = new qc(this);
      this.KW = new Ab<Ab<Ab<?>>>()
         .bT("popup-menu")
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header"))
                  .d(new zu[]{new Ah(LC.b("Login to Minecraft")).bT("popup-menu-header-title"), new AB("popup-menu").f(var2)}),
               this.KX = new AI<AI<AI<?>>>("popup-microsoft-button", gP.vR, LC.b("Login with Microsoft Account"))
                  .bT("popup-full-width-button popup-confirm")
                  .f(var4),
               new zt()
                  .bT("popup-divider-anchor")
                  .d(new zu[]{new CX().bT("popup-or-divider"), new Ah(LC.b("OR")).bT("popup-or-text"), new CX().bT("popup-or-divider")}),
               new zt()
                  .bT("popup-menu-anchor")
                  .bT("popup-account-anchor")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Email")).bT("popup-menu-vertical-label"),
                        ((EI)new EI(new qe(this)).bT("popup-menu-input-field")).bT("popup-account-input-field")
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor")
                  .bT("popup-account-anchor")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Password")).bT("popup-menu-vertical-label"),
                        ((EL)new EL(new qf(this)).bT("popup-menu-input-field")).bT("popup-account-input-field")
                     }
                  ),
               ((Ab)new Ab().bT("popup-menu-footer popup-menu-footer-xl"))
                  .d(new zu[]{this.KY = new AO<AO<AO<?>>>(LC.b("Login with Mojang Account")).f(var3).bT("popup-full-width-button popup-confirm")})
            }
         );
      this.p(this.KW);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (this.Lb) {
         db.getInstance().fo().cancelLoginMicrosoftProfile();
      }

      if (!this.success && this.KZ) {
         db.getInstance().getWrapper().closeLoginPopup(false);
      }
   }

   public void aq(boolean var1) {
      this.KZ = var1;
   }

   public void a(zp.a var1, String var2, String var3) {
      if (this.Bf == null) {
         this.Bf = new zp("login-popup", var2, var1, var3);
      } else {
         this.Bf.bR(var2).a(var1).bS(var3);
      }

      if (!this.KW.getChildren().contains(this.Bf)) {
         this.KW.a(1, this.Bf);
      }

      this.KW.Bl();
   }

   private void vF() {
      this.KX.bT("login-popup-button-disabled");
      this.KY.bT("login-popup-button-disabled");
      this.KX.nx();
      this.KY.nx();
   }

   private void g(String var1, String var2) {
      this.La = false;
      this.Lb = false;
      this.KX.bU("login-popup-button-disabled");
      this.KY.bU("login-popup-button-disabled");
      this.KX.nx();
      this.KY.nx();
      if (!db.minecraft.isMainThread()) {
         db.minecraft.q(new qg(this, var1, var2));
      } else {
         if (var1 == null) {
            if (this.KV != null) {
               this.KV.b(db.minecraft.lT());
            }

            if (this.KZ) {
               db.getInstance().getWrapper().closeLoginPopup(true);
            }

            this.success = true;
            this.close();
         } else {
            this.a(zp.a.ERROR, LC.b("Failed to log in to your account: {0}", var1), var2);
         }
      }
   }
}
