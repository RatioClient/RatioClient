package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

public class zV extends zu<zV> {
   public static String Xn = "\u2028";
   private final List<zu<?>> elements = new ArrayList<>();
   private final List<zV.a> Xo = new ArrayList<>();

   public void aK(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         var1 = var1.toLowerCase(Locale.ROOT);
         ArrayList var2 = new ArrayList();
         HashSet var3 = new HashSet();
         LinkedHashSet var4 = new LinkedHashSet();

         for (zV.a var6 : this.Xo) {
            if (var6.VI instanceof FZ) {
               FZ var19 = (FZ)var6.VI;

               for (zu var10 : var19.EN().EJ().elements) {
                  if (var10 instanceof FH) {
                     FH var11 = (FH)var10;
                     if (var11.ED().toLowerCase(Locale.ROOT).contains(var1)) {
                        var4.add(var11);
                     } else if (var11.EF() instanceof AO) {
                        AO var12 = (AO)var11.EF();
                        if (var12.Ce().getText().toLowerCase(Locale.ROOT).contains(var1)) {
                           var4.add(var11);
                        }
                     }
                  } else if (var10 instanceof zV.b) {
                     zV.b var24 = (zV.b)var10;
                     if (var24.BS().toLowerCase(Locale.ROOT).contains(var1)) {
                        var4.add(var10);
                     }
                  }
               }
            } else {
               if (var6.VI instanceof Fo) {
                  Fo var7 = (Fo)var6.VI;
                  if (var7.co(var1)) {
                     var4.add(var7);
                  }
               }

               for (String var9 : var6.BO()) {
                  if (var9.toLowerCase(Locale.ROOT).contains(var1)) {
                     var2.add(var6);
                     var3.addAll(var6.BQ());
                  }
               }
            }
         }

         for (zV.a var16 : this.Xo) {
            if (var2.contains(var16)) {
               var4.add(var16.BP());
            } else if (var16.BR()) {
               for (String var22 : var16.BQ()) {
                  if (var3.contains(var22)) {
                     var4.add(var16.BP());
                     break;
                  }
               }
            }
         }

         for (zu var17 : var4) {
            if (var17 instanceof zV.b) {
               ((zV.b)var17).aK(var1);
            }
         }

         this.m(var4);
      } else {
         this.reset();
      }
   }

   public void reset() {
      for (zu var2 : this.elements) {
         if (var2 instanceof zV.b) {
            ((zV.b)var2).reset();
         }
      }

      this.m(new ArrayList<>(this.elements));
   }

   public void m(Collection<zu<?>> var1) {
      this.Br();
      this.rE();
      if (this.VZ != null) {
         this.VZ.children.clear();
         this.VZ.children.addAll(var1);
      } else {
         this.children.clear();
         this.children.addAll(var1);
      }

      for (zu var3 : var1) {
         var3.w(this);
      }

      if (this.Hv != null) {
         this.k(this.Hv);
      }

      this.Bl();
   }

   public zV a(zV.a var1) {
      if (!var1.BO().isEmpty() || !var1.BO().get(0).isEmpty() || !var1.BQ().isEmpty()) {
         this.Xo.add(var1);
      }

      return this.B(var1.BP());
   }

   public void BN() {
      for (zu var2 : this.getChildren()) {
         var2.rE();
      }

      this.getChildren().clear();
      this.Xo.clear();
      this.elements.clear();
   }

   public zV n(Collection<zV.a> var1) {
      for (zV.a var3 : var1) {
         if (var3 != null) {
            this.a(var3);
         }
      }

      return this;
   }

   public zV a(zV.a... var1) {
      return this.n(Arrays.asList(var1));
   }

   public void n(List<zV.a> var1) {
      this.BN();
      this.n(var1);
   }

   public zV B(zu<?> var1) {
      this.elements.add(var1);
      return (zV)super.y(var1);
   }

   public zV b(int var1, zu<?> var2) {
      this.elements.add(var1, var2);
      return (zV)super.a(var1, var2);
   }

   public void vp() {
      this.Xo.clear();
      this.elements.clear();
   }

   public List<zu<?>> getElements() {
      return this.elements;
   }

   public List<zV.a> qh() {
      return this.Xo;
   }

   public static class a {
      private final List<String> keys;
      private final zu<?> VI;
      private final List<String> categories = new ArrayList<>();
      private final boolean Xp;

      public a(zu<?> var1) {
         this("", var1);
      }

      public a(String var1, zu<?> var2) {
         this(var1, var2, "");
      }

      public a(String var1, zu<?> var2, String var3) {
         this(var1, var2, var3, false);
      }

      public a(String var1, zu<?> var2, String var3, boolean var4) {
         this.keys = new ArrayList<>(Collections.singleton(var1.toLowerCase(Locale.ROOT)));
         this.VI = var2;
         this.Xp = var4;
         this.bY(var3);
      }

      public zV.a bY(String var1) {
         if (!var1.isEmpty()) {
            this.categories.add(var1);
         }

         return this;
      }

      public zV.a d(String... var1) {
         this.keys.addAll(Arrays.asList(var1));
         return this;
      }

      public List<String> BO() {
         return this.keys;
      }

      public zu<?> BP() {
         return this.VI;
      }

      public List<String> BQ() {
         return this.categories;
      }

      public boolean BR() {
         return this.Xp;
      }
   }

   public interface b {
      void aK(String var1);

      String BS();

      void reset();
   }
}
