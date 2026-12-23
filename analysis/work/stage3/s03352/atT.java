package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public abstract class atT {
   protected List<atT.b> cfH = Arrays.asList(new atT.b(kF("c")), new atT.b(kF("9")));
   protected String state = "NONE";
   protected String cfI = "UNKNOWN";
   protected atV.b cfJ = null;
   protected boolean cfK = false;
   protected long cfL = -1L;
   protected String cfM;
   protected long cfN = -1L;
   protected long cfO;
   protected static final String cfP = "GoMod";
   public static String c = "§";

   public abstract void c(String var1, boolean var2);

   public abstract void b(String var1, Object var2);

   public static String kF(String var0) {
      return c + var0;
   }

   public static String j(String var0, String var1, String var2) {
      if (var1 == null) {
         return "";
      } else {
         return var2 == null ? var0 + var1 : var0 + var1 + " " + kF("7") + "[" + kF("e") + var2 + kF("7") + "]";
      }
   }

   public static String k(String var0, String var1, String var2) {
      if (var1 == null) {
         return "";
      } else {
         return var2 == null ? var0 + var1 : kF("7") + "[" + kF("e") + var2 + kF("7") + "] " + var0 + var1;
      }
   }

   public atT.b kG(String var1) {
      return var1.equals("RED") ? this.cfH.get(0) : this.cfH.get(1);
   }

   public atT.a D(UUID var1) {
      for (atT.b var3 : this.cfH) {
         if (var3.ang() != null) {
            for (atT.a var5 : var3.ang()) {
               if (var5 != null && var5.aLx() != null && var5.aLx().equals(var1)) {
                  return var5;
               }
            }
         }
      }

      return null;
   }

   public void kH(String var1) {
      this.cfM = var1;
   }

   public void bha() {
      this.cfL = System.currentTimeMillis();
   }

   public void hc(int var1) {
      this.cfO = -(var1 * 1000 - System.currentTimeMillis());
   }

   public static String kI(String var0) {
      return var0.replaceAll(c + "[a-z0-9]", "");
   }

   public static int I(int var0, int var1, int var2, int var3) {
      return (var3 & 0xFF) << 24 | (var0 & 0xFF) << 16 | (var1 & 0xFF) << 8 | var2 & 0xFF;
   }

   public static String hd(int var0) {
      return String.format(Locale.ROOT, "%02d:%02d", var0 / 60, var0 % 60);
   }

   public int bhb() {
      int var1 = (int)(System.currentTimeMillis() - this.cfO) / 1000;
      var1 = var1 < 0 ? 0 : var1;
      boolean var2 = var1 >= 3600;
      if (var2) {
         this.kG("RED").gx(false);
         this.kG("BLUE").gx(false);
      }

      int var3 = 300 + (3600 - var1);
      if (var3 < 0) {
         var3 = var1 - 3900;
      }

      return var2 ? var3 : var1;
   }

   public String bhc() {
      return "https://static.gommehd.io/clanwar-map-bac_%s.png";
   }

   public long bhd() {
      return this.cfL;
   }

   public String bhe() {
      return this.cfM;
   }

   public static class a {
      private atT.f cfQ = new atT.f(this);
      private VH bvL;
      private String name;
      private UUID uuid;
      private atT.b cfR;
      private boolean cfS = true;
      private String cfT;
      private String cfU;

      public a(atT.b var1, String var2, UUID var3) {
         this.cfR = var1;
         this.name = var2;
         this.uuid = var3;
      }

      public void Y(String var1, String var2) {
         this.cfT = var1;
         this.cfU = var2;
      }

      public boolean isAlive() {
         return this.cfS;
      }

      public void gw(boolean var1) {
         this.cfS = var1;
      }

      public VH bhf() {
         if (this.bvL == null && this.uuid != null) {
            this.bvL = db.minecraft.UY().o(this.uuid);
         }

         return this.bvL;
      }

      public void kJ(String var1) {
         this.cfU = var1;
      }

      public atT.b bhg() {
         return this.cfR;
      }

      public String bhh() {
         return this.cfT;
      }

      public String bhi() {
         return this.cfU;
      }

      public String getName() {
         return this.name;
      }

      public UUID aLx() {
         return this.uuid;
      }

      public atT.f bhj() {
         return this.cfQ;
      }

      public String e(boolean var1, boolean var2, boolean var3) {
         String var4 = var2 ? atT.kF("7") : this.cfR.bhl();
         return var1 ? (var3 ? atT.k(var4, this.name, this.cfU) : atT.j(var4, this.name, this.cfU)) : var4 + this.name;
      }
   }

   protected static class b {
      private String name;
      private String tag;
      private boolean cfV = true;
      private String cfW;
      private List<atT.a> players = new ArrayList<>();

      public b(String var1) {
         this.cfW = var1;
      }

      public void Y(String var1, String var2) {
         this.name = var1;
         this.tag = var2;
      }

      public String getName() {
         return this.name;
      }

      public String getTag() {
         return this.tag;
      }

      public List<atT.a> ang() {
         return this.players;
      }

      public void aC(List<atT.a> var1) {
         this.players = var1;
      }

      public void gx(boolean var1) {
         this.cfV = var1;
      }

      public boolean bhk() {
         return this.cfV;
      }

      public String bhl() {
         return this.cfW;
      }

      public String getDisplayName() {
         return this.name != null && this.tag != null ? atT.j(this.cfW, this.name, this.tag) : "";
      }
   }

   protected static enum c {
      NONE(255, 255, 255),
      KILL(255, 255, 255),
      DOUBLEKILL(255, 255, 0),
      TRIPLEKILL(255, 85, 85),
      QUADRAKILL(255, 85, 255),
      GOMMEMODE(85, 255, 85);

      private int red;
      private int green;
      private int blue;

      private c(int var3, int var4, int var5) {
         this.red = var3;
         this.green = var4;
         this.blue = var5;
      }

      public int getRed() {
         return this.red;
      }

      public int getGreen() {
         return this.green;
      }

      public int getBlue() {
         return this.blue;
      }
   }

   protected static enum d {
      BED_DESTROYED,
      PLAYER_KILLED;
   }

   protected static class e {
      private static final List<atT.e> cfX = new ArrayList<>();
      private atT.d cfY;
      private atT.a cfZ;
      private String cga;
      private atT.a cgb;
      private atT.b cgc;
      private long cgd;

      public e(atT.d var1, atT.a var2, atT.a var3, String var4) {
         this.cfY = var1;
         this.cfZ = var2;
         this.cga = var4;
         this.cgd = System.currentTimeMillis();
         this.cgb = var3;
      }

      public e(atT.d var1, atT.a var2, atT.b var3, String var4) {
         this.cfY = var1;
         this.cfZ = var2;
         this.cga = var4;
         this.cgd = System.currentTimeMillis();
         this.cgc = var3;
      }

      public atT.d bhm() {
         return this.cfY;
      }

      public atT.a bhn() {
         return this.cfZ;
      }

      public atT.a bho() {
         return this.cgb;
      }

      public atT.b bhp() {
         return this.cgc;
      }

      public String bhq() {
         return this.cga;
      }

      public long getCreated() {
         return this.cgd;
      }

      public static List<atT.e> bhr() {
         return cfX;
      }

      public static void a(atT.e var0) {
         if (cfX.size() > 3) {
            cfX.remove(0);
         }

         cfX.add(var0);
      }
   }

   protected static class f {
      public static long cge = 4000L;
      private static long cgf = 5000L;
      private static long cgg;
      private static atT.c cgh;
      private atT.a cgi;
      private long cgj = -1L;
      private atT.c cgk = atT.c.NONE;

      public f(atT.a var1) {
         this.cgi = var1;
      }

      public atT.c bhs() {
         if (this.cgj + cgf < System.currentTimeMillis()) {
            this.cgk = atT.c.NONE;
         }

         if (this.cgk != atT.c.values()[atT.c.values().length - 1]) {
            this.cgk = atT.c.values()[this.cgk.ordinal() + 1];
         }

         if (this.cgk != atT.c.NONE && this.cgk != atT.c.KILL && this.cgi.aLx().equals(db.minecraft.lT().getPlayerUUID())) {
            this.a(this.cgk);
         }

         this.cgj = System.currentTimeMillis();
         return this.cgk;
      }

      private void a(atT.c var1) {
         cgg = System.currentTimeMillis();
         cgh = var1;
      }

      public static boolean bht() {
         return cgh != null && cgg + cge > System.currentTimeMillis();
      }

      public static int bhu() {
         return (int)(cgg + cge - System.currentTimeMillis());
      }

      public static atT.c bhv() {
         return cgh;
      }
   }
}
