package mc;
import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bnn implements bng {
   private static final Logger a = LogManager.getLogger();
   private static final Joiner b = Joiner.on(", ");
   private final Map<String, bnb> c = Maps.newHashMap();
   private final List<bnj> d = Lists.newArrayList();
   private final Set<String> e = Sets.newLinkedHashSet();
   private final bny f;

   public bnn(bny var1) {
      this.f = var1;
   }

   public void a(bnk var1) {
      for (String var3 : var1.c()) {
         this.e.add(var3);
         bnb var4 = this.c.get(var3);
         if (var4 == null) {
            var4 = new bnb(this.f);
            this.c.put(var3, var4);
         }

         var4.a(var1);
      }
   }

   @Override
   public Set<String> a() {
      return this.e;
   }

   @Override
   public bnh getResourceImage(jy var1) throws FileNotFoundException {
      bni var2 = this.c.get(var1.b());
      if (var2 != null) {
         return var2.getResourceImage(var1);
      } else {
         throw new FileNotFoundException(var1.toString());
      }
   }

   @Override
   public bnh getResourceIfExists(jy var1) throws FileNotFoundException {
      bni var2 = this.c.get(var1.b());
      return var2 != null ? var2.getResourceIfExists(var1) : null;
   }

   @Override
   public InputStream openStreamIfExists(jy var1) throws FileNotFoundException {
      bni var2 = this.c.get(var1.b());
      return var2 != null ? var2.openStreamIfExists(var1) : null;
   }

   @Override
   public List<InputStream> getAllStreams(jy var1) throws java.io.IOException {
      bni var2 = this.c.get(var1.b());
      if (var2 != null) {
         return var2.getAllStreams(var1);
      } else {
         throw new FileNotFoundException(var1.toString());
      }
   }

   @Override
   public List<bgm> getAllBlockDefinitions(jy var1) throws IOException {
      bni var2 = this.c.get(var1.b());
      if (var2 != null) {
         return var2.getAllBlockDefinitions(var1);
      } else {
         throw new FileNotFoundException(var1.toString());
      }
   }

   @Override
   public bgl getModelBlock(jy var1) throws IOException {
      bni var2 = this.c.get(var1.b());
      if (var2 != null) {
         return var2.getModelBlock(var1);
      } else {
         throw new FileNotFoundException(var1.toString());
      }
   }

   @Override
   public bnh a(jy var1) throws java.io.FileNotFoundException {
      bnh var2 = this.getResourceIfExists(var1);
      if (var2 == null) {
         throw new FileNotFoundException(var1.toString());
      } else {
         return var2;
      }
   }

   @Override
   public List<bnh> b(jy var1) throws FileNotFoundException {
      bni var2 = this.c.get(var1.b());
      if (var2 != null) {
         return var2.b(var1);
      } else {
         throw new FileNotFoundException(var1.toString());
      }
   }

   private void b() {
      this.c.clear();
      this.e.clear();
   }

   @Override
   public void a(List<bnk> var1) {
      this.b();
      a.info("Reloading ResourceManager: " + b.join(Iterables.transform(var1, new bnn$1(this))));

      for (bnk var3 : var1) {
         this.a(var3);
      }

      this.c();
   }

   @Override
   public void a(bnj var1) {
      this.d.add(var1);
      var1.a(this);
   }

   private void c() {
      for (bnj var2 : this.d) {
         var2.a(this);
      }
   }
}
