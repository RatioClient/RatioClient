package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;

public class awb {
   @aBP
   private final MutableDouble cursorScale = new MutableDouble(1.0);
   @aBP
   private final aCN cursorColor = new aCN(-65536);
   @aBP
   private final aCN gridLineColor = new aCN(-16777216);
   @aBP
   private final MutableDouble gridLineWidth = new MutableDouble(1.0);
   @aBP
   private awa cursorType = awa.ARROW;

   public aCN bjI() {
      return this.cursorColor;
   }

   public MutableDouble bjJ() {
      return this.cursorScale;
   }

   public aCN bjK() {
      return this.gridLineColor;
   }

   public MutableDouble bjL() {
      return this.gridLineWidth;
   }

   public awa bjM() {
      return this.cursorType;
   }

   public void b(awa var1) {
      this.cursorType = var1;
   }
}
