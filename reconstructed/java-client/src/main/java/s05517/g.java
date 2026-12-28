package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.AO;
import net.badlion.a.Ah;
import net.badlion.a.FC;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xv;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aHe;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class g extends Ys {
   static List a(g var0) {
      return var0.entries;
   }

   static List b(g var0) {
      return var0.actionEntries;
   }

   static List<g.d> c(g var0) {
      return var0.bZq;
   }

   @aBP
   private final List<g.c> entries = new ArrayList<>();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   private final List<g.b> actionEntries = new ArrayList<>();
   private transient List<g.d> bZq = null;
   private final transient int bZr = 10;
   private final transient int bZs = 10;
   private final transient int bZt = 40;
   private transient int bZu;
   private transient String bZv;

   public g() {
      super(LC.cW("Auto Text"), LC.cW("Set small macros to execute commands quickly"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(58, 58);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931360-AutoText-Mod");

      for (g.c var2 : this.entries) {
         var2.bdm();
      }
   }

   @Override
   public void reset() {
      this.entries.clear();
      this.actionEntries.clear();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      LinkedHashMap var3 = new LinkedHashMap();
      Map var4 = Ys.addOrSetCategory(var3, LC.b("Macros"));
      if (this.bZq != null) {
         StringBuilder var5 = new StringBuilder("\n")
            .append(WY.RED)
            .append(LC.b("This server is using a message whitelist. You can only use the following messages:"));

         for (g.d var7 : this.bZq) {
            var5.append("\n").append(WY.RED).append(" - ").append(var7.command);
         }

         var4.put(((Ah)((Ah)new Ah(var5.toString()).bT("mod-options-auto-text-info")).aa(var2)).a(net.badlion.a.zw.a.INLINE), "");
      }

      String var8 = LC.b("Create Macro");
      var4.put(((AO)((AO)new AO(var8).bT("mod-option-button")).q(var2 - 28.0F, var2 - 28.0F)).f(new h(this)), var8);
      var4.put(new FC(this, var2, this.entries, new i(this), new j(this)), "");
      Map var9 = Ys.addOrSetCategory(var3, LC.b("Actions"));
      String var10 = LC.b("Create Text Action");
      var9.put(
         ((AO)((AO)((AO)new AO(var10).bT("mod-option-button")).q(var2 - 28.0F, var2 - 28.0F)).f(new m(this)))
            .y(new II(LC.b("A Text Action allows you to do something when a specific chat message is received")).a(IJ.a.MOUSE_TOP)),
         var10
      );
      var9.put(new FC(this, var2, this.actionEntries, new n(this), new o(this)), "");
      return var3;
   }

   public void a(g.c var1) {
      this.entries.remove(var1);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.KEY_PRESS);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof net.badlion.a.fp) {
            if (net.badlion.a.db.minecraft.UP() != null && this.entries != null) {
               net.badlion.a.fp var2 = (net.badlion.a.fp)var1;
               ArrayList var3 = new ArrayList();

               for (g.c var5 : this.entries) {
                  if (var5.toggleKeybind != null && var5.toggleKeybind.a(var2.kO(), var2.lc(), var2.ld(), var2.le())) {
                     var3.add(var5);
                  }
               }

               for (g.c var13 : (Iterable<c>)(var3)) {
                  if (var13.isEnabled()
                     && var13.toggleKeybind != null
                     && var13.toggleKeybind.matches()
                     && var2.isPressed()
                     && var13.command != null
                     && !var13.command.isEmpty()) {
                     boolean var6 = true;
                     if (this.bZq != null) {
                        var6 = false;

                        for (g.d var8 : this.bZq) {
                           if (var8.matches(var13.command)) {
                              var6 = true;
                              break;
                           }
                        }

                        if (!var6) {
                           Xl var15 = net.badlion.clientcommon.util.ab.a(
                              LC.b("You can't use this command on that server. Check the mod settings for more information."), WY.RED
                           );
                           net.badlion.a.db.minecraft.UP().f(var15);
                        }
                     }

                     if (var6) {
                        net.badlion.a.db.minecraft.UP().dP(var13.command);
                     }
                  }
               }
            }
         } else if (var1 instanceof eO) {
            String var9 = ((eO)var1).kE().ajp();

            for (g.b var12 : this.actionEntries) {
               boolean var14 = var12.matches(var9);
               if (var14) {
                  if (var12.action == g.a.HIDE || var12.action == g.a.HIDE_AND_SHOW_TITLE) {
                     var1.setCancelled(true);
                  }

                  if (var12.action == g.a.SHOW_TITLE || var12.action == g.a.HIDE_AND_SHOW_TITLE) {
                     if (var12.titleMessage == null || var12.titleMessage.trim().isEmpty()) {
                        return;
                     }

                     this.bZv = WY.getTextWithFormattingCodesFromAmpersand(var12.titleMessage);
                     this.bZu = 10 + 40 + 10;
                  }
               }
            }
         } else if (var1 instanceof fC) {
            this.bdk();
         } else if (var1 instanceof fT) {
            this.bZu--;
         }

         super.onEvent(var1);
      }
   }

   private void bdk() {
      if (this.bZu > 0 && this.bZv != null) {
         float var1 = this.bZu - net.badlion.a.db.minecraft.UR().ake();
         int var2 = 255;
         if (this.bZu > 10 + 40) {
            float var3 = 10 + 40 + 10 - var1;
            var2 = (int)(var3 * 255.0F / 10.0F);
         }

         if (this.bZu <= 10) {
            var2 = (int)(var1 * 255.0F / 10.0F);
         }

         var2 = Math.min(255, Math.max(var2, 0));
         if (var2 > 8) {
            net.badlion.a.db.minecraft.a(null, null, -1, -1, -1);
            net.badlion.a.db.iW.adZ();
            net.badlion.a.db.iW.n(770, 771, 1, 0);
            net.badlion.a.db.iW.aes();
            net.badlion.a.db.iW.s(net.badlion.a.db.minecraft.UJ() / 2.0F, net.badlion.a.db.minecraft.UK() / 2.0F, 0.0F);
            net.badlion.a.db.iW.r(4.0F, 4.0F, 4.0F);
            net.badlion.a.db.minecraft.UO().c(this.bZv, -net.badlion.a.db.minecraft.UO().cq(this.bZv) / 2, -10.0F, 16777215 | var2 << 24 & 0xFF000000, true);
            net.badlion.a.db.iW.aet();
            net.badlion.a.db.iW.aea();
         }
      } else {
         this.bZv = null;
      }
   }

   public void sort() {
      Collections.sort(this.entries, new u(this));
   }

   public void b(g.c var1) {
      g.c var2 = new g.c(var1.name, var1.command, var1.toggleKeybind.mp());
      var2.setEnabled(var1.isEnabled());
   }

   @Override
   public void handleModServerSetting(String var1, JsonElement var2, boolean var3) {
      if ("whitelistedCommands".equals(var1)) {
         JsonArray var4 = var2.getAsJsonArray();
         ArrayList var5 = new ArrayList();

         for (JsonElement var7 : var4) {
            String var8 = var7.getAsString();
            var5.add(new g.d(var8, var8.split(" "), null));
         }

         this.bZq = var5;
         if (var3) {
            try {
               net.badlion.a.db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("AutoText"))
                        .lN(LC.b("The AutoText mod is restricted on that server. Check the mod settings for more information."))
                        .a(aHH.a.INFO)
                        .byS()
                  );
            } catch (Exception var9) {
            }
         }
      }
   }

   @Override
   public void resetModServerSettings() {
      this.bZq = null;
   }

   @aBN
   static enum a {
      HIDE(LC.cW("Hide From Chat")),
      SHOW_TITLE(LC.cW("Show Text")),
      HIDE_AND_SHOW_TITLE(LC.cW("Both"));

      private final String text;

      private a(String var3) {
         this.text = var3;
      }

      public String getText() {
         return LC.translate(this.text);
      }
   }

   static class b extends aHe {
      @aBP
      private String key;
      private transient Pattern pattern = null;
      @aBP
      private MutableBoolean useRegex = new MutableBoolean(false);
      @aBP
      private MutableBoolean containsMatching = new MutableBoolean(true);
      @aBP
      private MutableBoolean caseSensitive = new MutableBoolean(false);
      @aBP
      private g.a action = g.a.HIDE;
      @aBP
      private String titleMessage = "";

      static String a(b var0) { return var0.key; }
      static MutableBoolean b(b var0) { return var0.useRegex; }
      static MutableBoolean c(b var0) { return var0.containsMatching; }
      static MutableBoolean d(b var0) { return var0.caseSensitive; }
      static g.a e(b var0) { return var0.action; }
      static g.a a(b var0, g.a var1) { var0.action = var1; return var1; }
      static String a(b var0, String var1) { var0.key = var1; return var1; }
      static boolean b(b var0, String var1) { return var0.matches(var1); }
      static String f(b var0) { return var0.titleMessage; }
      private b() {
      }

      b(h var1) {
         this();
      }

      @Override
      public String apv() {
         if (this.key != null && !this.key.trim().isEmpty()) {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.key);
            var1.append(" (");
            if (this.useRegex.isTrue()) {
               var1.append("Regex");
            } else {
               if (this.containsMatching.isTrue()) {
                  var1.append(LC.b("Contains"));
               } else {
                  var1.append(LC.b("Literal"));
               }

               if (this.caseSensitive.isTrue()) {
                  var1.append(", ");
                  var1.append("Case Sensitive");
               }
            }

            var1.append(")");
            return var1.toString();
         } else {
            return LC.b("Empty");
         }
      }

      public void kt(String var1) {
         this.key = var1;
         if (this.key != null && !this.key.isEmpty()) {
            try {
               this.pattern = Pattern.compile(this.key);
            } catch (Exception var3) {
            }
         } else {
            this.pattern = null;
         }
      }

      private boolean matches(String var1) {
         if (!this.isEnabled()) {
            return false;
         } else {
            String var2 = this.key;
            if (var2 == null || var2.trim().isEmpty()) {
               return false;
            } else if (this.useRegex.isTrue()) {
               if (this.pattern == null) {
                  this.kt(var2);
               }

               if (this.pattern == null) {
                  return false;
               } else {
                  Matcher var4 = this.pattern.matcher(var1);
                  return var4.find();
               }
            } else {
               if (this.caseSensitive.isFalse()) {
                  var1 = var1.toLowerCase(Locale.ROOT);
                  var2 = var2.toLowerCase(Locale.ROOT);
               }

               boolean var3 = this.containsMatching.isFalse();
               return var3 ? var1.equals(var2) : var1.contains(var2);
            }
         }
      }

      public boolean bdl() {
         try {
            Pattern.compile(this.key);
            return true;
         } catch (Exception var2) {
            net.badlion.a.db.getInstance()
               .fJ()
               .a(new aHI().a(aHH.a.ERROR).lM(LC.b("Text Action")).lN(LC.b("Invalid regex matching key '{0}'", this.key)).byS());
            return false;
         }
      }
   }

   public static class c extends aHe {
      static String d(c var0) {
         return var0.name;
      }

      static String e(c var0) {
         return var0.command;
      }

      static String a(c var0, String var1) {
         var0.name = var1;
         return var1;
      }

      static String b(c var0, String var1) {
         var0.command = var1;
         return var1;
      }

      @aBP
      private Xv.a toggleKey;
      @aBP
      private boolean migratedKeys = false;
      @aBP
      private gm toggleKeybind;
      @aBP
      private String command;
      @aBP
      private String name;

      c(String var1, String var2, gm var3) {
         super(var1, false);
         this.command = var2;
         this.name = var1;
         this.toggleKeybind = var3;
         this.bdm();
      }

      @Override
      public void setEnabled(boolean var1) {
         super.setEnabled(var1);
      }

      @Override
      public String apv() {
         return this.name;
      }

      @Override
      public String aqI() {
         List var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getAutoText().bZq;
         if (var1 != null) {
            boolean var2 = false;

            for (g.d var4 : (Iterable<d>)(var1)) {
               if (var4.matches(this.command)) {
                  var2 = true;
                  break;
               }
            }

            if (!var2) {
               return WY.RED + this.name;
            }
         }

         return this.name;
      }

      @Override
      public String getName() {
         return this.name;
      }

      public gm aoU() {
         this.bdm();
         return this.toggleKeybind;
      }

      private void bdm() {
         if (this.toggleKeybind == null) {
            this.toggleKeybind = new gm();
            net.badlion.a.db.jI.a(new gn(LC.b("Auto Text"), this.name, this.toggleKeybind, new v(this)));
         }

         if (!this.migratedKeys && this.toggleKey != null) {
            this.toggleKeybind.b(this.toggleKey);
            this.migratedKeys = true;
         }
      }
   }

   static class d {
      private final String command;
      private final String[] bZC;

      private d(String var1, String[] var2) {
         this.command = var1;
         this.bZC = var2;
      }

      d(java.lang.String v0,  java.lang.String[] v1,  net.badlion.clientcommon.mods.render.h v2) {
         this(v0, v1);
      }

      private boolean matches(String var1) {
         if (var1 != null && this.command.length() <= var1.length()) {
            String[] var2 = var1.split(" ");
            if (this.bZC.length > var2.length) {
               return false;
            } else {
               for (int var3 = 0; var3 < this.bZC.length; var3++) {
                  String var4 = this.bZC[var3];
                  if (!var4.equalsIgnoreCase(var2[var3])) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return false;
         }
      }

      static String a(d var0) {
         return var0.command;
      }

      static boolean a(d var0, String var1) {
         return var0.matches(var1);
      }
   }
}
