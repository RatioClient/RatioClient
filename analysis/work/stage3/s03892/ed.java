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
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class ed implements dP, gl {
   public static final String[] DEFAULT_SPRAYS = new String[]{"40", "", "", "", "", ""};
   private String[] sprays = Arrays.copyOf(DEFAULT_SPRAYS, DEFAULT_SPRAYS.length);
   private transient String[] runtimeSprays = Arrays.copyOf(DEFAULT_SPRAYS, DEFAULT_SPRAYS.length);
   private Xv.a wheelKey = Xv.a.KEY_Y;
   private Xv.a spraysKey = Xv.a.KEY_U;
   private Xv.a spray1Key = Xv.a.KEY_1;
   private Xv.a spray2Key = Xv.a.KEY_2;
   private Xv.a spray3Key = Xv.a.KEY_3;
   private Xv.a spray4Key = Xv.a.KEY_4;
   private Xv.a spray5Key = Xv.a.KEY_5;
   private Xv.a spray6Key = Xv.a.KEY_6;
   private boolean migratedKeys = false;
   private gm wheelKeybind = new gm(Xv.a.KEY_Y, false, false, false);
   private gm spraysKeybind = new gm(Xv.a.KEY_U, false, false, false);
   private gm spray1Keybind = new gm(Xv.a.KEY_1, false, false, false);
   private gm spray2Keybind = new gm(Xv.a.KEY_2, false, false, false);
   private gm spray3Keybind = new gm(Xv.a.KEY_3, false, false, false);
   private gm spray4Keybind = new gm(Xv.a.KEY_4, false, false, false);
   private gm spray5Keybind = new gm(Xv.a.KEY_5, false, false, false);
   private gm spray6Keybind = new gm(Xv.a.KEY_6, false, false, false);
   private Map<String, gm> sprayKeybindConfigs = new HashMap<>();
   private MutableBoolean enabled = new MutableBoolean(true);
   private transient ed.a icon = new ed.a(null, 100, 100);

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.wheelKeybind.b(this.wheelKey);
         this.spraysKeybind.b(this.spraysKey);
         this.spray1Keybind.b(this.spray1Key);
         this.spray2Keybind.b(this.spray2Key);
         this.spray3Keybind.b(this.spray3Key);
         this.spray4Keybind.b(this.spray4Key);
         this.spray5Keybind.b(this.spray5Key);
         this.spray6Keybind.b(this.spray6Key);
         this.migratedKeys = true;
      }

      this.wheelKeybind.c(Xv.a.KEY_Y);
      this.spraysKeybind.c(Xv.a.KEY_U);
      this.spray1Keybind.c(Xv.a.KEY_1);
      this.spray1Keybind.H(true);
      this.spray2Keybind.c(Xv.a.KEY_2);
      this.spray2Keybind.H(true);
      this.spray3Keybind.c(Xv.a.KEY_3);
      this.spray3Keybind.H(true);
      this.spray4Keybind.c(Xv.a.KEY_4);
      this.spray4Keybind.H(true);
      this.spray5Keybind.c(Xv.a.KEY_5);
      this.spray5Keybind.H(true);
      this.spray6Keybind.c(Xv.a.KEY_6);
      this.spray6Keybind.H(true);
      var1.a(
         new gn(LC.b("Sprays"), LC.b("Sprays Menu"), this.spraysKeybind, new ee(this)),
         new gn(LC.b("Sprays"), LC.b("Sprays Wheel"), this.wheelKeybind, new net.badlion.a.ef(this))
      );
      net.badlion.clientcommon.util.ag var2 = db.jp.cT("emote-model-manager");
      net.badlion.clientcommon.util.ag var3 = db.jp.cT("cosmetic-load-generic");
      net.badlion.clientcommon.util.ag var4 = db.jp.cT("try-load-cosmetics");
      List var5 = Stream.of(var2, var3, var4).filter(Objects::nonNull).collect(Collectors.toList());
      if (var5.isEmpty()) {
         this.jG();
         this.validate();
      } else {
         net.badlion.clientcommon.util.aC.w(var5).U(() -> db.minecraft.q(() -> {
            this.jG();
            this.validate();
         }));
      }
   }

   @Override
   public void validate() {
      if (this.sprays == null) {
         this.sprays = Arrays.copyOf(DEFAULT_SPRAYS, DEFAULT_SPRAYS.length);
      }

      String[] var1 = Arrays.copyOf(this.sprays, this.sprays.length);

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (!this.V(var1[var2])) {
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

      this.runtimeSprays = var1;
   }

   @Override
   public gm iQ() {
      return this.wheelKeybind;
   }

   @Override
   public gm iR() {
      return this.spraysKeybind;
   }

   @Override
   public gm R(int var1) {
      var1 %= 6;
      switch (var1) {
         case 0:
            return this.spray1Keybind;
         case 1:
            return this.spray2Keybind;
         case 2:
            return this.spray3Keybind;
         case 3:
            return this.spray4Keybind;
         case 4:
            return this.spray5Keybind;
         case 5:
            return this.spray6Keybind;
         default:
            return null;
      }
   }

   @Override
   public gm S(int var1) {
      var1 %= 6;
      if (var1 >= this.runtimeSprays.length) {
         return null;
      } else {
         gm var2 = this.sprayKeybindConfigs.get(this.runtimeSprays[var1]);
         if (var2 == null) {
            this.sprayKeybindConfigs.put(this.runtimeSprays[var1], var2 = new gm(null, false, false, false));
         }

         return var2;
      }
   }

   @Override
   public String U(int var1) {
      return var1 >= 0 && var1 < this.runtimeSprays.length ? this.runtimeSprays[var1] : "";
   }

   public void d(int var1, String var2) {
      if (var1 >= 0) {
         if (this.V(var2) || var2.isEmpty()) {
            if (var1 >= this.sprays.length) {
               String[] var3 = new String[var1 + 1];
               System.arraycopy(this.sprays, 0, var3, 0, this.sprays.length);

               for (int var4 = this.sprays.length; var4 < var3.length; var4++) {
                  var3[var4] = "";
               }

               this.sprays = var3;
            }

            this.sprays[var1] = var2;
            this.validate();
            db.getInstance().getModProfileManager().aoe();
         }
      }
   }

   private void jG() {
      net.badlion.clientcommon.type.cosmetics.response.a var1 = db.getInstance().eY().bsc();
      if (var1 != null) {
         for (aCU var3 : var1.buK()) {
            if (var3.brv() == aNH.SPRAY) {
               aFJ var4 = db.getInstance().eY().bsE().bwJ().get(var3.bru());
               if (var4 != null && this.sprayKeybindConfigs.get("" + var4.bru()) == null) {
                  this.sprayKeybindConfigs.put("" + var4.bru(), new gm(null, false, false, false));
               }
            }
         }

         ArrayList var5 = new ArrayList();

         for (Entry var7 : this.sprayKeybindConfigs.entrySet()) {
            var5.add(new gn(LC.b("Sprays"), (String)var7.getKey(), (gm)var7.getValue(), new eg(this, var7), false));
         }

         db.jI.a(var5.toArray(new gn[0]));
      }
   }

   @Override
   public void c(int var1, String var2) {
      this.d(var1, var2);
   }

   @Override
   public String T(String var1) {
      aFJ var2 = this.Z(var1);
      return var2 == null ? var1 : var2.bwj();
   }

   @Override
   public net.badlion.clientcommon.emotes.emotes.a U(String var1) {
      try {
         this.icon.oK = new aCU(Integer.parseInt(var1), aNH.SPRAY, null);
      } catch (Exception var3) {
         this.icon.oK = null;
      }

      return this.icon;
   }

   public aFJ Z(String var1) {
      try {
         return db.getInstance().eY().bsE().bwJ().get(Integer.parseInt(var1));
      } catch (Exception var3) {
         return null;
      }
   }

   public aFJ W(int var1) {
      return this.Z(this.U(var1));
   }

   @Override
   public int iT() {
      return this.runtimeSprays.length;
   }

   @Override
   public boolean V(String var1) {
      try {
         return aFL.X(Integer.parseInt(var1));
      } catch (Exception var3) {
         return false;
      }
   }

   @Override
   public Collection<String> iU() {
      ArrayList var1 = new ArrayList();

      for (Integer var3 : db.getInstance().eY().bsE().bwJ().keySet()) {
         var1.add(var3.toString());
      }

      return var1;
   }

   public boolean isEnabled() {
      return this.enabled.booleanValue();
   }

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   private class a extends net.badlion.clientcommon.emotes.emotes.a {
      public aCU oK;

      public a(aCU var2, int var3, int var4) {
         super(null, var3, var4);
         this.oK = var2;
      }

      @Override
      protected boolean jH() {
         return this.oK != null;
      }

      @Override
      public boolean jI() {
         db.iW.adT();
         return db.getInstance().eY().Q(this.oK);
      }
   }
}
