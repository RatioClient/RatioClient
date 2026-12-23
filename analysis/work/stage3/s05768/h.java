package net.badlion.clientcommon.util;
import mc.*;

import com.google.common.base.Predicate;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.ParameterizedType;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.badlion.a.WI;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.db;

public abstract class h {
   private static final WJ cCm = db.jd.dY("blc/font/badlion-font-0.png");
   private static final WJ cCn = db.jd.dY("blc/font/badlion-font-1.png");
   private static final WJ cCo = db.jd.dY("blc/font/badlion-font-2.png");
   private static final WJ cCp = db.jd.dY("blc/font/badlion-font-data-0.json");
   private static final WJ cCq = db.jd.dY("blc/font/badlion-font-data-1.json");
   private static final WJ cCr = db.jd.dY("blc/font/badlion-font-data-2.json");
   private static final aCN cCs = new aCN(-1);
   private static final aCN cCt = new aCN(0);
   private static final Set<Integer> cCu = new HashSet<>();
   public static final String cCv = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000";
   private static final float[] cCw = new float[]{
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      4.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      4.0F,
      4.0F,
      6.0F,
      7.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      4.0F,
      2.0F,
      5.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      3.0F,
      5.0F,
      5.0F,
      5.0F,
      6.0F,
      2.0F,
      6.0F,
      2.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      2.0F,
      2.0F,
      5.0F,
      6.0F,
      5.0F,
      6.0F,
      7.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      4.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      4.0F,
      6.0F,
      4.0F,
      6.0F,
      6.0F,
      3.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      5.0F,
      6.0F,
      6.0F,
      2.0F,
      6.0F,
      5.0F,
      3.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      4.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      5.0F,
      2.0F,
      5.0F,
      7.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      4.0F,
      6.0F,
      3.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      4.0F,
      6.0F,
      6.0F,
      3.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      6.0F,
      7.0F,
      6.0F,
      6.0F,
      6.0F,
      2.0F,
      6.0F,
      6.0F,
      8.0F,
      9.0F,
      9.0F,
      6.0F,
      6.0F,
      6.0F,
      8.0F,
      8.0F,
      6.0F,
      8.0F,
      8.0F,
      8.0F,
      8.0F,
      8.0F,
      6.0F,
      6.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      9.0F,
      6.0F,
      9.0F,
      9.0F,
      9.0F,
      5.0F,
      9.0F,
      9.0F,
      8.0F,
      7.0F,
      7.0F,
      8.0F,
      7.0F,
      8.0F,
      8.0F,
      8.0F,
      7.0F,
      8.0F,
      8.0F,
      7.0F,
      9.0F,
      9.0F,
      6.0F,
      7.0F,
      7.0F,
      7.0F,
      7.0F,
      7.0F,
      9.0F,
      6.0F,
      7.0F,
      8.0F,
      7.0F,
      6.0F,
      6.0F,
      9.0F,
      7.0F,
      6.0F,
      7.0F,
      1.0F
   };
   public static boolean cCx = false;
   protected final int fontSize = 128;
   private Map<Integer, Integer> cCy;
   private Map<Integer, Integer> cCz;
   private Map<Integer, Integer> cCA;
   private final int[] cCB = new int[32];
   public Random aBD = new Random();

   public h() {
      ParameterizedType var1 = bO.a(HashMap.class, Integer.class, Integer.class);

      try (BufferedReader var2 = x.j(db.minecraft.UN().o(cCp).getInputStream())) {
         this.cCy = (Map<Integer, Integer>)db.iQ.fromJson(var2, var1);
      } catch (IOException var64) {
         throw new RuntimeException(var64);
      }

      try (BufferedReader var65 = x.j(db.minecraft.UN().o(cCq).getInputStream())) {
         this.cCz = (Map<Integer, Integer>)db.iQ.fromJson(var65, var1);
      } catch (IOException var62) {
         throw new RuntimeException(var62);
      }

      try (BufferedReader var66 = x.j(db.minecraft.UN().o(cCr).getInputStream())) {
         this.cCA = (Map<Integer, Integer>)db.iQ.fromJson(var66, var1);
      } catch (IOException var60) {
         throw new RuntimeException(var60);
      }

      for (int var67 = 0; var67 < 32; var67++) {
         int var70 = (var67 >> 3 & 1) * 85;
         int var4 = (var67 >> 2 & 1) * 170 + var70;
         int var5 = (var67 >> 1 & 1) * 170 + var70;
         int var6 = (var67 & 1) * 170 + var70;
         if (var67 == 6) {
            var4 += 85;
         }

         if (var67 >= 16) {
            var4 /= 4;
            var5 /= 4;
            var6 /= 4;
         }

         this.cCB[var67] = (var4 & 0xFF) << 16 | (var5 & 0xFF) << 8 | var6 & 0xFF;
      }
   }

   public static int ib(int var0) {
      int var1 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
         .indexOf(var0);
      return !db.getInstance().fr().is1_14AndUp()
            || (var0 <= 127 || !db.getInstance().fr().is1_16AndUp())
               && var0 >= 33
               && (var0 <= 126 || var0 >= 156)
               && (var0 <= 156 || var0 >= 159)
               && (var0 <= 159 || var0 >= 166)
               && (var0 <= 167 || var0 >= 170)
               && (var0 <= 170 || var0 >= 174)
               && (var0 <= 223 || var0 >= 237)
               && var0 != 239
               && var0 != 250
         ? var1
         : -1;
   }

   private Map<Integer, Integer> a(h.a var1, boolean var2) {
      switch (var1) {
         case HEADER:
            if (var2) {
               db.jl.a(cCm);
            } else {
               db.minecraft.UM().q(cCm);
            }

            return this.cCy;
         case TITLE:
            if (var2) {
               db.jl.a(cCn);
            } else {
               db.minecraft.UM().q(cCn);
            }

            return this.cCz;
         case TEXT:
            if (var2) {
               db.jl.a(cCo);
            } else {
               db.minecraft.UM().q(cCo);
            }

            return this.cCA;
         default:
            return null;
      }
   }

   private void b(h.a var1, boolean var2) {
      switch (var1) {
         case HEADER:
            if (var2) {
               db.jl.a(cCm);
            } else {
               db.minecraft.UM().q(cCm);
            }
            break;
         case TITLE:
            if (var2) {
               db.jl.a(cCn);
            } else {
               db.minecraft.UM().q(cCn);
            }
            break;
         case TEXT:
            if (var2) {
               db.jl.a(cCo);
            } else {
               db.minecraft.UM().q(cCo);
            }
      }

      if (db.getInstance().fr().is1_15AndUp()) {
         db.iW.adT();
         db.iW.adZ();
      }
   }

   private void a(float var1, float var2, String var3, float var4, h.a var5, boolean var6, boolean var7, boolean var8) {
      if (var8) {
         this.a(var1 + 0.7F, var2 + 0.7F, var3, var4, var5, var6, 0, false, var7 ? cCt : cCs, false, false, false, false, false, true);
      }

      this.a(var1, var2, var3, var4, var5, var6, 0, false, var7 ? cCt : cCs, false, false, false, false, false, false);
   }

   private void a(float var1, float var2, String var3, float var4, h.a var5, boolean var6, int var7, boolean var8, aCN var9) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, false, false, false, false, false, false);
   }

   protected float a(float var1, float var2, Xl var3, float var4, h.a var5, boolean var6, int var7, boolean var8, boolean var9, aCN var10) {
      if (var10 == null) {
         var10 = new aCN(-1);
      }

      aCN var11 = var10;

      for (Xl.a var13 : var3) {
         Xu var15 = var13.aNY;
         aCN var14;
         if (var15 != null && var15.getColor() != -1) {
            var14 = new aCN(var15.getColor() | 0xFF000000);
         } else {
            var14 = var11;
         }

         float var16;
         if (var15 == null) {
            if (var9) {
               this.a(var1, var2, var13.text, var4, var5, var6, var7, var8, var14, false, false, false, false, false, true);
            }

            var16 = this.a(var1, var2, var13.text, var4, var5, var6, var7, var8, var14, false, false, false, false, false, false);
         } else {
            if (var9) {
               this.a(
                  var1 + 0.7F,
                  var2 + 0.7F,
                  var13.text,
                  var4,
                  var5,
                  var6,
                  var7,
                  var8,
                  var14,
                  var15.isBold(),
                  var15.isItalic(),
                  var15.ajP(),
                  var15.ajQ(),
                  var15.ajR(),
                  true
               );
            }

            var16 = this.a(
               var1, var2, var13.text, var4, var5, var6, var7, var8, var14, var15.isBold(), var15.isItalic(), var15.ajP(), var15.ajQ(), var15.ajR(), false
            );
         }

         var1 = var16;
      }

      return var1;
   }

   protected float a(
      float var1,
      float var2,
      String var3,
      float var4,
      h.a var5,
      boolean var6,
      int var7,
      boolean var8,
      aCN var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15
   ) {
      db.iW.aem();
      Map var16 = this.a(var5, var6);
      if (var16 == null) {
         return var1;
      } else {
         int var17 = 0;
         float var18 = var9.getAlpha();
         db.iW.adT();
         db.iW.adZ();
         if (var9 != cCs && var9 != cCt) {
            U var19 = var9.Ay();
            if (var15) {
               var17 = var19.getAlpha() << 24 | var19.getRed() / 4 << 16 | var19.getGreen() / 4 << 8 | var19.getBlue() / 4;
               db.iW.color(var19.getRed() / 1023.0F, var19.getGreen() / 1023.0F, var19.getBlue() / 1023.0F, var18);
            } else {
               var17 = var19.getAlpha() << 24 | var19.getRed() << 16 | var19.getGreen() << 8 | var19.getBlue();
               db.iW.color(var19.getRed() / 255.0F, var19.getGreen() / 255.0F, var19.getBlue() / 255.0F, var18);
            }
         }

         boolean var38 = false;
         boolean var20 = false;
         if (db.minecraft.UO().acf()) {
            var3 = db.minecraft.UO().dZ(var3);
         }

         float var22 = var1;
         int var23 = 0;

         for (int var24 = var3.length(); var23 < var24; var23++) {
            char var25 = var3.charAt(var23);
            if (var25 == 167 && var23 + 1 < var3.length()) {
               int var41 = "0123456789abcdefklmnor".indexOf(var3.toLowerCase(Locale.ROOT).charAt(var23 + 1));
               if (var41 < 16) {
                  var14 = false;
                  var10 = false;
                  var13 = false;
                  var12 = false;
                  var11 = false;
                  if (var41 >= 0) {
                     var20 = true;
                     var17 = this.cCB[var41];
                     if (var15) {
                        db.iW.color((var17 >> 16) / 1023.0F, (var17 >> 8 & 0xFF) / 1023.0F, (var17 & 0xFF) / 1023.0F, var18);
                     } else {
                        db.iW.color((var17 >> 16) / 255.0F, (var17 >> 8 & 0xFF) / 255.0F, (var17 & 0xFF) / 255.0F, var18);
                     }
                  }
               } else if (var41 == 16) {
                  var14 = true;
               } else if (var41 == 17) {
                  var10 = true;
               } else if (var41 == 18) {
                  var13 = true;
               } else if (var41 == 19) {
                  var12 = true;
               } else if (var41 == 20) {
                  var11 = true;
               } else {
                  var14 = false;
                  var10 = false;
                  var13 = false;
                  var12 = false;
                  var11 = false;
                  var20 = false;
                  U var44 = var9.Ay();
                  if (var15) {
                     db.iW.color(var44.getRed() / 1023.0F, var44.getGreen() / 1023.0F, var44.getBlue() / 1023.0F, var18);
                  } else {
                     db.iW.color(var44.getRed() / 255.0F, var44.getGreen() / 255.0F, var44.getBlue() / 255.0F, var18);
                  }
               }
            } else {
               if (!var20 && var9.bqU() == aCN.a.CHROMA) {
                  W.bindHexColorRGBA(W.getChromaColor(var9.brd(), (int)var22, (int)var2));
               }

               int var26 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                  .indexOf(var25);
               if (var14 && var26 != -1) {
                  int var27 = this.a(var25, var5);

                  char var28;
                  int var29;
                  do {
                     var26 = this.aBD
                        .nextInt(
                           "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                              .length()
                        );
                     var28 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                        .charAt(var26);
                     var29 = this.a(var28, var5);
                  } while (var27 < var29 - 2 || var27 > var29 + 2);

                  var25 = var28;
               }

               if (!var20 && var9.bqU() == aCN.a.CHROMA) {
                  W.aeq();
               }

               Integer var40 = (Integer)var16.get(Integer.valueOf(var25));
               if (var40 == null && var25 != ' ') {
                  if (var8) {
                     int var43 = cb.bCT();
                     float var45 = (var4 - 4.0F) / (var43 * 8.0F);
                     db.iW.aes();
                     db.iW.r(var43, var43, 1.0F);
                     db.iW.r(var45, var45, 1.0F);
                     db.iW.s(var22 / var45 / var43, var2 / var45 / var43, 0.0F);
                     var22 += this.a(var25, false, 0.0F, 1.0F, var17) * var45 * var43;
                     db.iW.aet();
                  } else {
                     var22 += this.a(var25, false, var22, var2 + 2.0F, var17);
                  }

                  var38 = true;
                  if (var15) {
                     db.iW.color((var17 >> 16) / 1023.0F, (var17 >> 8 & 0xFF) / 1023.0F, (var17 & 0xFF) / 1023.0F, var18);
                  } else {
                     db.iW.color((var17 >> 16) / 255.0F, (var17 >> 8 & 0xFF) / 255.0F, (var17 & 0xFF) / 255.0F, var18);
                  }
               } else {
                  double var42 = var40 == null ? 0.0 : var40.intValue();
                  if (var38) {
                     this.b(var5, var6);
                     var38 = false;
                  }

                  int var46 = (var25 - ' ') * 128 % 2048;
                  int var30 = (var25 - ' ' >> 4) * 128;
                  double var31 = var42 * var4 / 128.0;
                  float var33 = 4.8828125E-4F;
                  float var34 = 4.8828125E-4F;
                  int var35 = var11 ? 4 : 0;
                  if (var7 > 0) {
                     var35 = var7;
                  }

                  Wf var36 = db.ja;
                  var36.a(7, Wf.a.POSITION_TEX);
                  var36.A(var22, var2 + var4, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                  var36.A(var22 + var31, var2 + var4, 0.0).b((var46 + var42) * var33, (var30 + 128) * var34).endVertex();
                  var36.A(var22 + var31 + var35, var2, 0.0).b((var46 + var42) * var33, var30 * var34).endVertex();
                  var36.A(var22 + var35, var2, 0.0).b(var46 * var33, var30 * var34).endVertex();
                  var36.RH();
                  if (var10) {
                     var36.a(7, Wf.a.POSITION_TEX);
                     var36.A(var22 + 0.5F, var2 + var4, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                     var36.A(var22 + var31 + 0.5, var2 + var4, 0.0).b((var46 + var42) * var33, (var30 + 128) * var34).endVertex();
                     var36.A(var22 + var31 + 0.5 + var35, var2, 0.0).b((var46 + var42) * var33, var30 * var34).endVertex();
                     var36.A(var22 + var35 + 0.5F, var2, 0.0).b(var46 * var33, var30 * var34).endVertex();
                     var36.RH();
                  }

                  if (var13) {
                     db.iW.aen();
                     var36.a(7, Wf.a.POSITION_TEX);
                     var36.A(var22, var2 + var4 / 2.0F + 1.0F, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                     var36.A(var22 + var31, var2 + var4 / 2.0F + 1.0F, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                     var36.A(var22 + var31, var2 + var4 / 2.0F, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                     var36.A(var22, var2 + var4 / 2.0F, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                     var36.RH();
                     db.iW.aem();
                  }

                  if (var12) {
                     db.iW.aen();
                     var36.a(7, Wf.a.POSITION_TEX);
                     byte var37 = -1;
                     var36.A(var22 + var37, var2 + var4 - 1.0, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                     var36.A(var22 + var31, var2 + var4 - 1.0, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                     var36.A(var22 + var31, var2 + var4 - 2.0F, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                     var36.A(var22 + var37, var2 + var4 - 2.0F, 0.0).b(var46 * var33, (var30 + 128) * var34).endVertex();
                     var36.RH();
                     db.iW.aem();
                  }

                  var22 = (float)(var22 + var31);
               }
            }
         }

         db.iW.aea();
         return var22;
      }
   }

   public void a(float var1, float var2, String var3, float var4, h.a var5) {
      if (var4 != 0.0F) {
         this.a(var1, var2, var3, var4, var5, true, false, false);
      }
   }

   public void a(float var1, float var2, Xl var3, float var4, h.a var5, boolean var6, aCN var7) {
      if (var4 != 0.0F) {
         this.a(var1, var2, var3, var4, var5, true, 0, false, var6, var7);
      }
   }

   public void a(float var1, float var2, String var3, float var4, h.a var5, boolean var6, boolean var7) {
      if (var4 != 0.0F) {
         this.a(var1, var2, var3, var4, var5, var6, false, var7);
      }
   }

   public void b(float var1, float var2, String var3, float var4, h.a var5, boolean var6, boolean var7, boolean var8) {
      if (var4 != 0.0F) {
         if (var8) {
            this.a(var1 + 0.7F, var2 + 0.7F, var3, var4, var5, var6, 0, var7, cCs, false, false, false, false, false, true);
         }

         this.a(var1, var2, var3, var4, var5, var6, 0, var7, cCs, false, false, false, false, false, false);
      }
   }

   public void a(float var1, float var2, String var3, float var4, h.a var5, aCN var6) {
      this.a(var1, var2, var3, var4, var5, var6, true);
   }

   public void a(float var1, float var2, String var3, float var4, h.a var5, aCN var6, boolean var7) {
      this.a(var1, var2, var3, var4, var5, var6, var7, false);
   }

   public void a(float var1, float var2, String var3, float var4, h.a var5, aCN var6, boolean var7, boolean var8) {
      if (var4 != 0.0F) {
         this.a(var1, var2, var3, var4, var5, var7, 0, var8, var6);
      }
   }

   public void b(float var1, float var2, String var3, float var4, h.a var5, aCN var6) {
      this.b(var1, var2, var3, var4, var5, var6, true, false);
   }

   public void b(float var1, float var2, String var3, float var4, h.a var5, aCN var6, boolean var7, boolean var8) {
      if (var4 != 0.0F) {
         db.iW.color(0.0F, 0.0F, 0.0F, var6.getAlpha());
         this.a(var1 + 1.0F, var2 + 1.0F, var3, var4, var5, var7, 0, var8, cCs);
         this.a(var1, var2, var3, var4, var5, var7, 0, var8, var6);
      }
   }

   public void a(float var1, float var2, String var3, float var4, h.a var5, boolean var6) {
      this.b(var1, var2, var3, var4, var5, var6, false);
   }

   public void b(float var1, float var2, String var3, float var4, h.a var5, boolean var6, boolean var7) {
      if (var4 != 0.0F) {
         this.a(var1, var2, var3, var4, var5, var6, 4, false, var7 ? cCt : cCs);
      }
   }

   public int a(String var1, h.a var2) {
      Map var3 = this.a(var2);
      if (var3 != null) {
         int var4 = 0;
         int var5 = 0;

         for (int var6 = var1.length(); var5 < var6; var5++) {
            char var7 = var1.charAt(var5);
            Integer var8 = (Integer)var3.get(Integer.valueOf(var7));
            if (var8 != null) {
               var4 += var8;
            } else {
               int var9 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                  .indexOf(var7);
               if (var9 == -1) {
                  var4 += this.a(var7, 12.0F);
               }
            }
         }

         return var4;
      } else {
         return 0;
      }
   }

   public int a(char var1, h.a var2) {
      Map var3 = this.a(var2);
      Integer var4;
      if (var3 != null && (var4 = (Integer)var3.get(Integer.valueOf(var1))) != null) {
         return var4;
      } else {
         int var5 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         return var5 == -1 ? this.a(var1, 12.0F) : 0;
      }
   }

   public int a(String var1, float var2, h.a var3) {
      return (int)this.a(var1, var2, var3, false);
   }

   public double a(String var1, float var2, h.a var3, boolean var4) {
      if (var1 != null && var2 != 0.0F) {
         Map var5 = this.a(var3);
         double var6 = 0.0;
         int var8 = 0;

         for (int var9 = var1.length(); var8 < var9; var8++) {
            char var10 = var1.charAt(var8);
            if (var10 == 167 && var8 + 1 < var1.length()) {
               var8++;
            } else {
               Integer var11;
               if (var5 != null && (var11 = (Integer)var5.get(Integer.valueOf(var10))) != null) {
                  double var14 = var11.intValue() * var2 / 128.0;
                  var6 += var14;
               } else {
                  int var12 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                     .indexOf(var10);
                  if (var12 == -1) {
                     if (db.getInstance().fr().is1_14AndUp()) {
                        var6 += this.a(var10, var2) * 3.52F * var2 / 30.0F;
                     } else {
                        var6 += this.a(var10, var2) * 0.975 + 1.1F;
                     }
                  }
               }
            }
         }

         return var6;
      } else {
         return 0.0;
      }
   }

   public double a(char var1, float var2, h.a var3) {
      Map var4 = this.a(var3);
      Integer var5;
      if (var4 != null && (var5 = (Integer)var4.get(Integer.valueOf(var1))) != null) {
         return var5.intValue() * var2 / 128.0;
      } else {
         int var6 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         if (var6 == -1) {
            return db.getInstance().fr().is1_14AndUp() ? this.a(var1, var2) * 3.52F * var2 / 30.0F : this.a(var1, var2) * 0.975 + 1.1F;
         } else {
            return 0.0;
         }
      }
   }

   private Map<Integer, Integer> a(h.a var1) {
      switch (var1) {
         case HEADER:
            return this.cCy;
         case TITLE:
            return this.cCz;
         case TEXT:
            return this.cCA;
         default:
            return null;
      }
   }

   public int a(int var1, String var2, h.a var3) {
      return this.a(var1, var2, var3, 6, 20);
   }

   public int a(int var1, String var2, h.a var3, int var4, int var5) {
      for (int var6 = var5; var6 >= var4; var6--) {
         int var7 = this.a(var2, var6, var3);
         if (var7 <= var1) {
            return XG.O(var6, 1, 128);
         }
      }

      return var4;
   }

   public Pair<String, Integer> a(int var1, String var2, int var3, h.a var4) {
      for (int var5 = var2.length(); var5 >= 0; var5--) {
         String var6 = var2.substring(0, var5);
         int var7 = this.a(var6, var3, var4);
         if (var7 <= var1) {
            return new Pair<>(var6, var7);
         }
      }

      return new Pair<>("", 0);
   }

   protected abstract int a(char var1, float var2);

   protected abstract float a(char var1, boolean var2, float var3, float var4, int var5);

   @aBP
   public float renderUnicodeCharDefaultFontRenderer(char var1, boolean var2) {
      return -1.0F;
   }

   @aBP
   public int getCharWidthDefaultFontRendererInt(char var1) {
      return -1;
   }

   @aBP
   public float getCharWidthDefaultFontRendererFloat(char var1) {
      return -1.0F;
   }

   public static int k(char var0) {
      if (db.getInstance().fr().is1_14AndUp()) {
         return db.minecraft.UO().h(var0);
      } else {
         return var0 > 126 && var0 != 32 ? db.minecraft.UO().h(var0) : (int)cCw[var0];
      }
   }

   public static boolean ic(int var0) {
      return cCu.contains(var0);
   }

   public static void KN() {
      cCu.clear();
      Predicate var0 = var0x -> var0x != null && var0x.toLowerCase(Locale.ROOT).endsWith(".json");

      for (WJ var2 : db.minecraft.UN().a("font", var0)) {
         WI var3 = db.minecraft.UN().o(var2);
         if (var3 != null && !"Default".equals(var3.air()) && !"vanilla".equals(var3.air())) {
            try (InputStreamReader var4 = new InputStreamReader(var3.getInputStream(), StandardCharsets.UTF_8)) {
               JsonElement var6 = (JsonElement)db.iR.fromJson(var4, JsonElement.class);
               if (var6.isJsonObject()) {
                  JsonObject var7 = var6.getAsJsonObject();
                  if (var7.has("providers")) {
                     for (JsonElement var10 : var7.get("providers").getAsJsonArray()) {
                        JsonObject var11 = var10.getAsJsonObject();
                        if (var11.has("chars")) {
                           for (JsonElement var13 : var11.get("chars").getAsJsonArray()) {
                              String var14 = var13.getAsString();
                              int var15 = 0;

                              for (int var16 = var14.codePointCount(0, var14.length()); var15 < var16; var15++) {
                                 int var17 = var14.codePointAt(var15);
                                 cCu.add(var17);
                              }
                           }
                        }
                     }
                  }
               }
            } catch (Exception var30) {
               var30.printStackTrace();
            }
         }
      }
   }

   public abstract float x(int var1);

   static {
      cCt.d(aCN.a.CHROMA);
   }

   public static enum a {
      HEADER,
      TITLE,
      TEXT;
   }
}
