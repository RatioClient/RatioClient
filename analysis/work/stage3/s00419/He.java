package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL11;

public class He extends Hp<He> {
   private static final int aiM = 100;
   public static float aiN = 200.0F;
   private final float aiO = 1.0F;
   private final float Vq;
   private final float multiplier = 3.0F;
   private boolean aiP = false;
   private final List<ahF> aiQ = new ArrayList<>();
   private float Ow;
   private boolean aiR = true;
   private final String aiS;
   private final List<MutableInt> XI = new ArrayList<>();

   public He(String var1, float var2, Iq.a var3) {
      super(var3, true);
      this.a(new Kc[]{Kc.KEY_PRESS, Kc.MOUSE_CLICK, Kc.MOUSE_DOUBLE_CLICK});
      this.aiS = var1;
      this.Vq = var2;
      this.D(0.0F, aiN);

      for (int var4 = 0; var4 <= 20; var4++) {
         this.XI.add(new MutableInt(-1));
      }
   }

   @Override
   public void f(IR var1) {
      this.g(var1);
      this.Fy();
      agC var2 = db.getInstance().fC().ayj().gc(this.aiS);
      if (var2 != null) {
         if (this.Fz() != null && this.aiP && this.isSingular()) {
            if (db.minecraft.cG(0)) {
               float var3 = db.minecraft.kY();
               float var4 = XG.v((var3 - this.x) / this.width, 0.0F, 1.0F);
               float var5 = this.aeQ + (this.aeR - this.aeQ) * var4;
               if (this.Fz() instanceof ahD) {
                  ahD var6 = (ahD)this.Fz();
                  ahE var7;
                  if (var6.aAV().contains(agD.bdX)) {
                     var7 = var2.aAn();
                  } else {
                     var7 = var2.aAo();
                  }

                  ahD var8 = var2.a(var7, var6, (int)(var5 * 1000.0F));
                  if (var8 != null) {
                     this.a(var8);
                  }
               } else if (this.Fz() instanceof ahC) {
                  ahC var9 = (ahC)this.Fz();
                  var9.setTime((int)(var5 * 1000.0F));
               } else if (this.Fz() instanceof agT) {
                  agT var10 = (agT)this.Fz();
                  var10.setTime((long)(var5 * 1000.0F));
               }
            } else {
               this.aiP = false;
            }
         }
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      agC var5 = db.getInstance().fC().ayj().gc(this.aiS);
      if (var5 == null) {
         return false;
      } else {
         float var6 = 5.0F;
         float var7 = this.y + this.height / 4.0F + var6;
         float var8 = this.y + this.height / 2.0F + var6;
         float var9 = this.y + var6;
         float var10 = this.y + this.height / 1.5F + var6;
         if (var4 == Kd.a.PRESS) {
            for (ahE var12 : var5.getPaths()) {
               for (ahD var14 : var12.aAX()) {
                  float var15 = this.x + (float)var14.getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
                  float var16;
                  if (var14.aAV().contains(agD.bdX)) {
                     var16 = var8;
                  } else {
                     var16 = var7;
                  }

                  if (Math.abs(var15 - var1) < var6 && Math.abs(var16 - var2) < var6) {
                     this.a(var14);
                     return true;
                  }
               }
            }

            for (ahC var21 : var5.aBj()) {
               float var24 = this.x + (float)var21.getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
               if (Math.abs(var24 - var1) < var6 && Math.abs(var9 - var2) < var6) {
                  this.a(var21);
                  return true;
               }
            }

            for (Pair var22 : var5.aBk()) {
               float var25 = this.x + (float)((agT)var22.getA()).getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
               float var27 = this.x + (float)((agT)var22.getB()).getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
               if (Math.abs(var25 - var1) < var6 && Math.abs(var10 - var2) < var6) {
                  this.a((ahF)var22.getA());
                  return true;
               }

               if (Math.abs(var27 - var1) < var6 && Math.abs(var10 - var2) < var6) {
                  this.a((ahF)var22.getB());
                  return true;
               }
            }

            this.aiP = false;
            sA var19 = (sA)this.Hv;
            if (!this.H(var1, var2) && !var19.wz().H(var1, var2)) {
               this.FE();
            }
         } else if (var4 == Kd.a.DRAG) {
            if (this.FN()) {
               this.FE();
            }

            if (this.Fz() != null) {
               this.aiP = true;
            }
         }

         if (var4 == Kd.a.PRESS && var3 == 0 && net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, this.width, this.height + 5.0F)) {
            yM var20 = db.getInstance().fI().r(sA.class);
            if (var20 instanceof sA) {
               sA var23 = (sA)var20;

               for (He var28 : var23.wB()) {
                  if (var28 != this) {
                     var28.FE();
                  }
               }
            }
         }

         return super.a(var1, var2, var3, var4);
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      return this.H(var1, var2);
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      float var4 = 5.0F;
      float var5 = this.y + this.height / 4.0F + var4;
      float var6 = this.y + this.height / 2.0F + var4;
      float var7 = this.y + var4;
      float var8 = this.y + this.height / 1.5F + var4;
      agC var9 = db.getInstance().fC().ayj().gc(this.aiS);
      if (var9 == null) {
         return false;
      } else {
         for (ahE var11 : var9.getPaths()) {
            for (ahD var13 : var11.aAX()) {
               float var14 = this.x + (float)var13.getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
               float var15;
               if (var13.aAV().contains(agD.bdX)) {
                  var15 = var6;
               } else {
                  var15 = var5;
               }

               if (Math.abs(var14 - var1) < var4 && Math.abs(var15 - var2) < var4) {
                  Object var16;
                  if (var13.aAV().contains(agD.bdY)) {
                     var16 = new uj(this.Ow, var9, var9.aAo(), var13);
                  } else if (var13.aAV().contains(agD.bdX)) {
                     var16 = new uk(this.Ow, var9, var9.aAn(), var13);
                  } else {
                     var16 = new ui(this.Ow, var9, var9.aAo(), var13);
                  }

                  this.FE();
                  this.aiP = false;
                  db.getInstance().fI().d((yM)var16, true);
                  return true;
               }
            }
         }

         for (ahC var19 : var9.aBj()) {
            float var21 = this.x + (float)var19.getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
            if (Math.abs(var21 - var1) < var4 && Math.abs(var7 - var2) < var4) {
               this.FE();
               this.aiP = false;
               db.getInstance().fI().d(new ua(this.Ow, var19), true);
               return true;
            }
         }

         for (Pair var20 : var9.aBk()) {
            float var22 = this.x + (float)((agT)var20.getA()).getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
            float var23 = this.x + (float)((agT)var20.getB()).getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
            if (Math.abs(var22 - var1) < var4 && Math.abs(var8 - var2) < var4 || Math.abs(var23 - var1) < var4 && Math.abs(var8 - var2) < var4) {
               this.FE();
               this.aiP = false;
               db.getInstance().fI().d(new tZ((agT)var20.getA()), true);
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean d(char var1, int var2) {
      agC var3 = db.getInstance().fC().ayj().gc(this.aiS);
      if (this.Fz() != null && var2 == db.jG.j(Xv.a.KEY_DELETE)) {
         if (this.Fz() instanceof ahD) {
            ahD var8 = (ahD)this.Fz();
            if (var8.aAV().contains(agD.bdX)) {
               var3.b(var3.aAn(), var8);
            } else {
               var3.b(var3.aAo(), var8);
            }
         } else if (this.Fz() instanceof ahC) {
            ahC var7 = (ahC)this.Fz();
            var3.aBj().remove(var7);
         } else if (this.Fz() instanceof agT) {
            List var4 = var3.aBk();

            for (int var5 = 0; var5 < var4.size(); var5++) {
               if (((agT)((Pair)var4.get(var5)).getA()).equals(this.Fz()) || ((agT)((Pair)var4.get(var5)).getB()).equals(this.Fz())) {
                  Pair var6 = (Pair)var4.get(var5);
                  agV.a(((agT)var6.getA()).aAB());
                  var4.remove(var5);
               }
            }
         }

         this.FE();
         this.aiP = false;
      }

      return super.d(var1, var2);
   }

   private void g(IR var1) {
      float var2 = this.aeR - this.aeQ - 0.1F * (this.aeR - this.aeQ) / this.width;
      float var3 = (float)Math.ceil(var2 / 100.0F);
      float var4 = var2 / var3;
      int var5 = (int)Math.floor(var4);
      float var6 = this.width / var4;
      int var7 = (int)this.aeQ;
      float var8 = 0.0F;
      gM var9 = this.nv();
      Jm var10 = var9.om();

      for (int var11 = 0; var11 <= var5; var11++) {
         float var12 = var11 % 5 == 0 ? 3.0F : 5.0F;
         if (var8 < this.width) {
            gI.a(this.x + var8, this.y + this.height - this.height / var12, 2.0F, this.height / var12, var1.HH().getColor());
         }

         if (this.aiR && var11 % 5 == 0) {
            String var13 = String.format(Locale.ROOT, "%02d:%02d", var7 / 60, var7 % 60);
            float var14 = db.customFontManager.a(var10.Jj(), var10.Ji(), var13);
            db.customFontManager
               .a(
                  this.Hv,
                  this.Wf,
                  this.XI.get(var11 / 5),
                  var10.Jj(),
                  this.x + var8 - var14 * 0.5F,
                  this.y - var10.Ji() / 2.0F,
                  var10.Ji(),
                  var13,
                  MO.DESCENT,
                  MO.ASCENT,
                  255,
                  255,
                  255,
                  255
               );
         }

         var7 = (int)(var7 + var3);
         var8 += var6;
      }
   }

   private void Fy() {
      float var1 = this.y + this.height / 4.0F;
      float var2 = this.y + this.height / 2.0F;
      float var3 = this.y;
      float var4 = this.y + this.height / 1.5F;
      float var5 = this.width / (this.aeR - this.aeQ);
      float var6 = 10.0F;
      agC var7 = db.getInstance().fC().ayj().gc(this.aiS);
      if (var7 != null) {
         db.iW.adZ();
         db.iW.adT();

         for (ahD var9 : var7.aAo().aAX()) {
            aCN var10 = var9.aAV().contains(agD.bdY) ? new aCN(-13421569) : new aCN(-15994324);
            float var11 = (float)var9.getTime() / 1000.0F;
            if (var11 >= this.aeQ && var11 <= this.aeR) {
               aCN var12;
               if (this.c(var9)) {
                  var12 = new aCN().K(var10).dL(0.5F);
               } else {
                  var12 = var10;
               }

               float var13 = this.x + (var11 - this.aeQ) * var5 - var6 / 2.0F;
               gI.a(var13, var1, var6, var6, var12, gP.xd);
            }
         }

         sA var20 = (sA)this.Hv;
         Hq var21 = var20.wA();
         float var22 = var21.getWidth() / (var21.Gp() - var21.Gq());
         GL11.glEnable(2848);
         db.iW.ci(2.0F);

         for (ahD var26 : var7.aAn().aAX()) {
            aCN var29 = new aCN(-15994324);
            aCN var14;
            if (this.c(var26)) {
               var14 = new aCN().K(var29).dL(0.5F);
            } else {
               var14 = var29;
            }

            float var15 = (float)var26.getTime() / 1000.0F;
            float var16 = var26.d(agD.bdX).orElse((int)var15).intValue() / 1000.0F;
            if (var15 >= this.aeQ && var15 <= this.aeR) {
               float var17 = this.x + (var15 - this.aeQ) * var5 - var6 / 2.0F;
               gI.a(var17, var2, var6, var6, var14, gP.xe);
               float var18 = XG.v(
                  var21.getX() + (var16 - var21.Gq()) * var22 - var6 / 2.0F, 0.0F, var21.getX() + (var21.Gp() - var21.Gq()) * var22 - var6 / 2.0F
               );
               db.iW.aen();
               db.ja.a(3, Wf.a.POSITION_COLOR);
               db.ja.A(var17 + 5.0F, this.y + 5.0F, 0.0).B(1.0F, 0.0F, 0.0F, 1.0F).endVertex();
               db.ja.A(var17 + 5.0F, this.y, 0.0).B(1.0F, 0.0F, 0.0F, 1.0F).endVertex();
               db.ja.A(var18 + var5 / 2.0F, var21.getY() + var21.getHeight(), 0.0).B(1.0F, 0.0F, 0.0F, 1.0F).endVertex();
               db.ja.A(var18 + var5 / 2.0F, var21.getY(), 1.0).B(1.0F, 0.0F, 0.0F, 1.0F).endVertex();
               db.ja.RH();
               db.iW.aem();
            }
         }

         db.iW.ci(1.0F);
         GL11.glDisable(2848);

         for (ahC var27 : var7.aBj()) {
            aCN var30 = new aCN(-65536);
            aCN var32;
            if (this.c(var27)) {
               var32 = new aCN().K(var30).dL(0.5F);
            } else {
               var32 = var30;
            }

            float var34 = (float)var27.getTime() / 1000.0F;
            if (var34 >= this.aeQ && var34 <= this.aeR) {
               float var36 = this.x + (var34 - this.aeQ) * var5 - var6 / 2.0F;
               gI.a(var36, var3, var6, var6, var32, gP.xc);
            }
         }

         Wf var25 = db.ja;
         db.iW.ci(2.0F);

         for (Pair var31 : var7.aBk()) {
            float var33 = -1.0F;
            float var35 = -1.0F;
            aCN var37 = ((agT)var31.getA()).getColor();
            aCN var38;
            if (!this.c((ahF)var31.getA()) && !this.c((ahF)var31.getB())) {
               var38 = var37;
            } else {
               var38 = new aCN().K(var37).dL(0.5F);
            }

            float var39 = (float)((agT)var31.getA()).getTime() / 1000.0F;
            if (var39 >= this.aeQ && var39 <= this.aeR) {
               var33 = this.x + (var39 - this.aeQ) * var5 - var6 / 2.0F;
               gI.a(var33, var4, var6, var6, var38, gP.xc);
            }

            float var19 = (float)((agT)var31.getB()).getTime() / 1000.0F;
            if (var19 >= this.aeQ && var19 <= this.aeR) {
               var35 = this.x + (var19 - this.aeQ) * var5 - var6 / 2.0F;
               gI.a(var35, var4, var6, var6, var38, gP.xc);
            }

            if (var33 != -1.0F) {
               db.iW.aen();
               var25.a(1, Wf.a.POSITION_COLOR);
               var25.A(var33 + 1.0F, var4 + 5.0F, 1.0).B(var38.bqZ(), var38.bra(), var38.brb(), var38.getAlpha()).endVertex();
               var25.A(var35 + 1.5, var4 + 5.0F, 1.0).B(var38.bqZ(), var38.bra(), var38.brb(), var38.getAlpha()).endVertex();
               var25.RH();
               db.iW.aem();
            }
         }

         db.iW.ci(1.0F);
      }
   }

   private ahF Fz() {
      return this.aiQ.size() != 0 ? this.aiQ.get(0) : null;
   }

   private void a(ahF var1) {
      if (db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_LCONTROL))) {
         if (!this.aiQ.contains(var1)) {
            this.aiQ.add(var1);
         }
      } else {
         this.aiQ.clear();
         this.aiQ.add(var1);
      }
   }

   private void b(ahF var1) {
      this.aiQ.add(var1);
   }

   private boolean c(ahF var1) {
      return this.aiQ.contains(var1);
   }

   private boolean isSingular() {
      return this.aiQ.size() == 1;
   }

   public void FA() {
      aiN = Math.min(this.aeR * 3.0F, this.Vq);
      this.D(0.0F, aiN);
   }

   public void FB() {
      aiN = Math.max(this.aeR / 3.0F, 1.0F);
      this.D(0.0F, aiN);
   }

   public float FC() {
      return this.Vq;
   }

   public float FD() {
      return this.Ow;
   }

   public void aJ(float var1) {
      this.Ow = var1;
   }

   public void FE() {
      this.aiQ.clear();
   }

   public List<ahF> FF() {
      return this.aiQ;
   }

   public He cs(boolean var1) {
      this.aiR = var1;
      return this;
   }

   public ahD FG() {
      return this.Fz() instanceof ahD && !((ahD)this.Fz()).aAV().contains(agD.bdX) ? (ahD)this.Fz() : null;
   }

   public ahD FH() {
      return this.Fz() instanceof ahD && ((ahD)this.Fz()).aAV().contains(agD.bdX) ? (ahD)this.Fz() : null;
   }

   public ahC FI() {
      return this.Fz() instanceof ahC ? (ahC)this.Fz() : null;
   }

   public agT FJ() {
      return this.Fz() instanceof agT ? (agT)this.Fz() : null;
   }

   public String FK() {
      return this.aiS;
   }
}
