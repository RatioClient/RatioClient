package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL30;

public class Nx {
   private static final Logger LOGGER = LogManager.getLogger(Nx.class);
   private int aAT;
   private int ayf = 0;
   boolean initialized = false;
   private final Map<aCW, net.badlion.clientcommon.util.j.a> aAU = new HashMap<>();
   private final Map<aCW, Integer> aAV = new HashMap<>();
   private int aAW;
   private int aAX;

   public void copy(int var1, int var2, int var3) {
      int var4 = GL11.glGetInteger(36006);
      int var5 = GL11.glGetInteger(36010);
      GL30.glBindFramebuffer(36008, this.aAW);
      GL30.glBindFramebuffer(36009, this.aAX);

      for (int var6 = 0; var6 < 6; var6++) {
         GL30.glFramebufferTextureLayer(36009, 36064, this.aAT, var6, this.ayf);
         GL30.glFramebufferTexture2D(36008, 36064, 3553, var1, var6);
         GL30.glBlitFramebuffer(0, 0, var2, var3, 0, 0, var2, var3, 16384, 9728);
         var2 /= 2;
         var3 /= 2;
         if (var2 == 0 || var3 == 0) {
            break;
         }
      }

      GL30.glBindFramebuffer(36008, var5);
      GL30.glBindFramebuffer(36009, var4);
   }

   public void initialize() {
      aCX var1 = db.getInstance().eY();
      Map var2 = var1.bsD();

      for (Entry var4 : var2.entrySet()) {
         if (((aCW)var4.getKey()).brv().getCategory() == aNG.NAMETAG_ICONS) {
            aNM var5 = (aNM)var4.getValue();
            String var6 = var1.a(var5);
            net.badlion.clientcommon.util.j.a var7 = db.jl.mh(var6);
            this.aAU.put((aCW)var4.getKey(), var7);
         }
      }

      int var8 = this.aAU.size();
      this.aAT = GL11.glGenTextures();
      GL11.glBindTexture(35866, this.aAT);
      GL11.glTexParameteri(35866, 10241, 9984);
      GL11.glTexParameteri(35866, 10240, 9728);
      GL11.glTexParameteri(35866, 33085, 5);
      short var9 = 256;

      for (int var10 = 0; var10 < 6; var10++) {
         GL12.glTexImage3D(35866, var10, 32856, var9, var9, var8, 0, 6408, 5121, aJv.e(0L, var9 * var9 * var8 * 4));
         var9 /= 2;
      }

      GL11.glBindTexture(35866, 0);
      this.aAW = GL30.glGenFramebuffers();
      this.aAX = GL30.glGenFramebuffers();
   }

   public int I(aCU var1) {
      if (!this.initialized) {
         this.initialize();
         this.initialized = true;
      }

      aCW var2 = var1.brK();
      Integer var3 = this.aAV.get(var2);
      if (var3 == null) {
         if (!db.getInstance().eY().Q(var1)) {
            LOGGER.debug("Texture index = -1 because bindCosmetic = false");
            return -1;
         } else {
            aCX var4 = db.getInstance().eY();
            aNM var5 = var4.a(var2);
            String var6 = var4.a(var5);
            LOGGER.debug("Caching texture id for {}", var6);
            int var7 = db.jl.mc(var6);
            net.badlion.clientcommon.util.j.a var8 = this.aAU.get(var2);
            if (var8 == null) {
               var8 = db.jl.mh(var6);
               if (var8 == null) {
                  LOGGER.debug("Texture index = -1 because imageSize = null");
                  return -1;
               }

               this.aAU.put(var2, var8);
            }

            if (var7 == -1) {
               LOGGER.error("getTextureId returned -1 for {}, but got {}/{} dimensions", var6, var8.getWidth(), var8.getHeight());
               return -1;
            } else {
               LOGGER.debug("Caching texture {}/{} {}/{}", var6, var7, var8.getWidth(), var8.getHeight());
               this.copy(var7, var8.getWidth(), var8.getHeight());
               int var9 = this.ayf++;
               this.aAV.put(var2, var9);
               return var9;
            }
         }
      } else {
         return var3;
      }
   }

   public int Qs() {
      return this.aAT;
   }

   public net.badlion.clientcommon.util.j.a J(aCU var1) {
      return this.aAU.get(var1.brK());
   }
}
