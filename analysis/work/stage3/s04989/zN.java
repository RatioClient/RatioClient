package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class zN<T> extends zu<zN<T>> {
   private final int WY;
   private final int WZ;
   private final Function<T, zu<?>> Xa;
   private final Map<T, zu<?>> Xb = new HashMap<>();
   private List<T> Jw;
   private List<T> Xc;
   private int currentIndex;
   private adL<T, String, Boolean> Xd;

   public zN(int var1, int var2, List<T> var3, Function<T, zu<?>> var4) {
      this.WY = var1;
      this.WZ = var2;
      this.Jw = var3;
      this.Xa = var4;
      this.Xc = var3;
      this.c(Kc.TICK);
      this.aI(this.WY);
   }

   @Override
   public void init() {
      super.init();
      if (this.VZ != null) {
         adM var1 = var1x -> {
            if (var1x == gL.a.END) {
               this.BH();
            }
         };
         this.VZ.Bz().a(var1);
         this.VZ.By().a(var1);
      }
   }

   @Override
   public void tick() {
      if (this.getChildren().isEmpty() || !this.getChildren().get(this.getChildren().size() - 1).AX()) {
         this.BH();
      }
   }

   @Override
   public void an(boolean var1) {
      this.Xb.clear();
      super.an(var1);
   }

   public zN<T> b(adL<T, String, Boolean> var1) {
      this.Xd = var1;
      return this;
   }

   public void m(List<T> var1) {
      this.Xb.clear();

      for (zu var3 : this.getChildren()) {
         var3.rE();
      }

      this.Bi();
      this.Jw = var1;
      this.Xc = var1;
      this.currentIndex = 0;
      this.aI(this.WY);
      this.bm(true);
      this.VZ.By().nF();
      this.VZ.Bz().nF();
   }

   public void aK(String var1) {
      this.Xc = new ArrayList<>();

      for (Object var3 : this.Jw) {
         if (this.Xd.apply((T)var3, var1)) {
            this.Xc.add((T)var3);
         }
      }

      for (zu var5 : this.getChildren()) {
         var5.rE();
      }

      this.Bi();
      this.currentIndex = 0;
      this.aI(this.WY);
      this.bm(true);
      this.VZ.By().nF();
      this.VZ.Bz().nF();
   }

   private void BH() {
      int var1 = this.aI(this.WZ);
      if (var1 != 0) {
         this.bm(true);
      }
   }

   private int aI(int var1) {
      int var2 = this.currentIndex;
      int var3 = Math.min(var2 + var1, this.Xc.size());

      for (int var4 = var2; var4 < var3; var4++) {
         this.addElement(var4);
      }

      this.currentIndex = var3;
      return var3 - var2;
   }

   private void addElement(int var1) {
      Object var2 = this.Xc.get(var1);
      zu var3 = this.Xb.get(var2);
      if (var3 == null) {
         var3 = (zu)this.Xa.apply(var2);
         this.Xb.put((T)var2, var3);
      }

      if (var3 != null) {
         this.y(var3);
         if (this.Hv != null) {
            var3.k(this.Hv);
         }
      }
   }
}
