package net.badlion.a;
import mc.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class ajE extends ajb {
   private static final Logger LOGGER = LogManager.getLogger(ajE.class);
   private static final Xl bjd = net.badlion.clientcommon.util.ab.b("-----------------------------------------------------", WY.GOLD, 16);
   protected static final WY bje = WY.GOLD;
   protected static final WY bjf = WY.YELLOW;
   private final String bjg;

   public ajE(String var1, String var2, String... var3) {
      super(var2, null, var3);
      this.bjg = var1;
   }

   @Override
   public String abL() {
      return LC.b("{0} <Player Name>", "/" + this.getCommandName());
   }

   @Override
   public void i(String[] var1) {
      String var2;
      if (var1.length == 0) {
         var2 = db.minecraft.UP().getName();
      } else {
         var2 = var1[0];
      }

      db.jp.l(() -> {
         Optional var2x = net.badlion.clientcommon.util.bq.mz(var2);
         if (!var2x.isPresent()) {
            LOGGER.debug("Failed fetching UUID for name: " + var2);
         } else {
            UUID var3 = (UUID)((Pair)var2x.get()).getB();
            LOGGER.debug("Checking Skyblock profile for player: " + var3);
            aIY var4 = new aIY();
            var4.uuid = var3;
            String var5 = db.iR.toJson(var4);
            LOGGER.debug("Checking Skyblock profile request : '" + var5 + "'");
            String var6 = db.getInstance().getWrapper().getHypixelData(var5);
            LOGGER.debug("Checking Skyblock profile response : '" + var6 + "'");
            aIZ var7 = (aIZ)db.iR.fromJson(var6, aIZ.class);
            if (!var7.success) {
               LOGGER.warn("Failed to fetch Skyblock profile info: " + var6);
            } else {
               ArrayList var8 = new ArrayList();
               this.a(var8, (Pair<String, UUID>)var2x.get(), var7.data.profiles.get(0));
               if (!var8.isEmpty()) {
                  db.minecraft.q(() -> {
                     UP var3x = db.minecraft.UP();
                     String var4x = (String)((Pair)var2x.get()).getA();
                     var3x.f(bjd);
                     var3x.f(net.badlion.clientcommon.util.ab.b(var4x + "'s " + this.bjg + ": ", bje, 2));
                     var3x.f(net.badlion.clientcommon.util.ab.bBa());

                     for (Xl var6x : var8) {
                        var3x.f(var6x);
                     }

                     var3x.f(bjd);
                  });
               }
            }
         }
      });
   }

   public abstract void a(List<Xl> var1, Pair<String, UUID> var2, aIR var3);

   protected String fe(int var1) {
      return new SimpleDateFormat("mm:ss:SSS").format(new Date(var1));
   }

   protected String F(double var1) {
      return String.format("%,d", (long)var1);
   }

   protected Xl D(String var1, String var2) {
      return this.a(var1, var2, null);
   }

   protected Xl a(String var1, String var2, Xl var3) {
      Xl var4 = var1 != null ? net.badlion.clientcommon.util.ab.a(var1, bje) : net.badlion.clientcommon.util.ab.bBa();
      Xl var5 = var2 != null ? net.badlion.clientcommon.util.ab.a(var2, bjf) : net.badlion.clientcommon.util.ab.bBa();
      Xl var6 = net.badlion.clientcommon.util.ab.a(var4, var5);
      if (var3 != null) {
         var6 = var6.b(UW.a.SHOW_TEXT, var3);
      }

      return var6;
   }

   protected Xl b(String var1, aIR.w var2, int... var3) {
      Xl var4 = net.badlion.clientcommon.util.ab.a(
         net.badlion.clientcommon.util.ab.b(LC.b("All {0} Stats: {1}", var1, "\n\n"), bje, 2),
         net.badlion.clientcommon.util.ab.a(LC.b("Total {0} Experience: ", var1), bje),
         net.badlion.clientcommon.util.ab.a(this.F(var2.totalExperience), bjf),
         net.badlion.clientcommon.util.ab.mp("\n\n")
      );

      for (int var5 = 0; var5 < var3.length; var5++) {
         Xl var6 = net.badlion.clientcommon.util.ab.a(
            net.badlion.clientcommon.util.ab.a(LC.b("Tier {0} Kills{1}", var5 + 1, ": "), bje), net.badlion.clientcommon.util.ab.a("" + var3[var5], bjf)
         );
         var4 = net.badlion.clientcommon.util.ab.a(var4, var6);
         if (var5 != var3.length - 1) {
            var4 = net.badlion.clientcommon.util.ab.a(var4, net.badlion.clientcommon.util.ab.mp("\n"));
         }
      }

      return this.a(LC.b("{0}Slayer", var1 + " "), ": " + var2.level, var4);
   }

   protected Xl a(String var1, aIR.w var2) {
      return this.a(var1, var2.level, var2.currentExperience, var2.requiredExperience, var2.expPercent, var2.maxed);
   }

   protected Xl a(String var1, aIR.h var2) {
      return this.a(var1, var2.level, var2.currentExperience, var2.requiredExperience, var2.expPercent, var2.maxed);
   }

   protected Xl a(String var1, int var2, double var3, double var5, double var7, boolean var9) {
      return this.a(LC.b("{0} Level: ", var1), "" + var2, this.a(var1, var3, var5, var7, var9));
   }

   private Xl a(String var1, double var2, double var4, double var6, boolean var8) {
      Xl var9 = net.badlion.clientcommon.util.ab.a(LC.b("{0} Experience: {1}", var1, "\n"), bje);
      if (var8) {
         var9 = net.badlion.clientcommon.util.ab.b(LC.b("MAXED"), bje, 2);
      } else {
         String var10 = String.format("%.2f", var6 * 100.0);
         var9 = net.badlion.clientcommon.util.ab.b(
            var9,
            net.badlion.clientcommon.util.ab.a(this.F(var2), bjf),
            net.badlion.clientcommon.util.ab.a("/", bje),
            net.badlion.clientcommon.util.ab.a(this.F(var4), bjf),
            net.badlion.clientcommon.util.ab.a(" (", bje),
            net.badlion.clientcommon.util.ab.a(var10 + "%", bjf),
            net.badlion.clientcommon.util.ab.a(")", bje)
         );
      }

      return var9;
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return super.isEnabled() && var1.enableStatsCommands.isTrue();
   }
}
