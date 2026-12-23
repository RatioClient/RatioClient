package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class yM {
   private static final Logger LOGGER = LogManager.getLogger(yM.class);
   public static int TF = 0;
   private final List<yO> TG = new CopyOnWriteArrayList<>();
   private final List<zu<?>> elements = new ArrayList<>();
   private final CZ TH;
   private int lastDisplayWidth;
   private int lastDisplayHeight;
   private Class<? extends yM> TI;
   private yM TJ;
   private boolean sz;
   private boolean TK = true;
   private boolean TL = true;
   private boolean TM = true;
   private boolean TN = true;
   private boolean TO = true;
   private boolean TP = false;
   private boolean panorama = false;
   private boolean TQ = true;
   private boolean Ru = false;
   private boolean TR = false;
   private boolean TS = false;
   private final zg TT = new zg();
   private zj TU = new zk();
   private final Map<Integer, zj> TV = new HashMap<>();
   protected IR TW;
   private adM<yM> TX;
   private zu<?> TY = null;
   private String Ei = null;
   private final Map<Integer, JW> TZ = new HashMap<>();
   private int Ua = 1;
   private int Ub = 1;
   private zE Uc;
   private boolean Ud;
   private boolean Ue;
   private boolean Uf = false;
   private boolean Ug = false;
   private yV Uh;
   private yV Ui;
   private boolean Uj = false;
   private boolean Uk = false;
   private boolean Ul = false;
   private int Um;
   private boolean Un;

   public yM() {
      this(db.getInstance().fI().zX().HX());
   }

   public yM(IR var1) {
      this.TW = var1;
      this.TH = new CZ(this, 2);
   }

   public void init() {
      for (zu var2 : this.elements) {
         this.o(var2);
      }
   }

   public void o(zu<?> var1) {
      var1.k(this);

      for (zu var3 : var1.getChildren()) {
         this.o(var3);
      }
   }

   public void zo() {
      if (!this.Ud && this.Uf) {
         ListIterator var1 = this.TG.listIterator(this.TG.size());
         boolean var2 = false;

         while (var1.hasPrevious()) {
            yO var3 = (yO)var1.previous();
            var2 = var3.aZ(var2);
         }
      }
   }

   public void render() {
      if (!this.Ud) {
         if (this.Ue) {
            this.Ue = false;
         } else {
            if (!this.TQ) {
               gI.te.JO().cS(false);
               gI.te.JN().cS(false);
            }

            if (this.panorama) {
               db.iW.aes();
               db.iY.afo().bM(db.minecraft.UH(), db.minecraft.UI());
               db.iY.afo().h(db.minecraft.kY(), db.minecraft.kZ(), db.minecraft.UR().ake());
               db.iW.aet();
            }

            this.aE(false);
            this.qr();
            int var1 = 0;
            if (this.sz) {
               for (yO var3 : this.TG) {
                  if (var1 == this.TH.Dm()) {
                     this.TH.update();
                  }

                  byte var4 = 10;
                  net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, var4);
                  gI.tc += var4;
                  zj var5 = this.TV.get(var1);
                  if (var5 != null) {
                     db.getInstance().fI().a(this, var5);
                  }

                  var3.c(this);
                  boolean var6 = db.getInstance().fr().is1_17AndUp();
                  if (!var6) {
                     db.iW.aes();
                     GL11.glLoadIdentity();
                  }

                  if (this.sz) {
                     gI.ny();
                     db.customFontManager.a(db.customFontManager.a(this, var1));
                  }

                  if (!var6) {
                     db.iW.aet();
                  }

                  var1++;
               }
            }

            if (!this.TQ) {
               gI.te.JO().cS(true);
               gI.te.JN().cS(true);
            }
         }
      }
   }

   public boolean zp() {
      if (this.TY == null) {
         return false;
      } else {
         gI.c(this.TY.x, this.TY.y, this.TY.width, this.TY.height, 1.0F, new aCN(-65536));
         short var1 = 400;
         int var2 = db.minecraft.UI();
         int var3 = db.minecraft.UH() - var1;
         byte var4 = 0;
         if (db.minecraft.UH() - var1 < db.getInstance().fI().Ae().getX()) {
            var3 = 0;
         }

         gI.a((float)var3, (float)var4, (float)var1, (float)var2, new aCN(-16777216));
         gI.ny();
         int var5 = 10;
         db.customFontManager
            .a(MT.OPEN_SANS_BOLD, (float)(var3 + 10), (float)(var4 + var5), 12.0F, "Element: " + this.TY.getClass().getSimpleName(), 255, 255, 255, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 10), (float)(var4 + var5), 12.0F, "Layer: " + this.TY.getLayer(), 255, 255, 255, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 10), (float)(var4 + var5), 12.0F, "Computed: ", 255, 255, 255, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Real X: " + this.TY.x, 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Real Y: " + this.TY.y, 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Fixed X: " + this.TY.nt(), 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Fixed Y: " + this.TY.nu(), 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "X: " + this.TY.ni().KA(), 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Y: " + this.TY.nj().KA(), 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Real Width: " + this.TY.width, 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Real Height: " + this.TY.height, 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Hidden: " + this.TY.isHidden(), 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Fully Scissored: " + this.TY.AX(), 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Parent Element: " + this.TY.Bd(), 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager
            .a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Registered To Menu: " + this.TY.isRegistered(), 114, 168, 129, 255);
         var5 += 15;
         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, "Layer: " + this.TY.getLayer(), 114, 168, 129, 255);
         var5 += 15;

         for (String var7 : this.TY.nv().oG()) {
            db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, var7, 114, 168, 129, 255);
            var5 += 15;
         }

         List var30 = this.TY.getClasses();
         if (var30.size() > 0) {
            db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 10), (float)(var4 + var5), 12.0F, "Classes: ", 255, 255, 255, 255);
            var5 += 15;
            ListIterator var31 = var30.listIterator(var30.size());

            while (var31.hasPrevious()) {
               String var8 = (String)var31.previous();
               gM var9 = this.TW.cB(var8);
               if (var9 != null) {
                  db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 10), (float)(var4 + var5), 12.0F, " - " + var8, 255, 255, 255, 255);
                  var5 += 15;

                  for (String var11 : var9.oG()) {
                     db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 40), (float)(var4 + var5), 12.0F, var11, 163, 155, 132, 255);
                     var5 += 15;
                  }
               }
            }
         } else {
            db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 10), (float)(var4 + var5), 12.0F, "No classes linked", 255, 255, 255, 255);
            var5 += 15;
         }

         db.customFontManager.a(MT.OPEN_SANS_BOLD, (float)(var3 + 10), (float)(var4 + var5), 12.0F, "Children:", 255, 255, 255, 255);
         var5 += 15;

         for (zu var33 : this.TY.getChildren()) {
            db.customFontManager
               .a(MT.OPEN_SANS_BOLD, (float)(var3 + 10), (float)(var4 + var5), 12.0F, " - " + var33.getClass().getSimpleName(), 255, 255, 255, 255);
            var5 += 15;
         }

         return true;
      }
   }

   public void aE(boolean var1) {
      dF var2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      boolean var3 = var2.getBackgroundBlur().booleanValue() || this.TT.AC();
      if (this.TT.isEnabled()) {
         zh var4 = db.getInstance().fI().zY();
         yQ var5 = db.getInstance().fI();
         if (this.TT.isOverlay() == var1) {
            if (var3 && var4 != null) {
               int var6 = db.minecraft.UH();
               int var7 = db.minecraft.UI();
               int var8 = 0;
               int var9 = 0;
               int var10 = var6;
               int var11 = var7;
               float var12 = 2.0F;
               if (this.TT.AB()) {
                  var8 = this.TT.getX();
                  var9 = this.TT.getY();
                  var10 = this.TT.getWidth();
                  var11 = this.TT.getHeight();
                  var12 = this.TT.getRadius();
               }

               boolean var13 = db.minecraft.Vv().getId() == -1 || db.minecraft.Vv().getId() == 0 || WF.aic() || WF.aie();
               if (var4.AD() && !var13) {
                  var4.b(db.minecraft.Vv().getId(), 0, 0, var6, var7);
                  var4.an(var12);
                  var4.c(db.minecraft.Vv().getId(), var8, var9, var10, var11);
               } else {
                  var4.a(var12, var8, var9, var10, var11);
               }
            } else if (!var3) {
               var5.a(this, this.TU);
            } else {
               var5.f(-1L);
            }
         }
      }
   }

   protected void qr() {
      if (this.TN && this.TW.HI().isTrue()) {
         gI.a(0.0F, 0.0F, (float)db.minecraft.UH(), (float)db.minecraft.UI(), this.TW.HJ());
      }
   }

   private void J(boolean var1) {
      for (yO var3 : this.TG) {
         var3.J(var1);
      }
   }

   public void tick() {
      this.Uf = true;
      this.Um++;
      if (this.panorama) {
         db.iY.afo().bpN();
      }

      for (yO var2 : this.TG) {
         var2.tick();
      }

      this.TW.om().getTextColor().awq();
      if (this.Uj && !this.zE()) {
         this.close();
      }
   }

   public void I(int var1, int var2) {
      boolean var3 = this.lastDisplayWidth != 0 && this.lastDisplayWidth != var1 || this.lastDisplayHeight != 0 && this.lastDisplayHeight != var2;
      this.lastDisplayWidth = var1;
      this.lastDisplayHeight = var2;

      for (zu var5 : this.elements) {
         if (var3) {
            for (yO var7 : this.TG) {
               var7.no();
            }

            var5.invalidateSizes();
         }

         var5.init();
         int var8 = 0;

         while (!var5.AQ()) {
            var5.no();
            if (++var8 == 20) {
               HashSet var9 = new HashSet();
               var5.d(var9);
               db.jp.b(new yN(this, var9), 100L);
               return;
            }
         }

         var5.setPositions();
      }
   }

   public boolean p(int var1, int var2, int var3) {
      if (!this.Ud && this.Uf) {
         ListIterator var4 = this.TG.listIterator(this.TG.size());

         while (var4.hasPrevious()) {
            yO var5 = (yO)var4.previous();
            if (var5.a(var1, var2, var3, Kd.a.PRESS)) {
               return true;
            }

            if (this.Uc != null) {
               return false;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean e(int var1, int var2, boolean var3) {
      ListIterator var4 = this.TG.listIterator(this.TG.size());

      while (var4.hasPrevious()) {
         yO var5 = (yO)var4.previous();
         if (var5.e(var1, var2, var3)) {
            var3 = true;
         }

         if (this.Uc != null) {
            return var3;
         }
      }

      if (yQ.UC) {
         this.zK();
      }

      return var3;
   }

   public boolean aj(int var1) {
      if (!this.Ud && this.Uf) {
         ListIterator var2 = this.TG.listIterator(this.TG.size());

         while (var2.hasPrevious()) {
            yO var3 = (yO)var2.previous();
            if (var3.aj(var1)) {
               return true;
            }

            if (this.Uc != null) {
               return false;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean a(char var1, int var2, boolean var3, boolean var4) {
      if (!this.Ud && this.Uf) {
         if (yQ.UC && this.TY != null) {
            Xv.a var5 = db.jG.dL(var2);
            if (db.jG.l(var5) && var3 && this.TY.Bd() != null) {
               this.TY = this.TY.Bd();
               if (this.TY instanceof net.badlion.a.zw) {
                  this.TY = this.TY.Bd();
               }
            }

            if (SystemUtils.IS_OS_MAC_OSX && var5 == Xv.a.KEY_LWIN && var3 && this.TY.Bd() != null) {
               this.TY = this.TY.Bd();
               if (this.TY instanceof net.badlion.a.zw) {
                  this.TY = this.TY.Bd();
               }
            }

            if (db.jG.m(var5) && this.TY.getChildren().size() > 0) {
               this.TY = this.TY.getChildren().get(0);
            }

            if (db.jG.n(var5) && var3 && this.TY.Bd() != null) {
               List var6 = this.TY.Bd().getChildren();
               if (var6.size() > 0) {
                  int var7 = var6.indexOf(this.TY) + 1;
                  if (var7 >= var6.size()) {
                     var7 = 0;
                  }

                  this.TY = (zu<?>)var6.get(var7);
               }
            }
         }

         ListIterator var8 = this.TG.listIterator(this.TG.size());

         while (var8.hasPrevious()) {
            yO var9 = (yO)var8.previous();
            if (var9.a(var1, var2, var3, var4)) {
               return true;
            }

            if (this.Uc != null) {
               return false;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean H(int var1, int var2) {
      for (zu var4 : this.elements) {
         if (var4.H(var1, var2)) {
            return true;
         }
      }

      return false;
   }

   public gG.a B(int var1, int var2) {
      if (!this.Ud && this.Uf) {
         if (this.TH.isDragging()) {
            boolean var6 = this.TH.Dl().Dt() != null;
            return var6 ? gG.a.MOVE_DROP : gG.a.INVALID;
         } else {
            ListIterator var3 = this.TG.listIterator(this.TG.size());

            while (var3.hasPrevious()) {
               yO var4 = (yO)var3.previous();
               gG.a var5 = var4.B(var1, var2);
               if (var5 != null) {
                  return var5;
               }

               if (this.Uc != null) {
                  return null;
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   protected void open() {
      TF++;
      this.oZ();
      db.getInstance().fI().h(this);
      this.sz = true;
      this.Uf = false;
      this.zr();
      this.J(true);
      if (this.Uh != null) {
         for (zu var2 : this.elements) {
            var2.c(this.Uh);
         }

         this.Uh.start();
      }
   }

   protected void oT() {
   }

   public void oZ() {
      if (this.TK && db.minecraft.US() == null) {
         boolean var1 = yQ.Ai();
         db.minecraft.k(db.jd.abP().acM());
         yQ.bc(var1);
      }

      if (db.minecraft.US() instanceof Ws) {
         ((Ws)db.minecraft.US()).aG(this.TL);
      }
   }

   public void Y(boolean var1) {
   }

   public final void close() {
      this.close(false);
   }

   public void close(boolean var1) {
      db.getInstance().fI().i(this);
      db.customFontManager.l(this);
      this.sz = false;
      if (var1) {
         if (this.TI != null) {
            db.getInstance().fI().k(this.TI);
         } else if (this.TJ != null) {
            db.getInstance().fI().f(this.TJ);
         }
      }

      this.J(false);
      if (this.TX != null) {
         this.TX.accept(this);
      }

      for (zu var3 : this.elements) {
         var3.nQ();
      }

      if (this.Ub != this.Ua) {
         db.getInstance().fB();
      }
   }

   public final void zq() {
      this.aF(false);
   }

   public void aF(boolean var1) {
      if (db.getInstance().fu().hK().isFalse()) {
         this.close(false);
      } else {
         if (this.Ui != null) {
            for (zu var3 : this.elements) {
               var3.c(this.Ui);
            }

            this.Ui.start();
         }

         this.Uj = true;
         if (var1) {
            if (this.TI != null) {
               db.getInstance().fI().k(this.TI);
            } else if (this.TJ != null) {
               db.getInstance().fI().f(this.TJ);
            }
         }
      }
   }

   public boolean isClosed() {
      return !this.sz;
   }

   public void p(zu<?> var1) {
      this.elements.add(var1);
   }

   public void c(zu<?>... var1) {
      for (zu var5 : var1) {
         this.p(var5);
      }
   }

   public void a(int var1, Kc var2, Kd var3) {
      this.aA(var1).a(var2, var3);
   }

   public void b(int var1, Kc var2, Kd var3) {
      this.aA(var1).b(var2, var3);
   }

   public List<zu<?>> getElements() {
      return this.elements;
   }

   private yO aA(int var1) {
      if (this.TG.size() <= var1) {
         for (int var2 = this.TG.size(); var2 <= var1; var2++) {
            this.TG.add(new yO());
         }
      }

      return this.TG.get(var1);
   }

   public void zr() {
      if (this.TZ.size() > 0) {
         Map var1 = db.getInstance().fu().hB();
         Integer var2 = (Integer)var1.get(this.Ei);
         if (var2 == null) {
            var2 = 0;
         }

         this.Ua = var2;
         this.Ub = this.Ua + 1;
         this.zL();
      }
   }

   public IR zs() {
      return this.TW;
   }

   public void g(Class<? extends yM> var1) {
      this.TI = var1;
   }

   public void b(yM var1) {
      this.TJ = var1;
   }

   public boolean zt() {
      return this.TM;
   }

   public void aG(boolean var1) {
      this.TL = var1;
   }

   public boolean zu() {
      return this.TL;
   }

   public void aH(boolean var1) {
      this.TK = var1;
   }

   public boolean zv() {
      return this.TK;
   }

   public void aI(boolean var1) {
      this.TM = var1;
   }

   public void aJ(boolean var1) {
      this.TN = var1;
   }

   public void aK(boolean var1) {
      this.TO = var1;
   }

   public boolean zw() {
      return this.TO;
   }

   public void aL(boolean var1) {
      this.TP = var1;
   }

   public boolean zx() {
      return this.TP;
   }

   public void aM(boolean var1) {
      this.TT.be(var1);
   }

   public zg zy() {
      return this.TT;
   }

   public void a(zj var1) {
      this.TU = var1;
   }

   public zj zz() {
      return this.TU;
   }

   public boolean yR() {
      return this.panorama;
   }

   public void aN(boolean var1) {
      this.panorama = var1;
   }

   public void aO(boolean var1) {
      this.TQ = var1;
   }

   public boolean zA() {
      return this.TQ;
   }

   public void aP(boolean var1) {
      this.Ru = var1;
   }

   public boolean zB() {
      return this.Ru;
   }

   public void a(yV var1) {
      this.Uh = var1;
   }

   public void b(yV var1) {
      this.Ui = var1;
   }

   public void aQ(boolean var1) {
      this.Uk = var1;
   }

   public boolean zC() {
      return this.Uk;
   }

   public void aR(boolean var1) {
      this.Ul = var1;
   }

   public boolean zD() {
      return this.Ul;
   }

   private boolean zE() {
      boolean var1 = false;

      for (zu var3 : this.elements) {
         if (var3.Bk()) {
            var1 = true;
            break;
         }
      }

      return var1;
   }

   public void focus() {
      db.getInstance().fI().j(this);
   }

   public void zF() {
      yQ var1 = db.getInstance().fI();
      if (var1.Ab() == this) {
         var1.j(null);
      }
   }

   public CZ zG() {
      return this.TH;
   }

   public yM zH() {
      return this.TJ;
   }

   public Class<? extends yM> zI() {
      return this.TI;
   }

   public void b(adM<yM> var1) {
      this.TX = var1;
   }

   public void zJ() {
      this.TW = db.getInstance().fI().zX().HX();

      for (zu var2 : this.elements) {
         var2.zJ();
      }
   }

   private void zK() {
      this.TY = null;
      JD var1 = db.getInstance().fI().Ae();

      for (yO var3 : this.TG) {
         zu var4 = var3.O(var1.getX(), var1.getY());
         if (var4 != null) {
            if (var4 instanceof net.badlion.a.zw) {
               var4 = var4.Bd();
            }

            this.TY = var4;
         }
      }
   }

   public void bQ(String var1) {
      this.Ei = var1;
   }

   public void a(int var1, JW var2) {
      if (this.Ei == null) {
         throw new RuntimeException("Register Menu Name first!");
      } else if (var2.BP() == null) {
         LOGGER.info("Registered info popup on null element!");
      } else {
         this.TZ.put(var1, var2);
      }
   }

   private void zL() {
      JW var1 = this.TZ.get(this.Ub);
      if (var1 != null) {
         this.Uc = new zE(var1, this.Ub - this.Ua, this.TZ.size() - this.Ua);
         this.Uc.g(this.TG.size(), true);
         this.p(this.Uc);
         this.Uc.k(this);
         this.Uc.bm(true);
         zk var2 = new zk();
         var2.bi(true);
         var2.a(new zl(this.Uc), false);
         var2.a(new zl(var1.BP(), 10.0F, 5.0F), false);
         this.TV.put(this.Uc.getLayer(), var2);
      }
   }

   public void aB(int var1) {
      Map var2 = db.getInstance().fu().hB();
      Integer var3 = (Integer)var2.get(this.Ei);
      if (var3 == null) {
         var3 = 0;
      }

      if (this.Ub > var3) {
         var2.put(this.Ei, this.Ub);
      }

      this.getElements().remove(this.Uc);
      this.Uc.rE();
      this.TV.remove(this.Uc.getLayer());
      this.Uc = null;
      this.Ub += var1;
      this.zL();
   }

   public boolean zM() {
      return this.Ud;
   }

   public void aS(boolean var1) {
      this.Ud = var1;
   }

   public void aT(boolean var1) {
      this.Ug = var1;
   }

   public boolean zN() {
      return this.Ug;
   }

   public void aU(boolean var1) {
      this.Ue = var1;
   }

   public boolean tj() {
      return true;
   }

   public boolean tk() {
      return true;
   }

   public boolean rB() {
      return true;
   }

   public int zO() {
      return this.Um;
   }

   public void aV(boolean var1) {
      this.Un = var1;
   }

   public boolean zP() {
      return this.Un;
   }

   public void aW(boolean var1) {
      this.TR = var1;
   }

   public boolean zQ() {
      return this.TR;
   }

   public void aX(boolean var1) {
      this.TS = var1;
   }

   public boolean zR() {
      return this.TS;
   }

   public yM aY(boolean var1) {
      for (zu var3 : this.elements) {
         var3.bk(var1);
      }

      return this;
   }

   public boolean isOpen() {
      return this.sz;
   }

   public static enum a {
      SCALING,
      FIXED_1080;
   }
}
