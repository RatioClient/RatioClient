package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class Gv<T extends Gv<?>> extends Ab<T> {
   private float aie;
   private float afS;
   private final float aif;
   private long tL;
   private final List<String> images = new LinkedList<>();
   private final List<Runnable> aig = new LinkedList<>();

   public Gv(float var1) {
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE});
      this.aif = var1;
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.Fc();
      if (!this.images.isEmpty()) {
         int var2 = (int)Math.floor(this.afS);
         int var3 = (int)Math.ceil(this.afS);
         float var4 = var2 - this.afS;
         float var5 = var3 - this.afS;
         var2 %= this.images.size();
         var3 %= this.images.size();
         net.badlion.clientcommon.util.cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
         gM var6 = this.nv();
         Ji var7 = var6.oe();
         if (this.images.size() > var2) {
            String var8 = this.images.get(var2);
            float var9 = var4 * this.width;
            if (db.jl.lZ(var8)) {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               if (var7 != null && var7.IA()) {
                  gI.a(this.x + var9, this.y, this.width, this.height, var7.IG(), var7.II(), var7.IH(), var7.IJ(), new aCN(), true, var8);
               } else {
                  gI.a(this.x + var9, this.y, this.width, this.height, var8);
               }
            }
         }

         if (this.images.size() > var3) {
            String var12 = this.images.get(var3);
            float var13 = var5 * this.width;
            if (db.jl.lZ(var12)) {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               if (var7 != null && var7.IA()) {
                  gI.a(this.x + var13, this.y, this.width, this.height, var7.IG(), var7.II(), var7.IH(), var7.IJ(), new aCN(), true, var12);
               } else {
                  gI.a(this.x + var13, this.y, this.width, this.height, var12);
               }
            }
         }

         net.badlion.clientcommon.util.cc.bCY();
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      int var4 = (int)(this.afS / this.aig.size());
      int var5 = (int)(this.afS - var4 * this.aig.size());
      int var6 = (int)Math.floor(var5);
      int var7 = (int)Math.ceil(var5);
      float var8 = var6 - var5;
      float var9 = var7 - var5;
      if (this.aig.size() > var6) {
         Runnable var10 = this.aig.get(var6);
         if (var10 != null) {
            float var11 = var8 * this.width;
            if (net.badlion.clientcommon.util.ap.b(var1, var2, this.x + var11, this.y, this.width, this.height)) {
               var10.run();
               return true;
            }
         }
      }

      if (this.aig.size() > var7) {
         Runnable var12 = this.aig.get(var7);
         if (var12 != null) {
            float var13 = var9 * this.width;
            if (net.badlion.clientcommon.util.ap.b(var1, var2, this.x + var13, this.y, this.width, this.height)) {
               var12.run();
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : super.B(var1, var2);
   }

   private void Fc() {
      long var1 = System.nanoTime();
      float var3 = (float)(var1 - this.tL) / 1000000.0F;
      this.tL = var1;
      if (Math.abs(this.afS - this.aie) < 1.0E-6F) {
         this.afS = this.aie;
      } else {
         this.afS = this.afS + (this.aie - this.afS) / Math.max(1.0F, this.aif / var3);
      }
   }

   public void aI(float var1) {
      this.aie = var1;
   }

   public void cw(String var1) {
      this.a(var1, null);
   }

   public void a(String var1, Runnable var2) {
      this.images.add(var1);
      this.aig.add(var2);
   }

   public void p(Collection<String> var1) {
      this.b(var1, null);
   }

   public void b(Collection<String> var1, Collection<Runnable> var2) {
      if (var2 != null) {
         if (var1.size() != var2.size()) {
            throw new IllegalArgumentException("Both collections must be the same size!");
         }

         this.aig.addAll(var2);
      } else {
         for (int var3 = 0; var3 < var1.size(); var3++) {
            this.aig.add(null);
         }
      }

      this.images.addAll(var1);
   }

   public void f(BufferedImage var1) {
      this.a(var1, null);
   }

   public void a(BufferedImage var1, Runnable var2) {
      String var3 = db.jl.bAb();
      db.jl.e(var3, var1);
      this.a(var3, var2);
   }

   public float Ar() {
      return this.afS;
   }

   public float Fd() {
      return this.aie;
   }

   public List<String> Fe() {
      return this.images;
   }

   public void reset() {
      this.images.clear();
      this.aig.clear();
   }
}
