package net.badlion.a;
import mc.*;


import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;

public class Ii extends zu<Ii> {
   static int a(Ii var0) {
      return var0.page;
   }

   static int a(Ii var0, int var1) {
      var0.page = var1;
      return var1;
   }

   static void b(Ii var0) {
      var0.refresh();
   }

   static zu c(Ii var0) {
      return var0.akx;
   }

   private final int count;
   private final Function<Integer, String> akt;
   private final List<zu<?>> elements;
   private final List<List<zu<?>>> aku;
   private final Ii.b akv;
   private final Ii.b akw;
   private final zu<?> akx;
   private final Ah<?> aco;
   private int page;

   public Ii(Ii.a var1, String var2, int var3) {
      this(var1, var2, var3, "");
   }

   public Ii(Ii.a var1, String var2, int var3, String var4) {
      this(var1, var2, var3, var4, null);
   }

   public Ii(Ii.a var1, String var2, int var3, String var4, Function<Integer, String> var5) {
      this.count = var3;
      this.akt = var5;
      this.elements = new ArrayList<>();
      this.aku = new ArrayList<>();
      this.page = 0;
      zt var6 = new zt().bT("sba-profile-viewer-page-header" + var4);
      var6.y(this.akv = new Ii.b(gP.vg, -1, null).bT("sba-profile-viewer-page-arrow"));
      if (var2 != null) {
         var6.y(this.aco = new Ah<Ah<?>>(var2).bT("sba-profile-viewer-page-title"));
      } else {
         this.aco = null;
      }

      var6.y(this.akw = new Ii.b(gP.vh, 1, null).bT("sba-profile-viewer-page-arrow"));
      this.akx = new zt().bT("sba-profile-viewer-page-container" + var4);
      if (var1 == Ii.a.ABOVE) {
         this.d(new zu[]{var6, this.akx});
      } else {
         this.d(new zu[]{this.akx, var6});
      }

      this.a(new Kc[]{Kc.RENDER});
   }

   @Override
   public void init() {
      this.refresh();
      super.init();
   }

   @Override
   public void Bl() {
      this.refresh();
      super.Bl();
   }

   public void p(zu<?> var1) {
      this.elements.add(var1);
   }

   public void r(List<zu<?>> var1) {
      this.aku.add(var1);
   }

   private void refresh() {
      if (!this.aku.isEmpty()) {
         this.Gk();
      } else {
         int var1 = this.Gl();
         if (this.page < 0) {
            this.page = 0;
         }

         if (this.page >= var1) {
            this.page = var1 - 1;
         }

         this.akv.akz = this.page > 0;
         this.akw.akz = this.page < var1 - 1;
         int var2 = this.page * this.count;
         int var3 = (this.page + 1) * this.count;

         for (zu var5 : this.akx.getChildren()) {
            var5.rE();
         }

         this.akx.Bi();
         if (this.aco != null && this.akt != null) {
            this.aco.ca((String)this.akt.apply(this.page));
         }

         int var7 = 0;

         for (zu var6 : this.elements) {
            if (var7 >= var2) {
               if (var7 >= var3) {
                  break;
               }

               this.akx.y(var6);
            }

            var7++;
         }

         for (zu var10 : this.akx.getChildren()) {
            this.Hv.o(var10);
         }
      }
   }

   private void Gk() {
      int var1 = this.aku.size();
      if (this.page < 0) {
         this.page = 0;
      }

      if (this.page >= var1) {
         this.page = var1 - 1;
      }

      this.akv.akz = this.page > 0;
      this.akw.akz = this.page < var1 - 1;
      List var2 = this.aku.get(this.page);

      for (zu var4 : this.akx.getChildren()) {
         var4.rE();
      }

      this.akx.Bi();
      if (this.aco != null && this.akt != null) {
         this.aco.ca((String)this.akt.apply(this.page));
      }

      for (zu var7 : (Iterable<zu>)(var2)) {
         this.akx.y(var7);
      }

      for (zu var8 : this.akx.getChildren()) {
         this.Hv.o(var8);
      }
   }

   public void bq(int var1) {
      this.page = var1;
   }

   public int Gl() {
      return Math.max(0, this.elements.size() - 1) / this.count + 1;
   }

   public static enum a {
      ABOVE,
      BELOW;
   }

   private class b extends zu<Ii.b> {
      private final String resource;
      private final int aky;
      private boolean akz;

      private b(String var2, int var3) {
         this.resource = var2;
         this.aky = var3;
         this.akz = false;
         this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK});
      }

      private b(gN var2, int var3) {
         this(var2.nz(), var3);
      }

      private b(gN var2, int var3, Ij var4) {
         this(var2, var3);
      }

      @Override
      public void a(IR var1) {
         if (this.akz && db.jl.lZ(this.resource)) {
            gI.b(this.x, this.y, 0.0F, 0.0F, this.width, this.height);
         }
      }

      @Override
      public boolean m(int var1, int var2, int var3) {
         if (this.akz && this.H(var1, var2)) {
            Ii var4 = Ii.this;
            var4.page = var4.page + this.aky;
            Ii.this.refresh();
            Ii.this.akx.Bl();
            return true;
         } else {
            return super.m(var1, var2, var3);
         }
      }
   }
}
