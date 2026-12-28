package mc;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Table;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.a.cG;

public class ama {
   private static final Joiner a = Joiner.on(", ");
   private static final Function<amo, String> b = new ama$1();
   private final afh c;
   private final List<amo> properties;
   private final ImmutableList<alz> e;

   public ama(afh var1, amo... var2) {
      this.c = var1;
      Arrays.sort(var2, new ama$2(this));
      this.properties = Arrays.asList(var2);
      HashMap var3 = Maps.newHashMap();
      ArrayList var4 = Lists.newArrayList();

      for (List var6 : cm.a(this.e())) {
         Map var7 = cw.b(this.properties, var6);
         ama.a var8 = new ama.a(var1, var7);
         var3.put(var7, var8);
         var4.add(var8);
      }

      for (ama.a var10 : (Iterable<a>)(var4)) {
         var10.a(var3);
      }

      this.e = ImmutableList.copyOf(var4);
   }

   public ImmutableList<alz> a() {
      return this.e;
   }

   private List<Iterable<Comparable>> e() {
      List<Iterable<Comparable>> var1 = Lists.newArrayList();

      for (int var2 = 0; var2 < this.properties.size(); var2++) {
         var1.add((Iterable<Comparable>)this.properties.get(var2).c());
      }

      return var1;
   }

   public alz b() {
      return (alz)this.e.get(0);
   }

   public afh c() {
      return this.c;
   }

   public Collection<amo> d() {
      return this.properties;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("block", afh.c.c(this.c)).add("properties", Iterables.transform(this.properties, b)).toString();
   }

   public static class a extends aly {
      private final afh a;
      private final Map<amo, Comparable> properties;
      private ImmutableMap<amo, Comparable> immutableProperties;
      private Table<amo, Comparable, alz> propertyValueTable;
      private final Map<amo, Comparable> hashProperties;

      private a(afh var1, Map<amo, Comparable> var2) {
         this.a = var1;
         this.properties = var2;
         this.hashProperties = new HashMap<>(var2);
      }

      public Collection<amo> a() {
         return Collections.unmodifiableCollection(this.properties.keySet());
      }

      public <T extends Comparable<T>> T b(amo<T> var1) {
         return (T)(!this.hashProperties.containsKey(var1) ? var1.c().toArray()[0] : var1.b().cast(this.hashProperties.get(var1)));
      }

      public <T extends Comparable<T>, V extends T> alz a(amo<T> var1, V var2) {
         if (!this.hashProperties.containsKey(var1)) {
            return this;
         } else if (!var1.c().contains(var2)) {
            return this;
         } else {
            return (alz)(this.hashProperties.get(var1) == var2 ? this : (alz)this.propertyValueTable.get(var1, var2));
         }
      }

      public Map<amo, Comparable> getRawProperties() {
         return this.properties;
      }

      public Map<amo, Comparable> getHashProperties() {
         return this.hashProperties;
      }

      public ImmutableMap<amo, Comparable> b() {
         ImmutableMap var1 = this.immutableProperties;
         return var1 == null ? (this.immutableProperties = ImmutableMap.copyOf(this.properties)) : var1;
      }

      public afh c() {
         return this.a;
      }

      public boolean equals(Object var1) {
         return this == var1;
      }

      public int hashCode() {
         return this.properties.hashCode();
      }

      public void a(Map<Map<amo, Comparable>, ama.a> var1) {
         if (this.propertyValueTable != null) {
            throw new IllegalStateException();
         } else {
            Map var2 = this.properties;
            HashBasedTable var3 = HashBasedTable.create(var2.size(), 2);

            for (Entry var5 : (Iterable<Entry>) var2.entrySet()) {
               amo var6 = (amo)var5.getKey();
               Comparable var7 = (Comparable)var5.getValue();

               for (Comparable var9 : (Iterable<Comparable>) var6.c()) {
                  if (var9 != var7) {
                     Comparable var10 = (Comparable) var2.put(var6, var9);
                     var3.put(var6, var9, var1.get(var2));
                     var2.put(var6, var10);
                  }
               }
            }

            this.propertyValueTable = var3;
         }
      }

      private Map<amo, Comparable> b(amo var1, Comparable var2) {
         HashMap var3 = Maps.newHashMap(this.properties);
         var3.put(var1, var2);
         return var3;
      }
   }
}
