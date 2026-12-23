package net.badlion.a;
import mc.*;

import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import org.joml.Vector3dc;

public class aeA {
   private final adW aZG;
   private final List<Runnable> aZH = new ArrayList<>();
   private final List<Xk> aZI = new ArrayList<>();
   private final adV aZJ;
   private aex aZK;
   private aex aZL;
   private volatile int scale = 0;

   public aeA(adW var1, adV var2) {
      this.aZG = var1;
      this.aZJ = var2;

      for (int var3 = 0; var3 < 4; var3++) {
         for (int var4 = 0; var4 < 4; var4++) {
            this.aZI.add(db.minecraft.Vr().T((var3 * 16 + var1.auV().auO()) * 4, 0, (var4 * 16 + var1.auV().auP()) * 4));
         }
      }
   }

   public void a(int var1, boolean var2, aeG var3, Supplier<Boolean> var4) {
      aex var5 = this.aZG.a(var1, var2, var3, var4, this.aZJ);
      if (var5 != null && !(Boolean)var4.get()) {
         if (this.aZL != null) {
            aex var6 = this.aZL;
            db.jp.m(var6::delete);
         }

         this.aZL = var5;
         this.aZH.forEach(Runnable::run);
      }
   }

   public void a(int var1, boolean var2, boolean var3, aen var4, aeG var5, int var6, Supplier<Boolean> var7) {
      aex var8 = this.aZG.a(var1, var2, var3, var4, var5, var6, var7, this.aZJ);
      if (var8 != null && !(Boolean)var7.get()) {
         if (this.aZL != null) {
            aex var9 = this.aZL;
            db.jp.m(var9::delete);
         }

         this.aZL = var8;
         this.aZH.forEach(Runnable::run);
      }
   }

   public boolean b(net.badlion.clientcommon.manager.buffer.g var1) {
      if (this.aZL != null) {
         if (this.aZL.JV()) {
            if (this.aZK != null) {
               this.aZK.delete();
            }

            this.aZK = this.aZL;
            this.aZL = null;
            this.aZH.forEach(Runnable::run);
            return true;
         } else {
            this.aZL.b(var1);
            return false;
         }
      } else {
         return false;
      }
   }

   public void delete() {
      if (this.aZK != null) {
         this.aZK.delete();
         this.aZK = null;
      }

      if (this.aZL != null) {
         this.aZL.delete();
         this.aZL = null;
      }

      this.scale = 0;
   }

   public boolean a(int var1, Vector3dc var2) {
      return this.aZK == null ? false : this.aZK.a(var1, var2);
   }

   public void a(int var1, aeD var2) {
      if (this.aZK != null) {
         this.aZK.a(var1, var2);
      }
   }

   public void b(int var1, aeD var2) {
      if (this.aZK != null) {
         this.aZK.b(var1, var2);
      }
   }

   public void a(int var1, IntBuffer var2, boolean var3) {
      if (this.aZK != null) {
         this.aZK.a(var1, var2, var3);
      }
   }

   public void b(int var1, IntBuffer var2, boolean var3) {
      if (this.aZK != null) {
         this.aZK.b(var1, var2, var3);
      }
   }

   public boolean a(Vector3dc var1, double var2) {
      Xi var4 = this.avn();
      if (var4 != null && aeB.a(var1, var4) < var2 && Math.pow(var1.y() - var4.ajf(), 2.0) < var2 && Math.pow(var1.y() - var4.aji(), 2.0) < var2 && this.avv()) {
         return false;
      } else {
         aex var5 = this.aZK == null ? this.aZL : this.aZK;
         return var5 != null && var5.JV() ? var5.avp() : false;
      }
   }

   private boolean avv() {
      return this.aZI.stream().allMatch(var0 -> db.minecraft.kA().m(var0).isLoaded());
   }

   public aex avw() {
      return this.aZL == null ? this.aZK : this.aZL;
   }

   public int getScale() {
      return this.scale;
   }

   public void setScale(int var1) {
      this.scale = var1;
   }

   public void A(Runnable var1) {
      this.aZH.add(var1);
   }

   public adW avx() {
      return this.aZG;
   }

   public int avq() {
      int var1 = 0;
      int var2 = 0;
      if (this.aZK != null) {
         var1 = this.aZK.avq();
      }

      if (this.aZL != null) {
         var2 = this.aZL.avq();
      }

      return Math.max(var1, var2);
   }

   public Xi avn() {
      return this.aZK == null ? null : this.aZK.avn();
   }
}
