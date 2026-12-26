package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aaz extends Ys {
   static org.apache.logging.log4j.Logger access$000() {
      return LOGGER;
   }


   static List a(aaz var0, List var1) {
      var0.aTl = var1;
      return var1;
   }

   static aaz.b a(aaz var0, aaz.b var1) {
      var0.orderType = var1;
      return var1;
   }

   static List a(aaz var0) {
      return var0.customMessages;
   }

   static net.badlion.clientcommon.util.cx<MutableBoolean> b(aaz var0) {
      return var0.refreshSettings;
   }

   private static final String aTi = "https://assets.badlion.net/mods/autogg-triggers.json";
   private static final Logger LOGGER = LogManager.getLogger(aaz.class);
   private static final Pattern aTj = Pattern.compile(" +(?:Sumo|Bow Spleef) (?:Duel)? ?- \\d+:\\d+");
   @aBP
   private final MutableDouble delayS = new MutableDouble(0.0);
   @aBP
   private int delay = 0;
   @aBP
   private final List<aaz.a> customMessages = new ArrayList<>();
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final MutableBoolean useCustomMessages = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.9",
      bpX = "useCustomMessages"
   )
   private aaz.b orderType = aaz.b.SMART;
   private final transient net.badlion.clientcommon.util.cx<MutableBoolean> refreshSettings = new aaA(this);
   private transient double aTk = -1.0;
   private transient List<aaz.c> aTl = new ArrayList<>();
   private transient int aTm = 0;

   public aaz() {
      super(LC.cW("AutoGG"), LC.cW("Send \"gg\" automatically after a match"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(100, 58);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991359-AutoGG-Mod");
      this.names.add("Hypixel");
      this.forceAddMod = true;
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      super.init();
      net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/autogg-triggers.json", new aaB(this));
   }

   @Override
   public void reset() {
      this.delayS.setValue(0.0);
      this.delay = 0;
      this.useCustomMessages.setValue(false);
      this.customMessages.clear();
      this.orderType = aaz.b.SMART;
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Zl(LC.b("Send After"), this.delayS, 0.0F, 6.0F));
      var3.fg(LC.b("Custom")).a(new Zh(LC.b("Custom GG Messages"), this.useCustomMessages, this.refreshSettings));
      if (this.useCustomMessages.isTrue()) {
         var3.a(YJ.GENERAL).a(new Ze<>(LC.b("Custom Message Order"), this.orderType, aaz.b.values(), new aaD(this), new aaE(this)));
         String var4 = LC.b("Add AutoGG Message");
         var3.a(YJ.GENERAL).b(var4, ((AO)new AO(var4).bT("mod-option-button")).f(new aaF(this)));
         if (this.customMessages.size() > 0) {
            var3.fg(LC.b("Manage Custom Messages")).b("", new FC(this, var2, this.customMessages, new aaG(this), new aaH(this)));
         }
      }

      return var3.r(this);
   }

   private String apw() {
      if (this.useCustomMessages.isFalse()) {
         return "gg";
      } else {
         List var1 = this.apx();
         if (var1.size() > 0) {
            aaz.a var2;
            switch (this.orderType) {
               case RANDOM:
                  var2 = (aaz.a)var1.get(ThreadLocalRandom.current().nextInt(0, var1.size()));
                  break;
               case SMART:
                  if (this.aTm >= var1.size()) {
                     this.aTm = 0;
                  }

                  var2 = (aaz.a)var1.get(this.aTm);
                  this.aTm++;
                  break;
               default:
                  var2 = null;
            }

            if (var2 != null && !var2.getMessage().isEmpty()) {
               return var2.getMessage();
            }
         }

         return "gg";
      }
   }

   public List<aaz.a> apx() {
      ArrayList var1 = new ArrayList();

      for (aaz.a var3 : this.customMessages) {
         if (var3.isEnabled() && !var3.getMessage().isEmpty()) {
            var1.add(var3);
         }
      }

      return var1;
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
         if (var1 instanceof fo && ((fo)var1).kw().lb()) {
            this.aTk = -1.0;
         }

         if (var1 instanceof fq) {
            this.delay = XG.w(this.delayS.getValue());
            if (this.aTk != -1.0) {
               this.aTk += 0.05;
               if (this.aTk >= this.delay) {
                  String var2 = this.apw();
                  db.minecraft.UP().dP("/achat " + var2);
                  this.aTk = -1.0;
               }
            }
         }

         if (var1 instanceof eO) {
            this.v(((eO)var1).kE());
         }
      }

      super.onEvent(var1);
   }

   private void v(Xl var1) {
      String var2 = WY.getTextWithoutFormattingCodes(var1.ajo());
      if (var2 != null && (var2.startsWith(" ") || var2.startsWith("▬"))) {
         if (asw.isOnSkyblock()) {
            return;
         }

         if (aTj.matcher(var2).matches()) {
            this.aTk = 0.0;
            return;
         }

         if (this.aTl == null || this.aTl.isEmpty()) {
            return;
         }

         for (aaz.c var4 : this.aTl) {
            if (var4.matches(var2)) {
               this.aTk = 0.0;
               break;
            }
         }
      }
   }

   @aBN
   public static class a extends aHe {
      private String message;

      public a(String var1, String var2) {
         super(var1, true);
         this.message = var2;
      }

      @Override
      public String apv() {
         return super.getName();
      }

      public void setMessage(String var1) {
         this.message = var1;
      }

      public String getMessage() {
         return this.message;
      }
   }

   public static enum b {
      SMART(LC.cW("Smart Order")),
      RANDOM(LC.cW("Random Order"));

      private final String name;

      private b(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.translate(this.name);
      }
   }

   @aBN
   public static class c {
      private String invoke;
      private boolean trim;
      private boolean matchMessage;

      public boolean matches(String var1) {
         if (this.invoke == null) {
            return false;
         } else {
            if (this.trim) {
               var1 = var1.trim();
            }

            return this.matchMessage ? this.invoke.equals(var1) : var1.contains(this.invoke);
         }
      }
   }
}
