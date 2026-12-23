package net.badlion.clientcommon.mods.render.mousestrokes;
import mc.*;

import java.util.Iterator;
import java.util.LinkedList;
import net.badlion.a.VZ;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Ys;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.a.eS;
import net.badlion.a.gb;
import net.badlion.a.i;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL11;

public class a extends bF {
   private final transient auh aUF = new auh(this);
   private final transient MutableInt ckF = new MutableInt(-1);
   private transient float dX;
   private transient float dY;
   private transient float ckG;
   private transient float ckH;
   private transient long ckI = 0L;
   private transient long ckJ = System.currentTimeMillis();
   private final transient LinkedList<Pair<Float, Float>> ckK = new LinkedList<>();
   @aBP
   protected MouseStrokes.Type type;

   public a() {
      this(null);
   }

   public a(MouseStrokes.Type var1) {
      super("mousekey-" + var1, "", false);
      this.setShowInModslist(false);
      this.a(new gb[]{gb.GRAPHICS});
      if (var1 != null) {
         this.type = var1;
      }
   }

   @Override
   public void init() {
      this.name = "mousekey-" + this.type;
      if (this.type == MouseStrokes.Type.LMB || this.type == MouseStrokes.Type.RMB) {
         this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
      }

      super.init();
      this.graphicModeSettings = this.bkt().getGraphicModeSettings();
   }

   @Override
   public void reset() {
      super.reset();
      this.graphicModeSettings = this.bkt().getGraphicModeSettings();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof eS) {
         eS var2 = (eS)var1;
         if (this.type == MouseStrokes.Type.LMB && var2.kI() == 0 || this.type == MouseStrokes.Type.RMB && var2.kI() == 1) {
            this.ckJ = System.currentTimeMillis();
         }
      }

      super.onEvent(var1);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.type == MouseStrokes.Type.TRACKER) {
         this.aDY();
         this.aUF.c(0.0F, 0.0F, this.getWidth(), this.getHeight(), this.graphicModeSettings.jg());
         this.bks();
         this.aDZ();
      } else if (this.bkt().bkx()) {
         this.aDY();
         Object var2 = this.graphicModeSettings.jg();
         if (db.minecraft.US() == null) {
            U var3 = this.bkt().bky().Ay();
            var2 = new aCN(W.c(W.a(var3, ((aCN)var2).Ay(), 1.0F - ((float)System.currentTimeMillis() - 20.0F) / (float)this.ckJ)));
            if (this.type == MouseStrokes.Type.LMB && db.minecraft.isKeyDown(db.minecraft.getGameSettings().agR().getKeyCode())
               || this.type == MouseStrokes.Type.RMB && db.minecraft.isKeyDown(db.minecraft.getGameSettings().agP().getKeyCode())) {
               ((aCN)var2).b(var3);
            }
         }

         this.aUF.c(0.0F, 0.0F, this.getWidth(), this.getHeight(), (aCN)var2);
         this.graphicModeSettings.js().setValue(this.getWidth() / 65.0F);
         this.a(this.ckF, ab.mp(this.type.name()));
         this.aDZ();
      }
   }

   private void bks() {
      if (!db.minecraft.Vi()) {
         this.dX = 0.0F;
         this.dY = 0.0F;
      }

      boolean var1 = db.getInstance().fD().isOpen();
      int var2 = this.getWidth();
      int var3 = this.getHeight();
      MouseStrokes var4 = this.bkt();
      aCN var5 = var4.bkw();
      float var6 = var4.getScale() * var2 / 130.0F;
      float var7 = var4.bkv().floatValue();
      float var8 = var2 / 2.0F;
      float var9 = var3 / 2.0F;
      float var10 = this.graphicModeSettings.jt() + var6 / 2.0F;
      this.dX = this.dX + db.minecraft.VI() / var7;
      this.dY = this.dY + db.minecraft.VJ() / var7;
      this.dX = Math.max(Math.min(this.dX, var8), -var8);
      this.dY = Math.max(Math.min(this.dY, var9), -var9);
      float var11 = XG.v(var8 + this.dX, 0.0F + var10, var2 - var10);
      float var12 = XG.v(var9 - this.dY, 0.0F + var10, var3 - var10);
      db.iW.aen();
      if (var4.bkz()) {
         this.a(var4.bkA(), var6 / 2.0F, var8, var9);
      }

      switch (var4.bku()) {
         case DOT:
            this.a(var5, var6, var11, var12);
            break;
         case SNAKE:
            if (!var1) {
               this.ckK.addLast(new Pair<>(var11, var12));
               if (this.ckK.size() > 150) {
                  this.ckK.removeFirst();
               }

               this.b(var5, var6);
            }
      }

      db.iW.aem();
      if (System.currentTimeMillis() - this.ckI > 150L) {
         if (this.ckG == var11 && this.ckH == var12) {
            this.dX = 0.0F;
            this.dY = 0.0F;
            this.ckK.clear();
         } else {
            this.ckG = var11;
            this.ckH = var12;
         }

         this.ckI = System.currentTimeMillis();
      }
   }

   private void a(aCN var1, float var2, float var3, float var4) {
      GL11.glPointSize(var2);
      Wf var5 = db.ja;
      var5.a(0, Wf.a.POSITION_COLOR);
      var5.A(var3, var4, 0.0).B(var1.bqZ(), var1.bra(), var1.brb(), var1.getAlpha()).endVertex();
      var5.RH();
      GL11.glPointSize(1.0F);
   }

   private void b(aCN var1, float var2) {
      GL11.glEnable(2848);
      VZ var3 = db.jb;
      var3.p(var2 / 2.0F);
      var3.m(3, false);
      Iterator var4 = this.ckK.descendingIterator();
      boolean var5 = true;
      Float var6 = null;
      Float var7 = null;
      Float var8 = null;
      Float var9 = null;
      Float var10 = null;
      Float var11 = null;

      while (var4.hasNext()) {
         Pair var12 = (Pair)var4.next();
         if (var5) {
            if (var6 == null) {
               var6 = (Float)var12.getA();
               var7 = (Float)var12.getB();
            }

            if (var6 != (Float)var12.getA() || var7 != (Float)var12.getB()) {
               var5 = false;
            }

            var6 = (Float)var12.getA();
            var7 = (Float)var12.getB();
         }

         if (var8 == null) {
            var8 = (Float)var12.getA();
            var9 = (Float)var12.getB();
         } else {
            var10 = (Float)var12.getA();
            var11 = (Float)var12.getB();
         }

         if (var8 != null && var9 != null && var10 != null && var11 != null) {
            var3.a(var8, var9, 0.0F, var10, var11, 0.0F, var1.bqZ(), var1.bra(), var1.brb(), var1.getAlpha());
            var8 = var10;
            var10 = null;
            var9 = var11;
            var11 = null;
         }
      }

      var3.RH();
      var3.p(1.0);
      GL11.glDisable(2848);
      if (var5) {
         int var16 = this.getWidth();
         int var13 = this.getHeight();
         float var14 = var16 / 2.0F;
         float var15 = var13 / 2.0F;
         this.a(var1, var2, var14, var15);
      }
   }

   @Override
   public boolean apH() {
      return !(this.box instanceof i);
   }

   private MouseStrokes bkt() {
      return db.getInstance().getWrapper().getActiveModProfile().getMouseStrokes();
   }

   @Override
   public String getName() {
      return "mousekey-" + this.type;
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getWrapper().getActiveModProfile().getMouseStrokes();
   }
}
