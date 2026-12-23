package net.badlion.a;
import mc.*;

import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joml.Vector2d;
import org.joml.Vector2dc;

public class aoW {
   private static final Map<aoU, aoW.c> bEz = new HashMap<>();
   private static final aCN bEA = new aCN(0.0F, 1.0F, 0.0F, 1.0F);
   public static final Pattern bEB = Pattern.compile("(?:\\[Lv\\d+\\] )?(?<name>[a-zA-Z ]+) [\\d+,.]+\\w?(?:\\/[\\d+,.]+\\w?)?.");
   private final List<aoW.a> bEC = new ArrayList<>();

   public void b(fR var1) {
      if ((var1.lM().equals("random.explode") || var1.lM().equals("entity.generic.explode")) && XG.F(var1.lR(), 0.6, 1.0E-5)) {
         UP var2 = db.minecraft.UP();
         if (var2 != null) {
            aoU var3 = ais.bhF.aGJ();
            if (var3 != null) {
               ais var4 = db.getInstance().getActiveModProfile().getSkyblockAddons();
               if (!ais.bhF.aGQ() || !var4.slayerMinibossDisableWhenBoss.isTrue()) {
                  if (!(Math.abs(var1.lP() - var2.lP()) > 5.0) && !(Math.abs(var1.lO() - var2.lO()) > 20.0) && !(Math.abs(var1.lQ() - var2.lQ()) > 20.0)) {
                     if (var4.slayerMinibossSpawnAlert.isTrue()) {
                        ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.b.MINIBOSS_SPAWN, System.currentTimeMillis());
                     }

                     if (var4.slayerMinibossSpawnPing.isTrue()) {
                        var2.b("random.orb", 1.0F, 1.0F);
                     }
                  }
               }
            }
         }
      }
   }

   public void update() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         aoU var2 = ais.bhF.aGJ();
         if (var2 != null) {
            aoW.c var3 = bEz.get(var2);
            this.bEC.clear();
            ais var4 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (!ais.bhF.aGQ() || !var4.slayerMinibossDisableWhenBoss.isTrue()) {
               for (UI var6 : db.minecraft.kA().getEntities()) {
                  if (var6.WL() && !(var6.Xs() <= 0.0F)) {
                     String var7 = var6.WN();
                     if (var7 != null) {
                        String var8 = WY.getTextWithoutFormattingCodes(var7).trim();
                        Matcher var9 = bEB.matcher(var8);
                        if (var9.matches() && var9.group("name") != null) {
                           String var10 = var9.group("name");
                           if (var4.slayerMinibossHighlight.isTrue() && var3.bEF.contains(var10)) {
                              this.bEC.add(new aoW.a(var6, aoW.b.SLAYER, var2));
                           }

                           if (var4.slayerAreaMinibossHighlight.isTrue() && var3.bEG.contains(var10)) {
                              this.bEC.add(new aoW.a(var6, aoW.b.AREA, var2));
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void cZ(float var1) {
      aoU var2 = ais.bhF.aGJ();
      if (var2 != null) {
         for (aoW.a var4 : this.bEC) {
            var4.cM(var1);
         }
      }
   }

   static {
      bEz.put(
         aoU.REVENANT,
         new aoW.c(
            ImmutableSet.of("Revenant Sycophant", "Revenant Champion", "Deformed Revenant", "Atoned Champion", "Atoned Revenant"),
            ImmutableSet.of("Golden Ghoul"),
            new aCN(1.0F, 0.6666667F, 0.0F, 1.0F),
            new Vector2d(1.0, 2.0)
         )
      );
      bEz.put(
         aoU.TARANTULA,
         new aoW.c(ImmutableSet.of("Tarantula Vermin", "Tarantula Beast", "Mutant Tarantula"), Collections.emptySet(), null, new Vector2d(2.0, 1.0))
      );
      bEz.put(
         aoU.SVEN,
         new aoW.c(
            ImmutableSet.of("Pack Enforcer", "Sven Follower", "Sven Alpha"),
            ImmutableSet.of("Old Wolf", "Soul of the Alpha"),
            new aCN(0.0F, 0.6666667F, 0.6666667F, 1.0F),
            new Vector2d(1.0, 1.0)
         )
      );
      bEz.put(
         aoU.VOIDGLOOM,
         new aoW.c(
            ImmutableSet.of("Voidling Devotee", "Voidling Radical", "Voidcrazed Maniac"),
            ImmutableSet.of("Voidling Extremist"),
            new aCN(1.0F, 0.33333334F, 1.0F, 1.0F),
            new Vector2d(1.0, 3.0)
         )
      );
      bEz.put(
         aoU.INFERNO_DEMONLORD,
         new aoW.c(
            ImmutableSet.of("Flare Demon", "Kindleheart Demon", "Burningsoul Demon"),
            ImmutableSet.of("Millenia-Aged Blaze"),
            new aCN(0.6666667F, 0.0F, 0.0F, 1.0F),
            new Vector2d(1.0, 2.0)
         )
      );
      bEz.put(aoU.RIFTSTALKER_BLOODFIEND, new aoW.c(ImmutableSet.of(), ImmutableSet.of(), new aCN(0.6666667F, 0.0F, 0.0F, 1.0F), new Vector2d(1.0, 2.0)));
   }

   private static class a {
      private final UI qw;
      private final aoW.b bED;
      private final aoU bEE;

      public a(UI var1, aoW.b var2, aoU var3) {
         this.qw = var1;
         this.bED = var2;
         this.bEE = var3;
      }

      public void cM(float var1) {
         aoW.c var3 = aoW.bEz.get(this.bEE);
         aCN var2;
         if (this.bED == aoW.b.AREA) {
            var2 = var3.bEH;
         } else {
            var2 = aoW.bEA;
         }

         net.badlion.clientcommon.util.ci.a(this.qw, var3.bEI.x(), -var3.bEI.y(), var2, 2.0F, false, true, var1);
      }
   }

   private static enum b {
      SLAYER,
      AREA;
   }

   private static class c {
      public final Set<String> bEF;
      public final Set<String> bEG;
      public final aCN bEH;
      public final Vector2dc bEI;

      public c(Set<String> var1, Set<String> var2, aCN var3, Vector2dc var4) {
         this.bEF = var1;
         this.bEG = var2;
         this.bEH = var3;
         this.bEI = var4;
      }
   }
}
