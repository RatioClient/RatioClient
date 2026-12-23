package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.tuple.Pair;

public class YQ implements YM {
   private final String type;
   private final float agb;
   private final List<YM> elements = new ArrayList<>();
   private final Ys agJ;
   private final String icon;
   private boolean agP;
   private boolean collapsed;
   private boolean aSe;

   YQ(Ys var1, String var2, String var3, float var4) {
      this.agJ = var1;
      this.type = var2;
      this.icon = var3;
      this.agb = var4;
   }

   public YQ a(YN<?, ?> var1) {
      if (var1 != null) {
         this.elements.add(var1);
      }

      return this;
   }

   public YQ fh(String var1) {
      this.elements.add(new YQ.c(var1));
      return this;
   }

   public YQ a(boolean var1, String var2, At.a var3) {
      return var1 ? this.a(var2, var3) : this;
   }

   public YQ a(String var1, At.a var2) {
      this.elements.add(new YQ.a(var1, var2));
      return this;
   }

   public YQ b(String var1, At.a var2) {
      this.elements.add(new YQ.b(var1, var2));
      return this;
   }

   public YQ a(boolean var1, String var2, String var3, At.a var4) {
      return var1 ? this.b(var2, var3, var4) : this;
   }

   public YQ b(String var1, String var2, At.a var3) {
      this.elements.add(new YQ.a(var1, var2, var3));
      return this;
   }

   public YQ a(boolean var1, String var2, String var3, At.a var4, boolean var5) {
      return var1 ? this.a(var2, var3, var4, var5) : this;
   }

   public YQ a(String var1, String var2, At.a var3, boolean var4) {
      this.elements.add(new YQ.a(var1, var2, var3, var4));
      return this;
   }

   public YQ fi(String var1) {
      return this.v(var1, (String)null);
   }

   public YQ b(String var1, gN var2) {
      return this.v(var1, var2.nz());
   }

   public YQ v(String var1, String var2) {
      YQ var3 = new YQ(this.agJ, var1, var2, this.agb);
      this.elements.add(var3);
      return var3;
   }

   public YQ a(boolean var1, YN<?, ?>... var2) {
      return var1 ? this.a(var2) : this;
   }

   public YQ a(YN<?, ?>... var1) {
      for (YN var5 : var1) {
         if (var5 != null) {
            this.a(var5);
         }
      }

      return this;
   }

   @Deprecated
   public YQ b(String var1, zu<?> var2) {
      this.elements.add(new YQ.d(var1, var2));
      return this;
   }

   @Deprecated
   public YQ K(zu<?> var1) {
      this.b("", var1);
      return this;
   }

   public YQ a(YM var1) {
      this.elements.add(var1);
      return this;
   }

   public void ey(boolean var1) {
      this.agP = var1;
   }

   public void ez(boolean var1) {
      this.collapsed = var1;
   }

   public YQ aox() {
      this.aSe = true;
      return this;
   }

   public boolean aoy() {
      return this.aSe;
   }

   public String getName() {
      return this.type;
   }

   public boolean isEmpty() {
      return this.elements.isEmpty();
   }

   public List<YM> getElements() {
      return this.elements;
   }

   public Map<zu<?>, String> r(Yq var1) {
      LinkedHashMap var2 = new LinkedHashMap();

      for (YM var4 : this.elements) {
         Pair var5 = var4.a(var1, this.agb);
         var2.put(var5.getRight(), var5.getLeft());
      }

      return var2;
   }

   @Override
   public Pair<String, zu<?>> a(Yq var1, float var2) {
      nc var3 = db.getInstance().fI().r(nc.rb());
      FN var4 = new FN(this.agJ, var3, this.type, this.agb, this.icon, this.agP, this.collapsed);

      for (YM var6 : this.elements) {
         Pair var7 = var6.a(var1, var2);
         var4.a((String)var7.getLeft(), (zu<?>)var7.getRight());
      }

      return Pair.of(this.type, var4);
   }

   public static class a implements YM {
      private final String name;
      private final String description;
      private final At.a Yw;
      private final boolean aSf;

      public a(String var1, At.a var2) {
         this(var1, null, var2);
      }

      public a(String var1, String var2, At.a var3) {
         this(var1, var2, var3, false);
      }

      public a(String var1, String var2, At.a var3, boolean var4) {
         this.name = var1;
         this.description = var2;
         this.Yw = var3;
         this.aSf = var4;
      }

      @Override
      public Pair<String, zu<?>> a(Yq var1, float var2) {
         FH var3 = new FH(var2, "", this.aSf ? null : this.description, ((AO)new AO(this.name).bT("mod-option-button")).f(this.Yw));
         if (this.aSf) {
            var3.y(new II(this.description).a(IJ.a.MOUSE_BOTTOM));
         }

         return Pair.of(this.name, var3);
      }
   }

   public static class b implements YM {
      private final String name;
      private final String description;
      private final At.a Yw;

      public b(String var1, At.a var2) {
         this(var1, null, var2);
      }

      public b(String var1, String var2, At.a var3) {
         this.name = var1;
         this.description = var2;
         this.Yw = var3;
      }

      @Override
      public Pair<String, zu<?>> a(Yq var1, float var2) {
         Az var3 = new Az("mod-list-options-option-header-buttons", gP.vk).f(this.Yw).cd(LC.b("Click again to delete"));
         FH var4 = new FH(var2, this.name, this.description, var3);
         var4.bU("mod-option-button");
         var3.bU("mod-option-button");
         return Pair.of(this.name, var4);
      }
   }

   public static class c implements YM {
      private final String name;

      public c(String var1) {
         this.name = var1;
      }

      @Override
      public Pair<String, zu<?>> a(Yq var1, float var2) {
         FH var3 = new FH(var2, this.name, null, null, null, null, "", new zt(), true);
         if (!db.eX()) {
            var3.EH().bT("mod-options-category-label");
         }

         return Pair.of(this.name, var3);
      }
   }

   public static class d implements YM {
      private final String name;
      private final zu<?> VI;

      public d(String var1, zu<?> var2) {
         this.name = var1;
         this.VI = var2;
      }

      @Override
      public Pair<String, zu<?>> a(Yq var1, float var2) {
         return Pair.of(this.name, this.VI);
      }
   }
}
