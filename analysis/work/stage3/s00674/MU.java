package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.badlion.clientcommon.util.Pair;

public class MU {
   private final KN customFontManager;
   private MT azx;
   private float azy;
   private float azz;
   private float azA;
   private Xl qE;
   private MO azB;
   private MO azC;
   private int color;
   private boolean azD;
   private boolean azE;
   private float[] azF;
   private float azG;
   private float azH;
   private float azI;
   private float azJ;
   private float azK;
   private int azL;
   private int azM;
   private boolean azN;
   private float width;
   private float[] azO;
   private int azP;
   private int azQ;
   private net.badlion.clientcommon.util.cc.a amy;
   private final List<MU.a> azR;

   public MU(KN var1) {
      this.customFontManager = var1;
      this.azR = new ArrayList<>();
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

         net.badlion.clientcommon.util.cc.a var8 = net.badlion.clientcommon.util.cc.bCZ();
         if (!Objects.equals(this.amy, var8)) {
            this.amy = var8;
            var7 = true;
         }

         return var7;
      }
   }

   public boolean a(
      MP var1, MT var2, float var3, float var4, float var5, Xl var6, MO var7, MO var8, int var9, int var10, int var11, int var12, boolean var13, boolean var14
   ) {
      boolean var15 = this.PD();
      int var16 = net.badlion.clientcommon.util.W.S(var12, var9, var10, var11);
      var4 += (var1.a(var5, var8) + var1.a(var5, var7)) * 0.5F;
      var3 = Math.round(var3);
      var4 = Math.round(var4);
      if (!this.azE
         && var2 == this.azx
         && var3 == this.azy
         && var4 == this.azz
         && !var15
         && !var14
         && var5 == this.azA
         && var7 == this.azB
         && var8 == this.azC
         && var16 == this.color
         && this.azD == var13
         && var6.equals(this.qE)) {
         return false;
      } else {
         this.azx = var2;
         this.azy = var3;
         this.azz = var4;
         this.azA = var5;
         this.qE = var6;
         this.azB = var7;
         this.azC = var8;
         this.color = var16;
         this.azD = var13;
         this.azE = false;
         this.azL = 0;
         this.azM = 0;
         int var17 = 0;

         for (Xl.a var19 : this.qE) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K var20 = ais.bhm;
            Map var21 = null;
            boolean var22 = false;
            if (var20.boY) {
               var21 = var20.n(var19.text, true);
            }

            int var23 = var19.text.codePointCount(0, var19.text.length());
            int var24 = 0;

            while (var24 < var23) {
               int var25 = var19.text.codePointAt(var24);
               if (var25 == 167 && var24 < var23 - 1) {
                  int var26 = var19.text.codePointAt(var24 + 1);
                  var24 += Character.charCount(var26);
               } else if (var25 != 32) {
                  this.azL++;
               }

               var24 += Character.charCount(var25);
            }

            if (var13) {
               this.azL *= 2;
            }

            var24 = this.azL * 36;
            if (this.customFontManager.Lx()) {
               var24 = var24 / 4 * 6;
            }

            this.azF = new float[var24];
            this.azR.clear();
            boolean var74 = false;
            byte var75 = 0;
            int var27 = var9;
            int var28 = var10;
            int var29 = var11;
            String var30 = var19.text.toLowerCase(Locale.ROOT);
            boolean var31 = false;
            boolean var32 = false;
            MW var33 = MW.azS;
            MW var34 = MW.azS;
            ArrayList var35 = new ArrayList();
            MP.a var36 = var1.bJ(var5);
            int var37 = 0;
            int var38 = 0;

            while (var38 < var23) {
               if (var20.boY && var38 == var20.bpb) {
                  var22 = false;
                  if (var20.boZ != null) {
                     var27 = var20.boZ.getRed();
                     var28 = var20.boZ.getGreen();
                     var29 = var20.boZ.getBlue();
                  } else {
                     var29 = 255;
                     var28 = 255;
                     var27 = 255;
                  }
               }

               int var39 = var19.text.codePointAt(var38);
               if (var39 == 167 && var38 < var23 - 1) {
                  int var80 = var30.codePointAt(var38 + 1);
                  int var83 = "0123456789abcdefklmnor".indexOf(var80);
                  if (var83 != -1) {
                     if (var83 < 16) {
                        if (var33 != MW.azS) {
                           var33.m(var12, var27, var28, var29);
                           var35.add(var33);
                           var33 = MW.azS;
                        }

                        if (var34 != MW.azS) {
                           var34.m(var12, var27, var28, var29);
                           var35.add(var34);
                           var34 = MW.azS;
                        }

                        int var192 = this.customFontManager.Lv()[var83];
                        var27 = var192 >> 16;
                        var28 = var192 >> 8 & 0xFF;
                        var29 = var192 & 0xFF;
                        var20.boZ = new net.badlion.clientcommon.util.U(var192);
                        var31 = false;
                        var32 = false;
                        var74 = false;
                        var75 = 0;
                     } else if (var83 == 16) {
                        var74 = true;
                     } else if (var83 == 17) {
                        var75 |= 1;
                     } else if (var83 == 18) {
                        var32 = true;
                     } else if (var83 == 19) {
                        var31 = true;
                     } else if (var83 == 20) {
                        var75 |= 2;
                     } else {
                        if (var33 != MW.azS) {
                           var33.m(var12, var27, var28, var29);
                           var35.add(var33);
                           var33 = MW.azS;
                        }

                        if (var34 != MW.azS) {
                           var34.m(var12, var27, var28, var29);
                           var35.add(var34);
                           var34 = MW.azS;
                        }

                        var31 = false;
                        var32 = false;
                        var74 = false;
                        var75 = 0;
                        var27 = var9;
                        var28 = var10;
                        var29 = var11;
                     }
                  }

                  var38 += Character.charCount(var80) + Character.charCount(var39);
               } else {
                  if (var21 != null) {
                     Pair var40 = (Pair)var21.get(var38);
                     if (var40 != null) {
                        aCN var41 = (aCN)var40.getA();
                        var20.bpa = var41;
                        var20.bpb = (Integer)var40.getB();
                        this.azE = this.azE | (var41.bqU() == aCN.a.CHROMA || var41.bqU() == aCN.a.RAINBOW);
                        if (var41.bqU() == aCN.a.CHROMA) {
                           var22 = true;
                        } else {
                           net.badlion.clientcommon.util.U var42 = var41.Ay();
                           var27 = var42.getRed();
                           var28 = var42.getGreen();
                           var29 = var42.getBlue();
                        }
                     }
                  }

                  if (var22) {
                     net.badlion.clientcommon.util.U var78 = new net.badlion.clientcommon.util.U(
                        net.badlion.clientcommon.util.W.getChromaColor((int)var3, (int)var4)
                     );
                     var27 = var78.getRed();
                     var28 = var78.getGreen();
                     var29 = var78.getBlue();
                  }

                  ML var79 = var1.d(var39, var75, var5);
                  float var82 = var79.Ps().getAdvance();
                  if (var74) {
                     var79 = var1.e(var39, var75, var5);
                     this.azN = true;
                  }

                  if (var39 != 32) {
                     var1.a(var79);
                     if (!var79.isEmpty()) {
                        int var85 = var37 * 36;
                        if (this.customFontManager.Lx()) {
                           var85 = var85 / 4 * 6;
                        }

                        if (var13) {
                           var85 *= 2;
                        }

                        int var43 = var79.Ps().PU();
                        int var44 = var79.Ps().PV();
                        int var45 = var17 + var79.Ps().PW();
                        int var46 = -var79.Ps().PX();
                        int var47 = var1.Px().getSize();
                        float var48 = var79.Pt();
                        float var49 = var79.Pt() + var43;
                        float var50 = var79.Pu();
                        float var51 = var79.Pu() + var44;
                        float var52 = this.azI + (this.azy + var45) * this.azG;
                        float var53 = this.azI + (this.azy + var45 + var43) * this.azG;
                        float var54 = this.azJ + (this.azz + var46) * this.azH;
                        float var55 = this.azJ + (this.azz + var46 + var44) * this.azH;
                        int var56 = XG.cx(var52);
                        int var57 = XG.cy(var53);
                        int var58 = XG.cx(var54);
                        int var59 = XG.cy(var55);
                        net.badlion.clientcommon.util.cc.a var60 = this.amy == null ? null : this.amy.W(var56, var58, var57 - var56, var59 - var58);
                        if (var60 != net.badlion.clientcommon.util.cc.cJe) {
                           if (var60 != null) {
                              boolean var61 = var60.getX() != var56;
                              boolean var62 = var60.getWidth() != var57 - var56;
                              boolean var63 = var60.getY() != var58;
                              boolean var64 = var60.getHeight() != var59 - var58;
                              if (var61 || var63 || var62 || var64) {
                                 float var65 = var61 ? (var49 - var48) * (var60.getX() - var52) / (var53 - var52) + var48 : var48;
                                 float var66 = var62 ? (var49 - var48) * (var60.getX() + var60.getWidth() - var52) / (var53 - var52) + var48 : var49;
                                 float var67 = var63 ? (var51 - var50) * (var60.getY() - var54) / (var55 - var54) + var50 : var50;
                                 float var68 = var64 ? (var51 - var50) * (var60.getY() + var60.getHeight() - var54) / (var55 - var54) + var50 : var51;
                                 var48 = var65;
                                 var49 = var66;
                                 var50 = var67;
                                 var51 = var68;
                                 var52 = var60.getX();
                                 var54 = var60.getY();
                                 var53 = var52 + var60.getWidth();
                                 var55 = var54 + var60.getHeight();
                              }
                           }

                           var48 /= var47;
                           var49 /= var47;
                           var50 /= var47;
                           var51 /= var47;
                           float var214 = var27 / 255.0F;
                           float var215 = var28 / 255.0F;
                           float var216 = var29 / 255.0F;
                           float var217 = var12 / 255.0F;
                           if (var13) {
                              this.azF[var85++] = var52 + 1.0F;
                              this.azF[var85++] = var54 + 1.0F;
                              this.azF[var85++] = this.azK;
                              this.azF[var85++] = var48;
                              this.azF[var85++] = var50;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = var217;
                              this.azF[var85++] = var52 + 1.0F;
                              this.azF[var85++] = var55 + 1.0F;
                              this.azF[var85++] = this.azK;
                              this.azF[var85++] = var48;
                              this.azF[var85++] = var51;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = var217;
                              this.azF[var85++] = var53 + 1.0F;
                              this.azF[var85++] = var55 + 1.0F;
                              this.azF[var85++] = this.azK;
                              this.azF[var85++] = var49;
                              this.azF[var85++] = var51;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = var217;
                              if (this.customFontManager.Lx()) {
                                 this.azF[var85++] = var53 + 1.0F;
                                 this.azF[var85++] = var55 + 1.0F;
                                 this.azF[var85++] = this.azK;
                                 this.azF[var85++] = var49;
                                 this.azF[var85++] = var51;
                                 this.azF[var85++] = 0.0F;
                                 this.azF[var85++] = 0.0F;
                                 this.azF[var85++] = 0.0F;
                                 this.azF[var85++] = var217;
                              }

                              this.azF[var85++] = var53 + 1.0F;
                              this.azF[var85++] = var54 + 1.0F;
                              this.azF[var85++] = this.azK;
                              this.azF[var85++] = var49;
                              this.azF[var85++] = var50;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = 0.0F;
                              this.azF[var85++] = var217;
                              if (this.customFontManager.Lx()) {
                                 this.azF[var85++] = var52 + 1.0F;
                                 this.azF[var85++] = var54 + 1.0F;
                                 this.azF[var85++] = this.azK;
                                 this.azF[var85++] = var48;
                                 this.azF[var85++] = var50;
                                 this.azF[var85++] = 0.0F;
                                 this.azF[var85++] = 0.0F;
                                 this.azF[var85++] = 0.0F;
                                 this.azF[var85++] = var217;
                              }
                           }

                           this.azF[var85++] = var52;
                           this.azF[var85++] = var54;
                           this.azF[var85++] = this.azK;
                           this.azF[var85++] = var48;
                           this.azF[var85++] = var50;
                           this.azF[var85++] = var214;
                           this.azF[var85++] = var215;
                           this.azF[var85++] = var216;
                           this.azF[var85++] = var217;
                           this.azF[var85++] = var52;
                           this.azF[var85++] = var55;
                           this.azF[var85++] = this.azK;
                           this.azF[var85++] = var48;
                           this.azF[var85++] = var51;
                           this.azF[var85++] = var214;
                           this.azF[var85++] = var215;
                           this.azF[var85++] = var216;
                           this.azF[var85++] = var217;
                           this.azF[var85++] = var53;
                           this.azF[var85++] = var55;
                           this.azF[var85++] = this.azK;
                           this.azF[var85++] = var49;
                           this.azF[var85++] = var51;
                           this.azF[var85++] = var214;
                           this.azF[var85++] = var215;
                           this.azF[var85++] = var216;
                           this.azF[var85++] = var217;
                           if (this.customFontManager.Lx()) {
                              this.azF[var85++] = var53;
                              this.azF[var85++] = var55;
                              this.azF[var85++] = this.azK;
                              this.azF[var85++] = var49;
                              this.azF[var85++] = var51;
                              this.azF[var85++] = var214;
                              this.azF[var85++] = var215;
                              this.azF[var85++] = var216;
                              this.azF[var85++] = var217;
                           }

                           this.azF[var85++] = var53;
                           this.azF[var85++] = var54;
                           this.azF[var85++] = this.azK;
                           this.azF[var85++] = var49;
                           this.azF[var85++] = var50;
                           this.azF[var85++] = var214;
                           this.azF[var85++] = var215;
                           this.azF[var85++] = var216;
                           this.azF[var85++] = var217;
                           if (this.customFontManager.Lx()) {
                              this.azF[var85++] = var52;
                              this.azF[var85++] = var54;
                              this.azF[var85++] = this.azK;
                              this.azF[var85++] = var48;
                              this.azF[var85++] = var50;
                              this.azF[var85++] = var214;
                              this.azF[var85++] = var215;
                              this.azF[var85++] = var216;
                              this.azF[var85] = var217;
                           }

                           var37++;
                        } else {
                           this.azM++;
                           if (var13) {
                              this.azM++;
                           }
                        }
                     } else {
                        float var189 = var36.PA() / 7.0F;
                        this.azM++;
                        if (var13) {
                           this.azM++;
                        }

                        char[] var194 = new char[4];
                        int var199 = 0;
                        if (var74) {
                           var194[0] = 167;
                           var194[1] = 'k';
                           var199 += 2;
                        }

                        var199 += Character.toChars(var39, var194, var199);
                        String var203 = new String(var194, 0, var199);
                        if (var13) {
                           this.azR
                              .add(
                                 new MU.a(
                                    var203,
                                    var189,
                                    this.azy + var17 + 1.0F,
                                    this.azz - var36.PA() + 1.0F,
                                    net.badlion.clientcommon.util.W.S(var12, 0, 0, 0),
                                    null
                                 )
                              );
                        }

                        this.azR
                           .add(
                              new MU.a(
                                 var203, var189, this.azy + var17, this.azz - var36.PA(), net.badlion.clientcommon.util.W.S(var12, var27, var28, var29), null
                              )
                           );
                        var82 = db.minecraft.UO().cq(var203) * var189;
                     }
                  }

                  if (var31) {
                     if (var33 != MW.azS) {
                        var33.bK(var82);
                     } else {
                        float var190 = var36.PC();
                        float var195 = var36.getUnderlineThickness();
                        if (var195 > 0.0F) {
                           var195 = Math.max(1.0F, var195);
                           float var201 = this.azz - var190 - var195 * 0.5F;
                           float var204 = var201 + var195;
                           float var206 = this.azy + var17;
                           float var208 = var206 + var82;
                           var33 = new MW(var201, var204, var206, var208);
                        }
                     }
                  }

                  if (var32) {
                     if (var34 != MW.azS) {
                        var34.bK(var82);
                     } else {
                        float var191 = var36.PA() * 0.5F;
                        float var197 = var36.getUnderlineThickness();
                        if (var197 > 0.0F) {
                           var197 = Math.max(1.0F, var197);
                           float var202 = this.azz - var191 - var197 * 0.5F;
                           float var205 = var202 + var197;
                           float var207 = this.azy + var17;
                           float var209 = var207 + var82;
                           var34 = new MW(var202, var205, var207, var209);
                        }
                     }
                  }

                  var17 = (int)(var17 + var82);
                  var38 += Character.charCount(var39);
               }
            }

            if (var33 != MW.azS) {
               var33.m(var12, var27, var28, var29);
               var35.add(var33);
            }

            if (var34 != MW.azS) {
               var34.m(var12, var27, var28, var29);
               var35.add(var34);
            }

            this.azP = var35.size();
            var24 = this.azP * 36;
            if (this.customFontManager.Lx()) {
               var24 = var24 / 4 * 6;
            }

            this.azO = new float[var24];
            this.azQ = 0;
            var38 = 0;
            if (!var35.isEmpty()) {
               ML var77 = var1.Py();
               int var81 = var1.Px().getSize();

               for (MW var193 : var35) {
                  if (var193.a(this.customFontManager, var77, this.amy, this.azO, var38, this.azI, this.azJ, this.azK, this.azG, this.azH, var81)) {
                     var38++;
                  } else {
                     this.azQ++;
                  }
               }
            }
         }

         this.width = var17;
         return true;
      }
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

   public boolean PI() {
      return this.azN;
   }

   public float getWidth() {
      return this.width;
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
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.identity();
         if (this.amy != null) {
            net.badlion.clientcommon.util.cc.V(this.amy.getX(), this.amy.getY(), this.amy.getWidth(), this.amy.getHeight());
         }

         boolean var1 = db.getInstance().fr().is1_17AndUp();
         net.badlion.clientcommon.util.aF.glTranslatef(this.azI, this.azJ, var1 ? 1000.0F : this.azK);
         float var2 = 1.0F;
         if (var1) {
            int var3 = db.minecraft.getGameSettings().aho();
            int var4 = db.minecraft.UH();
            int var5 = db.minecraft.UI();

            while (var2 != var3 && var2 < var4 && var2 < var5 && var4 / (var2 + 1.0F) >= 320.0F && var5 / (var2 + 1.0F) >= 240.0F) {
               var2++;
            }

            if (db.minecraft.isUnicode() && var2 % 2.0F != 0.0F) {
               var2++;
            }
         }

         net.badlion.clientcommon.util.aF.glScalef(this.azG / var2, this.azH / var2, 1.0F);

         for (MU.a var7 : this.azR) {
            var7.render();
         }

         if (this.amy != null) {
            net.badlion.clientcommon.util.cc.bCY();
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   private static class a {
      private final String string;
      private final float scale;
      private final float x;
      private final float y;
      private final int color;

      private a(String var1, float var2, float var3, float var4, int var5) {
         this.string = var1;
         this.scale = var2;
         this.x = var3;
         this.y = var4;
         this.color = var5;
      }

      private void render() {
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslatef(this.x, this.y, 0.0F);
         net.badlion.clientcommon.util.aF.glScalef(this.scale, this.scale, 1.0F);
         db.minecraft.UO().c(this.string, 0.0F, 0.0F, this.color, false);
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }
}
