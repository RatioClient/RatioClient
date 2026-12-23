package net.badlion.a;
import mc.*;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.apache.commons.lang3.mutable.MutableInt;

public class Ah<T extends Ah<?>> extends zu<T> implements zd {
   protected static final Splitter XF = Splitter.on('\n');
   protected final List<String> XG = new ArrayList<>();
   protected final List<Xl> XH = new ArrayList<>();
   protected final List<MutableInt> XI = new ArrayList<>();
   protected final float XJ;
   protected String text;
   protected MT XK;
   protected boolean XL = true;
   private boolean XM = true;
   private II XN;
   private boolean XO;
   protected boolean XP;
   protected boolean XQ;
   protected MO XR = MO.ASCENT;
   protected MO XS = MO.ASCENT;
   protected Vg XT = null;
   protected Xl XU;
   protected net.badlion.clientcommon.util.co<aCN> XC;
   protected int XV = 0;
   protected int fontSize;
   private float opacity = 1.0F;

   public Ah(String var1) {
      this(var1, 1.0F);
   }

   public Ah(String var1, Xl var2) {
      this(var1, var2, 1.0F);
   }

   public Ah(String var1, Xl var2, float var3) {
      this.XJ = var3;
      this.text = var1 == null ? "" : var1;
      this.XU = var2;
      this.c(Kc.RENDER);
   }

   public Ah(String var1, float var2) {
      this.XJ = var2;
      this.text = var1 == null ? "" : var1;
      this.c(Kc.RENDER);
   }

   @Override
   public void init() {
      gM var1 = this.nv();
      if (var1.oB() && !var1.oF()) {
         Jm var2 = var1.oC();
         if (var2 == null) {
            var2 = this.nv().om();
         }

         this.a(var2, var1.oD(), var1.oE());
      }

      super.init();
      this.fontSize = var1.oF() ? this.e(var1) : -1;
      this.XL = true;
   }

   protected int e(gM<?> var1) {
      Jm var2 = var1.om();
      if (var2 != null && var2.Jj() != null) {
         this.XK = var2.Jj();
         float var3 = this.a(this.text, var2.Ji(), var2);
         if (this.width < var3) {
            return (int)(var2.Ji() / (var3 / this.width));
         }
      }

      return -1;
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      db.iW.adZ();
      gM var2 = this.nv();
      Jm var3 = var2.om();
      MT var4 = var3.Jj();
      float var5 = this.fontSize == -1 ? var3.Ji() : this.fontSize;
      this.XK = var4;
      this.a(var4, var5, this.width, var3);
      float var6 = this.y;
      float var7 = 1.0F;
      float var8 = this.a(var5, var3) * this.XJ;
      switch (this.nv().oz()) {
         case HALF:
            var7 = 0.5F;
         case ONE:
            int var9 = this.XG.size();
            if (!var3.Jl()) {
               var9--;
            }

            var6 += var7 * (this.getHeight() - var8 * var9);
         default:
            int var18 = -1;

            for (int var10 = 0; var10 < this.XG.size(); var10++) {
               this.XV = var10;
               String var11 = this.XG.get(var10);
               float var12 = this.x;
               float var13 = 1.0F;
               boolean var14 = false;
               if (var2.ox() && !var2.ov()) {
                  String var15 = net.badlion.clientcommon.util.aQ.a(var11, this.width, new Ai(this, var5, var3));
                  List var16 = this.getChildren();
                  if (var15 == null && this.XG.size() > 1 && var10 == 0) {
                     var15 = var11 + "...";
                  }

                  if (var15 != null) {
                     var11 = var15;
                     if (this.XM) {
                        if (var16.size() == 0) {
                           this.XN = new II(this.text).cF(true);
                           this.y(this.XN);
                           this.XN.k(this.Hv);
                           this.XN.bm(true);
                        } else if (var16.get(0) instanceof II) {
                           this.XN.cA(this.text);
                        }
                     }

                     var14 = true;
                  } else if (this.XN != null) {
                     this.x(this.XN);
                     this.XN.rE();
                     this.XN = null;
                  }
               }

               float var20 = this.a(var11, var5, var3);
               switch (this.nv().oy()) {
                  case HALF:
                     var13 = 0.5F;
                  case ONE:
                     var12 += var13 * (this.getWidth() - var20);
               }

               MutableInt var21 = this.XI.get(++var18);
               MutableInt var17 = this.XI.get(++var18);
               this.a(var21, var17, var11, var12, var6, var1, var3);
               var6 += var8;
               if (var14) {
                  break;
               }
            }

            this.a(var2.op(), var2.oe());
      }
   }

   protected void a(MutableInt var1, MutableInt var2, String var3, float var4, float var5, IR var6, Jm var7) {
      if (!var3.isEmpty()) {
         if (this.XO) {
            var1 = null;
            var2 = null;
         }

         float var8 = this.fontSize == -1 ? var7.Ji() : this.fontSize;
         db.iW.aem();
         if (var7.Jg() && !var7.Jl()) {
            int var9 = (int)(255.0F * this.opacity);
            if (this.XU != null && this.XV < this.XH.size()) {
               db.customFontManager.a(var2, this.XK, var4 + 1.0F, var5 + 1.0F, var8, this.XH.get(this.XV), MO.ASCENT, MO.ASCENT, 0, 0, 0, var9, false);
            } else {
               db.customFontManager.a(this.Hv, this.Wf, var2, this.XK, var4 + 2.0F, var5 + 2.0F, var8, var3, this.XR, this.XS, 0, 0, 0, var9);
            }
         }

         aCN var17 = var7.getTextColor();
         if (this.XC != null) {
            aCN var10 = this.XC.get();
            if (var10 != null) {
               var17 = var10;
            }
         }

         net.badlion.clientcommon.util.U var18 = new net.badlion.clientcommon.util.U(var17.Ay());
         if (var7.Jl()) {
            float var11 = var8 / db.minecraft.UO().abU();
            float var12 = (float)db.minecraft.UJ() / db.minecraft.UH();
            if (db.minecraft.isUnicode() && db.getInstance().fr().is1_17AndUp()) {
               var11 *= var12 * 3.0F;
            }

            float var13 = var11;
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(var11, var11, 1.0);
            if (db.getInstance().fr().is1_17AndUp() && !db.minecraft.isUnicode()) {
               var11 *= 3.0F / net.badlion.clientcommon.util.cb.bCT();
            }

            switch (this.nv().oz()) {
               case HALF:
                  var5 += 2.0F;
                  break;
               case ONE:
                  var5 += 4.0F;
            }

            net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 1.0F);
            var4 = (float)Math.ceil(var4 / var13);
            var5 = Math.round(var5 / var13);
            if (db.minecraft.isUnicode() && db.getInstance().fr().is1_17AndUp()) {
               var4 *= var12 * 3.0F;
               var5 *= var12 * 3.0F;
               var4 = (float)Math.ceil(var4);
            }

            if (this.XU != null && this.XV < this.XH.size()) {
               db.minecraft.UO().a(this.XH.get(this.XV), (int)var4, (int)var5, var17, var11);
            } else {
               db.minecraft.UO().a(var3, (int)var4, (int)var5, var17, var11, true);
            }

            net.badlion.clientcommon.util.aF.glPopMatrix();
         } else {
            if (this.XT != null) {
               ais.bhm.a(this.XT, new ArrayList<>(Arrays.asList(this.text)));
            }

            var18.setAlpha((int)(var18.getAlpha() * this.opacity));
            if (this.XU != null && this.XV < this.XH.size()) {
               db.customFontManager
                  .a(
                     var1,
                     this.XK,
                     var4,
                     var5,
                     var8,
                     this.XH.get(this.XV),
                     this.XR,
                     this.XS,
                     var18.getRed(),
                     var18.getGreen(),
                     var18.getBlue(),
                     var18.getAlpha(),
                     false
                  );
            } else {
               db.customFontManager
                  .a(
                     this.Hv,
                     this.Wf,
                     var1,
                     this.XK,
                     var4,
                     var5,
                     var8,
                     var3,
                     this.XR,
                     this.XS,
                     var18.getRed(),
                     var18.getGreen(),
                     var18.getBlue(),
                     var18.getAlpha()
                  );
            }

            if (this.XT != null) {
               ais.bhm.aHf();
            }
         }
      }
   }

   @Override
   protected void b(IR var1) {
      boolean var2 = this.sZ;
      super.b(var1);
      if (var2) {
         switch (this.nv().oz()) {
            case HALF:
               this.XR = MO.DESCENT;
               this.XS = MO.ASCENT;
               break;
            case ONE:
               this.XR = MO.DESCENT;
               this.XS = MO.DESCENT;
               break;
            case ZERO:
               this.XR = MO.ASCENT;
               this.XS = MO.ASCENT;
         }
      }
   }

   public T a(MO var1, MO var2) {
      this.XR = var1;
      this.XS = var2;
      return (T)this;
   }

   public T h(boolean var1, boolean var2) {
      this.XP = var1;
      this.XQ = var2;
      this.XL = true;
      return (T)this;
   }

   public void a(Jm var1, float var2, float var3) {
      float var4 = db.getInstance().fu().hy().getScaleFactor();
      var2 *= var4;
      float var5 = var1.Ji();
      MT var6 = var1.Jj();
      this.XK = var6;
      float var7 = this.b(var5, var1) + 1.0F;
      float var8 = db.customFontManager.a(var6, var5, MO.ASCENT, MO.DESCENT);
      float var9 = this.a(var5, var1) * this.XJ;
      var2 = net.badlion.a.XG.v(var7, var3, var2);
      this.XL = true;
      this.a(this.XK, var5, var2, var1);
      if (this.nl() != null && !(this.nl() instanceof Kp)) {
         this.M(var2 / var4);
      } else {
         this.p(var2 / var4, ((this.XG.size() - 1) * var9 + var8) / var4);
      }

      this.a(JZ.UNINITIALIZED);
      this.nx();
   }

   public String getText() {
      return this.text;
   }

   public T ca(String var1) {
      if (var1 == null) {
         var1 = "";
      }

      if (Objects.equals(this.text, var1)) {
         return (T)this;
      } else {
         this.text = var1;
         this.XL = true;
         return (T)this;
      }
   }

   public T BX() {
      this.XM = false;
      return (T)this;
   }

   protected float a(float var1, Jm var2) {
      return var2.Jl() ? var1 + 3.0F : db.customFontManager.a(this.XK, var1);
   }

   protected void a(MT var1, float var2, float var3, Jm var4) {
      if (this.XL) {
         this.XG.clear();
         this.XI.clear();
         if (this.nv().ov()) {
            Iterators.addAll(this.XG, new net.badlion.clientcommon.util.bc(var2, var1, this.text, var3 - 1.0F, 0.0F, var4.Jl()));
            if (this.XU != null) {
               this.XH.clear();
               this.XH.addAll(this.XU.H(this.XG));
            }
         } else if (!this.nv().ow()) {
            Iterables.addAll(this.XG, XF.split(this.text));
            if (this.XU != null) {
               this.XH.clear();
               this.XH.addAll(this.XU.q(XF.toString(), Integer.MAX_VALUE));
            }
         } else {
            this.XG.add(this.text);
            if (this.XU != null) {
               this.XH.clear();
               this.XH.add(this.XU);
            }
         }

         int var5 = 0;

         for (int var6 = this.XG.size(); var5 < var6; var5++) {
            this.XI.add(new MutableInt(-1));
            this.XI.add(new MutableInt(-1));
         }

         this.XL = false;
      }
   }

   private float b(float var1, Jm var2) {
      float var3 = 0.0F;

      for (String var5 : XF.split(this.text)) {
         float var6 = this.a(var5, var1, var2);
         if (var3 < var6) {
            var3 = var6;
         }
      }

      return var3;
   }

   private float a(String var1, float var2, Jm var3) {
      if (var3.Jl()) {
         int var4 = db.minecraft.UO().cq(var1);
         float var5 = db.minecraft.UO().abU();
         float var6 = var2 / var5;
         return var4 * var6;
      } else {
         return db.customFontManager.a(this.XK, (float)((int)var2), var1);
      }
   }

   public Ah<T> c(Vg var1) {
      this.XT = var1;
      return this;
   }

   public Ah<T> bA(boolean var1) {
      this.XO = var1;
      return this;
   }

   public Ah<T> d(Xl var1) {
      this.XU = var1;
      return this;
   }

   public Ah<?> e(net.badlion.clientcommon.util.co<aCN> var1) {
      this.XC = var1;
      return this;
   }

   @Override
   public void setOpacity(float var1) {
      this.opacity = var1;
   }

   @Override
   public void As() {
      this.opacity = 1.0F;
   }

   public static enum a {
      ZERO,
      HALF,
      ONE;
   }
}
