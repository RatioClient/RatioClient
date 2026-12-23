package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aFG implements aDA {
   private static final Logger LOGGER = LogManager.getLogger(aFG.class);
   private final aCX kd;
   private final aFr cyJ;

   public aFG(aCX var1) {
      this.kd = var1;
      this.cyJ = new aFr();
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      aNM var4 = this.kd.a(var3.bru(), var3.brv());
      Map var5 = this.kd.bsB().btT().get(var3.brv());
      aDl var6 = (aDl)var5.get(var4.bHI());
      JsonObject var7 = var3.bry();
      aDg var8 = aDg.fromGlobalData(var7);
      db.iW.aes();
      db.iW.aeq();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      aBS var9 = db.getInstance().fr();
      if (var9.is1_14AndUp() && var3.bru() == 38) {
         db.iW.aea();
      } else {
         db.iW.adZ();
         db.iW.aW(770, 771);
      }

      db.iW.aeo();
      db.iW.adW();
      db.iW.aes();
      if (var8.equals(aDg.ARM)) {
         var2.a(Wa.a.BIPED_LEFT_ARM, 0.0625F);
         this.f(var1.lL(), var1.bpx(), var1.bsZ());
      } else {
         var2.a(Wa.a.BIPED_BODY, 0.0625F);
         this.s(var1.lL(), var1.bsZ());
      }

      this.c(var6);
      if (var8.equals(aDg.ARM) && !var9.is1_12AndUp() && var7 != null && var7.has("shield_height")) {
         db.iW.z(0.0, var7.get("shield_height").getAsDouble(), 0.0);
      }

      db.iW.aei();
      boolean var10 = var4.bHO();
      int var11 = var4.bHP();
      if (var10 && var11 != 0) {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      aDC.cvy = true;
      this.a(var6, var3);
      if (var10) {
         c(var3, var11);
         this.a(var6, var3);
         bvf();
      }

      aDC.cvy = false;
      this.cyJ.o(new aFr.a(var3, var1, var4.bHy(), var8, net.badlion.clientcommon.util.aV.THIRD_PERSON_LEFT_HAND, false));
      db.iW.adV();
      db.iW.aet();
      db.iW.de(1029);
      db.iW.aep();
      db.iW.aet();
      return true;
   }

   public boolean at(aCU var1) {
      aNM var2 = this.kd.a(var1.bru(), var1.brv());
      if (var2 == null) {
         return false;
      } else {
         Map var3 = this.kd.bsB().btT().get(var1.brv());
         if (var3 == null) {
            return false;
         } else {
            aDl var4 = (aDl)var3.get(var2.bHI());
            if (var4 == null) {
               LOGGER.info("Shield Missing Model: " + var1.brv() + " id: " + var1.bru());
               return false;
            } else if (!var4.bum()) {
               return false;
            } else {
               boolean var5 = db.getInstance().fI().p(jX.class) || db.getInstance().fI().p(jn.class) || db.getInstance().fI().p(jS.class);
               aDg var6 = aDg.fromGlobalData(var1.bry());
               return !var6.equals(aDg.ARM) || !db.getInstance().fr().is1_12AndUp() || var5;
            }
         }
      }
   }

   private void a(aDl var1, aCU var2) {
      if (var1.bup().bHI().equalsIgnoreCase("fire_shield")) {
         long var3 = System.currentTimeMillis();
         byte var5 = 7;
         int var6 = (int)(var3 / 166L) % var5;
         if (var6 >= 4) {
            var6 = 3 - (var6 - 3);
         }

         var1.a(var6, true, var2);
      } else {
         var1.a(0, true, var2);
      }
   }

   public void c(aDl var1) {
      aOa var2 = var1.bup().bHy();
      aOg var3 = var1.bup().bIw();
      db.iW.s(var2.bpo(), var2.bpp(), var2.bpq());
      if (var3.bIQ()) {
         db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
      }

      db.iW.y(var2.getScale() * 0.1, var2.getScale() * 0.1, var2.getScale() * 0.1);
   }

   private void f(boolean var1, boolean var2, boolean var3) {
      db.iW.s(var3 ? 0.1F : 0.015F, 0.0F, var3 ? -0.05F : 0.0F);
      db.iW.A(-90.0F, var3 ? -0.15F : 0.0F, 1.0F, 0.0F);
      db.iW.z(var1 ? -0.1F : 0.0, var1 ? 1.05 : 0.85, var2 && !var3 ? -0.14F : -0.225F);
      db.iW.A(180.0F, 1.0F, 0.0F, 0.0F);
   }

   private void s(boolean var1, boolean var2) {
      db.iW.A(180.0F, 0.0F, 0.0F, 1.0F);
      db.iW.A(var1 ? -3.0F : 0.0F, 1.0F, 0.0F, 0.0F);
      db.iW.s(0.0F, var1 ? -1.1F : -0.9F, var1 ? 0.03F : 0.17F);
      if (var2) {
         db.iW.s(0.0F, 0.0F, 0.06F);
      }
   }

   public static void c(aCU var0, int var1) {
      aCX var2 = db.getInstance().eY();
      aCW var3 = new aCW(var0.bru(), var0.brv());
      aNM var4 = var2.bsD().get(var3);
      int var5 = var2.a(var4, var0.brv(), var0.bru());
      String var6 = var2.a(var4, !aCX.csB ? var5 : -1) + "-1";
      if (var1 == 1) {
         var2.W(var0);
      } else {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      db.jl.lZ(var6);
      db.iW.aW(770, 771);
      db.iW.aes();
   }

   public static void bvf() {
      db.iW.aet();
      db.iW.aW(770, 771);
   }

   public void a(aCZ var1, aCU var2, aOa var3, aDg var4, net.badlion.clientcommon.util.aV var5, boolean var6) {
      this.cyJ.o(new aFr.a(var2, var1, var3, var4, var5, var6));
   }
}
