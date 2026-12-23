package net.badlion.a;
import mc.*;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Matrix4f;

public class KJ implements Ky {
   public static boolean apP = false;
   private final KA<String> apQ = new KA<>("", false, true);
   private final KA<aCN> apm = new KA<>(aCN.afV, false, true);
   private final KA<Boolean> apR = new KA<>(true, false, true);
   private final KA<Double> apv = new KA<>(1.0, false, true);
   private final KA<Boolean> apS = new KA<>(null, true, true);
   private final MutableInt apT = new MutableInt(-1);
   private Float apI = null;
   private double apU = 1.0;

   public KJ() {
   }

   public KJ(String var1) {
      this.apQ.l(var1);
   }

   public KJ cL(String var1) {
      this.apQ.l(var1);
      return this;
   }

   public KJ r(Supplier<String> var1) {
      this.apQ.a(var1);
      return this;
   }

   public KJ A(aCN var1) {
      this.apm.l(var1);
      return this;
   }

   public KJ s(Supplier<aCN> var1) {
      this.apm.a(var1);
      return this;
   }

   public KJ c(WY var1) {
      this.A(var1.getModColor().brk().dL(1.0F));
      return this;
   }

   public KJ t(Supplier<WY> var1) {
      AtomicReference var2 = new AtomicReference();
      AtomicReference var3 = new AtomicReference();
      this.s(() -> {
         WY var3x = (WY)var1.get();
         if (var3x != var2.get()) {
            var2.set(var3x);
            var3.set(((WY)var1.get()).getModColor().brk().dL(1.0F));
         }

         return (aCN)var3.get();
      });
      return this;
   }

   public KJ cX(boolean var1) {
      this.apR.l(var1);
      return this;
   }

   public KJ l(double var1) {
      this.apv.l(var1);
      return this;
   }

   public KJ u(Supplier<Double> var1) {
      this.apv.a(var1);
      return this;
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      if (!this.apQ.get().isEmpty()) {
         double var5 = this.apv.get();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         if (this.Lk()) {
            Matrix4f var7 = net.badlion.clientcommon.util.aF.getMatrix(5888);
            double var8 = Math.sqrt(var7.m00() * var7.m00() + var7.m01() * var7.m01() + var7.m02() * var7.m02());
            var8 *= net.badlion.clientcommon.util.cb.bCS();
            this.apU = var8;
            int var10 = (int)Math.ceil(var5 * var8 * db.minecraft.UO().abU());
            double var11 = var5 * var8 * db.minecraft.UO().abU() / var10;
            net.badlion.clientcommon.util.aF.glScaled(1.0 / var8 * var11, 1.0 / var8 * var11, 1.0);
            db.customFontManager
               .a(
                  null,
                  MT.OPEN_SANS_SEMIBOLD,
                  (float)(var1 * var8 / var11),
                  (float)(var2 * var8 / var11),
                  var10,
                  net.badlion.clientcommon.util.ab.mp(this.apQ.get()),
                  MO.ASCENT,
                  MO.ASCENT,
                  this.apR.get(),
                  this.apm.get()
               );
         } else {
            net.badlion.clientcommon.util.aF.glScaled(var5, var5, 1.0);
            if (db.jn.Mm() && YC.aRL) {
               db.jn
                  .a(
                     net.badlion.clientcommon.util.bk.b.GUI_INGAME,
                     this.apT,
                     net.badlion.clientcommon.util.ab.mp(this.apQ.get()),
                     (int)Math.round(var1 / var5),
                     (int)Math.round(var2 / var5),
                     this.apm.get(),
                     this.apR.get()
                  );
            } else {
               db.minecraft.UO().a(this.apQ.get(), (int)Math.round(var1 / var5), (int)Math.round(var2 / var5), this.apm.get(), this.apR.get(), false);
            }
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   @Override
   public void clearCache() {
      this.apI = null;
      this.apQ.clearCache();
      this.apm.clearCache();
      this.apR.clearCache();
      this.apv.clearCache();
      this.apS.clearCache();
   }

   @Override
   public float getWidth() {
      if (this.apQ.get().isEmpty()) {
         return 0.0F;
      } else {
         double var1 = this.apv.get();
         if (this.apI == null) {
            if (this.Lk()) {
               int var3 = (int)Math.ceil(var1 * this.apU * db.minecraft.UO().abU());
               double var4 = var1 * this.apU * db.minecraft.UO().abU() / var3;
               this.apI = (float)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)var3, this.apQ.get()) * var4 / this.apU);
            } else {
               this.apI = (float)(db.minecraft.UO().cq(this.apQ.get()) * var1);
            }
         }

         return this.apI;
      }
   }

   @Override
   public float getHeight() {
      return this.Lk() ? (float)(11.0 * this.apv.get()) : (float)(db.minecraft.UO().abU() * this.apv.get());
   }

   private boolean Lk() {
      return this.apS.get() == null ? apP : this.apS.get();
   }
}
