package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Ak extends Db<VL, Ak> {
   private static final Logger LOGGER = LogManager.getLogger(Ak.class);
   private final String XZ;
   private final zB Ya;

   public Ak(VL var1) {
      this("", var1);
   }

   public Ak(String var1, VL var2) {
      super(var2, var2.getUsername(), null, new Al());
      this.XZ = var1;
      this.getChildren().clear();
      this.d(
         new zu[]{
            new zt()
               .bT("account-dropdown-anchor")
               .d(
                  new zu[]{
                     this.Ya = new zB(db.minecraft.lT().getPlayerUUID(), true).bT("account-dropdown-head"),
                     this.aco = new Ah<Ah<Ah<Ah<?>>>>(var2.getUsername()).bT("account-dropdown-title").bT(this.XZ + "-account-dropdown-title").BX(),
                     this.acq = new Av(new Am(this)).bT("dropdown-icon")
                  }
               )
         }
      );
   }

   @Override
   public void init() {
      this.Dv();
      this.nk().a(this.Bd(), this.Bg(), this, Kj.a.WIDTH);
      this.nl().a(this.Bd(), this.Bh(), this, Kj.a.HEIGHT);
      net.badlion.clientcommon.util.b var1 = db.getInstance().fo();
      var1.bzT();
      boolean var2 = true;

      for (VL var4 : var1.bzV().values()) {
         if (!var4.getPlayerUUID().equals(db.minecraft.lT().getPlayerUUID())) {
            DE var5 = new DE<>("account", var4, new An(this, var4))
               .s(this.nk().Ky(), this.nl().Ky())
               .d(
                  new zu[]{
                     new zB(var4.getPlayerUUID(), true).bT("account-dropdown-small-head").aH(6),
                     ((Ah)((Ah)((Ah)((Ah)new Ah(var4.getUsername()).bT("account-dropdown-segment-text")).bT(this.XZ + "-account-dropdown-segment-text"))
                              .b(this.nl()))
                           .aH(6))
                        .BX(),
                     ((AC)((AC)new AC("account-dropdown-delete", gP.vq).f(new Ao(this, var4)))
                           .bj(db.minecraft.lT().getPlayerUUID().equals(var4.getPlayerUUID())))
                        .aH(6)
                  }
               );
            if (var2) {
               var5.bT("dropdown-segment-top");
               var2 = false;
            }

            this.a(var5);
         }
      }

      this.a(
         (De<VL, ?>)new DE<>("account", null, new Ap(this))
            .s(this.nk().Ky(), this.nl().Ky())
            .bT("dropdown-segment-bottom")
            .d(new zu[]{((Ah)new Ah(LC.b("Add account")).bT("account-dropdown-add-text")).bT(this.XZ + "-account-dropdown-add-text")})
      );
      super.init();
   }

   private void a(VL var1) {
      net.badlion.clientcommon.util.b var2 = db.getInstance().fo();
      String var3 = "";
      boolean var4 = false;

      try {
         var3 = db.getInstance().getWrapper().deleteProfile(db.minecraft.UE().getAbsolutePath(), var1.getPlayerUUID().toString());
         if (var3.equals("true")) {
            var4 = true;
         } else if (!var3.equals("false")) {
            JsonObject var5 = new JsonParser().parse(var3).getAsJsonObject();
            if (!var5.has("error") && var5.has("success")) {
               var4 = true;
            }
         }
      } catch (Exception var6) {
         LOGGER.info("Alt deletion crashed: " + var3);
      }

      if (var4) {
         var2.bzT();
      } else {
         LOGGER.info("Alt deletion failed: " + var3);
      }
   }

   public void b(VL var1) {
      this.Ya.c(var1.getPlayerUUID());
      this.i(var1);
      this.Bl();
   }

   @Override
   public void onClick() {
      super.onClick();
      if (this.isOpen()) {
         db.getInstance().fn().a(No.CLIENT_ALT_MANAGER_OPEN, new Np().Qr());
      }
   }
}
