package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class asA {
   private static final Pattern bXb = Pattern.compile("[^0-9 /]");
   private static final Pattern bXc = Pattern.compile("[^.0-9]");
   private static final Date bXd;
   private static final Date bXe;
   private static final int bXf = 50;
   private static final int bXg = 1200;
   private static final int bXh = 1200000;
   private static final int bXi = 446400000;

   public static String repeat(String var0, int var1) {
      return new String(new char[var0.length() * var1]).replaceAll("\u0000", var0);
   }

   public static String kb(String var0) {
      return bXb.matcher(var0).replaceAll("");
   }

   public static String kc(String var0) {
      return bXc.matcher(var0).replaceAll("");
   }

   public static boolean af(Vg var0) {
      List var1 = db.minecraft.UP().YF().getContents();

      for (int var2 = 0; var2 < 9; var2++) {
         if (var1.get(var2) == var0) {
            return true;
         }
      }

      return false;
   }

   public static String ag(@NotNull Vg var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         if (var0.aaM()) {
            Optional var1 = var0.aaO();
            if (var1.isPresent()) {
               return r((VN)var1.get());
            }
         }

         return null;
      }
   }

   public static String r(VN var0) {
      return var0.getString("uuid");
   }

   @Nullable
   public static String ad(@NotNull Vg var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         Optional var1 = var0.aaO();
         return var1.map(asA::s).orElse(null);
      }
   }

   public static String s(VN var0) {
      return var0.getString("id");
   }

   public static Optional<String> ah(Vg var0) {
      asA.b var1 = ai(var0).orElse(null);
      return var1 != null && var1.textures != null && var1.textures.skin != null && var1.textures.skin.url != null
         ? Optional.of(var1.textures.skin.url)
         : Optional.empty();
   }

   public static Optional<asA.b> ai(Vg var0) {
      if (var0.kC() != null && var0.kC().aad()) {
         VN var1 = var0.aaN();
         if (var1 != null && var1.ej("SkullOwner")) {
            VN var2 = var1.en("SkullOwner");

            try {
               String var3 = var2.en("Properties").em("textures").cY(0).getString("Value");
               String var4 = new String(Base64.getDecoder().decode(var3));
               return Optional.ofNullable((asA.b)db.iR.fromJson(var4, asA.b.class));
            } catch (Exception var5) {
               return Optional.empty();
            }
         } else {
            return Optional.empty();
         }
      } else {
         return Optional.empty();
      }
   }

   public static anJ t(VN var0) {
      if (var0 != null) {
         String var1 = var0.getString("id");
         return var1.equals("PET") && var0.ej("petInfo") ? (anJ)db.iQ.fromJson(var0.getString("petInfo"), anJ.class) : null;
      } else {
         return null;
      }
   }

   public static int[] kd(String var0) {
      var0 = var0.replaceAll("-", "").toUpperCase(Locale.ROOT);
      int[] var1 = new int[4];
      if (var0.length() == 32) {
         for (int var2 = 0; var2 < 4; var2++) {
            String var3 = "0123456789ABCDEF";
            String var4 = var0.substring(var2 * 8, var2 * 8 + 8);
            int var5 = 0;

            for (int var6 = 0; var6 < var4.length(); var6++) {
               char var7 = var4.charAt(var6);
               int var8 = var3.indexOf(var7);
               var5 = 16 * var5 + var8;
            }

            var1[var2] = var5;
         }
      }

      return var1;
   }

   public static Vg b(String var0, String var1, String var2, String var3) {
      Vg var4 = db.getInstance().fr().is1_14AndUp() ? db.minecraft.UW().a(UX.PLAYER_HEAD, 1, 3) : db.minecraft.UW().a(Vl.SKULL, 1, 3);
      VN var5 = db.minecraft.Vp().adw();
      var5.setString("Value", ke(var3));
      VO var6 = db.minecraft.Vp().adx();
      var6.g(var5);
      VN var7 = db.minecraft.Vp().adw();
      var7.a("textures", var6);
      VN var8 = db.minecraft.Vp().adw();
      var8.a("Properties", var7);
      if (db.getInstance().fr().is1_16AndUp()) {
         var8.b("Id", kd(var2));
      } else {
         var8.setString("Id", var2);
      }

      a(var4, "SkullOwner", var8);
      if (var0 != null) {
         var4.dR(var0);
      }

      if (db.getInstance().fr().is1_20_6AndUp()) {
         var4.l(var2, ke(var3));
      } else if (var1 != null) {
         c(var4, var1);
      }

      return var4;
   }

   public static void c(Vg var0, String var1) {
      VN var2 = db.minecraft.Vp().adw();
      var2.setString("id", var1);
      a(var0, "ExtraAttributes", var2);
   }

   public static void a(Vg var0, String var1, VN var2) {
      VN var3 = var0.aaN();
      if (var3 == null) {
         var0.e(var3 = db.minecraft.Vp().adw());
      }

      var3.a(var1, var2);
   }

   public static String ke(String var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("url", "http://textures.minecraft.net/texture/" + var0);
      JsonObject var2 = new JsonObject();
      var2.add("SKIN", var1);
      JsonObject var3 = new JsonObject();
      var3.add("textures", var2);
      return new String(org.apache.commons.codec.binary.Base64.encodeBase64(db.iR.toJson(var3).getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
   }

   public static long baT() {
      return (System.currentTimeMillis() - bXd.getTime()) / 446400000L + 1L;
   }

   public static long a(long var0, long var2, long var4, long var6) {
      long var8 = (var0 - 1L) * 446400000L;
      long var10 = var2 * 1200000L;
      long var12 = var4 * 50L * 1000L;
      long var14 = var6 * 50L * 1000L / 60L;
      return var8 + var10 + var12 + var14 + bXd.getTime();
   }

   public static int baU() {
      int var0 = (int)((Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis() - bXd.getTime()) / 1200000L);
      return var0 % 372;
   }

   public static asA.a baV() {
      long var0 = (Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis() - bXd.getTime()) / 37200000L + 1L;
      return asA.a.fromMonth((int)(var0 % 12L));
   }

   public static int baW() {
      int var0 = baU();
      return var0 % 31 + 1;
   }

   public static int baX() {
      double var0 = (Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis() - bXd.getTime()) / 1000.0 % 4.464E8;
      char var2 = '酐';
      double var3 = Math.floor(var0 / var2);
      double var5 = (var0 - var3 * var2) % var2;
      double var7 = Math.floor(var5 / 1200.0);
      double var9 = (var5 - var7 * 1200.0) % 1200.0;
      return (int)Math.floor(var9 / 50.0);
   }

   public static int baY() {
      double var0 = (Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis() - bXd.getTime()) / 1000.0 % 4.464E8;
      char var2 = '酐';
      double var3 = Math.floor(var0 / var2);
      double var5 = (var0 - var3 * var2) % var2;
      double var7 = Math.floor(var5 / 1200.0);
      double var9 = (var5 - var7 * 1200.0) % 1200.0;
      int var11 = (int)Math.floor(var9 / 50.0);
      return (int)Math.floor((var9 - var11 * 50) / 50.0 * 60.0);
   }

   public static long baZ() {
      long var0 = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis();
      long var2 = var0 - bXe.getTime();
      var2 %= 446400000L;
      return var0 + 446400000L - var2;
   }

   public static boolean I(Xk var0) {
      Yc var1 = db.minecraft.kA();
      Object var2 = bbe();
      Vector3d var3 = new Vector3d(var0.getX() + 0.5, var0.getY() + 0.5, var0.getZ() + 0.5);
      Vector3d var4 = new Vector3d(var3).sub((Vector3dc)var2).normalize(0.2);
      double var5 = var3.distance((Vector3dc)var2);
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;

      for (double var10 = 0.0; var10 < var5; var10 += 0.2) {
         var2 = var2.add(var4, net.badlion.clientcommon.util.bi.bBS());
         if (var7 != (int)Math.floor(var2.x()) || var8 != (int)Math.floor(var2.y()) || var9 != (int)Math.floor(var2.z())) {
            var7 = (int)Math.floor(var2.x());
            var8 = (int)Math.floor(var2.y());
            var9 = (int)Math.floor(var2.z());
            XX var12 = var1.k(db.minecraft.Vr().T(var7, var8, var9));
            if (var12 != null && !var12.alW().akK() && var12.amn()) {
               return var7 == var0.getX() && var8 == var0.getY() && var9 == var0.getZ();
            }
         }
      }

      return true;
   }

   public static Optional<UZ> bba() {
      if (db.minecraft.UP() == null) {
         return Optional.empty();
      } else {
         return !(db.minecraft.UP().Zb() instanceof UZ) ? Optional.empty() : Optional.of((UZ)db.minecraft.UP().Zb());
      }
   }

   public static Optional<String> bbb() {
      return bba().flatMap(var0 -> Optional.ofNullable(var0.ZQ())).map(WY::getTextWithoutFormattingCodes);
   }

   public static String bbc() {
      VF var0 = db.minecraft.UY();
      if (var0 != null) {
         VL var1 = db.minecraft.lT();
         UUID var2 = var1.getPlayerUUID();

         for (VH var4 : var0.acT()) {
            UUID var5 = var4.getId();
            String var6 = var4.getName();
            boolean var7 = var5 != null && var5.equals(var2);
            if (var7) {
               return var6;
            }
         }
      }

      return db.minecraft.UP().getName();
   }

   public static boolean bbd() {
      long var0 = (System.currentTimeMillis() - bXd.getTime()) % 1200000L;
      int var2 = 300000;
      int var3 = 950000;
      return var0 >= var2 && var0 < var3;
   }

   public static Vector3dc bbe() {
      UP var0 = db.minecraft.UP();
      if (asw.isOnGalatea()) {
         return var0.bU(0.0F);
      } else if (var0.lL()) {
         return db.getInstance().fr().is1_14AndUp() ? var0.Zm().add(0.0, 1.54 - var0.Zq(), 0.0) : var0.Zm().add(0.0, 1.54, 0.0);
      } else {
         return db.getInstance().fr().is1_14AndUp() ? var0.Zm().add(0.0, 1.7 - var0.Zq(), 0.0) : var0.Zm().add(0.0, 1.7, 0.0);
      }
   }

   public static String an(long var0) {
      if (var0 < 60000L) {
         return var0 / 1000L + "s";
      } else if (var0 < 3600000L) {
         return var0 / 1000L / 60L + "m " + var0 / 1000L % 60L + "s";
      } else {
         return var0 < 86400000L
            ? var0 / 1000L / 60L / 60L + "h " + var0 / 1000L / 60L % 60L + "m"
            : var0 / 1000L / 60L / 60L / 24L + "d " + var0 / 1000L / 60L / 60L % 24L + "h";
      }
   }

   public static int kf(String var0) {
      int var1 = 0;
      String[] var2 = var0.split(" ");

      for (String var6 : var2) {
         try {
            if (var6.endsWith("d")) {
               var1 += Integer.parseInt(var6.replace("d", "")) * 60 * 60 * 24;
            } else if (var6.endsWith("h")) {
               var1 += Integer.parseInt(var6.replace("h", "")) * 60 * 60;
            } else if (var6.endsWith("m")) {
               var1 += Integer.parseInt(var6.replace("m", "")) * 60;
            } else if (var6.endsWith("s")) {
               var1 += Integer.parseInt(var6.replace("s", ""));
            }
         } catch (NumberFormatException var8) {
         }
      }

      return var1;
   }

   public static String kg(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT).replace("_", " ");
      if (var1.length() == 0) {
         return "";
      } else {
         return var1.length() == 1 ? var1.toUpperCase(Locale.ROOT) : var1.substring(0, 1).toUpperCase(Locale.ROOT) + var1.substring(1);
      }
   }

   public static String aj(Vg var0) {
      if (var0.aaM()) {
         VN var1 = var0.aaN();
         if (var1 == null) {
            return null;
         }

         if (var1.m("SkullOwner", 10)) {
            if (var1.en("SkullOwner").ej("Name")) {
               return var1.en("SkullOwner").getString("Name");
            }
         } else if (var1.m("SkullOwner", 8) && var1.getString("SkullOwner").length() > 0) {
            return var1.getString("SkullOwner");
         }
      }

      return null;
   }

   static {
      Calendar var0 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
      var0.set(1, 2019);
      var0.set(2, 5);
      var0.set(5, 11);
      var0.set(11, 17);
      var0.set(12, 55);
      var0.set(13, 0);
      bXd = var0.getTime();
      Calendar var1 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
      var1.set(1, 2019);
      var1.set(2, 5);
      var1.set(5, 12);
      var1.set(11, 23);
      var1.set(12, 15);
      var1.set(13, 0);
      bXe = var1.getTime();
   }

   public static enum a {
      EARLY_SPRING(1, "Early Spring"),
      SPRING(2, "Spring"),
      LATE_SPRING(3, "Late Spring"),
      EARLY_SUMMER(4, "Early Summer"),
      SUMMER(5, "Summer"),
      LATE_SUMMER(6, "Late Summer"),
      EARLY_AUTUMN(7, "Early Autumn"),
      AUTUMN(8, "Autumn"),
      LATE_AUTUMN(9, "Late Autumn"),
      EARLY_WINTER(10, "Early Winter"),
      WINTER(11, "Winter"),
      LATE_WINTER(12, "Late Winter");

      private final int month;
      private final String name;

      private a(int var3, String var4) {
         this.month = var3;
         this.name = var4;
      }

      public int getMonth() {
         return this.month;
      }

      public String getName() {
         return this.name;
      }

      public static asA.a fromMonth(int var0) {
         for (asA.a var4 : values()) {
            if (var4.getMonth() == var0) {
               return var4;
            }
         }

         return null;
      }
   }

   @aBN
   public static class b {
      public String profileId;
      public String profileName;
      public asA.d textures;
      public long timestamp;
   }

   @aBN
   public static class c {
      public String url;
   }

   @aBN
   public static class d {
      @SerializedName("SKIN")
      public asA.c skin;
   }
}
