package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class ann extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(ann.class);
   private static final List<String> bAJ = Arrays.asList(
      "Antique Remedies", "Tiger Plushie", "Turtle Shelmet", "Minos Relic", "Chimera", "Daedalus Stick", "Washed-up Souvenir"
   );
   private static final aCN bAK = new aCN(-16711936);
   private static final aCN bAL = new aCN(1694564096);
   private static final List<Pair<String, Vector3d>> bAM = Lists.newArrayList(
      new Pair[]{
         Pair.of("castle", new Vector3d(-250.0, 130.0, 45.0)),
         Pair.of("da", new Vector3d(91.0, 75.0, 176.0)),
         Pair.of("museum", new Vector3d(-75.0, 76.0, 80.0)),
         Pair.of("hub", new Vector3d(-2.0, 70.0, -69.0))
      }
   );
   private static final Set<String> bAN = bAM.stream().map(Pair::getA).collect(Collectors.toSet());
   private final List<Pair<Long, Vector3d>> bAO = new ArrayList<>();
   private final Map<Xk, ann.b> bAP = new HashMap<>();
   private transient ann.b bAQ;
   private transient ann.d bAR;
   private final transient List<ann.a> bAS = new ArrayList<>();
   private transient Vector3d bAT = null;
   private transient Vector3d bAU = null;
   private transient long bAV = 0L;
   private final transient Map<UI, Pair<Integer, Float>> bAW = new HashMap<>();
   private final transient asC<UI> bAX = new asC<>(1);
   private final Map<String, Set<String>> bAY = new HashMap<>();
   private transient long bAZ = 0L;
   private transient float bBa;
   @aiG
   private final ajZ.a bBb = new ajZ.a().aHW().ab(Arrays.asList("You died", "You were killed")).a(ake.STARTS_WITH).a((var1, var2) -> this.fG(true));
   @aiG
   private final ajZ.a bBc = new ajZ.a().aHW().a(ake.STARTS_WITH, "You dug out a Griffin Burrow! (").a((var1, var2) -> this.fG(false));
   @aiG
   private final ajZ.a bBd = new ajZ.a().aHW().a(ake.CONTAINS, "You dug out ").a((var1, var2) -> {
      if (!var1.bqz.contains("Griffin")) {
         this.aPM();
      }
   });
   @aiG
   private final ajZ.a bBe = new ajZ.a().aHW().a(ake.EQUALS, "You finished the Griffin burrow chain! (4/4)").a((var1, var2) -> this.fG(false));

   private void M(double var1, double var3, double var5) {
      ais var7 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var7.isEnabled() && (var7.mythologicalRitualShowBurrowInChat.isTrue() || var7.mythologicalRitualPingNearbyParticles.isTrue())) {
         if (asw.isOnSkyblock() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInHub()) {
            if (ais.bhL.a(net.badlion.a.amy.c.MYTHOLOGICAL_RITUAL)) {
               long var8 = System.currentTimeMillis();
               Iterator var10 = this.bAO.iterator();

               while (var10.hasNext()) {
                  Pair var11 = (Pair)var10.next();
                  if ((Long)var11.getA() < var8) {
                     var10.remove();
                  } else {
                     double var12 = ((Vector3d)var11.getB()).x - var1;
                     double var14 = ((Vector3d)var11.getB()).y - var3;
                     double var16 = ((Vector3d)var11.getB()).z - var5;
                     double var18 = var12 * var12 + var14 * var14 + var16 * var16;
                     if (var18 < 100.0) {
                        return;
                     }
                  }
               }

               this.bAO.add(Pair.of(var8 + 30000L, new Vector3d(var1, var3, var5)));
               if (var7.mythologicalRitualShowBurrowInChat.isTrue()) {
                  db.minecraft.UP().f(net.badlion.clientcommon.util.ab.a(LC.b("Burrow nearby!"), WY.AQUA));
               }

               if (var7.mythologicalRitualPingNearbyParticles.isTrue()) {
                  this.e("/assets/skyblockaddons/sounds/foundburrow.wav", var7.mythologicalRitualSoundVolume.floatValue());
               }
            }
         }
      }
   }

   @aiG
   private void d(ft var1) {
      if (asw.isOnSkyblock() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInHub()) {
         UJ var2 = var1.lq();
         if (var2.XX() || var2.XZ() && db.getInstance().fr().is1_14AndUp() && var2.Yc() > 0.5 && var2.Yd() > 0.5 && var2.Ye() > 0.5) {
            double var3 = 0.3;
            if (db.getInstance().fr().is1_14AndUp()) {
               var3 = 0.1;
            }

            if (var2.lP() % 1.0 < 0.05 || var2.lP() % 1.0 > 0.07 || !XG.F(Math.abs(var2.lO()) % 1.0, 0.5, var3) || !XG.F(Math.abs(var2.lQ()) % 1.0, 0.5, var3)) {
               return;
            }

            Xk var5 = db.minecraft.Vr().T((int)Math.floor(var2.lO()), (int)Math.floor(var2.lP()) - 1, (int)Math.floor(var2.lQ()));
            ann.b var6 = this.bAP.get(var5);
            if (var6 != null) {
               if (!var2.XZ()) {
                  var6.c(var2);
               }

               Xk var7 = db.minecraft.Vr().T((int)Math.floor(var2.lO()), (int)Math.floor(var2.lP()), (int)Math.floor(var2.lQ()));
               if (!var6.bBj && asA.I(var7)) {
                  var6.bBj = true;
                  this.M(var6.bjB.getX(), var6.bjB.getY(), var6.bjB.getZ());
               }
            } else if (System.currentTimeMillis() > this.bAV) {
               this.bAP.put(var5, new ann.b(var5));
            }
         }

         if (var2.XZ() || var2.XY()) {
            Xk var8 = db.minecraft.Vr().T((int)Math.floor(var2.lO()), (int)Math.floor(var2.lP()) - 1, (int)Math.floor(var2.lQ()));
            ann.b var4 = this.bAP.get(var8);
            if (var4 != null) {
               var4.c(var2);
            }
         }

         if (var2.XY() && (db.getInstance().fr().is1_12AndUp() || var2.Yc() == 1.0F && var2.Yd() == 0.0F && var2.Ye() == 0.0F) && this.bAR != null) {
            ann.a var9 = new ann.a(this.bAR, var2.lO(), var2.lP(), var2.lQ());
            this.bAS.add(var9);
            this.bAR = null;
            this.aPK();
         }
      }
   }

   private void aPK() {
      if (this.bAS.size() >= 2) {
         ann.a var1 = this.bAS.get(0);
         ann.a var2 = this.bAS.get(this.bAS.size() - 1);
         double var3 = (var2.bBg.bBl - var1.bBg.bBl) / this.bAS.size();
         double var5 = Math.E / var3;
         ann.a var7 = this.bAS.get(this.bAS.size() - 2);
         Vector3d var8 = new Vector3d(var7.x, var7.y, var7.z);
         Vector3d var9 = new Vector3d(var2.x, var2.y, var2.z).sub(var8).normalize(var5 - this.bAT.distance(var8)).add(var8);
         this.bAU = var9;
      }
   }

   @aiG
   private void d(fY var1) {
      if (asw.isOnSkyblock() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInHub()) {
         float var2 = db.minecraft.UR().ake();
         ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (this.bAU != null && var3.mythologicalRitualShowGuess.isTrue()) {
            UP var4 = db.minecraft.UP();
            Vector3d var5 = new Vector3d(var4.lO(), this.bAU.get(1), var4.lQ());
            String var6 = this.aPN().map(var0 -> "§7 (/warp " + var0 + ")").orElse("");
            int var7 = Math.min(255, 100 + (int)var5.distanceSquared(this.bAU));
            net.badlion.clientcommon.util.ci.a(new Vector3d(-0.5, 0.0, -0.5).add(this.bAU), new aCN(1.0F, 1.0F, 0.0F, var7 / 255.0F), true, true, var2);
            net.badlion.clientcommon.util.ci.a(this.bAU, WY.YELLOW + "Guess!" + var6, false, true, false, true, var2);
         }

         if (var3.mythologicalRitualGiaShield.isTrue()) {
            ArrayList var14 = new ArrayList();

            for (Entry var19 : this.bAW.entrySet()) {
               if (XG.F(((Float)((Pair)var19.getValue()).getB()).floatValue(), 0.0, 0.1) && ((UI)var19.getKey()).Xs() > 100000.0F) {
                  var14.add(var19.getKey());
               }

               WY var21;
               if ((Integer)((Pair)var19.getValue()).getA() == 0) {
                  var21 = WY.GREEN;
               } else if ((Integer)((Pair)var19.getValue()).getA() < 3) {
                  var21 = WY.YELLOW;
               } else {
                  var21 = WY.RED;
               }

               double var8 = ((UI)var19.getKey()).Xu() + (((UI)var19.getKey()).lO() - ((UI)var19.getKey()).Xu()) * var2;
               double var10 = ((UI)var19.getKey()).Xv() + (((UI)var19.getKey()).lP() - ((UI)var19.getKey()).Xv()) * var2;
               double var12 = ((UI)var19.getKey()).Xw() + (((UI)var19.getKey()).lQ() - ((UI)var19.getKey()).Xw()) * var2;
               net.badlion.clientcommon.util.ci.a(
                  var8, var10 + 2.0, var12, var21.toString() + ((Pair)var19.getValue()).getA() + " hits", false, true, false, true, var2
               );
            }

            for (UI var20 : var14) {
               this.bAW.compute(var20, (var1x, var2x) -> Pair.of(var2x.getA(), var20.Xs()));
            }
         }

         if (!var3.mythologicalRitualShowWaypoints.isFalse()) {
            for (ann.b var18 : this.bAP.values()) {
               var18.dh(var2);
            }
         }
      }
   }

   @aiG
   private void b(fR var1) {
      if (asw.isOnSkyblock() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInHub()) {
         if ((var1.lM().equals("random.anvil_land") || var1.lM().equals("block.anvil.land")) && var1.lR() == 0.8F) {
            if (var1.lS() == this.bBa) {
               return;
            }

            this.bBa = var1.lS();
            Vector3d var2 = new Vector3d(var1.lO(), var1.lP(), var1.lQ());
            UI var3 = null;
            double var4 = 625.0;

            for (UI var7 : this.bAW.keySet()) {
               double var8 = var2.distance(var7.lO(), var7.lP(), var7.lQ());
               if (var8 < var4) {
                  var4 = var8;
                  var3 = var7;
               }
            }

            if (var3 != null) {
               Pair var13 = this.bAW.get(var3);
               int var14 = (Integer)var13.getA();
               if (--var14 == -1) {
                  if (var3.Xs() > (Float)var13.getB() * 2.0F / 3.0F) {
                     var14 = 5;
                  } else if (var3.Xs() > (Float)var13.getB() / 3.0F) {
                     var14 = 6;
                  } else {
                     var14 = 7;
                  }
               }

               this.bAW.put(var3, Pair.of(var14, (Float)var13.getB()));
            }
         }

         if ((var1.lM().equals("note.harp") || var1.lM().equals("block.note_block.harp") || var1.lM().equals("block.note.harp")) && var1.lR() == 1.0F) {
            ann.d var10 = new ann.d(var1);
            this.bAR = var10;
            if (this.bAS.size() > 0 && System.currentTimeMillis() - this.bAS.get(this.bAS.size() - 1).timestamp > 500L) {
               this.bAS.clear();
            }

            if (this.bAS.size() > 0 && var10.bBl < this.bAS.get(this.bAS.size() - 1).bBg.bBl) {
               this.bAS.clear();
            }

            if (this.bAS.size() == 0) {
               UP var11 = db.minecraft.UP();
               Vector3d var12 = new Vector3d(var11.lO(), var11.lP(), var11.lQ());
               this.bAT = var12;
            }
         }
      }
   }

   @aiG
   private void b(eV var1) {
      if (asw.isOnSkyblock() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInHub()) {
         UI var2 = var1.kw();
         if (var2.Xp() && !this.bAW.containsKey(var2)) {
            this.bAW.put(var2, Pair.of(5, 0.0F));
            this.bBa = 0.0F;
         }

         this.bAX.add(var2);
      }
   }

   public void a(ais var1, List<amR> var2) {
      if (var1.isEnabled()) {
         for (amR var4 : var2) {
            String var5 = var4.getDisplayName();

            for (String var7 : bAJ) {
               if (var5.contains(var7)) {
                  this.a(var1, var4);
               }
            }
         }
      }
   }

   @aiG
   private void f(fT var1) {
      if (asw.isOnSkyblock()) {
         this.aPL();
      }

      if (asw.isOnSkyblock() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInHub() && db.minecraft.kA() != null) {
         ArrayList var2 = new ArrayList();

         for (Entry var4 : this.bAP.entrySet()) {
            if (((ann.b)var4.getValue()).aEk()) {
               var2.add(var4.getKey());
            }
         }

         for (Xk var12 : var2) {
            this.bAP.remove(var12);
         }

         ArrayList var11 = new ArrayList();

         for (UI var5 : this.bAW.keySet()) {
            boolean var6 = false;

            for (UI var8 : db.minecraft.kA().e(var5.lO() - 1.0, var5.lP(), var5.lQ() - 1.0, var5.lO() + 1.0, var5.lP() + 5.0, var5.lQ() + 1.0)) {
               if (var8.WN() != null && var8.WN().contains("Deep Sea Protector")) {
                  var6 = true;
                  break;
               }
            }

            if (var5.isDead() || var6) {
               var11.add(var5);
            }
         }

         for (UI var16 : var11) {
            this.bAW.remove(var16);
         }

         for (UI var17 : this.bAX.bbf()) {
            if (var17.WM()) {
               String var18 = var17.WN();
               if (var18.toLowerCase(Locale.ROOT).contains("inquis") && !var18.contains("'") && var17.f(db.minecraft.UP()) < 49.0) {
                  boolean var19 = false;

                  for (ann.b var9 : this.bAP.values()) {
                     if (var17.a(var9.bjB) < 36.0) {
                        var19 = true;
                     }
                  }

                  if (var19) {
                     ais.bhX.b(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR.INQUISITOR);
                  }
               }
            }
         }
      }
   }

   private void aPL() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         Va var2 = var1.Zb();
         if (var2 instanceof UZ) {
            UZ var3 = (UZ)var2;
            String var4 = WY.getTextWithoutFormattingCodes(var3.ZQ());
            if ("Hub Warps".equals(var4)) {
               long var5 = System.currentTimeMillis();
               if (var5 - this.bAZ >= 500L) {
                  this.bAZ = var5;

                  for (Vg var8 : var3.getContents()) {
                     if (!var8.isEmpty()) {
                        List var9 = var8.dB(false);
                        if (var9.size() > 1) {
                           String var10 = WY.getTextWithoutFormattingCodes((String)var9.get(1));
                           if (var10.startsWith("/warp ")) {
                              String var11 = var10.replace("/warp ", "");
                              if (bAN.contains(var11) && var9.stream().anyMatch(var0 -> WY.getTextWithoutFormattingCodes(var0).contains("Click to warp!"))) {
                                 this.aPO().add(var11);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void fG(boolean var1) {
      if (var1 && this.bAQ != null) {
         this.bAP.remove(this.bAQ.bjB);
         this.bAQ = null;
      } else {
         this.bAV = System.currentTimeMillis() + 1000L;
         UP var2 = db.minecraft.UP();
         if (var2 != null) {
            double var3 = var2.lO();
            double var5 = var2.lP();
            double var7 = var2.lQ();
            double var9 = 100.0;
            ann.b var11 = null;

            for (ann.b var13 : this.bAP.values()) {
               double var14 = var13.N(var3, var5, var7);
               if (var14 < var9) {
                  var9 = var14;
                  var11 = var13;
               }
            }

            if (var11 != null) {
               this.bAP.remove(var11.bjB);
            }
         }
      }
   }

   private void aPM() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         double var2 = var1.lO();
         double var4 = var1.lP();
         double var6 = var1.lQ();

         for (ann.b var9 : this.bAP.values()) {
            if (var9.N(var2, var4, var6) <= 100.0) {
               this.bAQ = var9;
            }
         }
      }
   }

   public void aEO() {
      this.bAO.clear();
      this.bAP.clear();
      this.bAU = null;
      this.bAW.clear();
      this.bAS.clear();
   }

   private void a(ais var1, amR var2) {
      if (var1.mythologicalRitualAnnounceMythosLoot.isTrue()) {
         this.e("/assets/skyblockaddons/sounds/rareloot.wav", var1.mythologicalRitualSoundVolume.floatValue());
         db.minecraft.UP().f(net.badlion.clientcommon.util.ab.mp(LC.b("RARE DROP! {0}", var2.getDisplayName())).a(WY.GOLD, 2));
      }
   }

   private void e(String var1, float var2) {
      InputStream var3 = ann.class.getResourceAsStream(var1);
      if (var3 == null) {
         LOGGER.warn("Failed to play sound " + var1 + ": not found");
      } else {
         try (AudioInputStream var4 = AudioSystem.getAudioInputStream(var3)) {
            Clip var6 = AudioSystem.getClip();
            var6.open(var4);
            FloatControl var7 = (FloatControl)var6.getControl(Type.MASTER_GAIN);
            var7.setValue(var2 - 30.0F);
            var6.start();
         } catch (Exception var18) {
            LOGGER.warn("Failed to play sound " + var1 + ": " + var18.getMessage(), var18);
         }
      }
   }

   private Optional<String> aPN() {
      if (db.minecraft.UP() != null && this.bAU != null) {
         Vector3d var1 = db.minecraft.UP().Zm();
         String var2 = null;
         double var3 = var1.distanceSquared(this.bAU) - 2500.0;

         for (Pair var6 : bAM) {
            if (this.aPO().contains(var6.getA())) {
               double var7 = this.bAU.distanceSquared((Vector3dc)var6.getB());
               if (var7 < var3) {
                  var2 = (String)var6.getA();
                  var3 = var7;
               }
            }
         }

         return Optional.ofNullable(var2);
      } else {
         return Optional.empty();
      }
   }

   private Set<String> aPO() {
      return this.bAY.computeIfAbsent(asw.getProfileName(), var0 -> new HashSet<>());
   }

   public void aPP() {
      if (this.aPO().isEmpty()) {
         this.aPQ();
      } else {
         Optional var1 = this.aPN();
         if (var1.isPresent()) {
            if (db.minecraft.UP() != null) {
               db.minecraft.UP().dP("/warp " + (String)var1.get());
            }
         }
      }
   }

   private void aPQ() {
      Xl var1 = net.badlion.clientcommon.util.ab.mr(
         LC.b(
            "{0}[BLC] {1}To use the warp to nearest keybind, we need to find what warps are unlocked, {2}CLICK HERE{1} to do this!",
            WY.AQUA,
            WY.GREEN,
            WY.YELLOW,
            WY.GREEN
         )
      );
      var1.b(UV.a.RUN_COMMAND, aiW.F(aqf::aqQ));
      db.minecraft.UP().f(var1);
   }

   public class a {
      public long timestamp = System.currentTimeMillis();
      public ann.d bBg;
      public double x;
      public double y;
      public double z;

      public a(ann.d var2, double var3, double var5, double var7) {
         this.bBg = var2;
         this.x = var3;
         this.y = var5;
         this.z = var7;
      }
   }

   public static class b {
      public Xk bjB;
      public ann.c bBi;
      public boolean bBj = false;
      private long bBk;

      public b(Xk var1) {
         this.bjB = var1;
         this.bBi = null;
         this.bBk = System.currentTimeMillis();
      }

      public boolean aEk() {
         return System.currentTimeMillis() - this.bBk > 30000L;
      }

      public double y(Xk var1) {
         return this.N(var1.getX(), var1.getY(), var1.getZ());
      }

      public double N(double var1, double var3, double var5) {
         double var7 = var1 - this.bjB.getX();
         double var9 = var3 - this.bjB.getY();
         double var11 = var5 - this.bjB.getZ();
         return var7 * var7 + var9 * var9 + var11 * var11;
      }

      public void dh(float var1) {
         if (this.bBj) {
            net.badlion.clientcommon.util.ci.a(this.bjB, ann.bAK, 3.0F, true, var1);
            net.badlion.clientcommon.util.ci.a(this.bjB, ann.bAL, true, true, var1);
            String var2 = "Unknown";
            if (this.bBi != null) {
               switch (this.bBi) {
                  case START:
                     var2 = "Start";
                     break;
                  case MOB:
                     var2 = "Mob";
                     break;
                  case TREASURE:
                     var2 = "Treasure";
               }
            }

            Vw var3 = db.minecraft.getRenderManager();
            double var4 = this.bjB.getX() + 0.5;
            double var6 = this.bjB.getY() + 1.5;
            double var8 = this.bjB.getZ() + 0.5;
            double var10 = this.bjB.getX() + 0.5 - var3.acs();
            double var12 = this.bjB.getY() + 0.5 - var3.act();
            double var14 = this.bjB.getZ() + 0.5 - var3.acu();
            double var16 = Math.sqrt(var10 * var10 + var12 * var12 + var14 * var14);
            String var18 = (int)var16 + "m§r";
            String var19 = var2 + " [" + var18 + "]";
            net.badlion.clientcommon.util.ci.a(var4, var6, var8, var19, false, true, false, true, var1);
         }
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            ann.b var2 = (ann.b)var1;
            return this.bjB.equals(var2.bjB);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.bjB);
      }

      public void c(UJ var1) {
         this.bBk = System.currentTimeMillis();
         if (this.bBi == null) {
            if (var1.XZ()) {
               if (XG.F(var1.Yc(), 0.23, 0.1) && XG.F(var1.Yd(), 0.55, 0.1) && XG.F(var1.Ye(), 0.7, 0.1)) {
                  this.bBi = ann.c.START;
               }

               if (XG.F(var1.Yc(), 0.75, 0.1) && XG.F(var1.Yd(), 0.7, 0.1) && XG.F(var1.Ye(), 0.7, 0.1)) {
                  this.bBi = ann.c.MOB;
               }
            }

            if (var1.XY()) {
               this.bBi = ann.c.TREASURE;
            }
         }
      }
   }

   public static enum c {
      MOB,
      TREASURE,
      START;
   }

   public static class d {
      private final double bBl;
      private final double x;
      private final double y;
      private final double z;

      public d(fR var1) {
         this.bBl = var1.lS();
         this.x = var1.lO();
         this.y = var1.lP();
         this.z = var1.lQ();
      }
   }
}
