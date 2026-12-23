package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class qM extends qH {
   public static boolean LF = false;
   private static final Set<qM.a> LG = EnumSet.allOf(qM.a.class);
   private final Set<qM.a> LH = EnumSet.noneOf(qM.a.class);
   private final Ax<?> LI;

   public qM() {
      zu var1 = ((Ab)new Ab().bT("product-popup-main"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("product-popup-header"))
                  .d(new zu[]{new Ah(LC.b("We want to hear from you!")).bT("product-popup-header-text"), new AB("product").f(new qN(this))}),
               ((Ab)new Ab().bT("product-popup-content")).l(this.getContent()),
               ((Ab)new Ab().bT("product-popup-footer"))
                  .d(new zu[]{this.LI = new Ax<Ax<?>>("product-submit", LC.b("Submit")).f(new qO(this)), new AO("product-skip", LC.b("Skip")).f(new qP(this))})
            }
         );
      this.LI.Ce().e(new qQ(this));
      this.ar(false);
      this.p(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private List<zu<?>> getContent() {
      ArrayList var1 = new ArrayList();
      var1.add(new Ah(LC.b("What was your main reason to download Badlion Client?")).bT("product-popup-content-text"));
      ArrayList var2 = new ArrayList<>(LG);
      Collections.shuffle(var2);

      for (qM.a var4 : var2) {
         var1.add(
            ((Ab)new Ab().bT("product-popup-content-entry"))
               .d(
                  new zu[]{
                     new Ah(LC.b(var4.getMessage())).bT("product-popup-content-entry-text"),
                     new Ar(new qR(this, var4), false).bT("product-popup-content-entry-checkbox")
                  }
               )
         );
      }

      return var1;
   }

   private void as(boolean var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("mc_version", db.minecraft.getVersionName());

      for (qM.a var6 : qM.a.values()) {
         var2.addProperty(var6.name().toLowerCase(Locale.ROOT), var1 && this.LH.contains(var6));
      }

      db.getInstance().fn().a(No.CLIENT_FIRST_TIME_POPUP, var2);
   }

   public static enum a {
      FPS_IMPROVEMENTS(LC.cW("FPS Improvements")),
      GENERAL_MODS(LC.cW("General Mods")),
      SKYBLOCK_MODS(LC.cW("Skyblock Mods")),
      PVP(LC.cW("PvP")),
      ALL_IN_ONE(LC.cW("All In One Client"));

      private final String message;

      private a(String var3) {
         this.message = var3;
      }

      public String getMessage() {
         return LC.translate(this.message);
      }
   }
}
