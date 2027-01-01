package mc;
import com.google.common.collect.Lists;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bnb implements bni {
   private static final Logger b = LogManager.getLogger();
   protected final List<bnk> a = Lists.newArrayList();
   private final bny c;

   public bnb(bny var1) {
      this.c = var1;
   }

   public void a(bnk var1) {
      this.a.add(var1);
   }

   @Override
   public Set<String> a() {
      return null;
   }

   @Override
   public bnh getResourceIfExists(jy var1) throws FileNotFoundException {
      jy var2 = c(var1);
      InputStream var3 = null;

      for (int var4 = this.a.size() - 1; var4 >= 0; var4--) {
         bnk var5 = this.a.get(var4);
         if (var3 == null) {
            var3 = var5.getInputStreamIfExists(var2);
         }

         InputStream var6 = var5.getInputStreamIfExists(var1);
         if (var6 != null) {
            bno var7 = new bno(var5.b(), var1, var6, var3, this.c);
            var7.packPos = var4;
            var7.resourcePack = var5;
            return var7;
         }
      }

      return null;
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
   public bnh getResourceImage(jy var1) throws FileNotFoundException {
      jy var2 = c(var1);
      InputStream var3 = null;

      for (int var4 = this.a.size() - 1; var4 >= 0; var4--) {
         bnk var5 = this.a.get(var4);
         if (var3 == null) {
            var3 = var5.getInputStreamIfExists(var2);
         }

         if (var5.b(var1)) {
            bno var6 = new bno(var5.b(), var1, null, var3, this.c);
            var6.packPos = var4;
            var6.resourcePack = var5;
            return var6;
         }
      }

      throw new FileNotFoundException(var1.toString());
   }

   @Override
   public InputStream openStreamIfExists(jy var1) throws FileNotFoundException {
      List var2 = this.a;

      for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
         bnk var4 = (bnk)var2.get(var3);
         InputStream var5 = var4.getInputStreamIfExists(var1);
         if (var5 != null) {
            return var5;
         }
      }

      return null;
   }

   @Override
   public List<InputStream> getAllStreams(jy var1) throws java.io.IOException {
      ArrayList var2 = new ArrayList(this.a.size());
      int var3 = 0;

      for (int var4 = this.a.size(); var3 < var4; var3++) {
         bnk var5 = this.a.get(var3);
         InputStream var6 = var5.getInputStreamIfExists(var1);
         if (var6 != null) {
            var2.add(var6);
         }
      }

      if (var2.isEmpty()) {
         throw new FileNotFoundException(var1.toString());
      } else {
         return var2;
      }
   }

   @Override
   public List<bgm> getAllBlockDefinitions(jy var1) throws IOException {
      ArrayList var2 = Lists.newArrayList();

      for (int var3 = 0; var3 < this.a.size(); var3++) {
         bnk var4 = this.a.get(var3);
         bgm var5 = var4.getBlockDefinitionIfExists(var1);
         if (var5 != null) {
            var2.add(var5);
         }
      }

      if (var2.isEmpty()) {
         throw new FileNotFoundException(var1.toString());
      } else {
         return var2;
      }
   }

   @Override
   public bgl getModelBlock(jy var1) throws IOException {
      List var2 = this.a;

      for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
         bnk var4 = (bnk)var2.get(var3);
         bgl var5 = var4.getModelBlockIfExists(var1);
         if (var5 != null) {
            return var5;
         }
      }

      throw new FileNotFoundException(var1.toString());
   }

   protected InputStream a(jy var1, bnk var2) throws FileNotFoundException {
      InputStream var3 = var2.a(var1);
      return (InputStream)(b.isDebugEnabled() ? new bnb.a(var3, var1, var2.b()) : var3);
   }

   @Override
   public List<bnh> b(jy var1) throws FileNotFoundException {
      ArrayList var2 = Lists.newArrayList();
      jy var3 = c(var1);

      for (int var4 = 0; var4 < this.a.size(); var4++) {
         bnk var5 = this.a.get(var4);
         InputStream var6 = var5.getInputStreamIfExists(var1);
         if (var6 != null) {
            InputStream var7 = var5.getInputStreamIfExists(var3);
            bno var8 = new bno(var5.b(), var1, var6, var7, this.c);
            var8.packPos = var4;
            var8.resourcePack = var5;
            var2.add(var8);
         }
      }

      if (var2.isEmpty()) {
         throw new FileNotFoundException(var1.toString());
      } else {
         return var2;
      }
   }

   static jy c(jy var0) {
      return new jy(var0.b(), var0.a() + ".mcmeta");
   }

   static class a extends InputStream {
      private final InputStream a;
      private final String b;
      private boolean c = false;

      public a(InputStream var1, jy var2, String var3) {
         this.a = var1;
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         new Exception().printStackTrace(new PrintStream(var4));
         this.b = "Leaked resource: '" + var2 + "' loaded from pack: '" + var3 + "'\n" + var4.toString();
      }

      @Override
      public void close() throws IOException {
         this.a.close();
         this.c = true;
      }

      @Override
      protected void finalize() throws Throwable {
         if (!this.c) {
            bnb.b.warn(this.b);
         }

         super.finalize();
      }

      @Override
      public int read() throws IOException {
         return this.a.read();
      }
   }
}
