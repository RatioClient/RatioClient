package net.badlion.a;
import mc.*;

import java.util.List;
import org.jetbrains.annotations.Nullable;

public class zJ extends zt {
   private static final aCN WR = new aCN(1895825407);
   private final aeN WS;
   private boolean Hx;
   private final long WT = System.currentTimeMillis();
   private zI WU;
   private AS Hy;
   private zJ.a WV;
   private zJ.b WW;

   public zJ(aeN var1, zJ.a var2) {
      this.bT("jei-item-stack");
      if (var1 != null) {
         this.y(this.WU = new zI(var1.BB()).bT("jei-item-stack-item"));
      }

      this.WS = var1;
      this.WV = var2;
      this.WW = new zK(this);
      this.a(new Kc[]{Kc.MOUSE_CLICK, Kc.CURSOR_TYPE, Kc.MOUSE_HOVER, Kc.RENDER, Kc.LOSE_FOCUS});
   }

   public zJ(aeN var1) {
      this(var1, null);
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : null;
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Hx = false;
         this.sU();
         return false;
      } else {
         this.Hx = this.WS != null && !this.WS.BB().isEmpty() && this.H(var1, var2);
         this.sU();
         return this.Hx;
      }
   }

   @Override
   public void o(int var1, int var2, int var3) {
      if (this.Hx) {
         this.Hx = false;
         this.sU();
      }
   }

   private void sU() {
      if (this.Hx && this.WU != null) {
         if (this.Hy == null) {
            this.Hy = new zL(this);

            for (String var3 : this.WW.get()) {
               this.Hy.y(new zM(this, var3).bT("jei-item-stack-text"));
            }

            if (this.Hy.getLayer() == 0) {
               this.Hy.aH(5);
            }

            this.WU.y(this.Hy);
            this.Hy.k(this.Hv);
            this.WU.bm(true);
         }
      } else {
         if (this.Hy != null) {
            this.Hy.rE();
            this.WU.x(this.Hy);
            this.Hy = null;
            this.WU.bm(true);
         }
      }
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      gM var2 = this.nv();
      this.a(var2.op(), var2.oe());
      if (this.Hx) {
         db.iW.s(0.0F, 0.0F, -100.0F);
         gI.a(this.x, this.y, this.width, this.height, var2.oe(), WR);
         db.iW.s(0.0F, 0.0F, 100.0F);
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      zJ.a var4 = this.WV;
      if (var4 != null && this.H(var1, var2)) {
         return var4.q(var1, var2, var3);
      } else {
         if (var3 == 0) {
            this.Q(var1, var2);
         }

         return super.m(var1, var2, var3);
      }
   }

   public boolean Q(int var1, int var2) {
      if (System.currentTimeMillis() - this.WT >= 100L && this.H(var1, var2)) {
         this.BG();
         return true;
      } else {
         return false;
      }
   }

   @Nullable
   public zI BC() {
      return this.WU;
   }

   public aeN BD() {
      return this.WS;
   }

   public void bv(boolean var1) {
      this.Hx = var1;
   }

   public zJ.a BE() {
      return this.WV;
   }

   public zJ a(zJ.a var1) {
      this.WV = var1;
      return this;
   }

   public zJ.b BF() {
      return this.WW;
   }

   public zJ a(zJ.b var1) {
      this.WW = var1;
      return this;
   }

   private void BG() {
      ny var1 = db.getInstance().fI().r(ny.class);
      boolean var2 = var1 != null
         && var1.sQ() != null
         && var1.sQ().BD() != null
         && this.WS != null
         && this.WS.BB() != null
         && var1.sQ().BD().BB() != null
         && var1.sQ().BD().BB().l(this.WS.BB());
      if (this.WS != null && this.WS.avY() != null && (var1 == null || !var2)) {
         db.getInstance().fI().o(ny.class);
         db.getInstance().fI().f(new ny(this.WS));
         if (!(db.minecraft.US() instanceof Ws)) {
            db.minecraft.k(null);
         }
      }
   }

   public interface a {
      boolean q(int var1, int var2, int var3);
   }

   public interface b extends net.badlion.clientcommon.util.co<List<String>> {
   }
}
