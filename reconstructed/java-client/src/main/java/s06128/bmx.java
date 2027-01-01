package mc;
import com.google.common.base.Charsets;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.hooks.o;
import net.badlion.clientcommon.util.aT;
import net.badlion.clientcommon.util.x;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class bmx implements bnk {
   private static final Logger b = LogManager.getLogger();
   public final File a;

   public bmx(File var1) {
      this.a = var1;
   }

   private static String c(jy var0) {
      return "assets/" + var0.b() + '/' + var0.a();
   }

   protected static String a(File var0, File var1) {
      return var0.toURI().relativize(var1.toURI()).getPath();
   }

   @Override
   public InputStream getInputStreamIfExists(jy var1) throws IOException {
      return this.getInputStreamByNameIfExists(c(var1));
   }

   @Override
   public bgm getBlockDefinitionIfExists(jy var1) throws IOException {
      InputStream var2 = this.getInputStreamIfExists(var1);
      if (var2 != null) {
         bgm var5;
         try (BufferedReader var3 = x.j(var2)) {
            var5 = bgm.a(var3);
         } finally {
            var2.close();
         }

         return var5;
      } else {
         return null;
      }
   }

   @Override
   public bgl getModelBlockIfExists(jy var1) throws IOException {
      InputStream var2 = this.getInputStreamIfExists(var1);
      if (var2 != null) {
         bgl var5;
         try (BufferedReader var3 = x.j(var2)) {
            var5 = bgl.a(var3);
         } finally {
            var2.close();
         }

         return var5;
      } else {
         return null;
      }
   }

   @Override
   public aT getImageDataIfExists(jy var1) throws IOException {
      InputStream var2 = this.getInputStreamIfExists(var1);
      if (var2 != null) {
         BufferedImage var3 = o.readBufferedImage(var2);
         if (var3 != null) {
            return new aT(var3);
         }
      }

      return null;
   }

   @Override
   public InputStream a(jy var1) throws FileNotFoundException, IOException {
      InputStream var2 = this.getInputStreamIfExists(var1);
      if (var2 == null) {
         throw new FileNotFoundException(var1.toString());
      } else {
         return var2;
      }
   }

   @Override
   public boolean b(jy var1) {
      return this.b(c(var1));
   }

   protected abstract InputStream getInputStreamByNameIfExists(String var1) throws IOException;

   protected abstract InputStream a(String var1) throws IOException;

   protected abstract boolean b(String var1);

   protected void c(String var1) {
      b.warn("ResourcePack: ignored non-lowercase namespace: %s in %s", new Object[]{var1, this.a});
   }

   @Override
   public <T extends bnw> T a(bny var1, String var2) throws java.io.IOException {
      return a(var1, this.a("pack.mcmeta"), var2);
   }

   static <T extends bnw> T a(bny var0, InputStream var1, String var2) {
      Object var3 = null;
      BufferedReader var4 = null;

      try {
         var4 = new BufferedReader(new InputStreamReader(var1, Charsets.UTF_8));
         var3 = new JsonParser().parse(var4).getAsJsonObject();
      } catch (RuntimeException var9) {
         throw new JsonParseException(var9);
      } finally {
         IOUtils.closeQuietly(var4);
      }

      return (T)var0.a(var2, (JsonObject)var3);
   }

   @Override
   public BufferedImage a() throws java.io.IOException {
      BufferedImage var3;
      try (InputStream var1 = this.a("pack.png")) {
         var3 = m.g(bml.a(var1));
      }

      return var3;
   }

   @Override
   public String b() {
      return this.a.getName();
   }
}
