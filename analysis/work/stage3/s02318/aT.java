package net.badlion.a;
import mc.*;

public class aT {
   private static final jy fn = new jy("skyblockaddons", "blank.png");

   public static void b(boq var0, zx var1) {
      if (m(var1)) {
         bmj var2 = ave.A().P();
         bfl.a(false);
         bfl.c(514);
         bfl.f();
         bfl.b(768, 1);
         var2.a(fn);
         bfl.n(5890);
         bfl.E();
         ave.A().ag().a(var0, 538753601);
         bfl.F();
         bfl.n(5888);
         bfl.b(770, 771);
         bfl.e();
         bfl.c(515);
         bfl.a(true);
         var2.a(bmh.g);
      }
   }

   public static boolean m(zx var0) {
      bew var1 = ave.A().h;
      if (var1 != null && zx.b(var0, var1.bA())) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         return var2.isEnabled() && asw.isOnSkyblock() && !var2.turnBowGreenToxicArrowPoison.isFalse() && ais.bhb.aFW() && var0 != null && var0.b() == zy.f;
      } else {
         return false;
      }
   }
}
