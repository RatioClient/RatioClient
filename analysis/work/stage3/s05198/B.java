package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import net.badlion.a.KD;
import net.badlion.a.KG;
import net.badlion.a.KI;
import net.badlion.a.KJ;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.aiQ;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.akA;
import net.badlion.a.akb;
import net.badlion.a.alB;
import net.badlion.a.alo;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class B extends aiQ {
   @aBP
   @aiM
   private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
   private final transient Map<String, Long> bHy = new LinkedHashMap<>();
   private transient int bHz = 0;
   private transient int bHA = 0;
   private final transient KG bHB;
   private final transient KJ bHC;
   private final transient Ky bHD;
   private final transient Ky bHE;
   @aiG
   private final transient ajZ.a bth;

   public B() {
      super("HealersCooldownHud", aiO.DUNGEONS);
      this.bHD = new KD(
            new KI(
                  this.bHB = new KG(true)
                     .b(this.bHC = new KJ().r(() -> WY.BOLD + LC.b("Available Revives: {0}", this.bHz)).s(() -> aiP.getSkyblockAddons().healersHudHeaderColor))
               )
               .bx(2.0F)
         )
         .g(() -> this.backgroundColor);
      this.bHE = new KD(
            new KI(
                  new KG(true)
                     .b(new KJ().r(() -> WY.BOLD + LC.b("Available Revives: 3")).s(() -> aiP.getSkyblockAddons().healersHudHeaderColor))
                     .b(
                        new KG()
                           .b(new KJ("Player 1: ").s(() -> aiP.getSkyblockAddons().healersHudNamesColor))
                           .b(new KJ("1").s(() -> aiP.getSkyblockAddons().healersHudReviveReadyColor))
                     )
                     .b(
                        new KG()
                           .b(new KJ("Player 2: ").s(() -> aiP.getSkyblockAddons().healersHudNamesColor))
                           .b(new KJ("2").s(() -> aiP.getSkyblockAddons().healersHudReviveReadyColor))
                     )
                     .b(
                        new KG()
                           .b(new KJ("Player 3: ").s(() -> aiP.getSkyblockAddons().healersHudNamesColor))
                           .b(new KJ("0").s(() -> aiP.getSkyblockAddons().healersHudReviveReadyColor))
                     )
               )
               .bx(2.0F)
         )
         .g(() -> this.backgroundColor);
      this.bth = new ajZ.a().b(Pattern.compile(" ❣ (?<revivedPlayer>\\w+) was revived by (?<reviver>\\w+)!")).a(akb.bqE).a((var1, var2) -> {
         String var3 = var2.group("revivedPlayer");
         String var4 = var2.group("reviver");
         if (this.bHy.getOrDefault(var4, 0L) <= System.currentTimeMillis()) {
            ais.bhD.aJA().ifPresent(var3x -> var3x.hE(var4).ifPresent(var4x -> {
               if (var4x.aJD() == akA.HEALER) {
                  if (var4x.aLu() <= 0 || !var3.equals(var4)) {
                     long var5 = var3x.aKO().stream().filter(var0 -> var0.aJD() == akA.HEALER).count();
                     int var7 = 100 - var4x.aLt() - (var5 == 1L ? 10 : 0);
                     this.bHy.put(var4, System.currentTimeMillis() + var7 * 1000L);
                  }
               }
            }));
         }
      });
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      ais var2 = aiP.getSkyblockAddons();
      return new alo(new Zh(LC.b("Healer Cooldowns"), var2.showDungeonsHealerCooldownDisplay, var2.refreshSettings), this.aDV(), var1)
         .b(
            var2.showDungeonsHealerCooldownDisplay.isTrue(),
            new alo(LC.b("Colors"), (MutableBoolean)null, null)
               .b(
                  new Zj(LC.b("Header"), var2.healersHudHeaderColor),
                  new Zj(LC.b("Names"), var2.healersHudNamesColor),
                  new Zj(LC.b("Cooldown"), var2.healersHudCooldownColor),
                  new Zj(LC.b("Ready"), var2.healersHudReviveReadyColor),
                  new Zj(LC.b("Background"), this.backgroundColor)
               )
         );
   }

   @aiK(
      aDT = 20
   )
   private void aTw() {
      ais.bhD
         .aJA()
         .ifPresent(
            var1 -> {
               Collection var2 = var1.aKO();
               this.bHz = var2.stream().mapToInt(this::e).sum();
               if (this.bHA != var2.size()) {
                  this.bHB.Lh();
                  this.bHB.b(this.bHC);
                  ais var3 = aiP.getSkyblockAddons();
                  var2.forEach(
                     var2x -> this.bHB
                        .b(
                           new KG()
                              .b(new KJ().r(() -> var2x.fs(false) + ": ").s(() -> var3.healersHudNamesColor))
                              .b(
                                 new KJ()
                                    .r(() -> String.valueOf(this.e(var2x)))
                                    .s(() -> this.e(var2x) > 0 ? var3.healersHudReviveReadyColor : var3.healersHudCooldownColor)
                              )
                        )
                  );
                  this.bHA = var2.size();
               }
            }
         );
   }

   private int e(alB var1) {
      int var2 = var1.aLu();
      if (var1.aJD() == akA.HEALER && this.bHy.getOrDefault(var1.fs(false), 0L) < System.currentTimeMillis()) {
         var2++;
      }

      return var2;
   }

   @aiG
   private void a(fC var1) {
      if (db.getInstance().fD().isOpen()) {
         this.e(this.bHE);
      } else {
         this.e(this.bHD);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = aiP.getSkyblockAddons();
      if (!super.isEnabled() || var1.showDungeonsHealerCooldownDisplay.isFalse()) {
         return false;
      } else {
         return db.getInstance().fD().isOpen() ? true : asw.isInDungeon() && ais.bhD.aJA().isPresent();
      }
   }

   @Override
   protected net.badlion.a.f aDX() {
      return new net.badlion.a.d(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 2.0F);
   }

   @Override
   public String aDP() {
      return LC.b("Healer Cooldowns");
   }

   @Override
   public void disable() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDungeonsHealerCooldownDisplay.setValue(false);
   }
}
