package net.badlion.a;
import mc.*;

import org.joml.Vector3i;

public class aBc {
   public static final Wj crh = new Wj().dQ(true).dN(true).q(770, 771, 1, 0).dP(true);

   public void a(UP var1, aAu var2, aAw var3, int var4, int var5, boolean var6) {
      this.a(var1, var2, var3, var4, var5, var6, false);
   }

   public void a(UP var1, aAu var2, aAw var3, int var4, int var5, boolean var6, boolean var7) {
      crh.setup();
      db.iW.aei();
      db.iW.aes();
      if (!var6 && !db.getInstance().fr().is1_15AndUp() && var1.lL()) {
         db.iW.s(0.0F, 0.2F, 0.0F);
      }

      float var8 = 0.0625F;
      Wa var9 = var1.Zw();
      var9.a(var3.bps(), var8);
      aAH var10 = var2.d(var3.bps());
      if (var10 != null) {
         db.iW.r(var8, var8, var8);
         db.iW.s(var3.bpo(), var3.bpp(), var3.bpq());
         db.iW.r(var3.bil(), var3.bim(), var3.bpr());
         db.minecraft.UM().q(var1.Zu());
         if (db.getInstance().fr().is1_17AndUp() && var7) {
            db.ja.a(7, Wf.a.POSITION_TEX);
         } else {
            db.ja.a(7, Wf.a.ENTITY);
         }

         this.a(aAE.SOLID, var10, var4, var5);
         this.a(aAE.TRANSPARENT, var10, var4, var5);
         if (db.getInstance().fr().is1_17AndUp()) {
            db.minecraft.Va().dK(true);
         }

         db.ja.RH();
         if (db.getInstance().fr().is1_17AndUp()) {
            db.minecraft.Va().dK(false);
         }
      }

      db.iW.aet();
      crh.clear();
   }

   private void a(aAE var1, aAH var2, int var3, int var4) {
      for (aAF var6 : var2.a(var1)) {
         for (aAC var10 : aAC.SKIN_FACE_TYPES) {
            if (var6.d(var10)) {
               this.a(var6, var10, var3, var4);
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(aAF var1, aAC var2, int var3, int var4) {
      Vector3i var5 = var2.getNormal();
      switch (var2) {
         case UP:
            this.f(var1.x, var1.y, var1.z, var1.cqT, var1.cqU, var5.x, var5.y, var5.z, var3, var4);
            break;
         case DOWN:
            this.e(var1.x, var1.y, var1.z, var1.cqT, var1.cqU, var5.x, var5.y, var5.z, var3, var4);
            break;
         case NORTH:
            this.d(var1.x, var1.y, var1.z, var1.cqT, var1.cqU, var5.x, var5.y, var5.z, var3, var4);
            break;
         case SOUTH:
            this.c(var1.x, var1.y, var1.z, var1.cqT, var1.cqU, var5.x, var5.y, var5.z, var3, var4);
            break;
         case WEST:
            this.a(var1.x, var1.y, var1.z, var1.cqT, var1.cqU, var5.x, var5.y, var5.z, var3, var4);
            break;
         case EAST:
            this.b(var1.x, var1.y, var1.z, var1.cqT, var1.cqU, var5.x, var5.y, var5.z, var3, var4);
      }
   }

   private void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      this.G(var1, var2 + 1.0F, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1, var2 + 1.0F, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1, var2, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1, var2, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
   }

   private void b(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      this.G(var1 + 1.0F, var2, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1 + 1.0F, var2, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1 + 1.0F, var2 + 1.0F, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1 + 1.0F, var2 + 1.0F, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
   }

   private void c(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      this.G(var1, var2 + 1.0F, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1, var2, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1 + 1.0F, var2, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1 + 1.0F, var2 + 1.0F, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
   }

   private void d(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      this.G(var1 + 1.0F, var2 + 1.0F, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1 + 1.0F, var2, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1, var2, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1, var2 + 1.0F, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
   }

   private void e(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      this.G(var1 + 1.0F, var2 + 1.0F, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1 + 1.0F, var2 + 1.0F, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1, var2 + 1.0F, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1, var2 + 1.0F, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
   }

   private void f(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      this.G(var1, var2, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1, var2, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1 + 1.0F, var2, var3).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
      this.G(var1 + 1.0F, var2, var3 + 1.0F).X(var4, var5).hD(var9).hE(var10).H(var6, var7, var8).bpE();
   }

   private aBc G(float var1, float var2, float var3) {
      db.ja.A(var1, var2, var3);
      return this;
   }

   private aBc X(float var1, float var2) {
      if (db.getInstance().fr().is1_15AndUp()) {
         db.ja.B(1.0F, 1.0F, 1.0F, 1.0F);
      }

      db.ja.b(var1, var2);
      return this;
   }

   private aBc hD(int var1) {
      db.ja.di(var1);
      return this;
   }

   private aBc hE(int var1) {
      if (db.getInstance().fr().is1_15AndUp()) {
         db.ja.dk(var1);
      }

      return this;
   }

   private aBc H(float var1, float var2, float var3) {
      db.ja.u(var1, var2, var3);
      return this;
   }

   private aBc bpE() {
      db.ja.endVertex();
      return this;
   }
}
