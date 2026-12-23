package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public class NJ {
   private static final Logger LOGGER = LogManager.getLogger(NJ.class);
   private static final String aCB = "/assets/minecraft/blc/textures/cosmetics/particles/";
   public static final WJ aCC = db.jd.dY("blc/textures/slideout/emotes/mc-particles.png");
   private static NJ aCD;
   public final PN aCE = new PN(11, 11, GL11.glGetInteger(3379));

   @Nullable
   public static PM dk(String var0) {
      return QZ().dl(var0);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Nullable
   private PM dl(String var1) {
      PM var2 = this.aCE.dv(var1);
      if (var2 != null) {
         return var2;
      } else {
         try (InputStream var3 = NJ.class.getResourceAsStream("/assets/minecraft/blc/textures/cosmetics/particles/" + var1 + aCX.getExtension())) {
            if (var3 == null) {
               if (LOGGER.isDebugEnabled()) {
                  LOGGER.error("Missing particle texture {}", var1);
               }

               return null;
            } else if (!aCX.csB) {
               return this.aCE.b(var1, net.badlion.clientcommon.hooks.o.readBufferedImage(var3));
            } else {
               AVIFInfo var5 = new AVIFInfo();
               ByteBuffer var6 = net.badlion.clientcommon.util.j.i(var3);
               dh var7 = db.getInstance().getWrapper();
               ByteBuffer[] var8 = var7.loadResource(var6, var5);
               boolean var34 = false /* VF: Semaphore variable */;

               PM var9;
               try {
                  var34 = true;
                  var9 = this.aCE.a(var1, var8[0], var5);
                  var34 = false;
               } finally {
                  if (var34) {
                     for (ByteBuffer var18 : var8) {
                        var7.deleteResource(var18);
                     }
                  }
               }

               for (ByteBuffer var13 : var8) {
                  var7.deleteResource(var13);
               }

               return var9;
            }
         } catch (IOException var39) {
            LOGGER.error("Failed to load particle texture", var39);
            return null;
         }
      }
   }

   public PN QY() {
      return this.aCE;
   }

   public static NJ QZ() {
      if (aCD == null) {
         aCD = new NJ();
      }

      return aCD;
   }
}
