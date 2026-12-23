package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.clientcommon.event.Event;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aaN extends Ys {
   public static final Logger LOGGER = LogManager.getLogger(aaN.class);
   public static final Gson aTv = new GsonBuilder()
      .registerTypeAdapter(acG.class, new ade())
      .registerTypeAdapter(adF.class, new adf())
      .registerTypeAdapter(Date.class, new acZ())
      .setPrettyPrinting()
      .create();
   public static final adO aTw = new adO();
   public static final adQ aTx = new adQ("3.0.1");
   public static final String aTy;
   public static final acB aTz = new acB();
   public static final acQ aTA = new acQ();
   public static final acP aTB = new acP();
   public static final acI aTC = new acI();
   public static final acT aTD = new acT();
   public static final acK aTE = new acK();
   public static final acF aTF = new acF();
   private static final acS aTG = new acS();
   private static final acX aTH = new acX();
   public static acy aTI;
   public static acH aTJ;
   private final transient AtomicBoolean aTK = new AtomicBoolean(true);
   @aBP
   private acG config;

   public aaN() {
      super(LC.cW("AutoTip"), LC.cW("Automatically tip players on Hypixel"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(76, 76);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931380-AutoTip-Mod");
      this.names.add("Hypixel");
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      if (this.config != null) {
         this.config.init();
      } else {
         this.config = new acG();
      }

      this.apC();
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
      super.init();
   }

   @Override
   public void reset() {
      this.config.b(acz.COMPACT);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Ze<>(LC.b("Display Mode"), this.config.ate(), acz.values(), var1x -> this.config.b(var1x).atg()));
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fq && aTE.isLoggedIn()) {
         aTH.atP();
      }

      if (var1 instanceof eO && aTE.isLoggedIn()) {
         aTG.a(this, (eO)var1);
      }

      if (var1 instanceof fI || var1 instanceof fM) {
         aTD.atO();
      }

      if (var1 instanceof fJ) {
         aTD.a(this, (fJ)var1);
      }

      super.onEvent(var1);
   }

   public void apz() {
      acl var1 = act.asU().asV();
      if (!var1.isSuccess()) {
         throw new IllegalStateException("Connection error while fetching global settings");
      } else {
         aTJ = var1.asJ();
      }
   }

   public void apA() {
      aci var1 = acq.a(this).asR();
      if (!var1.isSuccess()) {
         throw new IllegalStateException("Could not fetch locale");
      } else {
         aTI = var1.asE();
      }
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (var1 != this.config.isEnabled()) {
         this.config.a(this, var1).atg();
         if (var1) {
            aTD.c(this);
         } else if (aTE.isLoggedIn()) {
            aTA.a(acQ.a.LOGOUT, aTE::logout);
         }
      }
   }

   public acG apB() {
      return this.config;
   }

   private void apC() {
      aTA.atL().execute(() -> {
         try {
            aTw.auq();
            acG var1 = this.config.ath();
            this.apz();
            this.apA();
            aTC.b(var1);
            boolean var2 = this.config.isEnabled();
            if (this.isEnabled() != var2) {
               db.minecraft.q(() -> this.setEnabled(var2));
            }
         } catch (IOException var3) {
            aTz.n(LC.b("AutoTip is forced disabled because it couldn't create the required files."));
         } catch (Exception var4) {
            aTz.n(LC.b("AutoTip is disabled because it couldn't connect to the API."));
         }
      });
   }

   public void login() {
      if (this.aTK.compareAndSet(true, false)) {
         db.minecraft.Vl().a(aTF);
         db.minecraft.Vl().a(new acD(this));
         Runtime.getRuntime().addShutdownHook(new Thread(() -> aTE.ej(3000)));
      }

      if (!aTE.isLoggedIn()) {
         aTA.a(acQ.a.LOGIN, aTE::login);
      }
   }

   static {
      aBS var0 = db.getInstance().fr();
      if (var0 == aBS.v1_8) {
         aTy = "badlion-1.8.9";
      } else if (var0 == aBS.v1_12) {
         aTy = "badlion-1.12.2";
      } else {
         String var1;
         try {
            String[] var2 = var0.toFormattedString().split("\\.");
            var1 = "badlion-" + var2[0] + "." + var2[1];
         } catch (Exception var3) {
            var1 = "badlion-" + var0.toFormattedString();
         }

         aTy = var1;
      }
   }
}
