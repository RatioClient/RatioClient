package net.badlion.a;
import mc.*;

public abstract class kr extends yM {
   private final Ck CI;
   private final dP Cy;
   protected final Ay<?> CL;
   protected final Ay<?> CM;

   public kr(boolean var1, aNH var2) {
      this.aM(true);
      this.zy().bf(false);
      String var3;
      switch (var2) {
         case EMOTE:
            var3 = LC.b("Emote");
            this.Cy = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
            break;
         case SPRAY:
            var3 = LC.b("Spray");
            this.Cy = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
            break;
         default:
            throw new IllegalArgumentException("Invalid CosmeticMenuType");
      }

      this.Cy.validate();
      this.CI = (Ck)new Ck(var1, this.Cy, 0, new ks(this)).bT("abstract-cosmetic-wheel-wheel");
      this.CI
         .CQ()
         .bT("abstract-cosmetic-wheel-center")
         .d(
            new zt().bT("abstract-cosmetic-wheel-logo-container").d(new zu[]{new Fl("abstract-cosmetic-wheel").bT("abstract-cosmetic-wheel-logo")}),
            new zt()
               .bT("abstract-cosmetic-wheel-keybinds-container")
               .d(
                  new zu[]{
                     this.CM = new Ay<Ay<Ay<?>>>()
                        .bT("abstract-cosmetic-wheel-menu-button")
                        .d(
                           new zu[]{
                              new Ah(LC.b("Menu")).bT("abstract-cosmetic-wheel-menu-text"),
                              new Fe(this.Cy.iR(), var3).bT("abstract-cosmetic-wheel-menu-keybind")
                           }
                        ),
                     this.CL = new Ay<Ay<Ay<?>>>()
                        .bT("abstract-cosmetic-wheel-menu-button")
                        .d(
                           new zu[]{
                              new Ah(LC.b("Wheel")).bT("abstract-cosmetic-wheel-menu-text"),
                              new Fe(this.Cy.iQ(), var3).bT("abstract-cosmetic-wheel-menu-keybind")
                           }
                        )
                  }
               ),
            this.CI.CO().bT("abstract-cosmetic-wheel-navigation")
         );
      this.CI.m(new kt(this));
      this.p(this.CI);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.qA();
      this.qB();
      this.a(new yX(zc.CENTER, 100L));
   }

   @Override
   protected void open() {
      super.open();
      if (this.Cy != null) {
         this.Cy.validate();
      }
   }

   @Override
   public boolean a(char var1, int var2, boolean var3, boolean var4) {
      boolean var5 = super.a(var1, var2, var3, var4);
      if (!var5 && var3) {
         for (int var6 = 0; var6 < 6; var6++) {
            if (this.Cy.R(var6).aa(var2)) {
               this.am(this.CI.aN(var6));
               db.getInstance().fI().zW();
               var5 = true;
               break;
            }
         }
      }

      return var5;
   }

   protected abstract void qA();

   protected abstract void qB();

   public abstract String aH(String var1);

   public abstract void am(int var1);
}
