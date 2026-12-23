package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class EC extends Ah<EC> {
   private static final int adM = 500;
   private static final float adN = 0.2F;
   private static final int adO = 500;
   private static final float adP = 0.0625F;
   private final StringBuilder adQ;
   private String adR = "";
   private final boolean adS;
   private String adT;
   private ET adU;
   private int maxLength;
   private boolean adV;
   private boolean adW;
   private boolean adX;
   private boolean focused;
   private int adY;
   @NotNull
   private EC.g adZ = new EC.e(0, null);
   private int[] aea;
   private int aeb;
   private float aec;
   private float aed;
   private float aee;
   private int aef;
   private int aeg;
   private float aeh;
   private int aei;
   private float aej;
   private float aek;
   @Nullable
   private String KH = null;
   private int ael = -1;
   private int aem;
   private int aen;
   private int aeo;
   private int aep;
   private int aeq;
   private EC.d aer = EC.d.NONE;
   private long aes;
   private long aet;
   private long aeu;
   private final MutableInt aev = new MutableInt(-1);
   private final List<EX> aew = new ArrayList<>();
   private int aex = 0;
   private long aey = -1L;
   private long aez = -1L;
   private net.badlion.clientcommon.util.co<Boolean> aeA;
   private net.badlion.clientcommon.util.cx<String> aeB;
   private net.badlion.clientcommon.util.cx<String> aeC;
   private net.badlion.clientcommon.util.cx<String> aeD;
   private net.badlion.clientcommon.util.cx<String> aeE;
   private net.badlion.clientcommon.util.cx<Void> aeF;

   protected EC(float var1, ET var2, String var3, int var4, boolean var5) {
      super(var3, var1);
      this.adU = var2;
      this.maxLength = var4;
      this.adS = var5;
      this.adQ = new StringBuilder();
      this.adT = var3;
      this.aea = new int[1];
      this.aeb = 1;
      this.a(new Kc[]{Kc.KEY_PRESS, Kc.MOUSE_MOVE, Kc.MOUSE_ACTION, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE, Kc.TICK, Kc.VISIBILITY});
      if (db.getInstance() != null) {
         this.bT("unfocused-text");
      }

      this.cc(false);
      this.DP();
   }

   @Override
   public void a(IR var1) {
      this.aef = 0;
      this.aeg = 0;
      float var2 = 0.0F;
      if (this.maxLength * 0.2 >= this.adY) {
         String var3 = "(" + this.adY + ")";
         var2 = db.customFontManager.a(this.XK, this.nv().om().Ji(), var3) + 2.0F;
      }

      float var11 = this.nv().om().Ji() * 0.0625F;
      float var4 = Math.max(0.0F, this.aec + var11 - this.width + var2);
      float var5 = Math.min(this.aec, (float)net.badlion.a.XG.cy(this.aek));
      if (var4 > var5) {
         var4 = var5;
      }

      this.aej = net.badlion.a.XG.v(this.aej, var4, var5);
      this.aek = 0.0F;
      this.aeh = 0.0F;
      this.aei = 0;
      if (this.adZ instanceof EC.b) {
         EC.b var6 = (EC.b)this.adZ;

         for (int var7 = var6.DY(); var7 <= var6.DZ(); var7++) {
            int var8 = this.aea[var7];
            int var9 = Math.min(var8 + var6.Eb(), this.be(var7));
            float var10 = this.X(var8, var9);
            if (var10 >= this.aeh) {
               this.aeh = var10;
               this.aei = var9;
            }
         }
      }

      super.a(var1);
   }

   @Override
   protected void a(MutableInt var1, MutableInt var2, String var3, float var4, float var5, IR var6, Jm var7) {
      try {
         net.badlion.clientcommon.util.cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
         int var8 = this.aef + var3.length();
         float var9 = var4 - this.aej;
         float var10 = 0.0F;
         float var11 = var7.Ji();
         MT var12 = var6.om().Jj();
         float var13 = db.customFontManager.a(var12, var11, MO.ASCENT, MO.DESCENT);
         if (this.adQ.length() == 0) {
            var7 = this.nv().on();
            var8 = 0;
         }

         float var14 = 0.0F;
         var14 += db.customFontManager.a(var12, var11, this.XR, MO.ASCENT);
         var14 += db.customFontManager.a(var12, var11, this.XS, MO.ASCENT);
         var14 = (float)Math.ceil(var14 * 0.5);
         if (this.KH != null && this.ael >= this.aef && this.ael <= var8) {
            float var15 = this.X(this.aef, this.ael);
            float var16 = this.X(this.ael, this.ael + this.KH.length());
            gI.a((float)((int)(var9 + var15)), (float)((int)(var5 + var14)), var16, (float)((int)var13), var6.HD().brl());
         }

         if (this.focused) {
            float var31 = this.a(var11, var7) * this.XJ;
            if (this.adX) {
               var10 = this.a(var4, var5 + var14, var7);
               net.badlion.clientcommon.util.cc.bCY();
               net.badlion.clientcommon.util.cc.V((int)this.x, (int)this.y, (int)(this.width - var10), (int)this.height);
            }

            if (this.adZ instanceof EC.e) {
               EC.e var32 = (EC.e)this.adZ;
               int var17 = Math.min(var32.aeO, var32.aeN);
               int var18 = Math.max(var32.aeO, var32.aeN);
               if (this.aef <= var18 && var17 <= var8) {
                  int var19 = Math.max(var17, this.aef);
                  int var20 = Math.min(var18, var8);
                  float var21 = this.X(this.aef, var19);
                  float var22 = this.X(var19, var20);
                  float var23 = this.X(var20, var8);
                  if (var18 > var20) {
                     var22 += this.f(' ');
                  }

                  float var24 = var21 + var22 + var23 + var11 * 0.0625F - this.width + var10;
                  this.aek = Math.max(this.aek, var24);
                  if (var22 != 0.0F) {
                     gI.a((float)((int)(var9 + var21)), (float)((int)(var5 + var14)), var22, (float)((int)var13), var6.HD());
                  }
               }

               if (this.aef <= this.adZ.aeO && this.adZ.aeO <= var8) {
                  this.aec = this.X(this.aef, this.adZ.aeO);
                  this.aee = var5;
                  this.a(var9 + this.aec, var5 + var14, var13, var7);
               }
            } else if (this.adZ instanceof EC.b) {
               EC.b var33 = (EC.b)this.adZ;
               int var34 = var33.DY();
               int var35 = var33.DZ();
               if (this.aeg >= var34 && this.aeg <= var35) {
                  this.aee = Math.min(this.aee, var5);
                  int var36 = Math.min(this.aef + var33.Eb(), var8);
                  float var37 = this.X(this.aef, Math.min(var8, this.aef + var33.Ea()));
                  float var38 = this.X(this.aef, var36);
                  if (this.aef + var33.Eb() > var8) {
                     var38 = Math.max(this.aeh, var38);
                     var36 = Math.max(var36, this.aei);
                  }

                  float var39 = var38 + this.X(var36, var8) + var11 * 0.0625F - this.width + var10;
                  this.aek = Math.max(this.aek, var39);
                  gI.a((float)((int)(var9 + var37)), var5, var38 - var37, var31, var6.HD());
                  float var40 = var33.aeL < 0 ? var37 : var38;
                  this.a(var9 + var40, var5, (float)Math.ceil(var31), var7);
                  this.aec = Math.max(var40, this.aec);
               }
            }
         } else {
            var9 = var4;
         }

         this.aef = var8;
         this.aeg++;
         if (this.aef < this.adQ.length() && this.adQ.charAt(this.aef) == '\n') {
            this.aef++;
         }

         super.a(var1, var2, var3, var9, var5, var6, var7);
      } finally {
         net.badlion.clientcommon.util.cc.bCY();
      }
   }

   private void a(float var1, float var2, float var3, Jm var4) {
      long var5 = System.currentTimeMillis();
      if (var5 - this.aet < 1024L || (var5 & 512L) != 0L) {
         float var7 = var4.Ji();
         int var8 = (int)(var7 * 0.0625F);
         if (var8 == 0) {
            var8++;
         }

         long var9 = var5 - this.aeu;
         if (var9 < 500L) {
            double var11 = 0.006283185307179587;
            double var13 = net.badlion.a.XG.sin(var11 * var9);
            double var15 = var13 * net.badlion.a.XG.sin(10.0 * var11 * var9);
            var1 = (float)(var1 + 0.2F * var7 * var15);
         }

         gI.a((float)((int)var1), (float)((int)var2), (float)var8, (float)((int)var3), var4.getTextColor());
      }
   }

   private float a(float var1, float var2, Jm var3) {
      String var4 = "(" + this.adY + ")";
      float var5 = db.customFontManager.a(this.XK, var3.Ji(), var4);
      short var6;
      byte var7;
      byte var8;
      if (this.adY <= 0) {
         var6 = 220;
         var7 = 64;
         var8 = 64;
      } else {
         if (!(this.maxLength * 0.2 >= this.adY)) {
            return 0.0F;
         }

         var6 = 255;
         var7 = 111;
         var8 = 0;
      }

      db.customFontManager.a(this.Hv, this.Wf, this.aev, this.XK, var1 + this.width - var5, var2, var3.Ji(), var4, MO.ASCENT, MO.ASCENT, var6, var7, var8, 255);
      return var5 + 2.0F;
   }

   @Override
   public boolean d(char var1, int var2) {
      if (this.focused && var2 >= 0) {
         Xv.a var3 = db.jG.dL(var2);
         this.aer = EC.d.NONE;
         String var4 = "";
         if (db.minecraft != null) {
            var4 = db.minecraft.getKeyName(var2);
         }

         if (this.cg(var4)) {
            return true;
         } else if (this.e(var3)) {
            return true;
         } else if (this.g(var3)) {
            return true;
         } else if (this.f(var3)) {
            return true;
         } else if (this.h(var3)) {
            return true;
         } else if (var1 < ' ') {
            return false;
         } else if (var1 == 167) {
            return false;
         } else if (!this.e(var1)) {
            this.DN();
            return true;
         } else {
            boolean var5 = true;
            if (!this.aew.isEmpty()) {
               EX var6 = this.aew.get(this.aew.size() - 1);
               if (!var6.isFinished()) {
                  if (var6.El() != EX.a.TYPING) {
                     var6.bl(this.adZ.aeO);
                     var6.cn(this.adQ.toString());
                  } else {
                     var5 = false;
                  }
               }
            }

            if (var5) {
               this.a(new EX(EX.a.TYPING, this.adQ.toString(), this.adZ.aeO));
            }

            this.adZ.write(var1);
            this.cc(true);
            this.aey = System.currentTimeMillis();
            return true;
         }
      } else {
         return false;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void G(int var1, int var2) {
      this.aep = var1;
      this.aeq = var2;
      switch (this.aer) {
         case SELECTING_CHARS:
         case SELECTING_WORDS:
         case SELECTING_LINES:
         case DRAG:
            EC.e var3 = this.adZ.Ef();
            int var4 = this.f(var1, var2, true);
            int var5 = this.aem;
            switch (this.aer) {
               case SELECTING_CHARS:
                  var5 = var3.aeN;
                  break;
               case SELECTING_WORDS:
                  if (var4 < this.aem) {
                     var4 = this.a(var4 + 1, EC.f.BEHIND);
                     var5 = this.aen;
                  } else if (var4 > this.aen) {
                     var4 = this.a(var4 - 1, EC.f.AHEAD);
                  } else {
                     var4 = this.aen;
                  }
                  break;
               case SELECTING_LINES:
                  if (var4 < this.aem) {
                     var4 = this.aea[this.bc(var4)];
                     var5 = this.aen;
                  } else if (var4 > this.aen) {
                     var4 = this.be(this.bc(var4));
                  } else {
                     var4 = this.aen;
                  }
                  break;
               case DRAG:
                  var3.Z(var4, var3.aeN);
                  return;
            }

            var3.Z(var4, var5);
            return;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      EC.e var5 = this.adZ.Ef();
      long var6 = System.currentTimeMillis();
      int var8 = this.f(var1, var2, true);
      boolean var9 = this.adZ.H(var1, var2);
      boolean var10 = var8 != this.aeo;
      switch (var4) {
         case PRESS:
            if (!this.H(var1, var2)) {
               if (this.isFocused() && this.aeE != null) {
                  this.aeE.update(this.adQ.toString());
               }

               this.cb(false);
               return false;
            }

            if (!this.DW()) {
               return false;
            }

            if (this.aeD != null) {
               this.aeD.update(this.adQ.toString());
            }

            this.cb(true);
            boolean var15 = var6 - this.aes < 500L;
            if (var3 == 2 && this.Hv instanceof nW && this.aeF != null) {
               this.aeF.update(null);
            }

            EC.d var16 = EC.d.SELECTING_CHARS;
            this.aes = var6;
            this.aeo = var8;
            if (var15 && !var10 && !this.isShiftDown()) {
               switch (this.aer) {
                  case SELECTED_WORDS:
                     var16 = EC.d.SELECTING_LINES;
                     break;
                  case SELECTED_CHARS:
                  case SELECTED_LINES:
                     var16 = EC.d.SELECTING_WORDS;
               }
            }

            if (this.isShiftDown() || !var9 || var15 && !var10) {
               int var13 = var5.aeN;
               switch (var16) {
                  case SELECTING_CHARS:
                     if (!this.isShiftDown()) {
                        var13 = var8;
                     }
                     break;
                  case SELECTING_WORDS:
                     var5.Z(var8, var13);
                     var8 = this.a(var8, EC.f.AHEAD);
                     var13 = this.a(var8, EC.f.BEHIND);
                     break;
                  case SELECTING_LINES:
                     int var14 = this.bc(var8);
                     var13 = this.aea[var14];
                     var8 = this.be(var14);
               }

               this.aem = Math.min(var8, var13);
               this.aen = Math.max(var8, var13);
               var5.Z(var8, var13);
            } else {
               var16 = EC.d.PRE_DRAG;
               var5.Z(var8, var5.aeN);
            }

            this.aer = var16;
            break;
         case RELEASE:
            EC.d var11 = EC.d.NONE;
            switch (this.aer) {
               case SELECTING_CHARS:
                  var11 = EC.d.SELECTED_CHARS;
                  break;
               case SELECTING_WORDS:
                  var11 = EC.d.SELECTED_WORDS;
                  break;
               case SELECTING_LINES:
                  var11 = EC.d.SELECTED_LINES;
                  break;
               case DRAG:
                  String var12 = this.getSelectedText();
                  var5.write(var12);
                  var5.Z(this.adZ.aeO, this.adZ.aeO + var12.length());
                  this.cc(true);
               case SELECTED_WORDS:
               case SELECTED_CHARS:
               case SELECTED_LINES:
               default:
                  break;
               case PRE_DRAG:
                  var5.Z(var8, var8);
                  var11 = EC.d.SELECTED_CHARS;
            }

            this.aer = var11;
            break;
         case DRAG:
            if (this.aer == EC.d.PRE_DRAG) {
               this.aer = EC.d.DRAG;
            }
      }

      return this.isFocused();
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      return this.isFocused();
   }

   @Override
   public void nQ() {
      super.nQ();
      if (this.focused) {
         this.enableRepeatEvents(false);
         yQ.bc(false);
      }
   }

   @Override
   public void J(boolean var1) {
      if (!var1) {
         this.enableRepeatEvents(false);
         if (this.focused) {
            yQ.bc(false);
         }
      }
   }

   public EC b(Ah.a var1, Ah.a var2) {
      if (var1 != Ah.a.ZERO) {
         throw new UnsupportedOperationException();
      } else {
         return (EC)super.a(var1, var2);
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.EDIT_TEXT : null;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void tick() {
      if (this.aey != -1L && this.aey + 1000L < System.currentTimeMillis()) {
         this.f(this.adQ.toString(), this.adZ.aeO);
      } else if (this.aez != -1L && this.aez + 1000L < System.currentTimeMillis()) {
         this.f(this.adQ.toString(), this.adZ.aeO);
      }

      switch (this.aer) {
         case SELECTING_CHARS:
         case SELECTING_WORDS:
         case SELECTING_LINES:
         case DRAG:
            float var1 = this.aep - this.x;
            if (var1 > this.width) {
               var1 -= this.width;
            } else if (var1 >= 0.0F) {
               return;
            }

            this.aej += var1;
            int var5 = this.aep;
            int var2 = this.aeq;
            int var3 = net.badlion.a.XG.O(var5, (int)this.x, (int)(this.x + this.width));
            int var4 = net.badlion.a.XG.O(var2, (int)this.y, (int)(this.y + this.height));
            this.G(var3, var4);
            this.aep = var5;
            this.aeq = var2;
            return;
      }
   }

   public EC cf(String var1) {
      return this.a(var1, true, true);
   }

   public EC a(String var1, boolean var2, boolean var3) {
      if (var1 == null) {
         var1 = "";
      }

      this.adQ.setLength(0);
      this.aea = new int[1];
      this.aeb = 1;
      this.adZ.Ef().Z(0, 0);
      this.adZ.write(var1);
      this.DP();
      this.cc(var3);
      if (var2) {
         this.aew.clear();
         this.aex = 0;
         this.aey = -1L;
         this.aez = -1L;
      }

      return this;
   }

   public void selectAll() {
      this.adZ.Ef().Z(this.adQ.length(), 0);
   }

   public EC cb(boolean var1) {
      var1 &= this.DW();
      if (this.focused == var1) {
         return this;
      } else {
         if (var1) {
            this.focused = true;
            this.aet = System.currentTimeMillis();
            if (this.Hv != null) {
               for (zu var3 : this.Hv.getElements()) {
                  if (var3 instanceof EI) {
                     EC var4 = ((EI)var3).Eg();
                     if (var4 != null && var4 != this) {
                        var4.cb(false);
                     }
                  }
               }

               if (this.Hv instanceof nc) {
                  EC var12 = ((nc)this.Hv).sk().Eg();
                  if (this != var12) {
                     var12.cb(false);
                  }

                  zV var13 = ((nc)this.Hv).sj();
                  if (var13 != null) {
                     for (zu var5 : var13.getElements()) {
                        if (var5 instanceof FN) {
                           zV var6 = ((FN)var5).EJ();
                           if (var6 != null) {
                              for (zu var8 : var6.getElements()) {
                                 if (var8 instanceof FH) {
                                    zu var9 = ((FH)var8).EF();
                                    if (var9 instanceof EI) {
                                       EC var10 = ((EI)var9).Eg();
                                       if (var10 != null && var10 != this) {
                                          var10.cb(false);
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            this.adZ = new EC.e(this.adZ.aeO, null);
            this.aec = 0.0F;
            this.aed = 0.0F;
            this.aej = 0.0F;
            this.focused = false;
         }

         yQ.bc(var1);
         this.enableRepeatEvents(var1);
         return this;
      }
   }

   private boolean cg(String var1) {
      if (!this.DQ()) {
         return false;
      } else {
         String var2 = var1.toUpperCase(Locale.ROOT);
         switch (var2) {
            case "Z":
               if (this.aew.size() - this.aex > 0) {
                  EX var5 = this.aew.get(this.aew.size() - this.aex - 1);
                  if (var5 != null) {
                     this.a(var5.Em(), false, true);
                     this.setCaretPosition(var5.Eo());
                     this.aex++;
                  }

                  return true;
               }

               return false;
            case "Y":
               if (this.aex > 0) {
                  EX var4 = this.aew.get(this.aew.size() - this.aex);
                  if (var4 != null) {
                     this.a(var4.En(), false, true);
                     this.setCaretPosition(var4.Ep());
                     this.aex--;
                  }

                  return true;
               }

               return false;
            default:
               return false;
         }
      }
   }

   private boolean e(Xv.a var1) {
      if (var1 == Xv.a.KEY_TAB) {
         boolean var2 = db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_RSHIFT);
         List var3 = this.p(this.Hv.getElements());
         if (var3.isEmpty()) {
            return false;
         }

         int var4 = var3.indexOf(this);
         var4 += var2 ? -1 : 1;
         if (var4 == -1) {
            var4 = var3.size() - 1;
         } else if (var4 == var3.size()) {
            var4 = 0;
         }

         EC var5 = (EC)var3.get(var4);
         if (var5 != null && var5 != this) {
            this.cb(false);
            var5.cb(true);
            return true;
         }
      }

      return false;
   }

   private boolean f(Xv.a var1) {
      boolean var2 = this.isShiftDown();
      boolean var3 = this.DQ();
      boolean var4 = this.isAltDown();
      if (this.adS && var4 && var2 && !(this.adZ instanceof EC.b)) {
         this.adZ = new EC.b(this.adZ.Ef());
      }

      boolean var5 = this.adZ.a(var1, var2, var3);
      if (var5 && (!var4 || !var2)) {
         this.adZ.Ef();
      }

      return var5;
   }

   private boolean g(Xv.a var1) {
      boolean var2 = this.DQ();
      boolean var3 = this.isShiftDown();
      String var4 = this.adQ.toString();
      int var5 = this.adZ.aeO;
      boolean var6 = false;
      switch (var1) {
         case KEY_BACK:
            var6 = this.adZ.Ed();
            if (!var6 && this.adZ.aeO > 0) {
               int var9 = var2 ? this.ba(this.adZ.aeO) : this.adZ.aeO - 1;
               this.adQ.delete(var9, this.adZ.aeO);
               this.W(var9, this.adZ.aeO);
               this.adZ.Ef().Z(var9, var9);
               var6 = true;
            }
            break;
         case KEY_DELETE:
            var6 = this.adZ.Ed();
            if (!var6 && this.adZ.aeO < this.adQ.length()) {
               int var7 = var2 ? this.bb(this.adZ.aeO) : this.adZ.aeO + 1;
               this.adQ.delete(this.adZ.aeO, var7);
               this.W(this.adZ.aeO, var7);
               var6 = true;
            }
            break;
         case KEY_RETURN:
         case KEY_NUMPADENTER:
            if (!this.adS) {
               this.cb(false);
               if (this.aeC != null) {
                  this.aeC.update(this.adQ.toString());
               }

               return true;
            }

            if (!this.e('\n')) {
               this.DN();
               return true;
            }

            this.adZ.Ef().write('\n');
            this.aey = System.currentTimeMillis();
            break;
         case KEY_UP:
            if (!var2 || !var3) {
               return false;
            }

            if (!this.adZ.a(EC.c.UP)) {
               return false;
            }
            break;
         case KEY_DOWN:
            if (!var2 || !var3) {
               return false;
            }

            if (!this.adZ.a(EC.c.DOWN)) {
               return false;
            }
            break;
         case KEY_D:
            if (!var2) {
               return false;
            }

            if (!this.adZ.Ee()) {
               return false;
            }
            break;
         default:
            return false;
      }

      if (var6) {
         boolean var10 = true;
         if (this.aew.size() > 0) {
            EX var8 = this.aew.get(this.aew.size() - 1);
            if (!var8.isFinished()) {
               if (var8.El() != EX.a.DELETING) {
                  var8.bl(var5);
                  var8.cn(var4);
               } else {
                  var10 = false;
               }
            }
         }

         int var11 = var4.length() - this.adQ.length();
         if (var11 > 1) {
            this.a(new EX(EX.a.DELETING, var4, this.adQ.toString(), var5, this.adZ.aeO));
         } else {
            if (var10) {
               this.a(new EX(EX.a.DELETING, var4, var5));
            }

            this.aez = System.currentTimeMillis();
         }
      }

      this.cc(true);
      return true;
   }

   private boolean h(Xv.a var1) {
      if (!this.DQ()) {
         return false;
      } else {
         String var2 = this.DU();
         int var3 = this.adZ.aeO;
         switch (var1) {
            case KEY_C:
            case KEY_X:
               db.jG.eH(this.adZ.getText());
               if (var1 == Xv.a.KEY_X) {
                  this.adZ.Ed();
               }
               break;
            case KEY_V:
               String var4 = WY.getTextWithoutFormattingCodes(db.jG.getClipboard());
               if (!var4.isEmpty()) {
                  if (!this.ch(var4)) {
                     this.DN();
                     return true;
                  }

                  this.adZ.write(var4);
               }
               break;
            default:
               return false;
         }

         if (var1 != Xv.a.KEY_C) {
            this.cc(true);
         }

         String var5 = this.DU();
         this.a(new EX(EX.a.CLIPBOARD, var2, var5, var3, this.adZ.aeO));
         return true;
      }
   }

   private List<EC> p(List<zu<?>> var1) {
      ArrayList var2 = new ArrayList();

      for (zu var4 : var1) {
         if (var4 instanceof EC) {
            EC var5 = (EC)var4;
            if (var5.DW()) {
               var2.add(var5);
            }
         }

         var2.addAll(this.p(var4.getChildren()));
      }

      return var2;
   }

   public void aK(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.ael = this.adQ.indexOf(this.KH = var1, 0);
         if (this.ael != -1) {
            this.adZ.Ef().Z(this.ael, this.ael);
         }
      } else {
         this.KH = null;
         this.ael = -1;
      }
   }

   public void a(EC.f var1) {
      if (this.KH == null) {
         this.ael = -1;
      } else {
         if (this.ael == -1) {
            this.aK(this.KH);
         }

         if (this.ael != -1) {
            if (var1 == EC.f.AHEAD) {
               this.ael = this.adQ.indexOf(this.KH, this.ael + this.KH.length());
               if (this.ael == -1) {
                  this.ael = this.adQ.indexOf(this.KH, 0);
               }
            } else if (var1 == EC.f.BEHIND) {
               this.ael = this.adQ.lastIndexOf(this.KH, this.ael - this.KH.length());
               if (this.ael == -1) {
                  this.ael = this.adQ.lastIndexOf(this.KH, this.adQ.length());
               }
            }

            if (this.ael != -1) {
               this.adZ.Ef().Z(this.ael, this.ael);
            }
         }
      }
   }

   private boolean ch(String var1) {
      if (!this.adU.a(var1)) {
         return false;
      } else if (this.maxLength == Integer.MAX_VALUE) {
         return true;
      } else {
         int var2 = this.adW ? WY.countLengthNoFormatting(this.adQ) : this.adQ.length();
         return this.adY >= var2;
      }
   }

   private boolean e(char var1) {
      return this.adY > 0 && this.adU.g(var1);
   }

   private void DN() {
      this.aet = System.currentTimeMillis();
      if (this.aet - this.aeu >= 500L) {
         this.aeu = this.aet;
      }
   }

   private void cc(boolean var1) {
      if (this.maxLength == Integer.MAX_VALUE) {
         this.adY = this.maxLength;
      } else {
         int var2 = this.adW ? WY.countLengthNoFormatting(this.adQ) : this.adQ.length();
         this.adY = this.maxLength - var2;
      }

      if (this.adQ.length() == 0) {
         super.ca(this.adT);
      } else if (this.adV) {
         super.ca(StringUtils.repeat('*', this.adQ.length()) + this.adR);
      } else {
         super.ca(this.adQ + this.adR);
      }

      if (var1 && this.aeB != null) {
         this.aeB.update(this.adQ.toString());
      }

      this.ael = -1;
      this.aet = System.currentTimeMillis();
   }

   public void ci(String var1) {
      if (!Objects.equals(this.adR, var1)) {
         this.adR = var1;
         this.cc(false);
      }
   }

   private int f(int var1, int var2, boolean var3) {
      float var4 = net.badlion.a.XG.v(var2 - this.y, 0.0F, this.height);
      float var5 = 1.0F;
      Jm var6 = this.nv().om();
      float var7 = var6.Ji();
      float var8 = this.a(var7, var6);
      float var9 = var8 * this.XJ;
      MO var10 = MO.DESCENT;
      MO var11 = MO.DESCENT;
      switch (this.nv().oz()) {
         case ZERO:
            var5 = 0.0F;
            var11 = MO.ASCENT;
            var10 = MO.ASCENT;
            break;
         case HALF:
            var5 = 0.5F;
            var11 = MO.ASCENT;
         case ONE:
            var5 *= this.getHeight() - var9 * (this.aeb - 1) - var8;
      }

      var5 -= db.customFontManager.a(this.XK, var7, this.XR, var10) * 0.5F;
      var5 -= db.customFontManager.a(this.XK, var7, this.XS, var11) * 0.5F;
      var4 -= var5;
      int var12 = (int)Math.floor(var4 / var9);
      int var13;
      if (var12 < 0) {
         var13 = 0;
      } else if (this.aeb <= var12) {
         var13 = this.adQ.length();
      } else {
         int var14 = this.aea[var12];
         int var15 = this.be(var12);
         float var16 = 1.0F;
         float var17 = net.badlion.a.XG.v(var1 - this.x, 0.0F, this.width) + this.aej;
         switch (this.nv().oy()) {
            case ZERO:
               var16 = 0.0F;
               break;
            case HALF:
               var16 = 0.5F;
            case ONE:
               var16 *= this.getWidth() - this.bd(var12);
         }

         var13 = this.a(var14, var15, var16, var17, var3);
      }

      return var13;
   }

   private int ba(int var1) {
      return this.adV ? 0 : this.b(var1, EC.f.BEHIND) + 1;
   }

   private int bb(int var1) {
      if (this.adV) {
         return this.adQ.length();
      } else {
         while (var1 < this.adQ.length() && Character.isWhitespace(this.adQ.charAt(var1))) {
            var1++;
         }

         return this.b(var1, EC.f.AHEAD);
      }
   }

   private int a(int var1, EC.f var2) {
      if (this.adV) {
         return var2 == EC.f.BEHIND ? 0 : this.adQ.length();
      } else {
         if (var2 == EC.f.BEHIND) {
            var1--;
         }

         if (var1 < 0) {
            return 0;
         } else if (var1 >= this.adQ.length()) {
            return this.adQ.length();
         } else {
            boolean var3 = Character.isWhitespace(this.adQ.charAt(var1));
            var1 += var2.offset;

            while (0 <= var1 && var1 < this.adQ.length() && Character.isWhitespace(this.adQ.charAt(var1)) == var3) {
               var1 += var2.offset;
            }

            if (var2 == EC.f.BEHIND) {
               var1++;
            }

            return var1;
         }
      }
   }

   private int b(int var1, EC.f var2) {
      boolean var3 = false;
      if (var2 == EC.f.BEHIND) {
         var3 = true;
         var1--;
      }

      for (; var1 >= 0; var1 += var2.offset) {
         if (var1 >= this.adQ.length()) {
            return this.adQ.length();
         }

         char var4 = this.adQ.charAt(var1);
         if (Character.isWhitespace(var4)) {
            if (!var3) {
               return var1;
            }
         } else {
            var3 = false;
         }
      }

      return -1;
   }

   private int bc(int var1) {
      int var2 = Arrays.binarySearch(this.aea, var1);
      if (var2 < 0) {
         var2 = -(var2 + 2);
      }

      return var2;
   }

   private float bd(int var1) {
      return this.X(this.aea[var1], this.be(var1));
   }

   private int be(int var1) {
      if (var1 > this.aeb) {
         throw new IndexOutOfBoundsException("Trying to get line end for line " + var1 + " with line count " + this.aeb);
      } else {
         int var2 = var1 + 1;
         int var3 = this.adQ.length();
         if (var2 < this.aeb) {
            var3 = Math.min(this.aea[var2], var3);
         }

         if (var3 > 0 && this.adQ.charAt(var3 - 1) == '\n') {
            var3--;
         }

         return var3;
      }
   }

   private int c(int var1, int var2, float var3) {
      if (var2 < 0) {
         return 0;
      } else if (var2 >= this.aeb) {
         return this.adQ.length();
      } else {
         int var4 = this.aea[var2];
         int var5 = this.be(var2);
         float var6 = 1.0F;
         float var7 = 1.0F;
         switch (this.nv().oy()) {
            case ZERO:
               var6 = 0.0F;
               break;
            case HALF:
               var6 = 0.5F;
               var7 = 0.5F;
            case ONE:
               var6 *= -this.bd(var2);
               int var8 = this.bc(var1);
               var3 -= var7 * this.bd(var8);
         }

         return this.a(var4, var5, var6, var3, true);
      }
   }

   private int a(int var1, EC.f var2, float var3) {
      int var4 = this.bc(var1) + var2.offset;
      return this.c(var1, var4, var3);
   }

   private int a(int var1, int var2, float var3, float var4, boolean var5) {
      int var6 = var1;

      for (char var7 = '*'; var6 < var2; var6++) {
         if (!this.adV) {
            var7 = this.adQ.charAt(var6);
         }

         if (var7 == '\n') {
            break;
         }

         float var8 = var3 + this.f(var7);
         if (var8 > var4) {
            if (var5 && Math.abs(var3 - var4) > Math.abs(var8 - var4)) {
               var6++;
            }
            break;
         }

         var3 = var8;
      }

      return var6;
   }

   private int DO() {
      int var1 = 0;
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;

      for (int var5 = 0; var5 < this.adQ.length(); var5++) {
         if (this.adQ.charAt(var5) == '\n') {
            if (var4 > var2) {
               var2 = var4;
               var1 = var3;
            }

            var3++;
            var4 = 0;
         } else {
            var4++;
         }
      }

      if (var4 > var2) {
         var1 = var3;
      }

      return var1;
   }

   private void DP() {
      int[] var1 = this.aea;
      StringBuilder var2 = this.adQ;
      int var3 = var2.length();
      int var4 = 0;
      int var5 = 0;

      for (int var6 = 0; var5 <= var3; var5++) {
         if (var5 == var3 || var2.charAt(var5) == '\n') {
            if (var4 == var1.length) {
               int var7 = var4 * 3 / 2 + 1;
               int[] var8 = new int[var7];
               System.arraycopy(var1, 0, var8, 0, var4);
               var1 = var8;
            }

            var1[var4++] = var6;
            var6 = var5 + 1;
         }
      }

      Arrays.fill(var1, var4, var1.length, Integer.MAX_VALUE);
      this.aea = var1;
      this.aeb = var4;
   }

   private void W(int var1, int var2) {
      if (this.bc(var1) != this.bc(var2)) {
         this.DP();
      }
   }

   private float X(int var1, int var2) {
      if (var1 > var2) {
         return 0.0F;
      } else {
         float var3 = 0.0F;
         if (var2 >= this.adQ.length()) {
            for (int var4 = 0; var4 < var2 - this.adQ.length(); var4++) {
               var3 += this.f(this.adR.charAt(var4));
            }

            var2 = this.adQ.length();
         }

         if (this.adV) {
            return this.f('*') * (var2 - var1) + var3;
         } else {
            float var6 = var3;

            for (int var5 = var1; var5 < var2; var5++) {
               var6 += this.f(this.adQ.charAt(var5));
            }

            return var6;
         }
      }
   }

   protected float f(char var1) {
      return var1 != '\n' && this.XK != null ? db.customFontManager.a(this.XK, this.nv().om().Ji(), var1) : 0.0F;
   }

   protected boolean isShiftDown() {
      return net.badlion.clientcommon.util.aP.bBF();
   }

   protected boolean DQ() {
      return SystemUtils.IS_OS_MAC_OSX ? net.badlion.clientcommon.util.aP.bBG() : net.badlion.clientcommon.util.aP.bBE();
   }

   protected boolean isAltDown() {
      return net.badlion.clientcommon.util.aP.bBH();
   }

   protected void enableRepeatEvents(boolean var1) {
      db.minecraft.dw(var1);
   }

   private void f(String var1, int var2) {
      if (!this.aew.isEmpty()) {
         EX var3 = this.aew.get(this.aew.size() - 1);
         if (!var3.isFinished()) {
            var3.cn(var1);
            var3.bl(var2);
            this.aey = -1L;
            this.aez = -1L;
         }
      }
   }

   private void a(EX var1) {
      if (this.aex != 0) {
         ArrayList var2 = new ArrayList<>(this.aew.subList(0, Math.max(0, this.aew.size() - this.aex)));
         this.aew.clear();
         this.aew.addAll(var2);
         this.aex = 0;
      }

      this.f(var1.Em(), var1.Eo());
      this.aew.add(var1);
      if (this.aew.size() > 100) {
         this.aew.remove(0);
      }
   }

   public int getCaretPosition() {
      return this.adZ.aeO;
   }

   public void setCaretPosition(int var1) {
      this.adZ.Ef().Z(var1, var1);
   }

   public float DR() {
      return this.aec;
   }

   public float DS() {
      return this.aee;
   }

   public boolean isFocused() {
      return this.focused;
   }

   public int getMaxLength() {
      return this.maxLength;
   }

   public EC bf(int var1) {
      this.maxLength = var1;
      return this;
   }

   public int getLineCount() {
      return this.aeb;
   }

   public ET DT() {
      return this.adU;
   }

   public String getSelectedText() {
      return this.adZ.getText();
   }

   public String DU() {
      return this.adQ.toString();
   }

   public boolean isEmpty() {
      return this.adQ.length() == 0;
   }

   public void setPlaceholder(String var1) {
      this.adT = var1;
      this.cc(false);
   }

   public boolean DV() {
      return this.adV;
   }

   public void cd(boolean var1) {
      this.adW = var1;
      this.cc(false);
   }

   public EC ce(boolean var1) {
      this.adV = var1;
      this.cc(false);
      return this;
   }

   public boolean DW() {
      return this.aeA == null || this.aeA.get();
   }

   public void m(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.aeA = var1;
   }

   public void a(ET var1) {
      this.adU = var1;
   }

   public void q(net.badlion.clientcommon.util.cx<String> var1) {
      this.aeB = var1;
   }

   public void r(net.badlion.clientcommon.util.cx<String> var1) {
      this.aeC = var1;
   }

   public void s(net.badlion.clientcommon.util.cx<String> var1) {
      this.aeD = var1;
   }

   public void t(net.badlion.clientcommon.util.cx<String> var1) {
      this.aeE = var1;
   }

   public void u(net.badlion.clientcommon.util.cx<Void> var1) {
      this.aeF = var1;
   }

   public void cf(boolean var1) {
      this.adX = var1;
      this.cc(false);
   }

   public static final class a {
      private float XJ = 1.15F;
      private ET adU = ER.aff;
      private String adT = "";
      private int maxLength = Integer.MAX_VALUE;
      private boolean adS = false;
      private net.badlion.clientcommon.util.cx<String> aeB;
      private net.badlion.clientcommon.util.cx<String> aeC;
      private net.badlion.clientcommon.util.cx<String> aeD;
      private net.badlion.clientcommon.util.cx<String> aeE;

      public EC DX() {
         EC var1 = new EC(this.XJ, this.adU, this.adT, this.maxLength, this.adS);
         var1.q(this.aeB);
         var1.r(this.aeC);
         var1.s(this.aeD);
         var1.t(this.aeE);
         return var1;
      }

      public EC.a az(float var1) {
         this.XJ = var1;
         return this;
      }

      public EC.a b(ET var1) {
         this.adU = var1;
         return this;
      }

      public EC.a cj(String var1) {
         this.adT = var1;
         return this;
      }

      public EC.a bg(int var1) {
         this.maxLength = var1;
         return this;
      }

      public EC.a cg(boolean var1) {
         this.adS = var1;
         return this;
      }

      public EC.a v(net.badlion.clientcommon.util.cx<String> var1) {
         this.aeB = var1;
         return this;
      }

      public EC.a w(net.badlion.clientcommon.util.cx<String> var1) {
         this.aeC = var1;
         return this;
      }

      public EC.a x(net.badlion.clientcommon.util.cx<String> var1) {
         this.aeD = var1;
         return this;
      }

      public EC.a y(net.badlion.clientcommon.util.cx<String> var1) {
         this.aeE = var1;
         return this;
      }
   }

   private class b extends EC.g {
      private final int aeI;
      private int aeJ;
      private int aeK;
      private int aeL;

      public b(EC.e var2) {
         super(var2.aeO);
         this.aeI = EC.this.bc(var2.aeO);
         if (var2.aeN != var2.aeO) {
            int var3 = EC.this.bc(var2.aeN);
            this.aeK = var3 - this.aeI;
            this.aeJ = var2.aeN - EC.this.aea[var3];
            this.aeL = var2.aeO - EC.this.aea[this.aeI] - this.aeJ;
         } else {
            this.aeJ = var2.aeO - EC.this.aea[this.aeI];
         }
      }

      public int DY() {
         return Math.min(this.aeI, this.aeI + this.aeK);
      }

      public int DZ() {
         return Math.max(this.aeI, this.aeI + this.aeK);
      }

      public int Ea() {
         return Math.min(this.aeJ, this.aeJ + this.aeL);
      }

      public int Eb() {
         return Math.max(this.aeJ, this.aeJ + this.aeL);
      }

      @Override
      protected boolean a(Xv.a var1, boolean var2, boolean var3) {
         int var4 = -this.aeI;
         int var5 = EC.this.aeb - 1 - this.aeI;
         switch (var1) {
            case KEY_UP:
               this.aeK = Math.min(var5, Math.max(var4, this.aeK - 1));
               int var9 = this.aeI + this.aeK + 1;
               int var11 = EC.this.aea[var9];
               float var13 = EC.this.X(var11, Math.min(EC.this.be(var9), var11 + this.Ea()));
               this.aeL = EC.this.a(var11 + this.aeJ + this.aeL, EC.f.BEHIND, var13);
               this.aeL = this.aeL - this.aeJ;
               this.aeL = this.aeL - EC.this.aea[var9 - 1];
               break;
            case KEY_DOWN:
               this.aeK = Math.min(var5, Math.max(var4, this.aeK + 1));
               int var6 = this.aeI + this.aeK - 1;
               int var7 = EC.this.aea[var6];
               float var8 = EC.this.X(var7, Math.min(EC.this.be(var6), var7 + this.Ea()));
               this.aeL = EC.this.a(var7 + this.aeJ + this.aeL, EC.f.AHEAD, var8);
               this.aeL = this.aeL - this.aeJ;
               this.aeL = this.aeL - EC.this.aea[var6 + 1];
               break;
            case KEY_D:
            case KEY_C:
            case KEY_X:
            case KEY_V:
            default:
               return false;
            case KEY_LEFT:
               this.aeL--;
               break;
            case KEY_RIGHT:
               this.aeL++;
         }

         int var10 = EC.this.DO();
         int var12 = -this.aeJ;
         int var14 = EC.this.be(var10) - EC.this.aea[var10] - this.aeJ;
         this.aeL = Math.min(var14, Math.max(var12, this.aeL));
         EC.this.aet = System.currentTimeMillis();
         return true;
      }

      private void Ec() {
         int var1 = this.aeI + this.aeK;
         int var2 = EC.this.aea[var1];
         int var3 = EC.this.be(var1);
         this.aeO = var2 + (this.aeL < 0 ? this.Ea() : this.Eb());
         this.aeO = Math.max(var2, Math.min(var3, this.aeO));
      }

      @Override
      protected String getText() {
         StringBuilder var1 = new StringBuilder();

         for (int var2 = this.DY(); var2 <= this.DZ(); var2++) {
            var1.append(EC.this.adQ, this.bh(var2), this.bi(var2)).append("\n");
         }

         if (var1.length() != 0) {
            var1.setLength(var1.length() - 1);
         }

         return var1.toString();
      }

      private int bh(int var1) {
         int var2 = EC.this.aea[var1];
         int var3 = EC.this.be(var1);
         return Math.min(var3, Math.max(var2, var2 + this.Ea()));
      }

      private int bi(int var1) {
         int var2 = EC.this.aea[var1];
         int var3 = EC.this.be(var1);
         return Math.min(var3, Math.max(var2 + 1, var2 + this.Eb()));
      }

      @Override
      protected boolean Ed() {
         int var1 = this.DY();
         int var2 = this.DZ();

         for (int var3 = var2; var3 >= var1; var3--) {
            int var4 = this.bh(var3);
            int var5 = this.bi(var3);
            if (this.aeL == 0) {
               var4--;
            }

            EC.this.adQ.delete(var4, var5);
         }

         EC.this.W(EC.this.aea[var1], EC.this.aea[var2]);
         this.aeJ = this.Ea();
         if (this.aeL == 0) {
            this.aeJ--;
         } else {
            this.aeL = 0;
         }

         this.Ec();
         return true;
      }

      @Override
      protected void write(char var1) {
         int var2 = this.DY();
         int var3 = this.DZ();

         for (int var4 = var3; var4 >= var2; var4--) {
            int var5 = this.bh(var4);
            int var6 = this.bi(var4);
            EC.this.adQ.delete(var5, var6);
            EC.this.adQ.insert(var5, var1);
         }

         EC.this.W(EC.this.aea[var2], EC.this.aea[var3]);
         this.aeJ = this.Ea();
         this.aeJ++;
         this.aeL = 0;
         this.Ec();
      }

      @Override
      protected void write(String var1) {
         int var2 = this.DY();
         int var3 = this.DZ();

         for (int var4 = var3; var4 >= var2; var4--) {
            int var5 = this.bh(var4);
            int var6 = this.bi(var4);
            EC.this.adQ.delete(var5, var6);
            EC.this.adQ.insert(var5, var1);
         }

         EC.this.W(EC.this.aea[var2], EC.this.aea[var3]);
         this.aeJ = this.Ea();
         this.aeJ = this.aeJ + var1.length();
         this.aeL = 0;
         this.Ec();
      }

      @Override
      protected boolean a(EC.c var1) {
         return true;
      }

      @Override
      protected boolean Ee() {
         int var1 = this.DY();
         int var2 = this.DZ();
         EC.this.a(new EX(EX.a.TYPING, EC.this.DU(), this.aeO));

         for (int var3 = var2; var3 >= var1; var3--) {
            int var4 = this.bh(var3);
            int var5 = this.bi(var3);
            String var6 = EC.this.adQ.substring(var4, var5);
            EC.this.adQ.insert(var5, var6);
         }

         EC.this.W(EC.this.aea[var1], EC.this.aea[var2]);
         return true;
      }

      @Override
      protected boolean H(int var1, int var2) {
         throw new UnsupportedOperationException("ColumnSelector#isInside is not implemented");
      }
   }

   private static enum c {
      UP,
      DOWN;
   }

   private static enum d {
      NONE,
      SELECTING_CHARS,
      SELECTED_CHARS,
      SELECTING_WORDS,
      SELECTED_WORDS,
      SELECTING_LINES,
      SELECTED_LINES,
      PRE_DRAG,
      DRAG;
   }

   private class e extends EC.g {
      private int aeN;

      private e(int var2) {
         super(var2);
         this.aeN = var2;
      }

      @Override
      protected boolean a(Xv.a var1, boolean var2, boolean var3) {
         int var4 = this.aeO;
         int var5 = this.aeN;
         boolean var6 = var2;
         switch (var1) {
            case KEY_UP:
               var4 = EC.this.a(var4, EC.f.BEHIND, EC.this.aed);
               break;
            case KEY_DOWN:
               var4 = EC.this.a(var4, EC.f.AHEAD, EC.this.aed);
               break;
            case KEY_D:
            case KEY_C:
            case KEY_X:
            case KEY_V:
            default:
               return false;
            case KEY_LEFT:
               if (!var2 && var4 != var5) {
                  var4 = Math.min(var4, var5);
               } else {
                  var4 = var3 ? EC.this.ba(var4) : var4 - 1;
                  var4 = Math.max(0, var4);
               }
               break;
            case KEY_RIGHT:
               if (!var2 && var4 != var5) {
                  var4 = Math.max(var4, var5);
               } else {
                  var4 = var3 ? EC.this.bb(var4) : var4 + 1;
                  var4 = Math.min(var4, EC.this.adQ.length());
               }
               break;
            case KEY_HOME:
               var4 = EC.this.adQ.lastIndexOf("\n", var4 - 1) + 1;
               break;
            case KEY_END:
               var4 = EC.this.adQ.indexOf("\n", var4);
               if (var4 == -1) {
                  var4 = EC.this.adQ.length();
               }
               break;
            case KEY_A:
               if (!var3) {
                  return false;
               }

               var5 = 0;
               var4 = EC.this.adQ.length();
               var6 = true;
         }

         if (!var6) {
            var5 = var4;
         }

         this.Z(var4, var5);
         return true;
      }

      @Override
      protected String getText() {
         int var1 = Math.min(this.aeN, this.aeO);
         int var2 = Math.max(this.aeN, this.aeO);
         return EC.this.adQ.substring(var1, var2);
      }

      @Override
      protected boolean Ed() {
         if (this.aeO != this.aeN) {
            int var1 = Math.min(this.aeO, this.aeN);
            int var2 = Math.max(this.aeO, this.aeN);
            int var3 = this.aeO;
            if (var3 > var2) {
               var3 -= var2 - var1;
            } else if (var3 > var1) {
               var3 = var1;
            }

            EC.this.adQ.delete(var1, var2);
            EC.this.W(var1, var2);
            this.Z(var3, var3);
            return true;
         } else {
            return false;
         }
      }

      @Override
      protected void write(char var1) {
         this.Ed();
         EC.this.adQ.insert(this.aeO, var1);
         int var2 = this.aeO + 1;
         EC.this.W(this.aeO, var2);
         this.Z(var2, var2);
      }

      @Override
      protected void write(String var1) {
         this.Ed();
         EC.this.adQ.insert(this.aeO, var1);
         int var2 = this.aeO + var1.length();
         EC.this.W(this.aeO, var2);
         this.Z(var2, var2);
      }

      @Override
      protected boolean a(EC.c var1) {
         if (!EC.this.adS) {
            return false;
         } else {
            int var2 = Math.min(this.aeO, this.aeN);
            int var3 = Math.max(this.aeO, this.aeN);
            int var4 = EC.this.bc(var2);
            int var5 = EC.this.bc(var3);
            EC.this.a(new EX(EX.a.DELETING, EC.this.DU(), this.aeO));
            if (var1 == EC.c.DOWN) {
               int var6 = var5 + 1;
               if (var6 >= EC.this.aeb) {
                  return false;
               }

               this.Y(var4, var6);

               for (int var7 = var6; var7 > var4 + 1; var7--) {
                  this.Y(var7, var7 - 1);
               }

               this.Z(EC.this.aea[var4 + 1], EC.this.be(var6));
            } else if (var1 == EC.c.UP) {
               int var8 = var4 - 1;
               if (var8 < 0) {
                  return false;
               }

               this.Y(var5, var8);

               for (int var9 = var8; var9 < var5 - 1; var9++) {
                  this.Y(var9, var9 + 1);
               }

               this.Z(EC.this.aea[var8], EC.this.be(var5 - 1));
            }

            return true;
         }
      }

      private void Y(int var1, int var2) {
         int var3 = Math.min(var1, var2);
         int var4 = Math.max(var1, var2);
         int var5 = EC.this.aea[var3];
         int var6 = EC.this.be(var3) + 1;
         int var7 = EC.this.aea[var4];
         int var8 = EC.this.be(var4) + 1;
         if (var8 > EC.this.adQ.length() || var8 < 0) {
            var8 = EC.this.adQ.length();
         }

         String var9 = EC.this.adQ.substring(var5, var6);
         String var10 = EC.this.adQ.substring(var7, var8);
         if (var9.endsWith("\n") && !var10.endsWith("\n")) {
            var9 = var9.substring(0, var9.length() - 1);
            var10 = var10 + "\n";
         }

         EC.this.adQ.delete(var7, var8);
         EC.this.adQ.insert(var7, var9);
         EC.this.adQ.delete(var5, var6);
         EC.this.adQ.insert(var5, var10);
         EC.this.DP();
      }

      @Override
      protected boolean Ee() {
         if (!EC.this.adS) {
            return false;
         } else {
            EC.this.a(new EX(EX.a.TYPING, EC.this.DU(), this.aeO));
            int var1 = Math.min(this.aeO, this.aeN);
            int var2 = Math.max(this.aeO, this.aeN);
            int var3 = EC.this.bc(var1);
            int var4 = EC.this.bc(var2);
            StringBuilder var5 = new StringBuilder();

            for (int var6 = var3; var6 <= var4; var6++) {
               int var7 = EC.this.aea[var6];
               int var8 = EC.this.be(var6);
               String var9 = EC.this.adQ.substring(var7, var8);
               var5.append(var9);
               var5.append("\n");
            }

            int var10 = EC.this.be(var4) + 1;
            if (var10 >= EC.this.adQ.length()) {
               EC.this.adQ.append("\n");
               var5.setLength(var5.length() - 1);
               EC.this.adQ.append((CharSequence)var5);
            } else {
               EC.this.adQ.insert(var10, (CharSequence)var5);
            }

            EC.this.DP();
            return true;
         }
      }

      @Override
      protected boolean H(int var1, int var2) {
         int var3 = EC.this.f(var1, var2, false);
         int var4 = Math.min(this.aeN, this.aeO);
         int var5 = Math.max(this.aeN, this.aeO);
         return var4 <= var3 && var3 < var5;
      }

      private void Z(int var1, int var2) {
         if (this.aeO != var1) {
            int var3 = EC.this.bc(var1);
            EC.this.aec = EC.this.X(EC.this.aea[var3], var1);
            EC.this.aed = EC.this.aec;
            if (db.getInstance() != null && db.customFontManager != null) {
               gM var4 = EC.this.nv();
               Jm var5 = var4.om();
               float var6 = var5.Ji();
               float var7 = EC.this.a(var6, var5) * EC.this.XJ;
               EC.this.aee = var7 * var3;
            }

            EC.this.aet = System.currentTimeMillis();
         }

         this.aeO = var1;
         this.aeN = var2;
      }
   }

   public static enum f {
      AHEAD(1),
      BEHIND(-1);

      public final int offset;

      private f(int var3) {
         this.offset = var3;
      }
   }

   private abstract class g {
      protected int aeO;

      public g(int var2) {
         this.aeO = var2;
      }

      private EC.e Ef() {
         if (EC.this.adZ instanceof EC.e) {
            return (EC.e)EC.this.adZ;
         } else {
            EC.e var1 = EC.this.new e(this.aeO, null);
            EC.this.adZ = var1;
            return var1;
         }
      }

      protected abstract boolean a(Xv.a var1, boolean var2, boolean var3);

      protected abstract String getText();

      protected abstract boolean Ed();

      protected abstract void write(char var1);

      protected abstract void write(String var1);

      protected abstract boolean a(EC.c var1);

      protected abstract boolean Ee();

      protected abstract boolean H(int var1, int var2);
   }
}
