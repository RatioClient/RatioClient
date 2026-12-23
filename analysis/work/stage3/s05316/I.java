package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.common.base.Function;
import com.google.common.collect.Sets;
import java.awt.image.BufferedImage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.EI;
import net.badlion.a.EO;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VH;
import net.badlion.a.WJ;
import net.badlion.a.WW;
import net.badlion.a.WX;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xt;
import net.badlion.a.Xu;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yl;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.ZU;
import net.badlion.a.ZV;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zi;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aHe;
import net.badlion.a.aKv;
import net.badlion.a.eO;
import net.badlion.a.eP;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fc;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;

public class I extends Ys {
   private static final long cak = 1000L;
   private static final Pattern cal = Pattern.compile("^(.)\\1\\1\\1\\1\\1+");
   public static boolean cam = false;
   @aBP
   private final aCN chatBackgroundColor = new aCN(2130706432);
   @aBP
   @Deprecated
   private final net.badlion.clientcommon.util.az textBackgroundShadow = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az timeStamp24h = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az timeStampBold = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az antiSpam = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   private final MutableDouble maxMessagesForSorSpam = new MutableDouble(4.0);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   private final net.badlion.clientcommon.util.az ignoreClickableMessagesForSpawn = new net.badlion.clientcommon.util.az(true);
   @aBP
   @Deprecated
   private final I.e timeStampColor = I.e.WHITE;
   @aBP
   private final net.badlion.clientcommon.util.az infiniteHistory = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final MutableDouble historyLength = new MutableDouble(100.0);
   @aBP
   private final net.badlion.clientcommon.util.az emphasizeUsername = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az boldEffect = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az underlineEffect = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az italicsEffect = new net.badlion.clientcommon.util.az(false);
   @aBP
   @Deprecated
   private final I.e usernameColor = I.e.WHITE;
   @aBP
   private final net.badlion.clientcommon.util.az soundEffect = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final Xv.a toggleChatKey = Xv.a.KEY_UNKNOWN;
   @aBP
   private final Xv.a copyCoordsKey = Xv.a.KEY_UNKNOWN;
   @aBP
   private final gm toggleChatKeybind = new gm();
   @aBP
   private final gm copyCoordsKeybind = new gm();
   @aBP
   @aBX(
      bpW = "3.11"
   )
   private final gm copyMessageKeybind = new gm(Xv.a.KEY_MOUSE_MIDDLE, false, false, true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   private final MutableBoolean moveChatRightAboveHearts = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   private final net.badlion.clientcommon.util.az smoothChat = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   private final MutableDouble smoothChatSpeed = new MutableDouble(0.25);
   @aBP
   @aBX(
      bpW = "3.6"
   )
   private final net.badlion.clientcommon.util.az noCloseMyChat = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.12"
   )
   private final net.badlion.clientcommon.util.az vanillaFont = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   private final net.badlion.clientcommon.util.az hypixelTabComplete = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   private final List<I.d> commandAliases = new ArrayList<>();
   @aBP
   private I.f timeStampType = I.f.NONE;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   @ZU(
      apb = 8,
      apc = ZV.MCCOLOR_TO_ENUMCHAT,
      apd = {"usernameColor"}
   )
   private WY usernameColorMC = WY.WHITE;
   @aBP
   @ZU(
      apb = 8,
      apc = ZV.MCCOLOR_TO_ENUMCHAT,
      apd = {"timeStampColor"}
   )
   private WY timeStampColorMC = WY.WHITE;
   @aBP
   @aBX(
      bpW = "3.16"
   )
   private final MutableBoolean imagePreview = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   private final MutableBoolean imagePreviewFullscreenAnimation = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   private final MutableBoolean hypixelLongerChatLength = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   private final MutableBoolean singleplayerLongerChatLength = new MutableBoolean(true);
   private transient String username;
   private transient SimpleDateFormat timestampFormat;
   private transient boolean can;
   private transient String cao;
   private transient long cap;
   private transient String caq;
   private final transient String[] car = new String[]{"https://i.imgur.com/", "https://i.badlion.net/", "https://cdn.discordapp.com/"};
   private final transient HashMap<String, I.a> cas = new HashMap<>();
   private transient int adj = 0;

   public I() {
      super(LC.cW("Chat"), LC.cW("Customize your vanilla chat interface"), true);
      this.iconDimension = new net.badlion.clientcommon.util.aU(92, 82);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931560-Chat-Mod");
      this.forceAddMod = true;
   }

   public boolean b(List<String> var1, int var2, int var3) {
      if (this.isEnabled() && !this.imagePreview.isFalse()) {
         StringBuilder var4 = new StringBuilder();

         for (String var6 : var1) {
            var4.append(WY.getTextWithoutFormattingCodes(var6).trim());
         }

         String var7 = var4.toString();
         if (!var7.startsWith("https://")) {
            return false;
         } else {
            if (var7.startsWith("https://imgur.com/")) {
               var7 = var7.replace("https://imgur.com/", "https://i.imgur.com/") + ".png";
            }

            if (!var7.endsWith(".png") && !var7.endsWith(".jpeg") && !var7.endsWith(".jpg")) {
               return false;
            } else if (!this.ku(var7)) {
               return false;
            } else {
               I.a var8;
               if (this.cas.containsKey(var7)) {
                  var8 = this.cas.get(var7);
               } else {
                  var8 = new I.a(var7);
                  var8.load();
                  this.cas.put(var7, var8);
               }

               var8.bB(var2, var3);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private boolean ku(String var1) {
      for (String var5 : this.car) {
         if (var1.startsWith(var5)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_SENT);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_KEY_PRESS);
      if (this.timeStampType != I.f.NONE) {
         this.pN();
      }

      this.copyMessageKeybind.a(Xv.a.KEY_MOUSE_MIDDLE, false, false, true);
      this.username = net.badlion.a.db.minecraft.lT().getUsername();
      this.chatBackgroundColor.init();
      super.init();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      var4.a(
         new Zh(LC.b("24 Hour"), this.timeStamp24h),
         new Zh(LC.b("Bold"), this.timeStampBold),
         new Zh(
            LC.b("Anti-Spam"),
            LC.b("Hide duplicate messages, and add an indicator next to them showing how many times they appeared."),
            this.antiSpam,
            this.refreshSettingsPageCallback()
         )
      );
      if (this.antiSpam.isTrue()) {
         var4.a(
            new Zl(
               LC.b("Anti-Spam - Max Messages Between"),
               LC.b("Only hide duplicate messages if they have been sent again within an x amount of other messages."),
               this.maxMessagesForSorSpam,
               0.0F,
               10.0F,
               1.0F
            ),
            new Zh(
               LC.b("Anti-Spam - Ignore Clickable Messages"),
               LC.b("Only hide duplicate messages if they do not contain clickable functions."),
               this.ignoreClickableMessagesForSpawn
            )
         );
      }

      var4.a(
         new Zh(LC.b("Infinite History"), this.infiniteHistory),
         new Ze<>(LC.b("Time Format"), this.timeStampType, I.f.values(), var1x -> {
            this.timeStampType = var1x;
            this.pN();
         }, var1x -> var1x != I.f.NONE ? var1x.getPreview(this.timeStamp24h.booleanValue()) : LC.b("None")),
         new Zl(LC.b("History Length"), this.historyLength, 10.0F, 500.0F, 5.0F)
      );
      var3.a(YJ.COLOR)
         .a(new Zs(LC.b("Background"), this.chatBackgroundColor).aoK(), new Zi(LC.b("Time"), this.timeStampColorMC, var1x -> this.timeStampColorMC = var1x));
      var3.fg(LC.b("Highlight")).a(new Zh(LC.b("Highlight Username In Chat"), this.emphasizeUsername, var1x -> this.refreshSettingsPage()));
      if (this.emphasizeUsername.booleanValue()) {
         var3.fg(LC.b("Highlight"))
            .a(
               new Zh(LC.b("Username Bold Effect"), this.boldEffect),
               new Zh(LC.b("Username Underline Effect"), this.underlineEffect),
               new Zh(LC.b("Username Italic Effect"), this.italicsEffect),
               new Zh(LC.b("Username Notification Sound"), this.soundEffect),
               new Zi(LC.b("Username Color"), this.usernameColorMC, var1x -> this.usernameColorMC = var1x)
            );
      }

      YQ var5 = var3.fg(LC.b("Image Preview"));
      var5.a(new Zh(LC.b("Preview Hovered Images"), this.imagePreview, var1x -> this.refreshSettingsPage()));
      if (this.imagePreview.isTrue()) {
         var5.a(new Zh(LC.b("Animate Fullscreen (shift)"), this.imagePreviewFullscreenAnimation));
      }

      var3.a(YJ.ADVANCED)
         .a(
            new Zh(
               LC.b("Tab Complete Party & Guild Members"), LC.b("Allows you to tab complete players in your Hypixel party and guild"), this.hypixelTabComplete
            ),
            new Zh(LC.b("Force Vanilla Font"), this.vanillaFont),
            net.badlion.a.db.getInstance().fr().is1_8() ? new Zh(LC.b("Move Chat Above Hearts"), this.moveChatRightAboveHearts) : null,
            new Zh(LC.b("No Close My Chat"), this.noCloseMyChat),
            new Zh(LC.b("Smooth Chat"), this.smoothChat),
            new Zl(LC.b("Smooth Chat Speed"), this.smoothChatSpeed, 0.05F, 1.0F, 0.05F),
            new Zp(LC.b("Toggle Chat"), this.toggleChatKeybind),
            new Zp(LC.b("Copy Coordinates"), this.copyCoordsKeybind),
            new Zp(LC.b("Copy Hovered Chat Message"), this.copyMessageKeybind),
            new Zh(LC.b("1.11 Chat length on 1.8.9 (Hypixel only)"), this.hypixelLongerChatLength),
            new Zh(LC.b("Super long chat length (SinglePlayer only)"), this.singleplayerLongerChatLength)
         );
      var3.fg(LC.b("Command Aliases"))
         .a(
            LC.b("New Alias"),
            LC.b(
               "Allows you to remap commands, for example alias /h -> command /hub,{0}when you type /h in chat, the actual command that gets sent to the server is /hub.",
               "\n"
            ),
            () -> {
               I.d var1x = new I.d(null);
               var1x.setEnabled(true);
               this.commandAliases.add(var1x);
               this.refreshSettingsPage();
            },
            true
         )
         .K(
            new FC(
               this,
               var2,
               this.commandAliases,
               var1x -> {
                  if (var1x instanceof I.d) {
                     this.commandAliases.remove(var1x);
                  }
               },
               (var1x, var2x) -> {
                  ArrayList var3x = new ArrayList();
                  if (!(var1x instanceof I.d)) {
                     return var3x;
                  } else {
                     I.d var4x = (I.d)var1x;
                     var3x.add(
                        new zt()
                           .bT("mod-list-options-option-sub-option-anchor")
                           .h(var2x - 20.0F, 30.0F, var2x - 20.0F, 300.0F)
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Alias")).bT("mod-list-options-option-sub-option-label"),
                                 ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                                    .f("mod-list-options-option-sub-option-input-container-text")
                                    .c(EO.aff)
                                    .z(var1xx -> {
                                       var1xx = var1xx.trim();
                                       if (!var1xx.replaceAll("/+", "").trim().isEmpty()) {
                                          var4x.alias = var1xx;
                                       }
                                    })
                                    .A(var1xx -> this.refreshSettingsPage())
                                    .ck(var4x.getAlias())
                              }
                           )
                     );
                     var3x.add(
                        new zt()
                           .bT("mod-list-options-option-sub-option-anchor")
                           .h(var2x - 20.0F, 30.0F, var2x - 20.0F, 300.0F)
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Command")).bT("mod-list-options-option-sub-option-label"),
                                 ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                                    .f("mod-list-options-option-sub-option-input-container-text")
                                    .c(EO.aff)
                                    .z(var1xx -> {
                                       var1xx = var1xx.trim();
                                       if (!var1xx.replaceAll("/+", "").trim().isEmpty()) {
                                          var4x.command = var1xx;
                                       }
                                    })
                                    .A(var1xx -> this.refreshSettingsPage())
                                    .ck(var4x.getCommand())
                              }
                           )
                     );
                     var3x.add(
                        new zt()
                           .bT("mod-list-options-option-sub-option-anchor")
                           .h(var2x - 20.0F, 30.0F, var2x - 20.0F, 300.0F)
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Case Sensitive")).bT("mod-list-options-option-sub-option-label"), new Ar((Function<Boolean, Boolean>)(var2xx -> {
                                    var4x.caseSensitive = var2xx;
                                    this.refreshSettingsPage();
                                    return var2xx;
                                 }), var4x.caseSensitive).bT("mod-list-options-option-sub-checkbox")
                              }
                           )
                     );
                     return var3x;
                  }
               }
            )
         );
      return var3.r(this);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.toggleChatKeybind.b(this.toggleChatKey);
         this.copyCoordsKeybind.b(this.copyCoordsKey);
         this.migratedKeys = true;
      }

      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Chat"), LC.b("Copy Coordinates"), this.copyCoordsKeybind, var1x -> {
         if (var1x && net.badlion.a.db.minecraft.US() == null) {
            this.bdB();
            return true;
         } else {
            return false;
         }
      }), new gn(LC.b("Chat"), LC.b("Copy Hovered Chat Message"), this.copyMessageKeybind, var1x -> {
         if (var1x) {
            this.bdC();
            return true;
         } else {
            return false;
         }
      }, true, true), new gn(LC.b("Chat"), LC.b("Toggle Chat"), this.toggleChatKeybind, var1x -> {
         if (var1x && net.badlion.a.db.minecraft.US() == null) {
            this.bdA();
            return true;
         } else {
            return false;
         }
      }));
   }

   @Override
   public void onEvent(Event var1) {
      if (!net.badlion.a.db.minecraft.UT().aft().afy()) {
         this.caq = null;
      }

      if (this.isChanged()) {
         this.pN();
         net.badlion.a.db.minecraft.UT().aft().afx();
         this.setChanged(false);
      }

      if (var1 instanceof net.badlion.a.fa && !net.badlion.a.db.getInstance().fr().is1_14AndUp()) {
         net.badlion.a.fa var2 = (net.badlion.a.fa)var1;
         int var3 = var2.kM() - 100;
         boolean var4 = net.badlion.clientcommon.util.aP.bBE();
         boolean var5 = net.badlion.clientcommon.util.aP.bBH();
         boolean var6 = net.badlion.clientcommon.util.aP.bBF();
         if (this.copyMessageKeybind.a(var3, var4, var5, var6)) {
            this.bdC();
         }
      }

      if (var1 instanceof fc) {
         boolean var7 = net.badlion.clientcommon.util.aP.bBE();
         boolean var11 = net.badlion.clientcommon.util.aP.bBH();
         boolean var14 = net.badlion.clientcommon.util.aP.bBF();
         if (this.copyMessageKeybind.a(((fc)var1).kO(), var7, var11, var14)) {
            this.bdC();
         }
      }

      if (var1 instanceof eO && this.antiSpam.isTrue()) {
         this.h((eO)var1);
      }

      if (var1 instanceof eP) {
         eP var8 = (eP)var1;
         this.b(var8);
         if (this.emphasizeUsername.isTrue()) {
            this.cao = var8.kH();
            this.cap = System.currentTimeMillis();
         }
      }

      if (var1 instanceof fT) {
         this.adj++;
         if (this.adj > 100) {
            this.adj = 0;
            Set var9 = this.cas.keySet();
            ArrayList var12 = new ArrayList();

            for (String var18 : var9) {
               if (this.cas.get(var18).aEk()) {
                  var12.add(var18);
               }
            }

            for (String var19 : var12) {
               this.cas.remove(var19);
            }
         }
      }

      if (var1 instanceof fC && net.badlion.a.db.minecraft.UT().aft().afy()) {
         int var10 = net.badlion.a.db.minecraft.kY();
         int var13 = net.badlion.a.db.minecraft.kZ();
         Xu var17 = net.badlion.a.db.minecraft.UT().aft().ba(var10, var13);
         if (var17 == null || var17.ajL() != null && var17.ajL().ZM()) {
            return;
         }

         if (var17.ajM() != null && var17.ajM().ZF()) {
            this.b(
               Collections.singletonList(var17.ajM().getValue()),
               var10 / net.badlion.clientcommon.util.cb.bCT(),
               net.badlion.a.db.minecraft.UK() - var13 / net.badlion.clientcommon.util.cb.bCT()
            );
         }
      }

      super.onEvent(var1);
   }

   @Override
   public void reset() {
      this.chatBackgroundColor.setEnabled(true);
      this.chatBackgroundColor.setColor(2130706432);
      this.timeStamp24h.setValue(true);
      this.timeStampBold.setValue(false);
      this.antiSpam.setValue(false);
      this.maxMessagesForSorSpam.setValue(4.0);
      this.ignoreClickableMessagesForSpawn.setValue(true);
      this.timeStampType = I.f.NONE;
      this.infiniteHistory.setValue(false);
      this.historyLength.setValue(100.0);
      this.emphasizeUsername.setValue(false);
      this.boldEffect.setValue(false);
      this.underlineEffect.setValue(false);
      this.italicsEffect.setValue(false);
      this.soundEffect.setValue(false);
      this.toggleChatKeybind.reset();
      this.copyCoordsKeybind.reset();
      this.copyMessageKeybind.reset();
      this.moveChatRightAboveHearts.setValue(false);
      this.usernameColorMC = WY.WHITE;
      this.timeStampColorMC = WY.WHITE;
      this.smoothChat.setValue(false);
      this.smoothChatSpeed.setValue(0.25);
      this.vanillaFont.setValue(false);
      this.noCloseMyChat.setValue(false);
      this.hypixelTabComplete.setValue(false);
      this.hypixelLongerChatLength.setValue(true);
      this.singleplayerLongerChatLength.setValue(true);
      this.imagePreview.setValue(true);
      this.imagePreviewFullscreenAnimation.setValue(false);
      super.reset();
   }

   public int bdt() {
      return 0;
   }

   public int bdu() {
      return net.badlion.a.db.getInstance().fr().is1_8() && this.moveChatRightAboveHearts.booleanValue() && this.isEnabled() ? -25 : 0;
   }

   public net.badlion.clientcommon.util.az bdv() {
      return this.infiniteHistory;
   }

   public MutableDouble bdw() {
      return this.historyLength;
   }

   public aCN bdx() {
      return this.chatBackgroundColor;
   }

   public String a(Date var1) {
      if (!this.isEnabled() || this.timeStampType == I.f.NONE) {
         return null;
      } else {
         return net.badlion.a.db.getInstance().fr().is1_16AndUp()
            ? this.timestampFormat.format(var1)
            : this.timeStampColorMC.toString() + (this.timeStampBold.isTrue() ? WY.BOLD : "") + this.timestampFormat.format(var1) + WY.RESET;
      }
   }

   private void pN() {
      this.timestampFormat = new SimpleDateFormat(this.timeStamp24h.isTrue() ? this.timeStampType.format24 : this.timeStampType.format12);
   }

   public WY bdy() {
      return this.timeStampColorMC;
   }

   public net.badlion.clientcommon.util.az bdz() {
      return this.timeStampBold;
   }

   private void h(eO var1) {
      Xl var2 = var1.kE();
      if (var2 != null && !var1.kG().isEmpty()) {
         if (var2.ajw().ajM() == null || !this.ignoreClickableMessagesForSpawn.isTrue()) {
            if (!var2.ajp().startsWith(LC.b("BLC Screenshot:"))) {
               int var3 = 0;

               for (int var4 = 0; var4 < var1.kF().size(); var4++) {
                  String var5 = WY.getTextWithoutFormattingCodes(this.kv(var1.kF().get(var4).ajo()));
                  if (!var5.trim().isEmpty()) {
                     if (net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()
                        && var2.ajw().ajQ()
                        && cal.matcher(var5).matches()) {
                        return;
                     }

                     Xt var6 = var1.kG();
                     int var7 = 1;
                     int var8 = 0;

                     while (var6.hasNext()) {
                        Xl var9;
                        try {
                           var9 = var6.ajI();
                           if (var9 == null) {
                              continue;
                           }
                        } catch (Exception var14) {
                           continue;
                        }

                        String var10 = var9.ajo();
                        if (var10 != null) {
                           var10 = WY.getTextWithoutFormattingCodes(this.kv(var10));
                           String var11 = var10;
                           int var12 = var10.lastIndexOf(" [x");
                           if (var12 != -1 && var10.charAt(var10.length() - 1) == ']') {
                              var11 = var10.substring(0, var12);
                           }

                           if (!var11.equals(var5)) {
                              var8++;
                           } else {
                              if (var8 > this.maxMessagesForSorSpam.getValue()) {
                                 break;
                              }

                              if (var10.length() == var5.length()) {
                                 var7++;
                              } else {
                                 var12 = var10.lastIndexOf(" [x");
                                 if (var12 == -1 || var10.charAt(var10.length() - 1) != ']') {
                                    continue;
                                 }

                                 String var13 = var10.substring(var12 + 3, var10.length() - 1);
                                 if (!net.badlion.clientcommon.util.ad.ms(var13)) {
                                    var8++;
                                    continue;
                                 }

                                 var7 += Integer.parseInt(var13);
                              }

                              var6.remove();
                           }
                        }
                     }

                     var6.ajJ();
                     if (var7 > 1) {
                        var3 = var7;
                     }
                  }
               }

               if (var3 > 1) {
                  Xl var15 = net.badlion.clientcommon.util.ab.a(" [x" + var3 + "]", WY.WHITE);
                  var2.s(var15);
               }
            }
         }
      }
   }

   private String kv(String var1) {
      if (!net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
         return var1;
      } else {
         String var2 = WY.getTextWithoutFormattingCodes(var1);
         if (var2.startsWith("Party > ") || var2.startsWith("Guild > ")) {
            var1 = var1.substring(var1.indexOf("> ") + 1);
         }

         return var1;
      }
   }

   public void bdA() {
      this.can = !this.can;
   }

   public void bdB() {
      UP var1 = net.badlion.a.db.minecraft.UP();
      String var2 = String.format(Locale.ROOT, "X: %.2f Y: %.2f Z: %.2f", var1.lO(), var1.lP(), var1.lQ());
      net.badlion.a.db.jG.eH(var2);
      net.badlion.a.db.getInstance().fJ().a(new aHI().lM(LC.b("Coordinates")).lN(LC.b("Coordinates copied to clipboard")).a(aHH.a.INFO).aC(2500L).byS());
   }

   public void bdC() {
      if (this.caq != null) {
         net.badlion.a.db.jG.eH(this.caq);
         net.badlion.a.db.getInstance().fJ().a(new aHI().lM(LC.b("Chat")).lN(LC.b("Hovered chat message copied to clipboard")).a(aHH.a.INFO).aC(2500L).byS());
      }
   }

   public boolean bdD() {
      return this.can;
   }

   public Xl B(Xl var1) {
      if (!this.isEnabled()) {
         return var1;
      } else if (this.emphasizeUsername.isFalse()) {
         return var1;
      } else {
         String var2 = var1.ajo();
         boolean var3 = System.currentTimeMillis() - this.cap <= 1000L && StringUtils.containsAny(var2, this.cao);
         if (var3) {
            this.cap = 0L;
            return var1;
         } else {
            WX var4 = new WX();
            var1.b(new I.c(var4));
            return var4.kE();
         }
      }
   }

   private Xl e(String var1, Xl var2) {
      if (!var1.contains(this.username)) {
         return var2;
      } else {
         if (this.soundEffect.isTrue() && !cam) {
            net.badlion.a.db.minecraft.a(net.badlion.clientcommon.util.ck.XP_ORB, 1.0F);
         }

         String var3 = this.bdE() + this.username;
         ArrayList var4 = new ArrayList();

         for (Xl var6 : var2.ajB()) {
            String var7 = var6.ajo();
            if (var7.contains(this.username)) {
               if (var4.isEmpty()) {
                  var4.add(net.badlion.clientcommon.util.ab.mp(""));
               }

               int var8 = var7.indexOf(this.username);
               Xl var9 = var6.aju();
               Xl var10 = var9.bd(0, var8);
               String var11 = "";
               if (var10 != null) {
                  var11 = WY.RESET + WY.getLastColors(var10.ajq().replaceAll(WY.RESET.toString(), ""));
                  var4.add(var10);
               }

               var4.add(net.badlion.clientcommon.util.ab.mr(var3 + var11));
               Xl var12 = var9.bd(var8 + this.username.length(), var7.length());
               if (var12 != null) {
                  String var13 = var11;
                  var4.add(var12.b(var1x -> {
                     var1x.text = var13 + var1x.text;
                     return Collections.singletonList(var1x);
                  }));
               }
            } else {
               var4.add(var6);
            }
         }

         Xl var14 = (Xl)var4.get(0);
         if (var14 == null) {
            return var2;
         } else {
            for (int var15 = 1; var15 < var4.size(); var15++) {
               var14.s((Xl)var4.get(var15));
            }

            return var14;
         }
      }
   }

   private String bdE() {
      Object var1 = this.usernameColorMC.toString();
      if (this.boldEffect.isTrue()) {
         var1 = var1 + WY.BOLD;
      }

      if (this.italicsEffect.isTrue()) {
         var1 = var1 + WY.ITALIC;
      }

      if (this.underlineEffect.isTrue()) {
         var1 = var1 + WY.UNDERLINE;
      }

      return (String)var1;
   }

   public net.badlion.clientcommon.util.az bdF() {
      return this.smoothChat;
   }

   public MutableDouble bdG() {
      return this.smoothChatSpeed;
   }

   public boolean arK() {
      return this.isEnabled() && this.vanillaFont.isTrue();
   }

   public void kw(String var1) {
      if (var1 != null) {
         String var2 = var1.replace(" ", "");
         if (var2.isEmpty()) {
            var1 = null;
         }
      }

      if (this.caq != null && !this.caq.equals(var1)) {
         net.badlion.a.db.jK.bz(0);
      }

      this.caq = var1;
   }

   public boolean bdH() {
      return this.noCloseMyChat.getValue();
   }

   public static void b(Collection<String> var0, String var1) {
      Yl var2 = net.badlion.a.db.getInstance().getActiveModProfile();
      if (var2 != null) {
         I var3 = var2.getChat();
         if (var3.isEnabled() && var3.hypixelTabComplete.isTrue() && net.badlion.a.db.iS.atA()) {
            HashSet var4 = new HashSet();
            aKv.a var5 = net.badlion.a.db.iS.bEd();
            if (var5 != null) {
               for (aKv.a.aR var7 : var5.cKS) {
                  String var8 = var7.getUsername();
                  if (var8 != null) {
                     var4.add(var8);
                  }
               }
            }

            Set var9 = net.badlion.a.db.iS.bEf();
            if (var9 != null) {
               var4.addAll(var9);
            }

            if (!var4.isEmpty()) {
               if (var1 == null) {
                  var0.addAll(var4);
               } else {
                  for (String var11 : var4) {
                     if (var11.toLowerCase(Locale.ROOT).startsWith(var1)) {
                        var0.add(var11);
                     }
                  }
               }
            }
         }
      }
   }

   public static String[] a(String[] var0, String var1) {
      Yl var2 = net.badlion.a.db.getInstance().getActiveModProfile();
      if (var2 == null) {
         return var0;
      } else {
         String[] var3 = var1.split(" ");
         String var4 = var3.length == 0 ? "" : var3[var3.length - 1].toLowerCase(Locale.ROOT);
         HashSet var5 = Sets.newHashSet(var0);
         b(var5, var4);
         if (var5.isEmpty() && !var4.isEmpty() && !var4.startsWith("/")) {
            for (VH var7 : net.badlion.a.db.minecraft.UY().acT()) {
               if (var7.getId().version() != 2) {
                  String var8 = var7.getName();
                  if (var8.toLowerCase(Locale.ROOT).startsWith(var4.toLowerCase(Locale.ROOT))) {
                     var5.add(var8);
                  }
               }
            }
         }

         return var5.toArray(new String[0]);
      }
   }

   private void b(eP var1) {
      if (var1.kH().startsWith("/")) {
         for (I.d var3 : this.commandAliases) {
            if (var3.isEnabled()) {
               String var4 = var3.getAlias();
               String var5 = var3.getCommand();
               if (!var4.isEmpty() && !var5.isEmpty()) {
                  String var6 = var1.kH();
                  if (!var3.caseSensitive) {
                     var4 = var4.toLowerCase(Locale.ROOT);
                     var5 = var5.toLowerCase(Locale.ROOT);
                     var6 = var6.toLowerCase(Locale.ROOT);
                  }

                  String[] var7 = var6.split("\\s+");
                  if (var7[0].equals(var4)) {
                     var1.am(var5 + var1.kH().substring(var4.length()));
                     return;
                  }
               }
            }
         }
      }
   }

   public int bdI() {
      if (this.singleplayerLongerChatLength.isTrue() && net.badlion.a.db.minecraft.Vt()) {
         return 10000;
      } else {
         return this.hypixelLongerChatLength.isTrue() && net.badlion.a.db.iS.atA() ? 256 : 100;
      }
   }

   class a {
      private final String url;
      private final String title;
      private final net.badlion.clientcommon.util.p cau = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_IN_OUT);
      private final String cav;
      private volatile I.b caw = I.b.UNLOADED;
      private int width = 100;
      private int height = 100;
      private WJ cax = null;
      private BufferedImage bufferedImage = null;
      private long cay;

      a(String var2) {
         this.title = WY.AQUA + var2;
         this.cay = System.currentTimeMillis();
         this.url = (String)var2;
         this.cav = "img-" + Base64.encodeBase64String(this.url.getBytes()).replace("=", "").toLowerCase(Locale.ROOT);
      }

      public void load() {
         if (this.caw != I.b.ERROR) {
            if (this.caw != I.b.UNLOADED) {
               throw new IllegalStateException("Called ChatImage.load twice!");
            } else {
               this.caw = I.b.LOADING;
               this.cay = System.currentTimeMillis();
               net.badlion.a.db.jp.l(() -> {
                  HttpGet var2 = new HttpGet(this.url);
                  var2.setHeader("User-Agent", "BadlionClient " + net.badlion.a.db.getInstance().getWrapper().getBlcVersion());

                  BufferedImage var1;
                  try {
                     CloseableHttpResponse var3 = net.badlion.clientcommon.util.x.bAs().execute(var2);
                     Throwable var4 = null;

                     try {
                        var1 = ImageIO.read(var3.getEntity().getContent());
                     } catch (Throwable var14) {
                        var4 = var14;
                        throw var14;
                     } finally {
                        if (var3 != null) {
                           if (var4 != null) {
                              try {
                                 var3.close();
                              } catch (Throwable var13) {
                                 var4.addSuppressed(var13);
                              }
                           } else {
                              var3.close();
                           }
                        }
                     }
                  } catch (Exception var16) {
                     this.caw = I.b.ERROR;
                     return;
                  }

                  this.width = var1.getWidth();
                  this.height = var1.getHeight();
                  this.bufferedImage = var1;
                  this.caw = I.b.LOADED;
               });
            }
         }
      }

      public void bB(int var1, int var2) {
         var1 += 5 * net.badlion.clientcommon.util.cb.bCT();
         var2 -= 10 * net.badlion.clientcommon.util.cb.bCT();
         int var3 = net.badlion.a.db.minecraft.UO().cq(this.title);
         switch (this.caw) {
            case UNLOADED:
            case LOADING:
               int var4 = Math.max(var3, net.badlion.a.db.minecraft.UO().cq("Loading..."));
               this.u(var1, var2, var4, 20);
               net.badlion.a.db.minecraft.UO().c(this.title, var1, var2, -1, false);
               net.badlion.a.db.minecraft.UO().c("Loading...", var1, var2 + 10, -1, false);
               break;
            case ERROR:
               int var5 = Math.max(var3, net.badlion.a.db.minecraft.UO().cq("Error loading image."));
               this.u(var1, var2, var5, 20);
               net.badlion.a.db.minecraft.UO().c(this.title, var1, var2, -1, false);
               net.badlion.a.db.minecraft.UO().c("Error loading image.", var1, var2 + 10, -1, false);
               break;
            case LOADED:
               if (this.cax == null) {
                  this.cax = net.badlion.a.db.minecraft.UM().c(this.cav, this.bufferedImage);
               }

               this.cau.hk(I.this.imagePreviewFullscreenAnimation.getValue());
               if (net.badlion.a.db.minecraft.isKeyDown(42)) {
                  this.cau.d(1.0, 250L);
               } else {
                  this.cau.d(0.0, 250L);
               }

               float var6 = (float)this.cau.getValue();
               int var7 = net.badlion.a.db.minecraft.UK();
               int var8 = net.badlion.a.db.minecraft.UJ();
               float var9 = this.W(var8 / (2.0F * (1.0F - var6) + 1.0F), var7 / (2.0F * (1.0F - var6) + 1.0F));
               int var10 = (int)Math.max((float)var3, this.width * var9);
               int var11 = (int)(this.height * var9 + 10.0F);
               if (var2 + var11 + 3 > var7) {
                  var2 = var7 - var11 - 3;
               }

               if (var1 + var10 + 3 > var8) {
                  var1 = var8 - var10 - 3;
               }

               float var12 = 1.0F - var6 * var6;
               var1 = (int)(var1 * var12);
               var2 = (int)(var2 * var12);
               var2 = (int)(var2 - var6 * 10.0F);
               this.u(var1, var2, var10, var11);
               net.badlion.a.db.minecraft.UO().c(this.title, var1, var2, -1, false);
               net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               net.badlion.a.db.minecraft.UM().q(this.cax);
               net.badlion.a.db.iY
                  .a((double)var1, (double)(var2 + 10), 0.0F, 0.0F, this.width * var9, this.height * var9, this.width * var9, this.height * var9);
         }
      }

      private void u(int var1, int var2, int var3, int var4) {
         int var5 = -267386864;
         net.badlion.a.db.iY.h(var1 - 3, var2 - 4, var1 + var3 + 3, var2 - 3, var5, var5);
         net.badlion.a.db.iY.h(var1 - 3, var2 + var4 + 3, var1 + var3 + 3, var2 + var4 + 4, var5, var5);
         net.badlion.a.db.iY.h(var1 - 3, var2 - 3, var1 + var3 + 3, var2 + var4 + 3, var5, var5);
         net.badlion.a.db.iY.h(var1 - 4, var2 - 3, var1 - 3, var2 + var4 + 3, var5, var5);
         net.badlion.a.db.iY.h(var1 + var3 + 3, var2 - 3, var1 + var3 + 4, var2 + var4 + 3, var5, var5);
         int var6 = 1347420415;
         int var7 = (var6 & 16711422) >> 1 | var6 & 0xFF000000;
         net.badlion.a.db.iY.h(var1 - 3, var2 - 3 + 1, var1 - 3 + 1, var2 + var4 + 3 - 1, var6, var7);
         net.badlion.a.db.iY.h(var1 + var3 + 2, var2 - 3 + 1, var1 + var3 + 3, var2 + var4 + 3 - 1, var6, var7);
         net.badlion.a.db.iY.h(var1 - 3, var2 - 3, var1 + var3 + 3, var2 - 3 + 1, var6, var6);
         net.badlion.a.db.iY.h(var1 - 3, var2 + var4 + 2, var1 + var3 + 3, var2 + var4 + 3, var7, var7);
      }

      private float W(float var1, float var2) {
         return Math.min(var1 / this.width, var2 / this.height);
      }

      private void cleanup() {
         if (this.cax != null) {
            net.badlion.a.db.minecraft.UM().r(this.cax);
            this.cax = null;
         }
      }

      public boolean aEk() {
         if (System.currentTimeMillis() - 300000L > this.cay) {
            this.cleanup();
            return true;
         } else {
            return false;
         }
      }
   }

   static enum b {
      UNLOADED,
      LOADING,
      ERROR,
      LOADED;
   }

   private final class c extends WW {
      private boolean caA;

      c(WW var2) {
         super(var2);
      }

      @Override
      public void eD(String var1) {
         this.caA = true;
         super.eD(var1);
      }

      @Override
      public void g(String var1, Object... var2) {
         int var3 = 0;

         for (int var4 = var2.length; var3 < var4; var3++) {
            Object var5 = var2[var3];
            if (!(var5 instanceof Xl)) {
               var5 = net.badlion.clientcommon.util.ab.mp(var5.toString());
            }

            WX var6 = new WX();
            I.c var7 = I.this.new c(var6);
            ((Xl)var5).b(var7);
            var2[var3] = var6.kE();
         }

         super.g(var1, var2);
      }

      @Override
      public void b(Xu var1) {
         super.b(var1);
         if (this.caA) {
            this.caA = false;
            Xl var2 = this.kE();
            var2 = I.this.e(var2.ajo(), var2);
            super.r(var2);
         }
      }

      @Override
      public WW ajb() {
         return I.this.new c(super.ajb());
      }
   }

   private static class d extends aHe {
      @aBP
      private String alias;
      @aBP
      private String command;
      @aBP
      private boolean caseSensitive;

      private d() {
      }

      @Override
      public String apv() {
         String var1 = this.getAlias();
         String var2 = this.getCommand();
         if (var2.isEmpty() && var1.isEmpty()) {
            return LC.b("Empty");
         } else {
            String var3 = this.caseSensitive ? " (" + LC.b("Case Sensitive") + ")" : "";
            return var1 + " -> " + var2 + var3;
         }
      }

      public String getAlias() {
         String var1 = this.alias;
         if (var1 == null) {
            var1 = "";
         }

         if (!var1.isEmpty() && var1.charAt(0) != '/') {
            var1 = "/" + var1;
         }

         return var1;
      }

      public String getCommand() {
         String var1 = this.command;
         if (var1 == null) {
            var1 = "";
         }

         if (!var1.isEmpty() && var1.charAt(0) != '/') {
            var1 = "/" + var1;
         }

         return var1;
      }
   }

   public static enum e {
      BLACK('0'),
      DARK_BLUE('1'),
      DARK_GREEN('2'),
      DARK_AQUA('3'),
      DARK_RED('4'),
      DARK_PURPLE('5'),
      GOLD('6'),
      GRAY('7'),
      DARK_GRAY('8'),
      BLUE('9'),
      GREEN('a'),
      AQUA('b'),
      RED('c'),
      LIGHT_PURPLE('d'),
      YELLOW('e'),
      WHITE('f');

      private final char colorCode;

      private e(char var3) {
         this.colorCode = var3;
      }

      public String getColor() {
         return "§" + this.colorCode;
      }

      public String getDisplayName() {
         return net.badlion.clientcommon.util.cm.toTitleCase(this.name().replaceAll("_", " "));
      }
   }

   static enum f {
      NONE("", ""),
      YEAR_MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d yyyy h:mm:ss a] ", "[MMM d yyyy HH:mm:ss] "),
      YEAR_MONTH_DAY_HOUR_MINUTE("[MMM d yyyy h:mm a] ", "[MMM d yyyy HH:mm] "),
      MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d h:mm:ss a] ", "[MMM d HH:mm:ss] "),
      MONTH_DAY_HOUR_MINUTE("[MMM d h:mm a] ", "[MMM d HH:mm] "),
      DAY_HOUR_MINUTE_SECOND("[E h:mm:ss a] ", "[E HH:mm:ss] "),
      DAY_HOUR_MINUTE("[E h:mm a] ", "[E HH:mm] "),
      HOUR_MINUTE_SECOND("[h:mm:ss a] ", "[HH:mm:ss] "),
      HOUR_MINUTE("[h:mm a] ", "[HH:mm] ");

      private final String format12;
      private final String format24;

      private f(String var3, String var4) {
         this.format12 = var3;
         this.format24 = var4;
      }

      public String getPreview(boolean var1) {
         Date var2 = new Date();
         return new SimpleDateFormat(var1 ? this.format24 : this.format12).format(var2);
      }
   }
}
