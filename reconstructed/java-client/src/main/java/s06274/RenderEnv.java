package net.optifine.render;

import mc.bgg;
import net.optifine.model.ListQuadsOverlay;

public class RenderEnv {
   private bgg[] arrayQuadsCtm = null;
   private java.util.List arrayQuadsCtmMultipass = null;
   private boolean[] borderFlags = null;
   private boolean[] borderFlags2 = null;
   private boolean[] borderFlags3 = null;
   private boolean overlaysRendered = false;
   private ListQuadsOverlay[] overlays = new ListQuadsOverlay[16];
   private int layer = 0;

   public bgg[] getArrayQuadsCtm(bgg var1) {
      return this.arrayQuadsCtm;
   }

   public void setArrayQuadsCtm(bgg[] var1) {
      this.arrayQuadsCtm = var1;
   }

   public java.util.List getListQuadsCtmMultipass(bgg[] var1) {
      return this.arrayQuadsCtmMultipass;
   }

   public void setListQuadsCtmMultipass(java.util.List var1) {
      this.arrayQuadsCtmMultipass = var1;
   }

   public boolean[] getBorderFlags() {
      if (this.borderFlags == null) {
         this.borderFlags = new boolean[4];
      }
      return this.borderFlags;
   }

   public boolean[] getBorderFlags2() {
      if (this.borderFlags2 == null) {
         this.borderFlags2 = new boolean[4];
      }
      return this.borderFlags2;
   }

   public boolean[] getBorderFlags3() {
      if (this.borderFlags3 == null) {
         this.borderFlags3 = new boolean[4];
      }
      return this.borderFlags3;
   }

   public boolean isOverlaysRendered() {
      return this.overlaysRendered;
   }

   public void setOverlaysRendered(boolean var1) {
      this.overlaysRendered = var1;
   }

   public int getLayer() {
      return this.layer;
   }

   public void setLayer(int var1) {
      this.layer = var1;
   }

   public ListQuadsOverlay getListQuadsOverlay(int var1) {
      if (this.overlays[var1] == null) {
         this.overlays[var1] = new ListQuadsOverlay();
      }
      return this.overlays[var1];
   }

   public int getBlockId() {
      return 0;
   }
}
