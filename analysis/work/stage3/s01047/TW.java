package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TW {
   private static final List<TQ> aKD = new ArrayList<>();
   private final List<TQ> elements = new ArrayList<>();
   private final List<TY> aKE = new ArrayList<>();
   public final int screenWidth;
   public final int screenHeight;

   public TW(List<TQ> var1, int var2, int var3) {
      this.elements.addAll(var1);
      Collections.sort(this.elements, new TX(this));
      this.screenWidth = var2;
      this.screenHeight = var3;
   }

   public TY Ut() {
      TY var1 = new TY(Collections.singletonList(this.elements.get(0)));
      this.aKE.add(var1);
      return var1;
   }

   public TY Uu() {
      TY var1 = new TY(Collections.singletonList(this.elements.get(this.elements.size() - 1)));
      this.aKE.add(var1);
      return var1;
   }

   public TY aN(int var1, int var2) {
      TY var3 = new TY(Collections.unmodifiableList(this.elements.subList(var1, var2)));
      this.aKE.add(var3);
      return var3;
   }

   public TY cD(int var1) {
      TY var2 = new TY(Collections.unmodifiableList(this.elements.subList(0, var1)));
      this.aKE.add(var2);
      return var2;
   }

   public TY cE(int var1) {
      TY var2 = new TY(Collections.unmodifiableList(this.elements.subList(Math.min(this.elements.size() - 1, var1 + 1), this.elements.size())));
      this.aKE.add(var2);
      return var2;
   }

   public int a(TR var1) {
      for (int var2 = 0; var2 < this.elements.size(); var2++) {
         if (var1.b(this.elements, var2)) {
            return var2;
         }
      }

      return -1;
   }

   public TY cF(int var1) {
      TY var2 = new TY(Collections.singletonList(this.elements.get(var1)));
      this.aKE.add(var2);
      return var2;
   }

   public TY a(TY var1) {
      int var2 = this.elements.indexOf(var1.getElements().get(0));
      return this.cF(var2 - 1);
   }

   public TY b(TY var1) {
      int var2 = this.elements.indexOf(var1.getElements().get(var1.getElements().size() - 1));
      return this.cF(var2 + 1);
   }

   public TY b(TR var1) {
      ArrayList var2 = new ArrayList();
      List var3 = Collections.unmodifiableList(this.elements);
      int var4 = 0;

      for (TQ var6 : this.elements) {
         if (var1.b(var3, var4++)) {
            var2.add(var6);
         }
      }

      TY var7 = new TY(Collections.unmodifiableList(var2));
      this.aKE.add(var7);
      return var7;
   }

   public TY Uv() {
      TY var1 = new TY(Collections.unmodifiableList(this.elements));
      this.aKE.add(var1);
      return var1;
   }

   public TY a(PY... var1) {
      ArrayList var2 = new ArrayList();

      for (PY var6 : var1) {
         var2.add(new TQ(var6));
      }

      TY var7 = new TY(var2);
      var7.Uz().add(new TV<>(TV.c.INSERT, new TV.a(var1)));
      this.aKE.add(var7);
      return var7;
   }

   public List<TQ> getElements() {
      return this.elements;
   }

   public List<TY> Uw() {
      return this.aKE;
   }

   public static TW Ux() {
      return new TW(aKD, 0, 0);
   }
}
