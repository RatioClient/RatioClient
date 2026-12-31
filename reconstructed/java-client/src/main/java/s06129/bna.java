package mc;
import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.badlion.a.cn;
import net.badlion.clientcommon.util.aT;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;

public class bna implements bnk {
   public static final Set<String> a = ImmutableSet.of("minecraft", "realms", "skyblockaddons");
   private final Map<String, File> b;
   private final ZipFile assetsRoot;
   private final net.badlion.a.cm componentCache;

   public bna(Map<String, File> var1, ZipFile var2) {
      this.b = var1;
      this.assetsRoot = var2;
      this.componentCache = new net.badlion.a.cm(new cn(this));
   }

   @Override
   public InputStream getInputStreamIfExists(jy var1) throws FileNotFoundException {
      InputStream var2 = this.d(var1);
      return var2 != null ? var2 : this.c(var1);
   }

   @Override
   public bgm getBlockDefinitionIfExists(jy var1) throws IOException {
      return (bgm)this.componentCache.b(var1);
   }

   @Override
   public bgl getModelBlockIfExists(jy var1) throws IOException {
      return (bgl)this.componentCache.c(var1);
   }

   @Override
   public aT getImageDataIfExists(jy var1) throws FileNotFoundException {
      return this.componentCache.d(var1);
   }

   @Override
   public InputStream a(jy var1) throws FileNotFoundException {
      InputStream var2 = this.getInputStreamIfExists(var1);
      if (var2 == null) {
         throw new FileNotFoundException(var1.a());
      } else {
         return var2;
      }
   }

   public InputStream c(jy var1) throws FileNotFoundException {
      File var2 = this.b.get(var1.toString());
      return var2 != null && var2.isFile() ? new FileInputStream(var2) : null;
   }

   private InputStream d(jy var1) {
      String var2 = resourceLocationToPath(var1);
      ZipFile var3 = this.assetsRoot;
      if (var3 != null) {
         ZipEntry var4 = var3.getEntry(var2);
         if (var4 != null) {
            try {
               return var3.getInputStream(var4);
            } catch (IOException var6) {
               LogManager.getLogger().error("Could not read resource from zip file: {}", var2, var6);
            }
         }
      }

      return x.getResourceAsStream(var2);
   }

   @Override
   public boolean b(jy var1) {
      String var2 = resourceLocationToPath(var1);
      ZipFile var3 = this.assetsRoot;
      if (var3 != null && var3.getEntry(var2) != null) {
         return true;
      } else {
         URL var4 = x.getResource(var2);
         return var4 != null ? true : this.b.containsKey(var1.toString());
      }
   }

   @Override
   public Set<String> c() {
      return a;
   }

   @Override
   public <T extends bnw> T a(bny var1, String var2) throws java.io.IOException {
      try {
         FileInputStream var3 = new FileInputStream(this.b.get("pack.mcmeta"));
         return bmx.a(var1, var3, var2);
      } catch (RuntimeException var4) {
         return null;
      } catch (FileNotFoundException var5) {
         return null;
      }
   }

   @Override
   public BufferedImage a() throws java.io.IOException {
      return bml.a(bna.class.getResourceAsStream("/" + new jy("pack.png").a()));
   }

   @Override
   public String b() {
      return "Default";
   }

   private static String resourceLocationToPath(jy var0) {
      return "assets/" + var0.b() + '/' + var0.a();
   }
}
