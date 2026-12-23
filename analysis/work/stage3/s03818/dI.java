package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class dI implements dP, gl {
   public static final String[] DEFAULT_EMOTES = new String[]{"default", "", "", "", "", ""};
   private String[] emotes = Arrays.copyOf(DEFAULT_EMOTES, DEFAULT_EMOTES.length);
   private transient String[] runtimeEmotes = Arrays.copyOf(DEFAULT_EMOTES, DEFAULT_EMOTES.length);
   private Xv.a wheelKey = Xv.a.KEY_B;
   private Xv.a emotesKey = Xv.a.KEY_H;
   private Xv.a emote1Key = Xv.a.KEY_1;
   private Xv.a emote2Key = Xv.a.KEY_2;
   private Xv.a emote3Key = Xv.a.KEY_3;
   private Xv.a emote4Key = Xv.a.KEY_4;
   private Xv.a emote5Key = Xv.a.KEY_5;
   private Xv.a emote6Key = Xv.a.KEY_6;
   private boolean migratedKeys = false;
   private gm wheelKeybind = new gm(Xv.a.KEY_B, false, false, false);
   private gm emotesKeybind = new gm(Xv.a.KEY_H, false, false, false);
   private gm emote1Keybind = new gm(Xv.a.KEY_1, false, false, false);
   private gm emote2Keybind = new gm(Xv.a.KEY_2, false, false, false);
   private gm emote3Keybind = new gm(Xv.a.KEY_3, false, false, false);
   private gm emote4Keybind = new gm(Xv.a.KEY_4, false, false, false);
   private gm emote5Keybind = new gm(Xv.a.KEY_5, false, false, false);
   private gm emote6Keybind = new gm(Xv.a.KEY_6, false, false, false);
   private Map<String, gm> emoteKeybindConfigs = new HashMap<>();
   private MutableBoolean enabled = new MutableBoolean(true);
   private List<String> infiniteEmotes = new ArrayList<>();

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.wheelKeybind.b(this.wheelKey);
         this.emotesKeybind.b(this.emotesKey);
         this.emote1Keybind.b(this.emote1Key);
         this.emote2Keybind.b(this.emote2Key);
         this.emote3Keybind.b(this.emote3Key);
         this.emote4Keybind.b(this.emote4Key);
         this.emote5Keybind.b(this.emote5Key);
         this.emote6Keybind.b(this.emote6Key);
         this.migratedKeys = true;
      }

      this.wheelKeybind.c(Xv.a.KEY_B);
      this.emotesKeybind.c(Xv.a.KEY_H);
      this.emote1Keybind.c(Xv.a.KEY_1);
      this.emote1Keybind.H(true);
      this.emote2Keybind.c(Xv.a.KEY_2);
      this.emote2Keybind.H(true);
      this.emote3Keybind.c(Xv.a.KEY_3);
      this.emote3Keybind.H(true);
      this.emote4Keybind.c(Xv.a.KEY_4);
      this.emote4Keybind.H(true);
      this.emote5Keybind.c(Xv.a.KEY_5);
      this.emote5Keybind.H(true);
      this.emote6Keybind.c(Xv.a.KEY_6);
      this.emote6Keybind.H(true);
      var1.a(
         new gn(LC.b("Emotes"), LC.b("Emotes Menu"), this.emotesKeybind, new dJ(this)),
         new gn(LC.b("Emotes"), LC.b("Emotes Wheel"), this.wheelKeybind, new dK(this))
      );
      net.badlion.clientcommon.util.ag var2 = db.jp.cT("emote-model-manager");
      net.badlion.clientcommon.util.ag var3 = db.jp.cT("cosmetic-load-generic");
      net.badlion.clientcommon.util.ag var4 = db.jp.cT("try-load-cosmetics");
      List var5 = Stream.of(var2, var3, var4).filter(Objects::nonNull).collect(Collectors.toList());
      if (var5.isEmpty()) {
         this.iS();
         this.validate();
      } else {
         net.badlion.clientcommon.util.aC.w(var5).U(() -> db.minecraft.q(() -> {
            this.iS();
            this.validate();
         }));
      }
   }

   @Override
   public void validate() {
      if (this.emotes == null) {
         this.emotes = Arrays.copyOf(DEFAULT_EMOTES, DEFAULT_EMOTES.length);
      }

      String[] var1 = Arrays.copyOf(this.emotes, this.emotes.length);

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (!ej.V(var1[var2])) {
            var1[var2] = "";
         }
      }

      int var4 = var1.length - 1;

      while (var4 >= 0 && var1[var4].equals("")) {
         var4--;
      }

      if (var4 != var1.length - 1) {
         String[] var3 = new String[var4 + 1];
         System.arraycopy(var1, 0, var3, 0, var3.length);
         var1 = var3;
      }

      this.runtimeEmotes = var1;
   }

   @Override
   public gm iQ() {
      return this.wheelKeybind;
   }

   @Override
   public gm iR() {
      return this.emotesKeybind;
   }

   @Override
   public gm R(int var1) {
      var1 %= 6;
      switch (var1) {
         case 0:
            return this.emote1Keybind;
         case 1:
            return this.emote2Keybind;
         case 2:
            return this.emote3Keybind;
         case 3:
            return this.emote4Keybind;
         case 4:
            return this.emote5Keybind;
         case 5:
            return this.emote6Keybind;
         default:
            return null;
      }
   }

   @Override
   public gm S(int var1) {
      var1 %= 6;
      if (var1 >= this.runtimeEmotes.length) {
         return null;
      } else {
         gm var2 = this.emoteKeybindConfigs.get(this.runtimeEmotes[var1]);
         if (var2 == null) {
            this.emoteKeybindConfigs.put(this.runtimeEmotes[var1], var2 = new gm(null, false, false, false));
         }

         return var2;
      }
   }

   public String T(int var1) {
      return var1 >= 0 && var1 < this.runtimeEmotes.length ? this.runtimeEmotes[var1] : "";
   }

   @Override
   public String U(int var1) {
      return this.T(var1);
   }

   public void b(int var1, String var2) {
      if (var1 >= 0) {
         if (ej.V(var2) || var2.isEmpty()) {
            if (var1 >= this.emotes.length) {
               String[] var3 = new String[var1 + 1];
               System.arraycopy(this.emotes, 0, var3, 0, this.emotes.length);

               for (int var4 = this.emotes.length; var4 < var3.length; var4++) {
                  var3[var4] = "";
               }

               this.emotes = var3;
            }

            if (db.getInstance().fk().oT.contains(var2) || var2.isEmpty()) {
               this.emotes[var1] = var2;
               this.validate();
               db.getInstance().getModProfileManager().aoe();
            }
         }
      }
   }

   private void iS() {
      net.badlion.clientcommon.type.cosmetics.response.a var1 = db.getInstance().eY().bsc();
      if (var1 != null) {
         for (aCU var4 : var1.i(aNH.EMOTE)) {
            Emote var5 = db.getInstance().fk().Z(var4.bru());
            if (var5 != null && this.emoteKeybindConfigs.get(var5.id) == null) {
               this.emoteKeybindConfigs.put(var5.id, new gm(null, false, false, false));
            }
         }

         ArrayList var6 = new ArrayList();

         for (Entry var8 : this.emoteKeybindConfigs.entrySet()) {
            if (ej.V((String)var8.getKey())) {
               var6.add(new gn(LC.b("Emotes"), (String)var8.getKey(), (gm)var8.getValue(), new dL(this, var8), false));
            }
         }

         db.jI.a(var6.toArray(new gn[0]));
      }
   }

   @Override
   public void c(int var1, String var2) {
      this.b(var1, var2);
   }

   @Override
   public String T(String var1) {
      return db.getInstance().fk().ab(var1);
   }

   @Override
   public net.badlion.clientcommon.emotes.emotes.a U(String var1) {
      Emote var2 = db.getInstance().fk().ad(var1);
      return var2 == null ? null : var2.icon;
   }

   @Override
   public int iT() {
      return this.runtimeEmotes.length;
   }

   @Override
   public boolean V(String var1) {
      return ej.V(var1);
   }

   @Override
   public Collection<String> iU() {
      return db.getInstance().fk().oT;
   }

   public boolean isEnabled() {
      return this.enabled.booleanValue();
   }

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   public String[] iV() {
      return this.emotes;
   }

   public List<String> iW() {
      return this.infiniteEmotes;
   }

   public boolean W(String var1) {
      return this.infiniteEmotes.contains(var1)
         || db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAllEmotesInfinite().getValue();
   }

   public void X(String var1) {
      this.infiniteEmotes.add(var1);
   }

   public void Y(String var1) {
      this.infiniteEmotes.remove(var1);
   }
}
