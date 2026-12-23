package net.badlion.a;
import mc.*;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.odin.OdinNative;
import net.badlion.odin.settings.AudioDeviceList;
import net.badlion.odin.settings.OdinSettings;
import net.badlion.odin.settings.AudioDeviceList.AudioDevice;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class azi {
   private static final Logger LOGGER = LogManager.getLogger(azi.class);
   public static final ayY coU = new ayY("System Default");
   private static final long coV = Duration.of(10L, ChronoUnit.MINUTES).toMillis();
   private static final long coW = Duration.of(15L, ChronoUnit.MINUTES).toMillis();
   private final OdinNative coX = OdinNative.getInstance();
   private final net.badlion.a.azj coY = new net.badlion.a.azj(this);
   private boolean coZ = false;
   private boolean cpa = false;
   @Nullable
   private Boolean cpb = null;
   @Nullable
   private Boolean cpc = null;
   @Nullable
   private Boolean cpd = null;
   private boolean muted = false;
   private volatile boolean cpe = false;
   private net.badlion.a.azd cpf;
   private azg cpg;
   private volatile long cph = -1L;
   private volatile long cpi = -1L;
   private net.badlion.a.azc cpj = null;
   private net.badlion.a.aze.a cpk = null;

   boolean a(String var1, azC var2) {
      if (!this.boa()) {
         this.cpj = null;
         return true;
      } else if (this.cpj != null) {
         throw new IllegalStateException("Attempted to join room when activeRoom != null !");
      } else if (!this.bnU()) {
         return false;
      } else {
         long var3 = this.coX.JoinRoom(var1, 0.0F, 0.0F, 0.0F, true, false);
         if (var3 != -1L) {
            this.cpi = -1L;
            this.cph = this.cpe ? System.currentTimeMillis() : -1L;
            this.cpj = new net.badlion.a.azc(var3, var2);
         }

         new ayZ("odinBridge", "JoinRoom").j("roomHandle", var3).execute();
         return var3 != -1L;
      }
   }

   private boolean bnU() {
      String var1 = "";

      try {
         var1 = db.getInstance().fo().bzY();
      } catch (Exception var3) {
         LOGGER.error("Error creating skin head", var3);
      }

      this.cpk = new net.badlion.a.aze.a(db.minecraft.lT().getUsername(), var1);
      String var2 = db.iR.toJson(this.cpk);
      if (!this.coX.UpdateUserExtraData(var2)) {
         new ayZ("eventCallback", "UpdateUserExtraData").j("success", false).j("json", var2).execute();
         return false;
      } else {
         return true;
      }
   }

   boolean bnV() {
      if (!this.boa()) {
         this.cpj = null;
         return true;
      } else if (this.cpj == null) {
         throw new IllegalStateException("Attempted to leave room when activeRoom == null !");
      } else {
         long var1 = this.cpj.getHandle();
         boolean var3 = this.coX.LeaveRoom(var1);
         if (var3) {
            this.cph = this.cpi = -1L;
            this.cpj = null;
         }

         new ayZ("odinBridge", "LeaveRoom").j("roomHandle", var1).j("success", var3).execute();
         return var3;
      }
   }

   @Nullable
   net.badlion.a.azc bnW() {
      return this.cpj;
   }

   public void bnX() {
      if (this.boa()) {
         this.bnY();
         this.bnZ();
         this.bog().update();
         this.boh().update();
      }
   }

   private void bnY() {
      if (this.cpj != null) {
         long var1 = System.currentTimeMillis();
         boolean var3 = this.cpi >= 0L && var1 - this.cpi >= coV;
         boolean var4 = this.cph >= 0L && var1 - this.cph >= coW;
         if (var3 || var4) {
            new ayZ("odinBridge", "autoDisconnect")
               .j("roomHandle", this.cpj.getHandle())
               .j("timeSinceAlone", this.cpi)
               .j("timeSinceDeafened", this.cph)
               .execute();
            net.badlion.a.aza.bny().bol();
         }
      }
   }

   private void bnZ() {
      Boolean var1 = this.muted;
      Boolean var2 = this.cpe;
      Boolean var3 = db.jG.k(net.badlion.a.aza.bnA().bnl().mh());
      if (var1 != this.cpb || var2 != this.cpc || var3 != this.cpd) {
         this.cpb = var1;
         this.cpc = var2;
         this.cpd = var3;
         net.badlion.a.aza.cox.execute(() -> {
            if (this.boa()) {
               boolean var4 = this.coX.SetMuted(var1, var2, var3);
               if (!var4) {
                  new ayZ("odinBridge", "SetMutedFailure").execute();
               }
            }
         });
      }
   }

   private void reset() {
      this.cpb = this.cpc = this.cpd = null;
      this.cpj = null;
      this.cph = this.cpi = -1L;
      this.bog().reset();
      this.boh().reset();
   }

   public void gV(boolean var1) {
      if (!this.coZ) {
         if (var1 != this.cpa) {
            if (var1) {
               this.start();
            } else {
               this.stop();
            }
         }
      }
   }

   private void start() {
      if (!this.cpa && !this.coZ) {
         this.coZ = true;
         net.badlion.a.aza var1 = net.badlion.a.aza.bnA();
         net.badlion.a.aza.cox
            .execute(
               () -> {
                  try {
                     Boolean var2 = new ayZ("odinBridge", "Startup").d(() -> this.coX.Startup(this.coY, new OdinSettings(var1.bnq().toOdin(), var1.bnr())));
                     if (var2 == null || !var2) {
                        var1.a(aHH.a.ERROR, LC.b("Failed to connect to Voice platform"));
                        return;
                     }

                     AudioDeviceList var3 = this.bod();
                     List var4 = var3.getInputDevices();
                     List var5 = var3.getOutputDevices();
                     if (var4.isEmpty() || var5.isEmpty()) {
                        new ayZ("odinBridge", "StartupError")
                           .j("info", "No audio devices")
                           .j("inputDevices", var4.size())
                           .j("outputDevices", var5.size())
                           .execute();
                        var1.a(aHH.a.ERROR, LC.b("Failed to initialize Voice Mod, no system audio devices found!"));
                        this.coX.Shutdown();
                        return;
                     }

                     ayY var6 = var1.bns();
                     ayY var7 = var1.bnt();
                     Optional var8 = var6.aI(var4);
                     Optional var9 = var7.aI(var5);
                     if (!var8.isPresent()) {
                        new ayZ("odinBridge", "StartupWarning").j("info", "No odin input device '" + var6.getName() + "', reverting to default").execute();
                        var1.a(aHH.a.WARNING, LC.b("No input audio device '{0}' found, reverting to {1}", var6.getName(), coU.getName()));
                        var6 = coU;
                        var8 = var6.aI(var4);
                     }

                     if (!var9.isPresent()) {
                        new ayZ("odinBridge", "StartupWarning").j("info", "No odin output device '" + var7.getName() + "', reverting to default").execute();
                        var1.a(aHH.a.WARNING, LC.b("No output audio device '{0}' found, reverting to {1}", var7.getName(), coU.getName()));
                        var7 = coU;
                        var9 = var7.aI(var5);
                     }

                     if (!var8.isPresent() || !var9.isPresent()) {
                        new ayZ("odinBridge", "StartupError")
                           .j("info", "No odin audio devices")
                           .j("inputDevices", var4.size())
                           .j("outputDevices", var5.size())
                           .j("targetInputDevice", var6.toString())
                           .j("targetOutputDevice", var7.toString())
                           .j("odinInputDevice", var8.isPresent())
                           .j("odinOutputDevice", var9.isPresent())
                           .execute();
                        var1.a(aHH.a.ERROR, LC.b("Failed to setup Voice Mod, invalid audio devices!"));
                        this.coX.Shutdown();
                        return;
                     }

                     try {
                        boolean var10 = this.coX.SetAudioDevice(true, ((AudioDevice)var8.get()).getDeviceId());
                        boolean var11 = this.coX.SetAudioDevice(false, ((AudioDevice)var9.get()).getDeviceId());
                        new ayZ("odinBridge", "StartupInitDevices").j("inputDevice", var10).j("outputDevice", var11).execute();
                     } finally {
                        db.jp.c(() -> this.cpa = true);
                     }
                  } finally {
                     db.jp.m(() -> {
                        this.coZ = false;
                        new ayZ("odinBridge", "StartupPost").execute();
                        yF var1xx = db.getInstance().fI().r(yF.class);
                        if (var1xx != null) {
                           var1xx.zl();
                        }
                     });
                  }
               }
            );
      }
   }

   private void stop() {
      if (this.cpa && !this.coZ) {
         if (net.badlion.a.aza.bny().bom().isPresent()) {
            net.badlion.a.aza.bny().bol();
         }

         this.coZ = true;
         new ayZ("odinBridge", "Shutdown").execute();
         this.cpa = false;
         net.badlion.a.aza.cox.execute(() -> {
            try {
               this.coX.Shutdown();
            } finally {
               db.jp.m(() -> {
                  this.reset();
                  this.coZ = false;
                  new ayZ("odinBridge", "ShutdownPost").execute();
                  yF var1 = db.getInstance().fI().r(yF.class);
                  db.getInstance().fI().o(yu.class);
                  db.getInstance().fI().o(net.badlion.a.yv.class);
                  if (var1 != null) {
                     var1.zl();
                  }
               });
            }
         });
      }
   }

   public boolean boa() {
      return this.cpa && !this.coZ;
   }

   public boolean c(ayY var1) {
      if (!this.boa()) {
         return true;
      } else {
         Optional var2 = var1.aI(this.coX.GetAudioDevices().getInputDevices());
         if (!var2.isPresent()) {
            new ayZ("odinBridge", "updateInputDevice").j("info", "No odin input device '" + var1.getName() + "'").execute();
            return false;
         } else {
            boolean var3 = this.coX.SetAudioDevice(true, ((AudioDevice)var2.get()).getDeviceId());
            new ayZ("odinBridge", "updateInputDevice").j("success", var3).execute();
            return var3;
         }
      }
   }

   public boolean d(ayY var1) {
      if (!this.boa()) {
         return true;
      } else {
         Optional var2 = var1.aI(this.coX.GetAudioDevices().getOutputDevices());
         if (!var2.isPresent()) {
            new ayZ("odinBridge", "updateOutputDevice").j("info", "No odin output device '" + var1.getName() + "'").execute();
            return false;
         } else {
            boolean var3 = this.coX.SetAudioDevice(false, ((AudioDevice)var2.get()).getDeviceId());
            new ayZ("odinBridge", "updateOutputDevice").j("success", var3).execute();
            return var3;
         }
      }
   }

   public void a(ayZ var1) {
      var1.j("odinActive", this.cpa);
      var1.j("odinLoading", this.coZ);
   }

   public boolean bob() {
      return this.muted;
   }

   public boolean boc() {
      return this.cpe;
   }

   public void gW(boolean var1) {
      this.muted = var1;
   }

   public void gX(boolean var1) {
      this.cpe = var1;
      this.cph = var1 ? System.currentTimeMillis() : -1L;
   }

   public void a(ayW var1, float var2) {
      if (this.boa()) {
         net.badlion.a.aza.cox
            .execute(
               () -> new ayZ("odinBridge", "UpdateSettings").j("setting", "micMode->" + var1.toString()).j("setting", "voiceThreshold->" + var2).N(() -> {
                  if (this.boa()) {
                     this.coX.UpdateSettings(new OdinSettings(var1.toOdin(), var2));
                  }
               })
            );
      }
   }

   boolean b(long var1, UUID var3, long var4) {
      this.bog().a(var1, var3, var4);
      this.boh().a(var1, var3, var4);
      return false;
   }

   boolean g(long var1, long var3) {
      this.bog().f(var1, var3);
      this.boh().f(var1, var3);
      return false;
   }

   public AudioDeviceList bod() {
      return this.coX.GetAudioDevices();
   }

   net.badlion.a.aze.a boe() {
      return this.cpk;
   }

   void at(long var1) {
      this.cpi = var1;
   }

   public OdinNative bof() {
      return this.coX;
   }

   private net.badlion.a.azd bog() {
      if (this.cpf == null) {
         this.cpf = new net.badlion.a.azd(this);
      }

      return this.cpf;
   }

   public azg boh() {
      if (this.cpg == null) {
         this.cpg = new azg(this);
      }

      return this.cpg;
   }
}
