package net.badlion.a;
import mc.*;


import com.mlomb.freetypejni.Bitmap;
import com.mlomb.freetypejni.Face;
import com.mlomb.freetypejni.GlyphSlot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.commons.lang3.mutable.MutableLong;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MP {
   private static final Logger LOGGER = LogManager.getLogger(MP.class);
   public static final int ayS = 1;
   public static final int ayT = 2;
   private static final int ayU = 3;
   private static final float ayV = 0.125F;
   private static final int ayW = 15;
   public static final MZ ayX = new MZ(new byte[]{-1}, 1, 1, 1, 1, 0, 0, 0.0F, false);
   private final MutableLong ayY = new MutableLong();
   private final MutableFloat ayZ = new MutableFloat();
   private final MN aza;
   private final MN azb;
   private final MN azc;
   private final MN azd;
   private final int aze;
   private final Map<MutableLong, ML> azf;
   private final Map<MutableFloat, MP.a> azg;
   private final Map<MutableFloat, List<MP.b>> azh;
   private MR azi;
   private ML azj;

   public MP(MN var1, MN var2, MN var3, MN var4, int var5) {
      this.aza = var1;
      this.azb = var2;
      this.azc = var3;
      this.azd = var4;
      this.azf = new HashMap<>();
      this.azg = new HashMap<>();
      this.azh = new HashMap<>();
      this.aze = var5;
   }

   public ML d(int var1, int var2, float var3) {
      long var4 = var1 | (var2 & 3) << 28 | (long)Float.floatToRawIntBits(var3) << 32;
      MutableLong var6 = this.ayY;
      var6.setValue(var4);
      ML var7 = this.azf.get(var6);
      if (var7 == null) {
         var7 = this.f(var1, var2, var3);
         this.azf.put(new MutableLong(var4), var7);
      }

      return var7;
   }

   public ML e(int var1, int var2, float var3) {
      ML var4 = this.d(var1, var2, var3);
      if (var4 != null && !var4.isEmpty()) {
         MZ var5 = var4.Ps();
         List var6 = this.bI(var3);
         if (!var6.isEmpty()) {
            int var7 = Collections.binarySearch(var6, new MP.b('\u0000', var5.getAdvance()));
            if (var7 < 0) {
               var7 = -(var7 + 1);
            }

            while (var7 < var6.size() && !(var5.getAdvance() < ((MP.b)var6.get(var7)).getAdvance())) {
               var7++;
            }

            if (var7 > 0) {
               int var8 = KN.aqc.nextInt(var7);
               ML var9 = this.d(((MP.b)var6.get(var8)).getChar(), var2, var3);
               if (var9.isEmpty()) {
                  ListIterator var10 = var6.listIterator(var8);
                  var10.next();
                  var10.remove();
               }

               return var9;
            }
         }

         return new ML(true, KN.aqb);
      } else {
         return new ML(true, KN.aqb);
      }
   }

   public void compareTo(ML var1) {
      if (!var1.isLoaded()) {
         MR var2 = this.Px();
         if (!var2.b(var1)) {
            var2.release();
            int var3 = var2.getSize();
            boolean var4 = var2 == db.customFontManager.Lw();
            var2 = new MR(var2);
            if (var4) {
               db.customFontManager.a(var3, var2);
            } else {
               this.azi = var2;

               for (Na var6 : db.customFontManager.aqi.values()) {
                  var6.aq(var3, var2.getSize());
               }

               db.customFontManager.aql = true;
            }

            if (!var2.b(var1)) {
               var1.setEmpty(true);
            }
         }

         var1.dk(true);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public float a(float var1, MO var2) {
      MP.a var3 = this.bJ(var1);
      switch (var2) {
         case ASCENT:
            return var3.getAscent();
         case X_HEIGHT:
            return var3.Pz();
         case M_HEIGHT:
            return var3.PA();
         case DESCENT:
            return var3.getDescent();
         default:
            return 0.0F;
      }
   }

   private List<MP.b> bI(float var1) {
      MutableFloat var2 = this.ayZ;
      var2.setValue(var1);
      List var3 = this.azh.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         ArrayList var9 = new ArrayList();
         this.azh.put(new MutableFloat(var2), var9);

         for (char var4 = ' '; var4 < 4095; var4++) {
            if (!Character.isWhitespace(var4)) {
               MZ var5 = this.a(var4, 0, var1, true);
               if (var5 != null && var5.getAdvance() != 0.0F) {
                  var9.add(new MP.b(var4, var5.getAdvance()));
               }
            }
         }

         if (var9.isEmpty()) {
            LOGGER.error("No glyphs loaded at font size {}.", var1);
            return var9;
         } else {
            Collections.shuffle(var9);
            Collections.sort(var9);
            int var10 = 0;
            int var11 = 0;
            float var6 = ((MP.b)var9.get(0)).getAdvance();
            float var7 = var1 * 0.125F;

            while (var10 < var9.size()) {
               float var8 = ((MP.b)var9.get(var10)).getAdvance();

               while (var8 - var6 > var7) {
                  var6 = ((MP.b)var9.get(++var11)).getAdvance();
               }

               if (var10 - var11 > 15) {
                  var9.remove(var10);
               } else {
                  var10++;
               }
            }

            return var9;
         }
      }
   }

   public MP.a bJ(float var1) {
      MutableFloat var2 = this.ayZ;
      var2.setValue(var1);
      MP.a var3 = this.azg.get(var2);
      if (var3 == null) {
         var3 = new MP.a(this.j(false, false), var1, null);
         this.azg.put(new MutableFloat(var1), var3);
      }

      return var3;
   }

   private ML f(int var1, int var2, float var3) {
      MZ var4 = this.a(var1, var2, var3, false);
      return var4 != null && var4.PU() > 0 && var4.PV() > 0 ? new ML(false, var4) : new ML(true, var4 == null ? KN.aqb : var4);
   }

   private MZ a(int var1, int var2, float var3, boolean var4) {
      boolean var5 = (var2 & 1) != 0;
      boolean var6 = (var2 & 2) != 0;
      MN var7 = this.j(var5, var6);
      if (var7 == this.azb) {
         var5 = false;
      } else if (var7 == this.aza) {
         var5 = false;
      }

      var7.bH(var3);
      GlyphSlot var8 = null;

      for (Face var10 : var7.Pw()) {
         int var11 = var10.getCharIndex(var1);
         if (var11 != 0 && !var10.loadGlyph(var11, 4 | this.aze)) {
            var8 = var10.getGlyphSlot();
         }
      }

      if (var8 == null) {
         return null;
      } else if (var4) {
         return new MZ(null, 0, 0, 0, 0, 0, 0, var8.getAdvance().getX() / 64.0F, false);
      } else {
         Bitmap var16 = var8.getBitmap();
         int var17 = var16.getWidth();
         int var18 = var16.getRows();
         int var12 = var8.getBitmapTop();
         byte[] var13 = new byte[var17 * var18];

         try {
            var16.getBuffer().get(var13);
         } catch (Exception var15) {
            db.jZ = "char code "
               + var1
               + " "
               + (char)var1
               + " font "
               + var7.debugName
               + " style "
               + var2
               + " size "
               + var3
               + " width "
               + var17
               + " rows "
               + var18
               + " pitch "
               + var16.getPitch()
               + " ptr "
               + var16.getPointer();
            throw var15;
         }

         return new MZ(var13, var17, var18, var17 + (var5 ? 1 : 0), var18, var8.getBitmapLeft(), var12, var8.getAdvance().getX() / 64.0F, var5);
      }
   }

   private MN j(boolean var1, boolean var2) {
      if (var1) {
         if (var2) {
            if (this.azd != null) {
               return this.azd;
            } else if (this.azc != null) {
               return this.azc;
            } else {
               return this.azb != null ? this.azb : this.aza;
            }
         } else {
            return this.azb != null ? this.azb : this.aza;
         }
      } else if (var2) {
         return this.azc != null ? this.azc : this.aza;
      } else {
         return this.aza;
      }
   }

   public void release() {
      for (Face var2 : this.aza.Pw()) {
         var2.delete();
      }

      if (this.azi != null) {
         this.azi.release();
      }
   }

   public MR Px() {
      return this.azi != null ? this.azi : db.customFontManager.Lw();
   }

   public void init() {
      this.azi = new MR(null);
   }

   public ML Py() {
      if (this.azj == null) {
         this.azj = new ML(false, ayX);
         this.a(this.azj);
      }

      return this.azj;
   }

   public void a(ML var1) {
      if (var1.isLoaded()) {
         return;
      }

      MR var2 = this.Px();
      if (!var2.b(var1)) {
         var2.release();
         int var3 = var2.getSize();
         boolean var4 = var2 == db.customFontManager.Lw();
         var2 = new MR(var2);
         if (var4) {
            db.customFontManager.a(var3, var2);
         } else {
            this.azi = var2;
            Iterator var5 = db.customFontManager.aqi.values().iterator();

            while (var5.hasNext()) {
               Na var6 = (Na)var5.next();
               var6.aq(var3, var2.getSize());
            }

            db.customFontManager.aql = true;
         }

         if (!var2.b(var1)) {
            var1.setEmpty(true);
         }
      }

      var1.dk(true);
   }

   public class a {
      private final float size;
      private final float ascent;
      private final float descent;
      private final float azl;
      private final float azm;
      private final float azn;
      private Integer azo;
      private Integer azp;

      private a(MN var2, float var3) {
         this.size = var3;
         Face var4 = var2.Pw().get(0);
         float var5 = var3 / var4.getUnitsPerEM();
         this.ascent = var4.getAscender() * var5;
         this.descent = var4.getDescender() * var5;
         this.azl = var4.getHeight() * var5;
         this.azm = var4.getUnderlinePosition() * var5;
         this.azn = var4.getUnderlineThickness() * var5;
      }

      a( net.badlion.a.MN v0,  float v1,  net.badlion.a.MQ v2) {
         this(v0, v1);
      }

      public float getAscent() {
         return this.ascent;
      }

      public int Pz() {
         if (this.azo == null) {
            this.azo = MP.this.d(120, 0, this.size).Ps().PX();
         }

         return this.azo;
      }

      public int PA() {
         if (this.azp == null) {
            this.azp = MP.this.d(77, 0, this.size).Ps().PX();
         }

         return this.azp;
      }

      public float getDescent() {
         return this.descent;
      }

      public float PB() {
         return this.azl;
      }

      public float PC() {
         return this.azm;
      }

      public float getUnderlineThickness() {
         return this.azn;
      }
   }

   private static class b implements Comparable<MP.b> {
      private final char azr;
      private final float advance;

      public b(char var1, float var2) {
         this.azr = var1;
         this.advance = var2;
      }

      public char getChar() {
         return this.azr;
      }

      public float getAdvance() {
         return this.advance;
      }

      public int compareTo(MP.b var1) {
         return Float.compare(this.advance, var1.advance);
      }
   }
}
