package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class aza extends net.badlion.clientcommon.mods.render.bF {
   public static final ExecutorService cox = Executors.newSingleThreadExecutor();
   public static final float coy = 20.0F;
   public static final String coz = "badlion:vp";
   public static final String coA = "badlion:vpr";
   private static azi coB;
   private static net.badlion.a.azk coC;
   private static aJc coD;
   @aBP
   private final gm pushToTalk = new gm();
   @aBP
   private final gm toggleMute = new gm();
   @aBP
   private final gm toggleDeafen = new gm();
   @aBP
   private final gm openSettings = new gm();
   @aBP
   private final gm openMyRoom = new gm();
   @aBP
   private ayW mode = ayW.VOICE_ACTIVITY;
   @aBP
   private float voiceThreshold = 0.7F;
   @aBP
   private ayY inputDevice = azi.coU;
   @aBP
   private ayY outputDevice = azi.coU;
   @aBP
   private final MutableBoolean enableProximityChat = new MutableBoolean(false);
   private final transient auh aUF;
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private transient long coE = -1L;

   public aza() {
      super(LC.cW("Voice Mod"), LC.cW("Communicate via voice with other players around you."), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(256, 256);
      this.names.add("Voice");
      this.forceAddMod = true;
      this.setShowInModslist(true);
      this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.9953125F, 0.46944445F, 420.0F, 30.0F, 1920, 1080));
      this.aUF = new auh(this);
   }

   @Override
   public void reset() {
      super.reset();
      this.pushToTalk.reset();
      this.toggleMute.reset();
      this.toggleDeafen.reset();
      this.openSettings.reset();
      this.openMyRoom.reset();
      this.mode = ayW.VOICE_ACTIVITY;
      this.voiceThreshold = 0.7F;
      this.inputDevice = azi.coU;
      this.outputDevice = azi.coU;
      this.defaultBox.setSize(420.0F, 30.0F);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      return Collections.emptyMap();
   }

   @Nullable
   @Override
   public yM anz() {
      return new yF(db.getInstance().fI().Ac());
   }

   public boolean bng() {
      yQ var1 = db.getInstance().fI();
      if (!this.isEnabled()) {
         var1.a(
            new qk(
               LC.b("Voice Mod"),
               LC.b("Enable 'Voice Mod' from the mod menu to access this feature. This will establish a connection with our Voice platform"),
               LC.b("Take me there"),
               LC.b("Cancel"),
               qk.a.CONFIRM,
               var2x -> {
                  if (var2x) {
                     yM var3x = this.anz();
                     if (var3x != null) {
                        var1.a(var3x, true);
                     }
                  }
               }
            ),
            true
         );
         return false;
      } else if (!bnx().boa()) {
         this.a(aHH.a.INFO, LC.b("A connection is being established with our Voice platform, please wait"));
         return false;
      } else {
         yM var2 = var1.Ac();
         net.badlion.a.azk var3 = bny();
         Optional var4 = var3.bom();
         if (var4.isPresent()) {
            var1.a(new yE(var2, (net.badlion.a.azc)var4.get()), true);
         } else {
            var1.a(new yC(var2, var3.boo()), true);
         }

         return true;
      }
   }

   public void a(aHH.a var1, String var2) {
      db.getInstance().fJ().a(new aHI().a(var1).lM(LC.b("Voice")).lN(var2).byS());
   }

   public void a(azC var1, int var2) {
      List var3 = db.getInstance().getWrapper().getPermissions();
      if (var3.contains("premiumplus")) {
         if (var2 >= var1.boE()) {
            this.a(aHH.a.INFO, LC.b("Your room has reached its maximum capacity of {0} connected users.", var1.boE()));
         }
      } else {
         boolean var4 = var3.contains("insider");
         String var5 = var4 ? "Premium" : "Free";
         String var6 = var4 ? "Premium+" : "Premium";
         String var7 = var4 ? gP.zG.nz() : gP.zF.nz();
         String var8 = "";
         if (var2 >= var1.boE()) {
            var8 = LC.b("Your room has reached its maximum capacity!{0}", "\n\n");
         }

         db.getInstance()
            .fJ()
            .a(
               new aHI()
                  .lM(LC.b("Attention!"))
                  .lN(
                     var8
                        + LC.b(
                           "{0} users are limited to a maximum of {1} players in their Voice room.{2}Upgrade your rank to increase the limit.",
                           var5,
                           var1.boE(),
                           "\n\n"
                        )
                  )
                  .e(LC.b("Upgrade to {0}", var6), () -> db.minecraft.dI("https://store.badlion.net/category/premium"))
                  .lO(var7)
                  .aC(TimeUnit.SECONDS.toMillis(10L))
                  .byS()
            );
      }
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Voice"), LC.b("Push to Talk"), this.pushToTalk, null));
      Runnable var2 = () -> {
         yC var0 = db.getInstance().fI().r(yC.class);
         net.badlion.a.azk var1x = bny();
         if (var0 != null) {
            var0.b(var1x.boo());
         } else {
            yE var2x = db.getInstance().fI().r(yE.class);
            if (var2x != null) {
               bny().bom().ifPresent(var2x::b);
            }
         }
      };
      var1.a(new gn(LC.b("Voice"), LC.b("Toggle Mute"), this.toggleMute, var2x -> {
         if (var2x) {
            this.bnj();
            var2.run();
            return true;
         } else {
            return false;
         }
      }));
      var1.a(new gn(LC.b("Voice"), LC.b("Toggle Deafen"), this.toggleDeafen, var2x -> {
         if (var2x) {
            this.bnk();
            var2.run();
            return true;
         } else {
            return false;
         }
      }));
      var1.a(new gn(LC.b("Voice"), LC.b("Open Voice Mod"), this.openSettings, var0 -> {
         if (var0) {
            yM var1x = db.getInstance().fI().Ac();
            if (var1x == null || !var1x.zv()) {
               db.getInstance().fI().d(new yF(null));
               return true;
            }
         }

         return false;
      }));
      var1.a(new gn(LC.b("Voice"), LC.b("Open my Room"), this.openMyRoom, var1x -> {
         if (var1x) {
            yM var2x = db.getInstance().fI().Ac();
            if (var2x == null || !var2x.zv()) {
               this.bng();
               return true;
            }
         }

         return false;
      }));
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      bnx().gV(var1);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_LOAD);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.setShowInModslist(true);
      this.zc();
      bnx().gV(this.isEnabled());
   }

   public void zc() {
      azi var1 = bnx();
      if (var1.boa()) {
         var1.a(this.mode, this.voiceThreshold);
         var1.c(this.inputDevice);
         var1.d(this.outputDevice);
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT && this.isEnabled() && bnx().boa()) {
         bnx().bnX();
         bny().bnX();
      }

      if (var1 instanceof fC) {
         if (!this.isEnabled() || !bnx().boa()) {
            return;
         }

         Optional var2 = bny().bom();
         if (!var2.isPresent()) {
            return;
         }

         String var3 = LC.b("You have {0} players in your voice room", ((net.badlion.a.azc)var2.get()).bnI().size());
         boolean var4 = this.graphicModeSettings.iG().getValue() || !db.jn.Mm();
         this.fd(var4);
         this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
         this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var3));
         this.fe(var4);
      }

      if (var1 instanceof fX && this.isEnabled() && bnx().boa()) {
         bnx().boh().c(this);
      }

      if (var1 instanceof fI && this.isEnabled() && bnx().boa()) {
         bnx().boh().bnP();
      }
   }

   public boolean bnh() {
      return bnx().bob();
   }

   public boolean bni() {
      return bnx().boc();
   }

   public void gR(boolean var1) {
      bnx().gW(var1);
   }

   public void gS(boolean var1) {
      bnx().gX(var1);
   }

   public void bnj() {
      this.gR(!this.bnh());
   }

   public void bnk() {
      this.gS(!this.bni());
   }

   public gm bnl() {
      return this.pushToTalk;
   }

   public gm bnm() {
      return this.toggleDeafen;
   }

   public gm bnn() {
      return this.toggleMute;
   }

   public gm bno() {
      return this.openSettings;
   }

   public gm bnp() {
      return this.openMyRoom;
   }

   @NotNull
   public ayW bnq() {
      return this.mode;
   }

   public void a(@NotNull ayW var1) {
      this.mode = var1;
      bnx().a(var1, this.voiceThreshold);
   }

   public float bnr() {
      return this.voiceThreshold;
   }

   public void dG(float var1) {
      this.voiceThreshold = var1;
      bnx().a(this.mode, var1);
   }

   @NotNull
   public ayY bns() {
      return this.inputDevice;
   }

   public boolean a(ayY var1) {
      if (var1 == null) {
         var1 = azi.coU;
      }

      if (bnx().c(var1)) {
         this.inputDevice = var1;
         return true;
      } else {
         return false;
      }
   }

   @NotNull
   public ayY bnt() {
      return this.outputDevice;
   }

   public boolean b(ayY var1) {
      if (var1 == null) {
         var1 = azi.coU;
      }

      if (bnx().d(var1)) {
         this.outputDevice = var1;
         return true;
      } else {
         return false;
      }
   }

   public ayY[] bnu() {
      ArrayList var1 = new ArrayList();
      var1.add(azi.coU);
      if (bnx().boa()) {
         bnx().bod().getInputDevices().stream().map(var0 -> new ayY(var0.getDeviceName())).forEach(var1::add);
      }

      return var1.toArray(new ayY[0]);
   }

   public ayY[] bnv() {
      ArrayList var1 = new ArrayList();
      var1.add(azi.coU);
      if (bnx().boa()) {
         bnx().bod().getOutputDevices().stream().map(var0 -> new ayY(var0.getDeviceName())).forEach(var1::add);
      }

      return var1.toArray(new ayY[0]);
   }

   public void gT(boolean var1) {
      if (var1) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.coE >= TimeUnit.SECONDS.toMillis(20L)) {
            this.coE = var2;
            bnz().L(new azM());
         }
      }
   }

   public MutableBoolean bnw() {
      return this.enableProximityChat;
   }

   public static azi bnx() {
      if (coB == null) {
         coB = new azi();
      }

      return coB;
   }

   public static net.badlion.a.azk bny() {
      if (coC == null) {
         coC = new net.badlion.a.azk(bnz(), bnx());
      }

      return coC;
   }

   public static aJc bnz() {
      if (coD == null) {
         coD = new aJc(new aJh("voiceservice", "voice-service"));
      }

      return coD;
   }

   public static net.badlion.a.aza bnA() {
      return db.getInstance().getWrapper().getActiveModProfile().getVoiceMod();
   }
}
