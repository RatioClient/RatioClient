package net.badlion.a;
import mc.*;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import net.badlion.clientcommon.event.Event;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBX(
   bpW = "3.5"
)
public class afx extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(afx.class);
   private static final File bbF = new File(db.minecraft.UE(), "config/oofmod/sounds");
   @aBP
   private final Map<afB, afC> killsoundSettings = new HashMap<>();
   private final transient net.badlion.a.afz bbG = new net.badlion.a.afz();

   public afx() {
      super(LC.cW("OofMod"), LC.cW("Play custom sounds when you kill another player"), false, Yv.HYPIXEL, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(133, 128);
      this.addModCredits(new Yu(LC.cW("Created by powns")).a(Yu.a.YOUTUBE, "https://www.youtube.com/pownsdev").a(Yu.a.TWITTER, "https://twitter.com/P0WNS"));
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      if (!bbF.exists()) {
         bbF.mkdirs();
      }

      Arrays.stream(afB.values()).map(afC::new).forEach(var1 -> {
         afC var10000 = this.killsoundSettings.putIfAbsent(var1.axA(), var1);
      });
      this.killsoundSettings.values().forEach(afC::axH);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.ENTITY_ADDED);
      this.registerEvent(net.badlion.clientcommon.event.a.PLAYER_HIT_ENTITY);
      this.registerEvent(net.badlion.clientcommon.event.a.TITLE_EVENT);
      super.init();
   }

   @Override
   public void reset() {
      this.killsoundSettings.values().forEach(afC::reset);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      this.killsoundSettings.values().forEach(afC::axH);
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      var4.a(LC.b("Open Sounds Folder"), () -> db.minecraft.k(bbF));

      for (Entry var6 : this.killsoundSettings.entrySet()) {
         afB var7 = (afB)var6.getKey();
         String var8 = var7.getDisplayName();
         String var9 = var7.getDescription();
         afC var10 = (afC)var6.getValue();
         YQ var11 = var4.b(LC.b("{0} Sound Settings", var8), gP.vT);
         if (var9 != null) {
            var11.fh(var9);
         }

         var11.a(new Zh(LC.b("Enabled"), var10.getEnabled()));
         String var12 = LC.b("Selected Sound File");
         var11.a(new Ze<>(var12, var10.axE(), this.axw().toArray(new String[0]), var10::fU));
         var11.a(
            new Zl(LC.b("{0} Sound Volume", var8), (var1x, var2x) -> var10.axF().setValue(var2x - 20.0F), var10.axF().floatValue() + 20.0F, 1.0F, 50.0F, 1.0F)
         );
      }

      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof eO) {
            this.bbG.c((eO)var1);
         } else if (var1 instanceof fU) {
            this.bbG.a((fU)var1);
         } else if (var1 instanceof fT) {
            this.bbG.atP();
         } else if (var1 instanceof eV) {
            this.bbG.a((eV)var1);
         } else if (var1 instanceof fx) {
            this.bbG.a((fx)var1);
         }

         super.onEvent(var1);
      }
   }

   public void a(afB var1) {
      afC var2 = this.killsoundSettings.get(var1);
      if (var2 == null) {
         LOGGER.info("Kill sound setting not found, this should not be possible!");
      } else if (var2.getEnabled().getValue()) {
         InputStream var3;
         if (this.axw().isEmpty()) {
            var3 = net.badlion.clientcommon.util.x.getResourceAsStream("assets/minecraft/sounds/oof.wav");
         } else {
            try {
               var3 = var2.axG();
            } catch (IOException var18) {
               LOGGER.error("Could not open input stream", var18);
               return;
            }
         }

         if (var3 == null) {
            LOGGER.error("Could not find kill sound");
         } else {
            BufferedInputStream var4 = new BufferedInputStream(var3);

            try (AudioInputStream var5 = AudioSystem.getAudioInputStream(var4)) {
               Clip var7 = AudioSystem.getClip();
               var7.open(var5);
               FloatControl var8 = (FloatControl)var7.getControl(Type.MASTER_GAIN);
               var8.setValue(var2.axF().getValue() - 30.0F);
               var7.start();
            }
         }
      }
   }

   public net.badlion.a.afz axv() {
      return this.bbG;
   }

   private List<String> axw() {
      ArrayList var1 = new ArrayList();
      var1.add("oof.wav");

      for (File var5 : bbF.listFiles()) {
         String var6 = var5.getName();
         if (var6.endsWith(".wav") && !var1.contains(var6)) {
            var1.add(var5.getName());
         }
      }

      return var1;
   }

   public afC axx() {
      return this.killsoundSettings.get(afB.PLAYER_KILL);
   }

   public afC axy() {
      return this.killsoundSettings.get(afB.BEDWARS_WIN);
   }

   public static afx axz() {
      return db.getInstance().getActiveModProfile().getOofMod();
   }
}
