package mc;
import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import net.badlion.a.aBP;
import net.badlion.clientcommon.hooks.o;
import net.badlion.clientcommon.util.aT;
import org.apache.commons.io.IOUtils;

public class bno implements bnh {
   private final Map<String, bnw> a = Maps.newHashMap();
   private final String b;
   private final jy c;
   private final InputStream d;
   private final InputStream e;
   private final bny f;
   private boolean g;
   private JsonObject h;
   public int packPos;
   public bnk resourcePack;

   public bno(String var1, jy var2, InputStream var3, InputStream var4, bny var5) {
      this.b = var1;
      this.c = var2;
      this.d = var3;
      this.e = var4;
      this.f = var5;
   }

   @Override
   public jy a() {
      return this.c;
   }

   @Override
   public InputStream b() {
      return this.d;
   }

   @Override
   public boolean c() {
      return this.e != null;
   }

   @Override
   public <T extends bnw> T a(String var1) {
      if (!this.c()) {
         return null;
      } else {
         if (this.h == null && !this.g) {
            this.g = true;
            BufferedReader var2 = null;

            try {
               var2 = new BufferedReader(new InputStreamReader(this.e));
               this.h = new JsonParser().parse(var2).getAsJsonObject();
            } finally {
               IOUtils.closeQuietly(var2);
            }
         }

         bnw var6 = this.a.get(var1);
         if (var6 == null) {
            var6 = this.f.a(var1, this.h);
         }

         return (T)var6;
      }
   }

   @Override
   public String d() {
      return this.b;
   }

   @aBP
   @Override
   public int getResourcePackPosition() {
      return this.packPos;
   }

   @Override
   public bnk getResourcePack() {
      return this.resourcePack;
   }

   @Override
   public aT readImageData() throws FileNotFoundException, IOException {
      bnk var1 = this.resourcePack;
      if (var1 != null) {
         aT var3 = var1.getImageDataIfExists(this.c);
         if (var3 == null) {
            throw new FileNotFoundException(this.c.toString());
         } else {
            IOUtils.closeQuietly(this.d);
            return var3;
         }
      } else {
         BufferedImage var2 = o.readBufferedImage(this.d);
         if (var2 == null) {
            throw new FileNotFoundException(this.c.toString());
         } else {
            return new aT(var2);
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof bno)) {
         return false;
      } else {
         bno var2 = (bno)var1;
         if (this.c != null) {
            if (!this.c.equals(var2.c)) {
               return false;
            }
         } else if (var2.c != null) {
            return false;
         }

         if (this.b != null) {
            if (!this.b.equals(var2.b)) {
               return false;
            }
         } else if (var2.b != null) {
            return false;
         }

         return true;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.b != null ? this.b.hashCode() : 0;
      return 31 * var1 + (this.c != null ? this.c.hashCode() : 0);
   }
}
