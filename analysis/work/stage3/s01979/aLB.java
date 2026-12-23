package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class aLB extends aMd {
   private static final Logger LOGGER = LogManager.getLogger(aLB.class);
   private final aMe<WJ> cND = new aMe<>();
   private final aMe<WJ> cNE = new aMe<>();
   private final aMe<Integer> cNF = new aMe<>();
   private final aMe<Integer> cNG = new aMe<>();
   private final aMe<Integer> cMZ = new aMe<>();
   private final aMe<Integer> cNa = new aMe<>();
   private final aMe<Integer> cNH = new aMe<>(1);
   private final aMe<Boolean> cNI = new aMe<>(false);
   private final aMe<Integer> cNJ = new aMe<>(0);
   private int alI = -1;
   private aLB.a[] cNK;
   private int cNL;
   private ByteBuffer cNM;
   private ByteBuffer cNN;

   @Override
   protected void bEC() {
      this.a("from", this.cND, aMp.cQt);
      this.a("to", this.cNE, aMp.cQs);
      this.a("x", this.cNF, aMp.cQo);
      this.a("y", this.cNG, aMp.cQo);
      this.a("w", this.cMZ, aMp.cQo);
      this.a("h", this.cNa, aMp.cQo);
      this.a("duration", this.cNH, aMp.cQo);
      this.a("interpolate", this.cNI, aMp.cQn);
      this.a("skip", this.cNJ, aMp.cQo);
   }

   public boolean init() {
      this.alI = db.minecraft.UM().b(this.cNE.get(), true);
      if (this.alI == -1) {
         LOGGER.error("Failed to load image {}", this.cNE.get());
         return false;
      } else {
         BufferedImage var1 = this.a(this.cND);
         if (var1 == null) {
            return false;
         } else {
            LOGGER.info("Loading custom animation from {} to {}", this.cND.get(), this.cNE.get());
            int[] var2 = net.badlion.clientcommon.hooks.o.getPixelData(var1);
            int var3 = Math.max(var2.length / (this.cNa.get() * this.cMZ.get() * 4), 1);
            if (var2.length % var3 != 0) {
               LOGGER.error("Invalid texture length {}", this.cND.get());
            }

            int var4 = var2.length / var3;
            Map var5 = this.bGr().getProperties();
            if (var5.get("tile.0") != null) {
               for (int var6 = 0; var5.get("tile." + var6) != null; var6++) {
                  var4 = var6 + 1;
               }
            }

            Integer var17 = this.cNH.get();
            int var7 = var17 != null ? var17 : 1;
            ArrayList var8 = new ArrayList();

            for (int var9 = 0; var9 < var4; var9++) {
               String var10 = (String)var5.get("tile." + var9);
               int var11 = M(var10, var9);
               String var12 = (String)var5.get("duration." + var9);
               int var13 = Math.max(M(var12, var7), 1);
               var8.add(new aLB.a(var11, var13));
            }

            this.cNK = var8.toArray(new aLB.a[0]);
            this.cNM = BufferUtils.createByteBuffer(var2.length * 4);

            for (int var21 : var2) {
               int var22 = var21 >> 24 & 0xFF;
               int var14 = var21 >> 16 & 0xFF;
               int var15 = var21 >> 8 & 0xFF;
               int var16 = var21 & 0xFF;
               this.cNM.put((byte)var14);
               this.cNM.put((byte)var15);
               this.cNM.put((byte)var16);
               this.cNM.put((byte)var22);
            }

            ((Buffer)this.cNM).flip();
            if (Boolean.TRUE.equals(this.cNI.get())) {
               this.cNN = BufferUtils.createByteBuffer(var2.length * 4);
            }

            return true;
         }
      }
   }

   @Nullable
   private BufferedImage a(aMe<WJ> var1) {
      try {
         WI var2 = db.minecraft.UN().o((WJ)var1.get());
         if (var2 == null) {
            LOGGER.error("Failed to load custom animation from {}", var1.get());
            return null;
         } else {
            return net.badlion.clientcommon.hooks.o.readBufferedImage(var2.getInputStream());
         }
      } catch (IOException var3) {
         LOGGER.error("Failed to load custom animation to {}", var1.get());
         return null;
      }
   }

   private boolean bFB() {
      aLB.a var1 = this.bFC();
      if (var1 == null) {
         return false;
      } else {
         ++var1.counter;
         if (var1.counter < var1.duration) {
            return Boolean.TRUE.equals(this.cNI.get());
         } else {
            var1.counter = 0;
            this.cNL++;
            if (this.cNL >= this.cNK.length) {
               this.cNL = 0;
            }

            return true;
         }
      }
   }

   @Nullable
   private aLB.a bFC() {
      return this.iV(this.cNL);
   }

   @Nullable
   private aLB.a iV(int var1) {
      if (this.cNK.length == 0) {
         return null;
      } else {
         if (var1 < 0 || var1 >= this.cNK.length) {
            var1 = 0;
         }

         return this.cNK[var1];
      }
   }

   void bex() {
      if (this.bFB()) {
         aLB.a var1 = this.bFC();
         if (var1 == null) {
            return;
         }

         boolean var2 = aNx.aa(this.cNE.get());
         int var3 = this.cMZ.get() * this.cNa.get() * 4;
         if (var2) {
            int var4 = var3 * var1.index;
            if (var4 + var3 <= this.cNM.limit() && Boolean.TRUE.equals(this.cNI.get()) && var1.counter > 0) {
               int var5 = Objects.requireNonNull(this.cNJ.get(), "Interpolate skip should not be null here");
               if (var5 <= 1 || var1.counter % var5 == 0) {
                  aLB.a var6 = this.iV(this.cNL + 1);
                  if (var6 == null) {
                     return;
                  }

                  this.a(var1, var3, var4, var6);
               }
            } else if (var4 + var3 <= this.cNM.limit()) {
               ((Buffer)this.cNM).position(var4);
               GL11.glBindTexture(3553, this.alI);
               GL11.glTexSubImage2D(3553, 0, this.cNF.get(), this.cNG.get(), this.cMZ.get(), this.cNa.get(), 6408, 5121, this.cNM);
               GL11.glBindTexture(3553, 0);
            }
         }
      }
   }

   private void a(aLB.a var1, int var2, int var3, aLB.a var4) {
      double var5 = 1.0 * var1.counter / var1.duration;
      int var7 = var2 * var4.index;
      if (var7 + var2 <= this.cNM.limit()) {
         ((Buffer)this.cNN).clear();

         for (int var8 = 0; var8 < var2; var8++) {
            int var9 = this.cNM.get(var3 + var8) & 255;
            int var10 = this.cNM.get(var7 + var8) & 255;
            int var11 = this.a(var9, var10, var5);
            this.cNN.put((byte)var11);
         }

         ((Buffer)this.cNN).flip();
         GL11.glBindTexture(3553, this.alI);
         GL11.glTexSubImage2D(3553, 0, this.cNF.get(), this.cNG.get(), this.cMZ.get(), this.cNa.get(), 6408, 5121, this.cNN);
         GL11.glBindTexture(3553, 0);
      }
   }

   public aMe<WJ> bFD() {
      return this.cNE;
   }

   public int bFE() {
      return this.alI;
   }

   private int a(int var1, int var2, double var3) {
      return (int)(var1 * (1.0 - var3) + var2 * var3);
   }

   private static int M(String var0, int var1) {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   private static class a {
      private final int index;
      private final int duration;
      private int counter;

      public a(int var1, int var2) {
         this.index = var1;
         this.duration = var2;
         this.counter = 0;
      }
   }
}
