package net.badlion.a;
import mc.*;

import java.io.File;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class awU {
   private static final Logger LOGGER = LogManager.getLogger(awU.class);
   public final awF gO;
   public final UP ri;
   public final Yc qA;
   public final File file;
   public final String format;
   private final int minX;
   private final int maxX;
   private final int minY;
   private final int maxY;
   private final int minZ;
   private final int maxZ;
   private final int cli;
   private final int clj;
   private final int clk;
   private final int cll;
   private int clm;
   private int cln;
   public final int clo;
   private int clp;

   public awU(awF var1, UP var2, Yc var3, File var4, String var5, int var6, int var7, int var8, int var9, int var10, int var11) {
      this.gO = var1;
      this.ri = var2;
      this.qA = var3;
      this.file = var4;
      this.format = var5;
      this.minX = var6;
      this.maxX = var7;
      this.minY = var8;
      this.maxY = var9;
      this.minZ = var10;
      this.maxZ = var11;
      this.cli = this.minX >> 4;
      this.clj = this.maxX >> 4;
      this.clk = this.minZ >> 4;
      this.cll = this.maxZ >> 4;
      this.clm = this.cli;
      this.cln = this.clk;
      this.clo = (this.clj - this.cli + 1) * (this.cll - this.clk + 1);
   }

   public void next() {
      if (this.hasNext()) {
         LOGGER.debug("Copying chunk at [{},{}] into {}", this.clm, this.cln, this.file.getName());
         this.a(this.gO, this.qA, this.clm, this.cln, this.minX, this.maxX, this.minY, this.maxY, this.minZ, this.maxZ);
         this.clp++;
         this.clm++;
         if (this.clm > this.clj) {
            this.clm = this.cli;
            this.cln++;
         }
      }
   }

   public boolean isFirst() {
      return this.clm == this.cli && this.cln == this.clk;
   }

   public boolean hasNext() {
      return this.clm <= this.clj && this.cln <= this.cll;
   }

   private void a(awF var1, Yc var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      XH var11 = new XH();
      XH var12 = new XH();
      int var13 = var5 < var3 << 4 ? 0 : var5 & 15;
      int var14 = var6 > (var3 << 4) + 15 ? 15 : var6 & 15;
      int var15 = var9 < var4 << 4 ? 0 : var9 & 15;
      int var16 = var10 > (var4 << 4) + 15 ? 15 : var10 & 15;

      for (int var17 = var13; var17 <= var14; var17++) {
         for (int var18 = var15; var18 <= var16; var18++) {
            for (int var19 = var7; var19 <= var8; var19++) {
               int var20 = var17 | var3 << 4;
               int var21 = var18 | var4 << 4;
               int var22 = var20 - var5;
               int var23 = var19 - var7;
               int var24 = var21 - var9;
               var11.Q(var20, var19, var21);
               var12.Q(var22, var23, var24);

               try {
                  XX var25 = var2.k(var11);
                  XW var26 = var25.alW();
                  boolean var27 = var1.a(var12, var25);
                  if (var27 && var26.b(var25)) {
                     UT var28 = var2.l(var11);
                     if (var28 != null) {
                        try {
                           UT var29 = awH.a(var28, var5, var7, var9);
                           var1.a(var12, var29);
                        } catch (Exception var31) {
                           LOGGER.error("Error while trying to save tile entity '{}'!", var28, var31);
                           var1.a(var12, db.minecraft.UW().d(UX.BEDROCK));
                        }
                     }
                  }
               } catch (Exception var32) {
                  LOGGER.error("Something went wrong!", var32);
               }
            }
         }
      }

      int var33 = var13 | var3 << 4;
      int var34 = var15 | var4 << 4;
      int var35 = var14 | var3 << 4;
      int var36 = var16 | var4 << 4;

      for (UI var39 : var2.e(var33, var7, var34, var35 + 1, var8 + 1, var36 + 1)) {
         try {
            UI var40 = awH.a(var39, var5, var7, var9);
            var1.ag(var40);
         } catch (Exception var30) {
            LOGGER.error("Error while trying to save entity '{}'!", var39, var30);
         }
      }
   }
}
