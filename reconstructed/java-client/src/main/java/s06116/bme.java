package mc;
import java.io.FileNotFoundException;
import java.io.StreamCorruptedException;
import net.badlion.clientcommon.util.aT;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bme extends bly {
   public net.optifine.shaders.MultiTexID getMultiTexID() {
      return null;
   }

   private static final Logger g = LogManager.getLogger();
   protected final jy f;

   public bme(jy var1) {
      this.f = var1;
   }

   public void a(bni var1) throws java.io.IOException {
      this.c();
      bnh var2 = var1.getResourceImage(this.f);
      int[] var3 = null;
      int var4 = 0;
      int var5 = 0;

      try {
         aT var6 = var2.readImageData();
         var4 = var6.getWidth();
         var5 = var6.getHeight();
         var3 = var6.bBL();
      } catch (FileNotFoundException var10) {
      }

      if (var3 == null) {
         throw new StreamCorruptedException();
      } else {
         boolean var11 = false;
         boolean var7 = false;
         if (var2.c()) {
            try {
               bon var8 = var2.a("texture");
               if (var8 != null) {
                  var11 = var8.a();
                  var7 = var8.b();
               }
            } catch (RuntimeException var9) {
               g.warn("Failed reading metadata of: " + this.f, var9);
            }
         }

         bml.uploadTextureImageAllocate(this.b(), var3, var4, var5, var11, var7);
      }
   }
}
