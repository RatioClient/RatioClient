package net.badlion.a;
import mc.*;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.mlomb.freetypejni.Face;
import com.mlomb.freetypejni.Library;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MN {
   private static final Logger LOGGER = LogManager.getLogger(MN.class);
   public static int ayR = 18;
   private final List<Face> qc;
   public String debugName;

   private MN(List<Face> var1) {
      this.qc = Lists.reverse(var1);
   }

   public static MN a(Library var0, File var1) {
      Face var2 = var0.newFace(var1.getAbsolutePath(), 0);
      if (var2 == null) {
         return null;
      } else {
         MN var3 = new MN(Collections.singletonList(var2));
         var3.debugName = var1.getAbsolutePath();
         return var3;
      }
   }

   public static MN a(Library var0, List<String> var1) {
      ArrayList var2 = new ArrayList();

      for (String var4 : var1) {
         try (InputStream var5 = MN.class.getResourceAsStream(var4)) {
            if (var5 == null) {
               LOGGER.error("Failed to find stream for font: " + var4);
            } else {
               ByteArrayOutputStream var7 = new ByteArrayOutputStream();
               IOUtils.copy(var5, var7);
               byte[] var8 = var7.toByteArray();
               Face var9 = var0.newFace(var8, 0);
               if (var9 == null) {
                  LOGGER.error("FT Failed trying to load face for : " + var4);
               } else {
                  var2.add(var9);
               }
            }
         } catch (Exception var23) {
            LOGGER.warn("Failed to load font " + var4 + " : " + var23.getMessage(), var23);
            return null;
         }
      }

      MN var24 = new MN(var2);
      var24.debugName = Joiner.on(' ').join(var1);
      return var24;
   }

   public List<Face> Pw() {
      return this.qc;
   }

   public void bH(float var1) {
      for (Face var3 : this.qc) {
         var3.setPixelSizes(0.0F, var1);
      }
   }
}
