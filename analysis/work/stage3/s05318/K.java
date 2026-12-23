package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.fC;
import net.badlion.a.fg;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public class K extends Ys {
   @aBP
   private final Xv.a toggleKey = Xv.a.KEY_UNKNOWN;
   @aBP
   private final gm toggleKeybind = new gm();
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private final MutableBoolean showBorders = new MutableBoolean(true);
   @aBP
   private K.a chunkWalls = new K.a(-256, 1.0F);
   @aBP
   private K.a chunkCorners = new K.a(-16776961, 2.0F);
   @aBP
   private K.a chunkSections = new K.a(-16776961, 2.0F);
   @aBP
   private K.a outsideChunkCorners = new K.a(-65536, 1.0F);
   @aBP
   private MutableDouble wallSquareSize = new MutableDouble(2.0);
   private transient double maxY = 256.0;
   private transient double minY = 0.0;
   private transient aCN caB;
   private final transient Vector3f bzo = new Vector3f();
   private transient boolean caC = false;
   private transient net.badlion.clientcommon.util.U caD;
   private final transient net.badlion.clientcommon.util.U caE = new net.badlion.clientcommon.util.U();

   public K() {
      super(LC.cW("Chunk Borders"), LC.cW("Shows a border outline of your current chunk"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(128, 128);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.HIGHLIGHT_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      if (net.badlion.a.db.getInstance().fr().is1_18AndUp()) {
         this.maxY = 320.0;
         this.minY = -64.0;
      }

      super.init();
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.toggleKeybind.b(this.toggleKey);
         this.migratedKeys = true;
      }

      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Chunk Borders"), LC.b("Toggle Chunk Borders"), this.toggleKeybind, new L(this)));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zp(LC.b("Toggle Keybind"), this.toggleKeybind),
            new Zl(LC.b("Chunk Walls Thickness"), this.chunkWalls.lineThickness, 1.0F, 10.0F, 1.0F),
            new Zl(LC.b("Chunk Corners Thickness"), this.chunkCorners.lineThickness, 1.0F, 10.0F, 1.0F),
            new Zl(LC.b("Chunk Sections Thickness"), this.chunkSections.lineThickness, 1.0F, 10.0F, 1.0F),
            new Zl(LC.b("Outside Chunk Corners Thickness"), this.outsideChunkCorners.lineThickness, 1.0F, 10.0F, 1.0F),
            new Zl(LC.b("Wall Squares Size"), this.wallSquareSize, 0.5F, 8.0F, 0.5F)
         );
      var3.a(YJ.COLOR)
         .a(
            new Zj(LC.b("Chunk Walls"), this.chunkWalls.lineColor).aoK(),
            new Zj(LC.b("Chunk Corners"), this.chunkCorners.lineColor).aoK(),
            new Zj(LC.b("Chunk Sections"), this.chunkSections.lineColor).aoK(),
            new Zj(LC.b("Outside Chunk Corners"), this.outsideChunkCorners.lineColor).aoK()
         );
      return var3.r(this);
   }

   @Override
   public void reset() {
      this.chunkWalls = new K.a(-256, 1.0F);
      this.chunkCorners = new K.a(-16776961, 2.0F);
      this.chunkSections = new K.a(-16776961, 2.0F);
      this.outsideChunkCorners = new K.a(-65536, 1.0F);
      this.wallSquareSize = new MutableDouble(2.0);
      this.toggleKeybind.reset();
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fg && this.showBorders.booleanValue()) {
            this.bdK();
         } else if (var1 instanceof fC) {
            this.chunkWalls.lineColor.awq();
            this.chunkCorners.lineColor.awq();
            this.chunkSections.lineColor.awq();
            this.outsideChunkCorners.lineColor.awq();
         }
      }
   }

   public void bdK() {
      UP var1 = net.badlion.a.db.minecraft.UP();
      Vector3dc var2 = net.badlion.a.db.ja.afe();
      double var3 = var2.x();
      double var5 = var2.y();
      double var7 = var2.z();
      double var9 = Math.min(this.minY - var5, 0.0);
      double var11 = 0.0;
      double var13 = 0.0;
      double var15 = Math.max(this.maxY - var5, 0.0);
      net.badlion.a.db.iW.aen();
      net.badlion.a.db.iW.adZ();
      net.badlion.a.db.iW.dg(7425);
      GL11.glEnable(2848);
      net.badlion.a.db.iW.dM(false);
      double var17 = (var1.Ze() << 4) - var3;
      double var19 = (var1.Zf() << 4) - var7;
      double var21 = this.wallSquareSize.getValue();
      if (this.outsideChunkCorners.aZL().isEnabled()) {
         net.badlion.a.db.jb.m(1, true);
         this.a(this.outsideChunkCorners);
         if (this.outsideChunkCorners.aZL().isEnabled()) {
            for (byte var23 = -16; var23 <= 32; var23 += 16) {
               for (byte var24 = -16; var24 <= 32; var24 += 16) {
                  if (var24 < 0 || var24 > 16 || var23 < 0 || var23 > 16 || !this.chunkCorners.lineColor.isEnabled()) {
                     this.Y(var17 + var23, var9, var19 + var24);
                     this.Y(var17 + var23, var11, var19 + var24);
                     this.Y(var17 + var23, var13, var19 + var24);
                     this.Y(var17 + var23, var15, var19 + var24);
                  }
               }
            }
         }

         net.badlion.a.db.jb.RH();
      }

      if (this.chunkWalls.aZL().isEnabled()) {
         boolean var33 = this.chunkSections.lineColor.isEnabled()
            && this.chunkSections.lineThickness.floatValue() + 1.0F >= this.chunkWalls.lineThickness.floatValue();
         net.badlion.a.db.jb.m(1, true);
         this.a(this.chunkWalls);

         for (double var37 = var21; var37 < 16.0; var37 += var21) {
            this.Y(var17 + var37, var9, var19);
            this.Y(var17 + var37, var11, var19);
            this.Y(var17 + var37, var13, var19);
            this.Y(var17 + var37, var15, var19);
            this.Y(var17 + var37, var9, var19 + 16.0);
            this.Y(var17 + var37, var11, var19 + 16.0);
            this.Y(var17 + var37, var13, var19 + 16.0);
            this.Y(var17 + var37, var15, var19 + 16.0);
         }

         for (double var38 = var21; var38 < 16.0; var38 += var21) {
            this.Y(var17, var9, var19 + var38);
            this.Y(var17, var11, var19 + var38);
            this.Y(var17, var13, var19 + var38);
            this.Y(var17, var15, var19 + var38);
            this.Y(var17 + 16.0, var9, var19 + var38);
            this.Y(var17 + 16.0, var11, var19 + var38);
            this.Y(var17 + 16.0, var13, var19 + var38);
            this.Y(var17 + 16.0, var15, var19 + var38);
         }

         for (double var39 = this.minY; var39 <= this.maxY; var39 += var21) {
            if (!var33 || var39 % 16.0 != 0.0) {
               double var26 = var39 - var5;
               this.Y(var17, var26, var19);
               this.Y(var17, var26, var19 + 16.0);
               this.Y(var17, var26, var19 + 16.0);
               this.Y(var17 + 16.0, var26, var19 + 16.0);
               this.Y(var17 + 16.0, var26, var19 + 16.0);
               this.Y(var17 + 16.0, var26, var19);
               this.Y(var17 + 16.0, var26, var19);
               this.Y(var17, var26, var19);
            }
         }

         net.badlion.a.db.jb.RH();
      }

      if (this.chunkCorners.aZL().isEnabled()) {
         net.badlion.a.db.jb.m(1, true);
         this.a(this.chunkCorners);

         for (byte var34 = 0; var34 <= 16; var34 += 16) {
            double var40 = var34 == 0 ? -1.0 : 1.0;

            for (byte var41 = 0; var41 <= 16; var41 += 16) {
               double var27 = var41 == 0 ? -1.0 : 1.0;
               double var29 = var40 * 0.001;
               double var31 = var27 * 0.001;
               this.Y(var17 + var34 + var29, var9, var19 + var41 + var31);
               this.Y(var17 + var34 + var29, var11, var19 + var41 + var31);
               this.Y(var17 + var34 + var29, var13, var19 + var41 + var31);
               this.Y(var17 + var34 + var29, var15, var19 + var41 + var31);
            }
         }

         net.badlion.a.db.jb.RH();
      }

      if (this.chunkSections.aZL().isEnabled()) {
         net.badlion.a.db.jb.m(1, true);
         this.a(this.chunkSections);
         double var35 = 0.0;
         if (this.chunkWalls.lineColor.isEnabled()) {
            var35 = (this.chunkWalls.lineThickness.doubleValue() + this.chunkSections.lineThickness.doubleValue()) / 100.0;
            var35 /= 4.0;
         }

         for (int var25 = (int)this.minY; var25 <= this.maxY; var25 += 16) {
            double var42 = var25 - var5;
            this.Y(var17 + var35, var42, var19);
            this.Y(var17 + var35, var42, var19 + 16.0);
            this.Y(var17, var42, var19 + 16.0 - var35);
            this.Y(var17 + 16.0, var42, var19 + 16.0 - var35);
            this.Y(var17 + 16.0 - var35, var42, var19 + 16.0);
            this.Y(var17 + 16.0 - var35, var42, var19);
            this.Y(var17 + 16.0, var42, var19 + var35);
            this.Y(var17, var42, var19 + var35);
         }

         net.badlion.a.db.jb.RH();
      }

      net.badlion.a.db.jb.p(1.0);
      net.badlion.a.db.iW.adZ();
      net.badlion.a.db.iW.aem();
      GL11.glDisable(2848);
      net.badlion.a.db.iW.dM(true);
   }

   public void a(K.a var1) {
      net.badlion.a.db.jb.p(var1.lineThickness.floatValue());
      this.caB = var1.lineColor;
   }

   public void Y(double var1, double var3, double var5) {
      net.badlion.clientcommon.util.U var7 = this.caE;
      if (this.caB.bqU() == aCN.a.CHROMA) {
         int var8 = net.badlion.clientcommon.util.W.getChromaColor(this.caB.brd(), var1 + 16.0, var3 + this.maxY, var5 + 16.0);
         var7.setRed(net.badlion.clientcommon.util.W.getRed(var8));
         var7.setGreen(net.badlion.clientcommon.util.W.getGreen(var8));
         var7.setBlue(net.badlion.clientcommon.util.W.getBlue(var8));
         var7.setAlpha((int)(this.caB.getAlpha() * 255.0F));
      } else {
         var7.b(this.caB.Ay());
      }

      if (!this.caC) {
         this.bzo.set((float)var1, (float)var3, (float)var5);
         this.caC = true;
         this.caD = var7;
      } else {
         net.badlion.a.db.jb.a(this.bzo.x, this.bzo.y, this.bzo.z, (float)var1, (float)var3, (float)var5, this.caD, var7);
         this.caC = false;
         this.caD = null;
      }
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      net.badlion.a.db.minecraft.dx(var1);
   }

   public static class a {
      @aBP
      private final aCN lineColor;
      @aBP
      private final MutableDouble lineThickness;

      public a(int var1, float var2) {
         this.lineColor = new aCN(var1);
         this.lineThickness = new MutableDouble(var2);
      }

      public aCN aZL() {
         return this.lineColor;
      }

      public MutableDouble bdL() {
         return this.lineThickness;
      }
   }
}
