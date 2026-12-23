package net.badlion.a;
import mc.*;

import com.google.common.collect.AbstractIterator;

class XJ extends AbstractIterator<XH> {
   private boolean first;
   private int aPG;
   private int aPH;
   private int aPI;

   XJ(XI var1) {
      this.aPJ = var1;
      this.first = true;
   }

   protected XH akh() {
      if (this.first) {
         this.first = false;
         this.aPG = this.aPJ.aPA;
         this.aPH = this.aPJ.aPB;
         this.aPI = this.aPJ.aPC;
         return new XH(this.aPJ.aPA, this.aPJ.aPB, this.aPJ.aPC);
      } else if (this.aPG == this.aPJ.aPD && this.aPH == this.aPJ.aPE && this.aPI == this.aPJ.aPF) {
         return (XH)this.endOfData();
      } else {
         if (this.aPG < this.aPJ.aPD) {
            this.aPG++;
         } else if (this.aPH < this.aPJ.aPE) {
            this.aPG = this.aPJ.aPA;
            this.aPH++;
         } else if (this.aPI < this.aPJ.aPF) {
            this.aPG = this.aPJ.aPA;
            this.aPH = this.aPJ.aPB;
            this.aPI++;
         }

         return new XH(this.aPG, this.aPH, this.aPI);
      }
   }
}
