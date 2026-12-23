package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class ana extends aiP {
   public static int bAq = 0;
   private final transient Map<Xk, anc> bAr = new HashMap<>();
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(false);
   @aBP
   @aiM
   public MutableBoolean clientSideSound = new MutableBoolean(true);
   @aBP
   @aiM
   public MutableBoolean customSound = new MutableBoolean(false);
   @aBP
   @aiM
   public MutableFloat customSoundVolume = new MutableFloat(1.0F);
   @aBP
   @aiM
   public String customSoundSound = "none.random.orb";
   @aBP
   @aiM
   private MutableBoolean removeExpSound = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean clientSideBreakAnim = new MutableBoolean(true);
   @aBP
   @aiM
   public MutableFloat miningDelay = new MutableFloat(0.0F);
   private transient long bAs = 0L;

   public ana() {
      super(aiO.MINING);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      HashMap var2 = new HashMap();

      for (asH var4 : asI.bbn()) {
         var2.put(var4.bbk(), var4.bbk().replaceFirst("^none\\.", ""));
      }

      return new alo(new Zh(LC.b("Client Side Mining Prediction"), this.enabled, var1x -> var1.run()), this.aDV(), var1)
         .b(this.enabled.isTrue(), new Zh(LC.b("Client Side Block Break Sound"), this.clientSideSound, var1x -> var1.run()))
         .b(this.enabled.isTrue() && this.clientSideSound.isTrue(), new Zh(LC.b("Custom Sound"), this.customSound, var1x -> var1.run()))
         .b(
            this.enabled.isTrue() && this.clientSideSound.isTrue() && this.customSound.isTrue(),
            new Ze<>(LC.b("Custom Sound"), this.customSoundSound, var2.keySet().toArray(new String[0]), var1x -> this.customSoundSound = var1x, var2::get),
            new Zl(LC.b("Custom Sound Volume"), this.customSoundVolume, 0.0F, 1.0F, 0.1F)
         )
         .b(this.enabled.isTrue() && this.clientSideSound.isTrue(), new Zh(LC.b("Remove Exp Gain Sound"), this.removeExpSound))
         .b(
            this.enabled.isTrue(),
            new Zh(LC.b("Client Side Block Break Animation"), this.clientSideBreakAnim),
            new Zl(LC.b("Mining Delay (Ticks) (Incase Of Server Lag Spikes)"), this.miningDelay, 0.0F, 10.0F, 1.0F)
         );
   }

   @aiG
   private void e(fT var1) {
      this.aPm();
      ArrayList var2 = new ArrayList();

      for (anc var4 : this.bAr.values()) {
         if (var4.aPr()) {
            var2.add(var4.ZB());
         }
      }

      var2.forEach(this.bAr::remove);
   }

   @aiG
   private void c(fR var1) {
      if (!this.clientSideSound.isFalse()) {
         Xk var2 = db.minecraft.Vr().T((int)(var1.lO() - 0.5), (int)(var1.lP() - 0.5), (int)(var1.lQ() - 0.5));
         Xk var3 = db.minecraft.Vr().T((int)(var1.lO() - 0.5), (int)(var1.lP() - 1.5), (int)(var1.lQ() - 0.5));
         anc var4 = this.bAr.get(var2);
         anc var5 = this.bAr.get(var3);
         if ((var4 == null || !var4.aPv()) && (var5 == null || !var5.aPv())) {
            if (this.removeExpSound.isTrue()
               && (var1.lN().equals("random.orb") || var1.lN().equals("entity.experience_orb.pickup"))
               && this.bAr.values().stream().anyMatch(anc::aPv)) {
               var1.setCancelled(true);
            }
         } else {
            var1.setCancelled(true);
         }
      }
   }

   private void aPm() {
      ais.bhA.iA("Stats").flatMap(var0 -> var0.iF("Mining Speed")).ifPresent(var0 -> {
         try {
            bAq = Integer.parseInt(var0.substring(1));
         } catch (NumberFormatException var2) {
         }
      });
   }

   public void a(int var1, Xk var2, int var3) {
      UP var4 = db.minecraft.UP();
      if (var4 != null && var4.Wy() == var1 && this.fF(false)) {
         long var5 = System.currentTimeMillis();
         if (var5 > this.bAs + 30000L && !ais.bhA.iA("Stats").flatMap(var0 -> var0.iF("Mining Speed")).isPresent()) {
            this.bAs = var5;
            var4.f(
               net.badlion.clientcommon.util.ab.mr(
                     WY.AQUA
                        + LC.b(
                           "[BLC]{0} To use the client side mining feature please enable the stats tablist widget & show mining speed in tablist. {1}[CLICK HERE]{2} to open the settings!",
                           WY.RED,
                           WY.YELLOW,
                           WY.RED
                        )
                  )
                  .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(WY.YELLOW + LC.b("Click to open tablist settings!")))
                  .b(UV.a.RUN_COMMAND, "/tab")
            );
         } else {
            this.bAr.computeIfAbsent(var2, anc::new).aPq();
         }
      }
   }

   public Collection<anb> s(Collection<anb> var1) {
      if (!this.fF(true)) {
         return var1;
      } else {
         HashMap var2 = new HashMap();

         for (anb var4 : var1) {
            var2.put(var4.kB(), var4);
         }

         for (anc var8 : this.bAr.values()) {
            if (!var8.aPu()) {
               if (var8.aPs()) {
                  var2.remove(var8.ZB());
               }
            } else {
               anb var5 = (anb)var2.remove(var8.ZB());
               int var6 = var8.fT(var5 == null ? Integer.MIN_VALUE : var5.aPo());
               var2.put(var8.ZB(), new anb(var8.ZB(), var6));
            }
         }

         return var2.values();
      }
   }

   private boolean fF(boolean var1) {
      if (this.enabled.isFalse()) {
         return false;
      } else if (!super.isEnabled()) {
         return false;
      } else if (!b(asw.getCurrentLocation())) {
         return false;
      } else if (db.minecraft.UP() == null) {
         return false;
      } else if (var1 && !ais.bhA.iA("Stats").flatMap(var0 -> var0.iF("Mining Speed")).isPresent()) {
         return false;
      } else {
         Vg var2 = db.minecraft.UP().YD();
         if (!var2.isEmpty() && var2.kC() != null) {
            String var3 = asA.ad(var2);
            return var2.kC().aah() || var3 != null && (var3.endsWith("_DRILL") || var3.contains("_DRILL_"));
         } else {
            return false;
         }
      }
   }

   @Override
   public boolean isEnabled() {
      return this.fF(true);
   }

   private static boolean b(asw var0) {
      if (var0 == null) {
         return false;
      } else {
         asw.b var1 = var0.getIsland();
         return var0.isDwarvenMines()
            || var0.isInNether()
            || var0.isGlaciteMineshaftsArea()
            || var0 == asw.GLACITE_MINESHAFT
            || var1 == asw.b.GOLD_MINE
            || var1 == asw.b.DEEP_CAVERNS;
      }
   }

   public static ana aPn() {
      return aiP.getSkyblockAddons().clientSideMining;
   }
}
