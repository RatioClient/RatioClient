package mc;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.hash.Hashing;
import com.google.common.io.Files;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.OK;
import net.badlion.a.WK;
import net.badlion.a.aPd;
import net.badlion.a.aQm;
import net.badlion.a.db;
import net.badlion.clientcommon.hooks.m;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.comparator.LastModifiedFileComparator;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bnm {
   private static final Logger c = LogManager.getLogger();
   private static final FileFilter d = new bnm$1();
   private final File e;
   public final bnk a;
   public final File f;
   public final bny b;
   public bnk g;
   private final ReentrantLock h = new ReentrantLock();
   private ListenableFuture<Object> i;
   private List<bnm.a> j = Lists.newArrayList();
   public List<bnm.a> k = Lists.newArrayList();

   public bnm(File var1, File var2, bnk var3, bny var4, avh var5) {
      this.e = var1;
      this.f = var2;
      this.a = var3;
      this.b = var4;
      this.g();
      this.a();
      Iterator var6 = OK.B(var5.k).iterator();
      if (!this.f.exists()) {
         this.f.mkdirs();
      }

      while (var6.hasNext()) {
         String var7 = (String)var6.next();

         for (bnm.a var9 : this.j) {
            if (var9.d().equals(var7)) {
               if (var9.f() == 1 || var5.l.contains(var9.d())) {
                  this.k.add(var9);
                  break;
               }

               var6.remove();
               c.warn("Removed selected resource pack {} because it's no longer compatible", new Object[]{var9.d()});
            }
         }
      }
   }

   private void g() {
      if (this.e.exists()) {
         if (!this.e.isDirectory() && (!this.e.delete() || !this.e.mkdirs())) {
            c.warn("Unable to recreate resourcepack folder, it exists but is not a directory: " + this.e);
         }
      } else if (!this.e.mkdirs()) {
         c.warn("Unable to create resourcepack folder: " + this.e);
      }
   }

   private List h() {
      return this.e.isDirectory() ? Arrays.asList(this.e.listFiles(d)) : Collections.emptyList();
   }

   public void a() {
      ArrayList var1 = Lists.newArrayList();

      for (WK var3 : OK.a(new aPd(this))) {
         var1.add(((aQm)var3).bJD());
      }

      for (bnm.a var5 : this.j) {
         var5.b();
      }

      c.info("Update Resource Packs Before : " + this.j.size());
      this.j = var1;
      c.info("Update Resource Packs After : " + this.j.size());
   }

   public List<bnm.a> b() {
      return ImmutableList.copyOf(this.j);
   }

   public List getMutableRepositoryEntries() {
      return this.k;
   }

   public List<bnm.a> c() {
      return ImmutableList.copyOf(this.k);
   }

   public void a(List<bnm.a> var1) {
      this.k.clear();
      this.k.addAll(var1);
   }

   public File d() {
      return this.e;
   }

   public ListenableFuture<Object> a(String var1, String var2) {
      String var3;
      if (var2.matches("^[a-f0-9]{40}$")) {
         var3 = var2;
      } else {
         var3 = "legacy";
      }

      File var4 = new File(this.f, var3);
      this.h.lock();

      try {
         this.f();
         if (var4.exists() && var2.length() == 40) {
            try {
               String var5 = Hashing.sha1().hashBytes(Files.toByteArray(var4)).toString();
               if (var5.equals(var2)) {
                  db.getInstance().fC().b(var4, var2);
                  return this.a(var4);
               }

               c.warn("File " + var4 + " had wrong hash (expected " + var2 + ", found " + var5 + "). Deleting it.");
               FileUtils.deleteQuietly(var4);
            } catch (IOException var14) {
               c.warn("File " + var4 + " couldn't be hashed. Deleting it.", var14);
               FileUtils.deleteQuietly(var4);
            }
         }

         this.i();
         axr var16 = new axr();
         Map var6 = ave.ak();
         ave var7 = ave.A();
         Futures.getUnchecked(var7.a(new bnm$2(this, var7, var16)));
         SettableFuture var8 = SettableFuture.create();
         this.i = nj.a(var4, var1, var6, 52428800, var16, var7.O());
         Futures.addCallback(this.i, new bnm$3(this, var4, var2, var8));
         return this.i;
      } finally {
         this.h.unlock();
      }
   }

   private void i() {
      List<File> var1 = Lists.newArrayList(FileUtils.listFiles(this.f, TrueFileFilter.TRUE, (IOFileFilter)null));
      Collections.sort(var1, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
      int var2 = 0;

      for (File var4 : var1) {
         if (var2++ >= 10) {
            c.info("Deleting old server resource pack " + var4.getName());
            FileUtils.deleteQuietly(var4);
         }
      }
   }

   public ListenableFuture<Object> a(File var1) {
      this.g = new bnc(var1);
      return ave.A().B();
   }

   public bnk e() {
      return this.g;
   }

   public void f() {
      this.h.lock();

      try {
         if (this.i != null) {
            this.i.cancel(true);
         }

         this.i = null;
         if (this.g != null) {
            this.g = null;
            ave.A().B();
         }
      } finally {
         this.h.unlock();
      }
   }

   public class a {
      private final File b;
      private bnk c;
      private boj d;
      private BufferedImage e;
      public jy f;

      public a(File var2) {
         this.b = var2;
      }

      public void a() throws java.io.IOException {
         this.c = (bnk)(this.b.isDirectory() ? new bnd(this.b) : new bnc(this.b));
         this.d = this.c.a(bnm.this.b, "pack");
         this.b();
      }

      public void a(bmj var1) {
         if (this.f == null) {
            BufferedImage var2 = null;

            try {
               var2 = this.c.a();
            } catch (Exception var5) {
               bnm.c.info("Failed to bind texture pack Icon for: " + this.d());
               bnm.c.catching(var5);
            }

            if (var2 == null) {
               try {
                  var2 = bnm.this.a.a();
               } catch (IOException var4) {
                  bnm.c.info("Failed to bind default texture pack Icon for: " + this.d());
                  bnm.c.catching(var4);
               }
            }

            if (var2 != null) {
               var2 = m.g(var2);
               this.f = var1.a("texturepackicon", new blz(var2));
            }

            this.b();
         }

         if (this.f != null) {
            var1.a(this.f);
         }
      }

      public void unbindTexturePackIcon(bmj var1) {
         if (this.f != null) {
            var1.c(this.f);
            this.f = null;
         }
      }

      public void b() {
         if (this.c instanceof Closeable) {
            IOUtils.closeQuietly((Closeable)this.c);
         }
      }

      public bnk c() {
         return this.c;
      }

      public String d() {
         return this.c.b();
      }

      public String e() {
         return this.d == null ? ANames.mEnum() + "Invalid pack.mcmeta (or missing 'pack' section)" : this.d.a().d();
      }

      public int f() {
         return this.d == null ? 0 : this.d.b();
      }

      public File getResourcePackFile() {
         return this.b;
      }

      @Override
      public boolean equals(Object var1) {
         return this == var1 ? true : (var1 instanceof bnm.a ? this.toString().equals(var1.toString()) : false);
      }

      @Override
      public int hashCode() {
         return this.toString().hashCode();
      }

      @Override
      public String toString() {
         return String.format("%s:%s:%d", this.b.getName(), this.b.isDirectory() ? "folder" : "zip", this.b.lastModified());
      }
   }
}
