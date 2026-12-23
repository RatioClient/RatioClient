package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

@aBN
public class aCL {
   public static final float MAXIMUM_SEGMENT_SIZE = 32.0F;
   private aCL.a mode = aCL.a.GRADIENT;
   private List<aCN> modColors = Lists.newArrayList(new aCN[]{new aCN(-14826497), new aCN(-741078), new aCN(-16579837)});
   private int segmentWidth = 10;
   private int animationSpeed = 10;
   private aCL.b motionDirection = aCL.b.CIRCULAR;
   private transient int totalSegments;
   private transient float roundedSegmentWidth;

   public aCL() {
   }

   public aCL(aCL var1) {
      this.mode = var1.mode;
      this.segmentWidth = var1.segmentWidth;
      this.animationSpeed = var1.animationSpeed;
      this.motionDirection = var1.motionDirection;
      this.modColors = new ArrayList<>();

      for (aCN var3 : var1.bqQ()) {
         this.modColors.add(new aCN().K(var3));
      }
   }

   public int bqJ() {
      int var1 = this.bqQ().size();
      int var2 = (int)(this.bqL() * var1);
      return var1 - var2 - 1;
   }

   public float bqK() {
      return this.bqL() * this.bqQ().size() * this.bqP() % this.bqP();
   }

   public float bqL() {
      int var1 = Math.round(this.bqP() * this.bqQ().size() / this.animationSpeed * 1000.0F);
      return (float)(System.currentTimeMillis() % var1) / var1;
   }

   public int bqM() {
      return this.animationSpeed;
   }

   public int bqN() {
      return this.segmentWidth;
   }

   public aCL.a bqO() {
      return this.mode;
   }

   public float bqP() {
      return this.roundedSegmentWidth;
   }

   public List<aCN> bqQ() {
      if (this.modColors == null || this.modColors.isEmpty()) {
         this.modColors = Lists.newArrayList(new aCN[]{new aCN(-1)});
      }

      return this.modColors;
   }

   public aCL.b bqR() {
      return this.motionDirection;
   }

   public void a(aCL.a var1) {
      this.mode = var1;
   }

   public void a(aCL.b var1) {
      this.motionDirection = var1;
   }

   public void hI(int var1) {
      this.segmentWidth = var1;
   }

   public void hJ(int var1) {
      this.animationSpeed = var1;
   }

   public void hK(int var1) {
      if (this.segmentWidth < 1) {
         this.segmentWidth = 1;
      }

      if (this.motionDirection == aCL.b.CIRCULAR) {
         this.totalSegments = Math.round((1.0F - this.segmentWidth / 100.0F) * 32.0F) * this.bqQ().size();
         this.totalSegments = Math.max(1, this.totalSegments);
         if (this.mode == aCL.a.GRADIENT && this.bqQ().size() > 2) {
            int var2 = this.bqQ().size() - 4;
            if (var2 < 0) {
               var2 += this.bqQ().size();
            }

            this.totalSegments += var2;
         }

         this.roundedSegmentWidth = (float)var1 / this.totalSegments;
      } else {
         this.totalSegments = (int)Math.ceil(0.5F * var1 / this.segmentWidth) * 2;
         this.roundedSegmentWidth = this.segmentWidth;
      }
   }

   public int bqS() {
      return this.totalSegments;
   }

   public boolean bqT() {
      return this.mode != aCL.a.MOD_COLOR && this.bqQ().size() > 1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof aCL)) {
         return false;
      } else {
         aCL var2 = (aCL)var1;
         if (this.mode == var2.mode
            && this.segmentWidth == var2.segmentWidth
            && this.animationSpeed == var2.animationSpeed
            && this.motionDirection == var2.motionDirection
            && this.modColors.size() == var2.modColors.size()) {
            for (int var3 = 0; var3 < this.modColors.size(); var3++) {
               aCN var4 = this.modColors.get(var3);
               aCN var5 = var2.modColors.get(var3);
               if (!var4.equals(var5)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static enum a {
      MOD_COLOR(LC.cW("Color")),
      STRIPED(LC.cW("Striped")),
      GRADIENT(LC.cW("Gradient"));

      private final String name;

      private a(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.translate(this.name);
      }
   }

   public static enum b {
      DIAGONAL(LC.cW("Diagonal")),
      CIRCULAR(LC.cW("Circular"));

      private final String name;

      private b(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.translate(this.name);
      }
   }
}
