package net.badlion.a;
import mc.*;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public class yQ {
   private static final aCN UB = new aCN(Integer.MIN_VALUE);
   private static final Logger LOGGER = LogManager.getLogger(yQ.class);
   public static boolean UC = false;
   private static boolean UD = false;
   private static boolean Sb = false;
   private final Map<Class<? extends yM>, Long> UE = new HashMap<>();
   private final aCN backdropColor = new aCN();
   private final JD UF = new JD();
   private final List<yM> UG = new CopyOnWriteArrayList<>();
   private final Deque<yM> UH = new ConcurrentLinkedDeque<>();
   private iq UJ;
   private final IS UK;
   private final zf UL;
   private zh js;
   private Nd UM;
   private zu<?> UN;
   private boolean UO = false;
   private long UQ = -1L;
   public boolean UR;
   private boolean US = false;

   public yQ() {
      this.UK = new IS();
      this.UL = new zf();
   }

   public void init() {
      yk.yZ();
      this.UK.init();
      this.UJ = new iq();
      this.UJ.open();
      this.UJ.oT();
   }

   public void registerKeybinds(Yr var1) {
      this.a(var1, lQ.class, LC.b("Global Search"), db.getInstance().fu().ht());
      var1.a(new gn(LC.b("BLC Menu's"), LC.b("BLC Chat"), db.getInstance().fu().hu(), new yR(this)));
      var1.a(
         new gn(
            LC.b("BLC Menu's"),
            LC.b("Data Pack Editor"),
            db.getInstance().fu().iw(),
            var1x -> var1x && db.getInstance().fr().is1_16AndUp() && db.minecraft.Vt() ? this.h(kW.class) : false
         )
      );
   }

   public void zS() {
      for (yM var2 : this.UG) {
         var2.zo();
      }
   }

   public void render() {
      if (net.badlion.clientcommon.cef.b.enabled()) {
         net.badlion.clientcommon.cef.b.gB().gC();
      }

      Sb = true;
      if (this.js == null) {
         if (!db.iW.aeA() && !db.iW.aeH()) {
            this.js = new zh(null);
         } else {
            this.UM = db.jm.ax(db.minecraft.UH(), db.minecraft.UI());
            this.js = new zh(this.UM.getId());
         }
      }

      int var1 = Math.max(1, db.minecraft.UH());
      int var2 = Math.max(1, db.minecraft.UI());
      boolean var3 = db.getInstance().fr().is1_17AndUp();
      boolean var4 = aKq.bDS();
      this.zT();
      if (!var3) {
         GL11.glViewport(0, 0, var1, var2);
      }

      net.badlion.clientcommon.util.aF.matrixMode(5889);
      net.badlion.clientcommon.util.aF.glPushMatrix(false);
      net.badlion.clientcommon.util.aF.identity();
      net.badlion.clientcommon.util.aF.glOrtho(0.0F, var1, var2, 0.0F, 1000.0F, 3500.0F);
      net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
      net.badlion.clientcommon.util.aF.matrixMode(5888);
      net.badlion.clientcommon.util.aF.identity();
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.identity(false);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, -1900.0F);
      if (var4) {
         gI.tb = true;
         gI.tc = -1900.0F;
      }

      mk var5 = this.r(mk.class);

      try {
         db.iW.adZ();
         db.iW.adT();
         db.iW.adY();
         boolean var6 = true;

         for (yM var20 : this.UG) {
            if ((var5 == null || var5.rz() || var20 instanceof mk) && !var20.equals(this.UJ) && this.UH.peek() != var20) {
               net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 10.0F);
               gI.tc += 10.0F;
               var20.render();
               if (!var20.rB()) {
                  var6 = false;
               }
            }
         }

         yM var19 = this.UH.peek();
         if (var19 != null) {
            net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 10.0F);
            gI.tc += 10.0F;
            var19.render();
            if (!var19.rB()) {
               var6 = false;
            }
         }

         if (var6) {
            net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 10.0F);
            gI.tc += 10.0F;
            this.UJ.render();
         }

         yM var21 = this.UG.get(this.UG.size() - 1);
         if (!(var21 instanceof hX) && !(var21 instanceof yc)) {
            this.UL.AA();
         } else {
            this.UL.render();
         }

         if (UC) {
            if (var19 != null) {
               var19.zp();
            } else {
               ListIterator var22 = this.UG.listIterator(this.UG.size());

               while (var22.hasPrevious()) {
                  yM var10 = (yM)var22.previous();
                  if (var10.zp()) {
                     break;
                  }
               }
            }
         }
      } catch (OutOfMemoryError var15) {
         throw var15;
      } catch (Throwable var16) {
         LOGGER.error("Error rendering menus : " + var16.getMessage(), var16);
         ArrayList var7 = new ArrayList();

         for (yM var9 : this.zZ()) {
            var7.add(var9.getClass().getName());
         }

         db.jZ = db.jZ + "\nmenus: " + Joiner.on(",").join(var7);
         throw var16;
      } finally {
         net.badlion.clientcommon.util.aF.glPopMatrix();
         db.getInstance().eY().hg(false);
         Sb = false;
      }

      if (var4) {
         gI.tb = false;
      }

      gI.ny();
      db.customFontManager.Ls();
      net.badlion.clientcommon.util.aF.glPopMatrix();
      net.badlion.clientcommon.util.aF.matrixMode(5889, false);
      net.badlion.clientcommon.util.aF.glPopMatrix(false);
      net.badlion.clientcommon.util.aF.matrixMode(5888, false);
   }

   private void zT() {
      boolean var1 = (WF.aic() || WF.aie()) && (db.getInstance().fr().is1_8() || db.getInstance().fr().is1_12());
      boolean var2 = this.Ao();
      if (var1 && var2 && db.minecraft.Vv().adO() == -1) {
         db.minecraft.Vv().aU(db.minecraft.UH(), db.minecraft.UI());
      } else if (var1 && !var2 && db.minecraft.Vv().adO() != -1) {
         this.UR = true;
         db.minecraft.Vv().adP();
         this.UR = false;
      }
   }

   public boolean p(int var1, int var2, int var3) {
      var1 = aD(var1);
      var2 = aE(var2);
      boolean var4 = !db.minecraft.Vi();
      if (this.UJ.p(var1, var2, var3)) {
         return true;
      } else {
         yM var5 = this.UH.peek();
         if (var5 != null) {
            return var5.p(var1, var2, var3);
         } else {
            ListIterator var6 = this.UG.listIterator(this.UG.size());

            while (var6.hasPrevious()) {
               yM var7 = (yM)var6.previous();
               if (!var7.equals(this.UJ) && (var4 || var7.zw())) {
                  if (var7.p(var1, var2, var3)) {
                     return true;
                  }

                  if (var7.H(var1, var2) && !var7.zR()) {
                     return false;
                  }
               }
            }

            return false;
         }
      }
   }

   public void G(int var1, int var2) {
      var1 = aD(var1);
      var2 = aE(var2);
      this.UF.setPosition(var1, var2);
      boolean var3 = !db.minecraft.Vi();
      boolean var4 = false;
      if (var3) {
         var4 = this.UJ.e(var1, var2, false);
      }

      yM var5 = this.UH.peek();
      if (var5 != null) {
         if (var3 || var5.zw()) {
            var5.e(var1, var2, false);
         }

         var4 = true;
      }

      ListIterator var6 = this.UG.listIterator(this.UG.size());

      while (var6.hasPrevious()) {
         yM var7 = (yM)var6.previous();
         if (!var7.equals(var5) && !var7.equals(this.UJ)) {
            if ((var3 || var7.zw()) && var7.e(var1, var2, var4)) {
               var4 = true;
            }

            if (!var4 && var7.H(var1, var2) && !var7.zR()) {
               var4 = true;
            }
         }
      }

      this.P(var1, var2);
   }

   public void P(int var1, int var2) {
      if (!db.minecraft.Vi()) {
         gG.a var3 = this.UJ.B(var1, var2);
         if (var3 == null) {
            ListIterator var4 = this.UG.listIterator(this.UG.size());
            yM var5 = this.UH.peek();
            if (var5 == null) {
               while (var4.hasPrevious()) {
                  yM var6 = (yM)var4.previous();
                  if (var6.H(var1, var2) && !var6.zR()) {
                     var3 = var6.B(var1, var2);
                     break;
                  }
               }
            } else {
               var3 = var5.B(var1, var2);
            }
         }

         if (!this.US || var3 != null) {
            db.getInstance().fE().b(var3 == null ? gG.a.NORMAL : var3);
         }
      }
   }

   public void aC(int var1) {
      boolean var2 = !db.minecraft.Vi();
      boolean var3 = false;
      if (var2) {
         var3 = this.UJ.aj(var1);
      }

      if (!var3) {
         yM var4 = this.UH.peek();
         if (var4 == null) {
            ListIterator var5 = this.UG.listIterator(this.UG.size());

            while (var5.hasPrevious()) {
               yM var6 = (yM)var5.previous();
               if (!var6.equals(this.UJ) && (var2 || var6.zw()) && var6.aj(var1)) {
                  break;
               }
            }
         } else {
            var4.aj(var1);
         }
      }

      for (yM var8 : this.UG) {
         if (var8.zG() != null) {
            var8.zG().Dn();
         }
      }
   }

   public boolean a(int var1, char var2, boolean var3) {
      return this.a(var1, var2, var3, false);
   }

   public boolean a(int var1, char var2, boolean var3, boolean var4) {
      if (var3 && var1 == db.jG.j(Xv.a.KEY_ESCAPE)) {
         boolean var5 = true;
         if (this.p(nX.class)) {
            this.o(nX.class);
            return true;
         }

         if (this.UN != null && this.UN.AW().contains(Kc.KEY_PRESS)) {
            var5 = !this.UN.d(var2, var1);
         }

         if (var5) {
            this.d(true, true);
            return true;
         }
      }

      if (this.UJ.a(var2, var1, var3, var4)) {
         return true;
      } else {
         yM var8 = this.UH.peek();
         if (var8 == null) {
            ListIterator var6 = this.UG.listIterator(this.UG.size());

            while (var6.hasPrevious()) {
               yM var7 = (yM)var6.previous();
               if (!var7.equals(this.UJ) && var7.a(var2, var1, var3, var4)) {
                  return true;
               }
            }

            return false;
         } else {
            return var8.a(var2, var1, var3, var4);
         }
      }
   }

   public boolean h(Class<? extends yM> var1) {
      if (db.minecraft.kA() != null && !Ai()) {
         Wr var2 = db.minecraft.US();
         boolean var3 = db.getInstance().fr().ordinal() <= aBS.v1_12.ordinal() && db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_F3));
         if (!var3 && (var2 == null || var2 instanceof Ws)) {
            long var4 = System.currentTimeMillis();
            Long var6 = this.UE.get(var1);
            if (var6 != null && var4 < var6 + 50L) {
               return true;
            }

            if (!this.i(var1)) {
               return false;
            }

            this.n(var1);
            this.UE.put(var1, System.currentTimeMillis());
            return true;
         }
      }

      return false;
   }

   private boolean i(Class<? extends yM> var1) {
      return db.getInstance().getWrapper().getActiveModProfile().getSchematica().isEnabled()
            || !var1.equals(vP.class) && !var1.equals(vC.class) && !var1.equals(vY.class) && !var1.equals(wf.class)
         ? asw.isOnSkyblock() || !var1.equals(oG.class)
         : false;
   }

   public boolean zU() {
      for (yM var2 : this.UG) {
         if (var2.zG() != null && var2.zG().isDragging()) {
            return true;
         }
      }

      return false;
   }

   public void tick() {
      for (yM var2 : this.UG) {
         if (var2.zD()) {
            var2.oZ();
         }

         var2.tick();
      }

      this.UL.tick();
      if (this.UO) {
         this.Ad();
         this.UO = false;
      }
   }

   public yM d(yM var1) {
      return this.a(var1, false);
   }

   public yM a(yM var1, boolean var2) {
      var1.open();
      if (var2) {
         var1.focus();
      }

      LOGGER.info("Opening menu: " + var1.getClass().toString());
      var1.oT();
      return var1;
   }

   public yM e(yM var1) {
      return this.b(var1, false);
   }

   public yM j(Class<? extends yM> var1) {
      yM var2 = this.r(var1);
      if (var2 != null) {
         var2.close(false);
      }

      yM var3 = this.k(var1);
      return var3 == null ? null : var3.aY(true);
   }

   public yM b(yM var1, boolean var2) {
      yM var3 = this.r((Class<yM>)var1.getClass());
      if (var3 != null) {
         var3.close(false);
      }

      return this.a(var1, var2).aY(true);
   }

   public yM k(Class<? extends yM> var1) {
      return this.a(var1, false);
   }

   public yM a(Class<? extends yM> var1, boolean var2) {
      return this.a(var1, var2, true);
   }

   public yM a(Class<? extends yM> var1, boolean var2, boolean var3) {
      yM var4 = this.r(var1);

      try {
         if (var4 == null) {
            var4 = (yM)var1.newInstance();
            var4.open();
         } else if (var3) {
            this.UG.remove(var4);
            this.UG.add(var4);
         }

         if (var2) {
            var4.focus();
         }

         LOGGER.info("Opening menu: " + var1.toString());
         return var4;
      } catch (Exception var9) {
         LOGGER.error("Failed to open menu: " + var1.toString(), var9);
         db.jZ = db.jZ + String.format("Failed to open menu:  %s %s\n", var1, var9);
      } finally {
         if (var4 != null) {
            var4.oT();
         }
      }

      return null;
   }

   public yM f(yM var1) {
      return this.c(var1, false);
   }

   public yM c(yM var1, boolean var2) {
      return this.a(var1, var2, true);
   }

   public yM a(yM var1, boolean var2, boolean var3) {
      yM var4 = null;

      try {
         for (yM var6 : this.UG) {
            if (var6.equals(var1)) {
               var4 = var6;
            }
         }

         if (var4 == null) {
            var1.open();
            var4 = var1;
         } else if (var3) {
            this.UG.remove(var4);
            this.UG.add(var4);
         }

         if (var2) {
            var4.focus();
         }

         LOGGER.info("Opening menu: " + var1.getClass().toString());
         return var4;
      } catch (Exception var10) {
         LOGGER.error("Failed to open menu: " + var1.getClass().toString(), var10);
      } finally {
         if (var4 != null) {
            var4.oT();
         }
      }

      return null;
   }

   public void g(yM var1) {
      for (yM var3 : this.UG) {
         if (var3.getClass().equals(var1.getClass())) {
            return;
         }
      }

      this.a(var1, true);
   }

   public yM l(Class<? extends yM> var1) {
      yM var2 = this.r(var1);

      try {
         this.zW();
         if (var2 == null) {
            var2 = (yM)var1.newInstance();
            var2.open();
            LOGGER.info("Opening menu: " + var1.toString());
         }

         if (!var2.isClosed()) {
            var2.focus();
         }

         return var2;
      } catch (Exception var7) {
         LOGGER.error("Failed to open menu: " + var1.toString(), var7);
      } finally {
         if (var2 != null) {
            var2.oT();
         }
      }

      return null;
   }

   public yM d(yM var1, boolean var2) {
      try {
         this.zW();
         return this.a(var1, var2);
      } catch (Exception var4) {
         LOGGER.error("Failed to open menu: " + var1.toString(), var4);
         return null;
      }
   }

   public yM m(Class<? extends yM> var1) {
      yM var2 = this.r(var1);
      if (var2 == null) {
         return null;
      } else {
         yM var3 = null;

         try {
            int var4 = this.UG.indexOf(var2);
            var3 = (yM)var1.newInstance();
            var3.open();
            if (this.UH.contains(var2)) {
               var3.focus();
            } else {
               this.UG.remove(var3);
               this.UG.add(var4, var3);
            }

            var2.close();
         } catch (Exception var8) {
            LOGGER.error("Failed to re-open menu: " + var1.toString(), var8);
         } finally {
            if (var3 != null) {
               var3.oT();
            }
         }

         return null;
      }
   }

   public yM a(Class<? extends yM> var1, Class<? extends yM> var2) {
      yM var3 = null;

      try {
         yM var4 = this.r(var2);
         var3 = (yM)var1.newInstance();
         var3.open();
         if (var4 != null) {
            this.a(var3, var4);
         }

         LOGGER.info("Opening menu: " + var1.toString());
         return var3;
      } catch (Exception var9) {
         LOGGER.error("Failed to open menu: " + var1.toString(), var9);
      } finally {
         if (var3 != null) {
            var3.oT();
         }
      }

      return null;
   }

   public void a(yM var1, yM var2) {
      this.UG.remove(var1);
      this.UG.add(this.UG.indexOf(var2), var1);
   }

   public yM n(Class<? extends yM> var1) {
      yM var2 = this.r(var1);

      yM var3;
      try {
         if (var2 != null) {
            var2.close(false);
            this.UO = true;
            LOGGER.info("Toggling menu: " + var1.toString());
            return null;
         }

         var2 = (yM)var1.newInstance();
         var2.open();
         var3 = var2;
      } catch (Exception var7) {
         LOGGER.error("Failed to open menu: " + var1.toString(), var7);
         return null;
      } finally {
         if (var2 != null) {
            var2.oT();
         }
      }

      return var3;
   }

   public void j(int var1, int var2) {
      if (this.UM != null && this.js != null) {
         this.UM.as(var1, var2);
         this.js.f(this.UM.getId());
         this.js.j(var1, var2);
      }

      try {
         for (yM var4 : this.UG) {
            var4.I(var1, var2);
         }
      } catch (Exception var5) {
         var5.printStackTrace();
      }
   }

   public void zV() {
      for (yM var2 : this.UG) {
         if (!var2.getClass().equals(iq.class) && !var2.zD()) {
            var2.close(false);
            this.UH.remove(var2);
         }
      }

      bc(false);
      this.UO = true;
   }

   public void zW() {
      this.ba(false);
   }

   public void ba(boolean var1) {
      this.d(var1, false);
   }

   public void d(boolean var1, boolean var2) {
      for (yM var4 : Lists.reverse(this.UG)) {
         if (var4.zt()) {
            if (var2 && var4.zC()) {
               var4.aF(var1);
            } else {
               var4.close(var1);
            }

            this.UH.remove(var4);
            if (var2) {
               var4.Y(var1);
            }
         }
      }

      bc(false);
      this.UO = true;
   }

   public void o(Class<? extends yM> var1) {
      for (yM var3 : this.UG) {
         if (var3.getClass().equals(var1)) {
            var3.close(false);
            LOGGER.debug("Closed menu of " + var1.getSimpleName());
            this.UH.remove(var3);
         }
      }
   }

   public IS zX() {
      return this.UK;
   }

   public zh zY() {
      return this.js;
   }

   public Collection<yM> zZ() {
      return this.UG;
   }

   public boolean Aa() {
      for (yM var2 : this.UG) {
         if (var2.zy().isEnabled() && !var2.zy().AB()) {
            return true;
         }
      }

      return false;
   }

   public boolean p(Class<? extends yM> var1) {
      for (yM var3 : this.UG) {
         if (var3.getClass().equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public boolean q(Class<? extends yM> var1) {
      for (yM var3 : this.UG) {
         if (var1.isAssignableFrom(var3.getClass())) {
            return true;
         }
      }

      return false;
   }

   public <T extends yM> T r(Class<T> var1) {
      for (yM var3 : this.UG) {
         if (var3.getClass().equals(var1)) {
            return (T)var3;
         }
      }

      return null;
   }

   public void h(yM var1) {
      this.UG.add(var1);
   }

   public void i(yM var1) {
      this.UH.remove(var1);
      this.UG.remove(var1);
      this.UO = true;
   }

   public void j(yM var1) {
      this.UH.remove(var1);
      this.UH.addFirst(var1);
   }

   @Nullable
   public yM Ab() {
      return this.UH.peek();
   }

   public yM Ac() {
      yM var1 = this.Ab();
      if (var1 == null && !this.UG.isEmpty()) {
         var1 = this.UG.get(this.UG.size() - 1);
      }

      return var1;
   }

   private void Ad() {
      boolean var1 = false;
      boolean var2 = false;

      for (yM var4 : this.UG) {
         if (var4.zv()) {
            var1 = true;
         }

         if (var4.zu()) {
            var2 = true;
         }
      }

      this.e(var2, var1);
   }

   public void bb(boolean var1) {
      this.e(var1, true);
   }

   private void e(boolean var1, boolean var2) {
      if (db.minecraft.US() instanceof Ws) {
         if (!var2) {
            if (db.minecraft.kA() != null) {
               db.minecraft.k(null);
            }
         } else {
            ((Ws)db.minecraft.US()).aG(var1);
         }
      }
   }

   public void a(Yr var1, Class<? extends yM> var2, String var3, gm var4) {
      var1.a(new gn(LC.b("BLC Menu's"), var3, var4, new yS(this, var2)));
   }

   public void a(Yr var1, String var2, gm var3) {
      var1.a(new gn(LC.b("BLC Menu's"), var2, var3, new yT(this)));
   }

   public void b(Yr var1, String var2, gm var3) {
      var1.a(new gn(LC.b("BLC Menu's"), var2, var3, new yU(this)));
   }

   public JD Ae() {
      return this.UF;
   }

   public zf Af() {
      return this.UL;
   }

   public boolean Ag() {
      boolean var1 = false;

      for (yM var3 : this.UG) {
         if (!var3.zB()) {
            var1 = true;
            break;
         }
      }

      return var1;
   }

   public void q(zu<?> var1) {
      this.UN = var1;
   }

   public boolean Ah() {
      return this.UN != null;
   }

   public static int aD(int var0) {
      int var1 = db.minecraft.UF();
      if (var1 == 0) {
         return var0;
      } else {
         int var2 = db.minecraft.UH();
         return var2 < var1 ? var0 : var0 * (var2 / var1);
      }
   }

   public static int aE(int var0) {
      int var1 = db.minecraft.UG();
      if (var1 == 0) {
         return var0;
      } else {
         int var2 = db.minecraft.UI();
         return var2 < var1 ? var0 : var0 * (var2 / var1);
      }
   }

   public static boolean Ai() {
      return UD;
   }

   public static void bc(boolean var0) {
      UD = var0;
   }

   public static Class<? extends yM> Aj() {
      if (yc.Sv) {
         return yo.class;
      } else {
         return db.eX() ? yf.class : yc.class;
      }
   }

   public static Class<? extends yM> Ak() {
      return db.eX() ? uB.class : uT.class;
   }

   public static Class<? extends yM> Al() {
      return db.eX() ? qt.class : qh.class;
   }

   public static Class<? extends yM> Am() {
      boolean var0 = db.eX() && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getLiteShowVanillaEscapeMenu().booleanValue();
      Class<hL> var1 = var0 ? hL.class : hm.class;
      return db.getInstance().fC().wr().aBP() ? hS.class : var1;
   }

   public iq An() {
      return this.UJ;
   }

   public static yM a(Class<? extends yM> var0, jn.a var1) {
      return (yM)(var1 == jn.a.YOUR_COSMETICS ? new jX(var0) : new jJ(var0));
   }

   public void s(Class<? extends yM> var1) {
      db.getInstance().fI().k(var1);
   }

   public void zJ() {
      this.UK.HW();
      this.UK.HZ();
      IR var1 = this.UK.HX();
      if (var1.Hx() && db.eX() != var1.Hz()) {
         var1 = this.UK.cD(db.eX() ? "Lite" : "Transparent");
      }

      this.UK.cE(var1.getName());

      for (yM var3 : this.UG) {
         var3.zJ();
      }

      LOGGER.info("Menu style reloaded!");
   }

   public void a(yM var1, zj var2) {
      if (this.UQ == -1L) {
         this.UQ = System.currentTimeMillis();
      }

      aCN var3 = this.backdropColor;
      var3.K(UB);
      if (!var2.AJ()) {
         long var4 = System.currentTimeMillis() - this.UQ;
         var3.dL(var3.getAlpha() * Math.min(1.0F, (float)var4 / 200.0F));
      }

      boolean var7 = var1.zA();
      if (var7) {
         gI.te.JO().cS(false);
         gI.te.JN().cS(false);
      }

      for (zi var6 : var2.AI()) {
         if (var6.AG() == 0.0F) {
            gI.a(var6.getX(), var6.getY(), var6.getWidth(), var6.getHeight(), new aCN(33554431));
         } else {
            gI.b(var6.getX(), var6.getY(), var6.getWidth(), var6.getHeight(), var6.AG(), new aCN(33554431));
         }
      }

      db.iW.s(0.0F, 0.0F, -1.0F);
      gI.tc--;

      for (zi var9 : var2.AH()) {
         if (var9.AG() == 0.0F) {
            gI.a(var9.getX(), var9.getY(), var9.getWidth(), var9.getHeight(), var3);
         } else {
            gI.b(var9.getX(), var9.getY(), var9.getWidth(), var9.getHeight(), var9.AG(), var3);
         }
      }

      db.iW.s(0.0F, 0.0F, 1.0F);
      gI.tc++;
      if (var7) {
         gI.te.JO().cS(true);
         gI.te.JN().cS(true);
      }
   }

   public void f(long var1) {
      this.UQ = var1;
   }

   public static boolean ei() {
      return Sb;
   }

   public boolean Ao() {
      if (this.UR) {
         return true;
      } else {
         for (yM var2 : this.UG) {
            if (var2.zP()) {
               return true;
            }
         }

         return false;
      }
   }

   public void bd(boolean var1) {
      this.US = var1;
   }
}
