package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class aeB {
   private final List<aeA> children = new ArrayList<>();
   private final adV aZJ;
   private Xi aZu = db.minecraft.Vr().f(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   private boolean aZM = false;
   private int aZN = 0;
   private final IntBuffer[] aZO = new IntBuffer[UA.VALUES.length];
   private final IntBuffer[] aZP = new IntBuffer[UA.VALUES.length];
   private int hash;

   public aeB(adV var1) {
      this.aZJ = var1;
   }

   public void b(aeA var1) {
      this.children.add(var1);
      var1.A(this::avy);
      this.avy();
   }

   private void avy() {
      db.jp.m(() -> {
         this.aZu = this.avA();
         this.aZN = this.children.stream().mapToInt(aeA::avq).max().orElse(0);

         for (int var1 = 0; var1 < UA.VALUES.length; var1++) {
            this.aZO[var1] = null;
            this.aZP[var1] = null;
         }
      });
      this.aZM = true;
   }

   public boolean b(net.badlion.clientcommon.manager.buffer.g var1) {
      if (!this.aZM) {
         return false;
      } else {
         boolean var2 = false;

         for (aeA var4 : this.children) {
            if (var4.b(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public void delete() {
      this.children.forEach(aeA::delete);
   }

   public void a(aey var1, Vector3dc var2) {
      if (this.aZN != 0) {
         if (this.avp()) {
            double var3 = db.minecraft.getGameSettings().agq() * 16;
            var3 *= var3;
            boolean var5 = (a(var2, this.aZu) > var3 || Math.pow(var2.y() - this.aZu.ajf(), 2.0) > var3 || Math.pow(var2.y() - this.aZu.aji(), 2.0) > var3)
               && this.avz();
            if (this.hash != aeC.aZQ) {
               for (int var6 = 0; var6 < UA.VALUES.length; var6++) {
                  this.aZO[var6] = null;
                  this.aZP[var6] = null;
               }

               this.hash = aeC.aZQ;
            }

            aeD var13 = var1.avr();
            aeD var7 = var1.avs();

            for (int var8 = 0; var8 < UA.VALUES.length; var8++) {
               if (aex.a.a(var8, var2, this.aZu)) {
                  boolean var9 = aex.a.b(var8, var2, this.aZu);
                  if (var5 && var9 && aeD.bae) {
                     IntBuffer var14 = this.aZO[var8];
                     IntBuffer var15 = this.aZP[var8];
                     if (var14 == null) {
                        var14 = this.q(var8, var13.auJ());
                        var15 = this.r(var8, var7.auJ());
                        this.aZO[var8] = var14;
                        this.aZP[var8] = var15;
                     }

                     var13.g(var14.array());
                     var7.g(var15.array());
                  } else {
                     for (aeA var11 : this.children) {
                        if ((var5 || var11.a(var2, var3)) && (var9 || var11.a(var8, var2))) {
                           var11.a(var8, var13);
                           var11.b(var8, var7);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private IntBuffer q(int var1, boolean var2) {
      IntBuffer var3 = IntBuffer.wrap(new int[this.children.size() * (var2 ? 4 : 5)]);

      for (aeA var5 : this.children) {
         var5.a(var1, var3, var2);
      }

      ((Buffer)var3).flip();
      return var3;
   }

   private IntBuffer r(int var1, boolean var2) {
      IntBuffer var3 = IntBuffer.wrap(new int[this.children.size() * (var2 ? 4 : 5)]);

      for (aeA var5 : this.children) {
         var5.b(var1, var3, var2);
      }

      ((Buffer)var3).flip();
      return var3;
   }

   private boolean avz() {
      return db.minecraft
         .getRenderManager()
         .d((float)this.aZu.aje(), (float)this.aZu.ajf(), (float)this.aZu.ajg(), (float)this.aZu.ajh(), (float)this.aZu.aji(), (float)this.aZu.ajj());
   }

   private boolean avp() {
      return db.minecraft
         .getRenderManager()
         .c((float)this.aZu.aje(), (float)this.aZu.ajf(), (float)this.aZu.ajg(), (float)this.aZu.ajh(), (float)this.aZu.aji(), (float)this.aZu.ajj());
   }

   public double f(Vector3dc var1) {
      double var2 = var1.x() - (this.aZu.aje() / 2.0 + this.aZu.ajh() / 2.0);
      double var4 = var1.z() - (this.aZu.ajg() / 2.0 + this.aZu.ajj() / 2.0);
      return var2 * var2 + var4 * var4;
   }

   public static double a(Vector3dc var0, Xi var1) {
      return max(
         var0.distanceSquared(var1.aje(), var0.y(), var1.ajg()),
         var0.distanceSquared(var1.ajh(), var0.y(), var1.ajg()),
         var0.distanceSquared(var1.aje(), var0.y(), var1.ajj()),
         var0.distanceSquared(var1.ajh(), var0.y(), var1.ajj())
      );
   }

   private static double max(double... var0) {
      double var1 = Double.MIN_VALUE;

      for (double var6 : var0) {
         var1 = Math.max(var1, var6);
      }

      return var1;
   }

   private Xi avA() {
      List var1 = this.children
         .stream()
         .filter(Objects::nonNull)
         .map(aeA::avw)
         .filter(Objects::nonNull)
         .filter(var0 -> var0.avo() > 0)
         .map(aex::avn)
         .collect(Collectors.toList());
      if (var1.isEmpty()) {
         return db.minecraft.Vr().f(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      } else {
         Xi var2 = (Xi)var1.get(0);
         Vector3d var3 = new Vector3d(var2.aje(), var2.ajf(), var2.ajg());
         Vector3d var4 = new Vector3d(var2.ajh(), var2.aji(), var2.ajj());

         for (Xi var6 : var1) {
            var3.x = Math.min(var3.x(), var6.aje());
            var3.y = Math.min(var3.y(), var6.ajf());
            var3.z = Math.min(var3.z(), var6.ajj());
            var4.x = Math.max(var4.x(), var6.ajh());
            var4.y = Math.max(var4.y(), var6.aji());
            var4.z = Math.max(var4.z(), var6.ajj());
         }

         return db.minecraft.Vr().f(var3.x, var3.y, var3.z, var4.x, var4.y, var4.z);
      }
   }

   public int avq() {
      return this.aZN;
   }

   public void c(aeA var1) {
      this.children.remove(var1);
      this.avy();
   }

   public boolean avB() {
      return this.children.isEmpty();
   }

   public adV avC() {
      return this.aZJ;
   }
}
