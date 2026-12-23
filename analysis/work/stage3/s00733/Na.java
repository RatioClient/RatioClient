package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Na {
   private final KN customFontManager;
   private Xl qE = net.badlion.clientcommon.util.ab.bBa();
   private float azy;
   private float azz;
   private float[] azF;
   private float azG;
   private float azH;
   private float azI;
   private float azJ;
   private float azK;
   private int azL = 0;
   private int azM;
   private int aAg;
   private boolean azN;
   private float[] azO;
   private int azP;
   private int azQ;
   private final List<Na.a> azR;

   public Na(KN var1, MP var2, float var3, Xl var4, float var5, float var6, aCN var7, boolean var8) {
      this.customFontManager = var1;
      this.azR = new ArrayList<>();
      this.azN = false;
      this.a(var2, var3, var4, var5, var6, var7, true, var8);
   }

   private boolean PD() {
      net.badlion.clientcommon.util.aF.a var1 = net.badlion.clientcommon.util.aF.cFW.bzy();
      if (var1 == null) {
         return false;
      } else {
         float var2 = var1.bBy().m00();
         float var3 = var1.bBy().m11();
         float var4 = var1.bBy().m30();
         float var5 = var1.bBy().m31();
         float var6 = var1.bBy().m32();
         boolean var7 = false;
         if (this.azG != var2) {
            this.azG = var2;
            var7 = true;
         }

         if (this.azH != var3) {
            this.azH = var3;
            var7 = true;
         }

         if (this.azI != var4) {
            this.azI = var4;
            var7 = true;
         }

         if (this.azJ != var5) {
            this.azJ = var5;
            var7 = true;
         }

         if (this.azK != var6) {
            this.azK = var6;
            var7 = true;
         }

         return var7;
      }
   }

   public boolean a(MP var1, float var2, Xl var3, float var4, float var5, aCN var6, boolean var7, boolean var8) {
      boolean var9 = this.PD();
      var4 = Math.round(var4);
      var5 = Math.round(var5);
      int var10 = net.badlion.clientcommon.util.W.c(var6.Ay());
      if (!var6.bqV() && this.azy == var4 && this.azz == var5 && !var9 && !var7 && this.aAg == var10 && this.qE.equals(var3)) {
         return false;
      } else {
         this.aAg = var10;
         this.qE = var3;
         this.azL = 0;
         this.azM = 0;

         for (Xl.a var12 : var3) {
            int var13 = var12.text.codePointCount(0, var12.text.length());
            int var14 = 0;

            while (var14 < var13) {
               int var15 = var12.text.codePointAt(var14);
               if (var15 == 167 && var14 < var13 - 1) {
                  int var16 = var12.text.codePointAt(var14 + 1);
                  var14 += Character.charCount(var16);
               } else if (var15 != 32) {
                  this.azL++;
               }

               var14 += Character.charCount(var15);
            }
         }

         int var54 = this.azL * 36;
         this.azF = new float[var54];
         this.azR.clear();
         this.azy = var4;
         this.azz = var5;
         boolean var56 = false;
         byte var57 = 0;
         int var58 = var10;
         boolean var59 = false;
         boolean var60 = false;
         MW var17 = MW.azS;
         MW var18 = MW.azS;
         ArrayList var19 = new ArrayList();
         int var20 = 0;
         int var21 = 0;
         float var22 = Math.max(XG.cx(this.azH * 2.0F) / 2.0F, 1.0F);
         float var23 = var22 * MN.ayR;
         float var24 = var1.a(var23, MO.ASCENT);
         MP.a var25 = var1.bJ(var23);
         var2 /= var22;
         float var26 = var2;
         int var27 = 0;
         int var28 = var3.ajp().length();

         for (Xl.a var30 : var3) {
            int var31 = var30.text.codePointCount(0, var30.text.length());
            String var32 = var30.text.toLowerCase(Locale.ROOT);
            int var33 = 0;

            while (var33 < var31) {
               int var34 = var30.text.codePointAt(var33);
               if (var6.bqU() != aCN.a.GRADIENT && var34 == 167 && var33 < var31 - 1) {
                  int var66 = var32.codePointAt(var33 + 1);
                  int var67 = "0123456789abcdefklmnor".indexOf(var66);
                  if (var67 != -1) {
                     if (var67 < 16) {
                        if (var17 != MW.azS) {
                           var17.setColor(var58);
                           var19.add(var17);
                           var17 = MW.azS;
                        }

                        if (var18 != MW.azS) {
                           var18.setColor(var58);
                           var19.add(var18);
                           var18 = MW.azS;
                        }

                        var58 = this.customFontManager.Lv()[var67];
                        var59 = false;
                        var60 = false;
                        var56 = false;
                        var57 = 0;
                     } else if (var67 == 16) {
                        var56 = true;
                     } else if (var67 == 17) {
                        var57 |= 1;
                     } else if (var67 == 18) {
                        var60 = true;
                     } else if (var67 == 19) {
                        var59 = true;
                     } else if (var67 == 20) {
                        var57 |= 2;
                     } else {
                        if (var17 != MW.azS) {
                           var17.setColor(var58);
                           var19.add(var17);
                           var17 = MW.azS;
                        }

                        if (var18 != MW.azS) {
                           var18.setColor(var58);
                           var19.add(var18);
                           var18 = MW.azS;
                        }

                        var59 = false;
                        var60 = false;
                        var56 = false;
                        var57 = 0;
                        var58 = var10;
                     }
                  }

                  var33 += Character.charCount(var66) + Character.charCount(var34);
               } else {
                  ML var35 = var1.d(var34, var57, var23);
                  float var36 = var35.Ps().getAdvance();
                  if (var56) {
                     var35 = var1.e(var34, var57, var23);
                     this.azN = true;
                  }

                  if (var34 != 32) {
                     var1.a(var35);
                     int var37 = var58;
                     if (var6.bqU() == aCN.a.GRADIENT) {
                        var37 = var6.Y(var27++, var28 - 1);
                     }

                     if (!var35.isEmpty()) {
                        int var38 = var20 * 36;
                        int var39 = var35.Ps().PU();
                        int var40 = var35.Ps().PV();
                        float var41 = (var21 + var35.Ps().PW()) * var26 - 1.0F;
                        float var42 = (-var35.Ps().PX() + var24) * var26 - 2.0F;
                        int var43 = var1.Px().getSize();
                        float var44 = var35.Pt() / var43;
                        float var45 = (var35.Pt() + var39) / var43;
                        float var46 = var35.Pu() / var43;
                        float var47 = (var35.Pu() + var40) / var43;
                        float var48 = (var37 >> 16 & 0xFF) / 255.0F;
                        float var49 = (var37 >> 8 & 0xFF) / 255.0F;
                        float var50 = (var37 & 0xFF) / 255.0F;
                        this.azF[var38++] = this.azI + (this.azy + var41) * this.azG;
                        this.azF[var38++] = this.azJ + (this.azz + var42) * this.azH;
                        this.azF[var38++] = this.azK;
                        this.azF[var38++] = var44;
                        this.azF[var38++] = var46;
                        this.azF[var38++] = var48;
                        this.azF[var38++] = var49;
                        this.azF[var38++] = var50;
                        this.azF[var38++] = 1.0F;
                        this.azF[var38++] = this.azI + (this.azy + var41) * this.azG;
                        this.azF[var38++] = this.azJ + (this.azz + var42 + var40 * var26) * this.azH;
                        this.azF[var38++] = this.azK;
                        this.azF[var38++] = var44;
                        this.azF[var38++] = var47;
                        this.azF[var38++] = var48;
                        this.azF[var38++] = var49;
                        this.azF[var38++] = var50;
                        this.azF[var38++] = 1.0F;
                        this.azF[var38++] = this.azI + (this.azy + var41 + var39 * var26) * this.azG;
                        this.azF[var38++] = this.azJ + (this.azz + var42 + var40 * var26) * this.azH;
                        this.azF[var38++] = this.azK;
                        this.azF[var38++] = var45;
                        this.azF[var38++] = var47;
                        this.azF[var38++] = var48;
                        this.azF[var38++] = var49;
                        this.azF[var38++] = var50;
                        this.azF[var38++] = 1.0F;
                        this.azF[var38++] = this.azI + (this.azy + var41 + var39 * var26) * this.azG;
                        this.azF[var38++] = this.azJ + (this.azz + var42) * this.azH;
                        this.azF[var38++] = this.azK;
                        this.azF[var38++] = var45;
                        this.azF[var38++] = var46;
                        this.azF[var38++] = var48;
                        this.azF[var38++] = var49;
                        this.azF[var38++] = var50;
                        this.azF[var38] = 1.0F;
                        var20++;
                     } else {
                        this.azM++;
                        char[] var105 = new char[4];
                        int var110 = 0;
                        if (var56) {
                           var105[0] = 167;
                           var105[1] = 'k';
                           var110 += 2;
                        }

                        var110 += Character.toChars(var34, var105, var110);
                        String var114 = new String(var105, 0, var110);
                        this.azR.add(new Na.a(var114, var4 + var21 * var26, var5, var37, null));
                        var36 = db.minecraft.UO().cq(var114) / var26;
                     }
                  }

                  if (var59) {
                     if (var17 != MW.azS) {
                        var17.bK(var36 * var26);
                     } else {
                        float var68 = var25.PC();
                        float var106 = var25.getUnderlineThickness();
                        if (var106 > 0.0F) {
                           var106 = Math.max(1.0F, var106);
                           float var112 = this.azz + (var24 - var68 - var106 * 0.5F) * var26 - 2.0F;
                           float var115 = var112 + var106 * var26;
                           float var117 = this.azy + var21 * var26 - 1.0F;
                           float var119 = var117 + var36 * var26;
                           var17 = new MW(var112, var115, var117, var119);
                        }
                     }
                  }

                  if (var60) {
                     if (var18 != MW.azS) {
                        var18.bK(var36 * var26);
                     } else {
                        float var69 = var25.PA() * 0.5F;
                        float var108 = var25.getUnderlineThickness();
                        if (var108 > 0.0F) {
                           var108 = Math.max(1.0F, var108);
                           float var113 = this.azz + (var24 - var69 - var108 * 0.5F) * var26 - 2.0F;
                           float var116 = var113 + var108 * var26;
                           float var118 = this.azy + var21 * var26 - 1.0F;
                           float var120 = var118 + var36 * var26;
                           var18 = new MW(var113, var116, var118, var120);
                        }
                     }
                  }

                  var21 = (int)(var21 + var36);
                  var33 += Character.charCount(var34);
               }
            }

            if (var17 != MW.azS) {
               var17.setColor(var58);
               var19.add(var17);
            }

            if (var18 != MW.azS) {
               var18.setColor(var58);
               var19.add(var18);
            }
         }

         this.azP = var19.size();
         var54 = this.azP * 36;
         this.azO = new float[var54];
         this.azQ = 0;
         int var61 = 0;
         if (!var19.isEmpty()) {
            ML var62 = var1.Py();
            int var63 = var1.Px().getSize();

            for (MW var65 : var19) {
               if (var65.a(this.customFontManager, var62, null, this.azO, var61, this.azI, this.azJ, this.azK, this.azG, this.azH, var63)) {
                  var61++;
               } else {
                  this.azQ++;
               }
            }
         }

         return true;
      }
   }

   public boolean PI() {
      return this.azN;
   }

   public int PE() {
      return this.azL - this.azM;
   }

   public float[] PF() {
      return this.azF;
   }

   public int PG() {
      return this.azP - this.azQ;
   }

   public float[] PH() {
      return this.azO;
   }

   public void aq(int var1, int var2) {
      if (this.azF != null) {
         int var3 = 0;

         for (int var4 = this.azF.length; var3 < var4; var3++) {
            if (var3 % 9 == 3 || var3 % 9 == 4) {
               this.azF[var3] = this.azF[var3] * var1 / var2;
            }
         }
      }

      if (this.azO != null) {
         int var5 = 0;

         for (int var6 = this.azO.length; var5 < var6; var5++) {
            if (var5 % 9 == 3 || var5 % 9 == 4) {
               this.azO[var5] = this.azO[var5] * var1 / var2;
            }
         }
      }
   }

   public void PJ() {
      if (!this.azR.isEmpty()) {
         db.iW.aes();
         db.iW.s(this.azI, this.azJ, this.azK);
         db.iW.r(this.azG, this.azH, 1.0F);

         for (Na.a var2 : this.azR) {
            var2.render();
         }

         db.iW.aet();
      }
   }

   private static class a {
      private final String string;
      private final float x;
      private final float y;
      private final int color;

      private a(String var1, float var2, float var3, int var4) {
         this.string = var1;
         this.x = var2;
         this.y = var3;
         this.color = var4;
      }

      private void render() {
         db.iW.aes();
         db.iW.s(this.x, this.y, 0.0F);
         db.minecraft.UO().c(this.string, 0.0F, 0.0F, this.color, false);
         db.iW.aet();
      }
   }
}
