package net.badlion.a;
import mc.*;

public class ML {
   private final MZ ayM;
   private boolean empty;
   private boolean loaded;
   private float ayN;
   private float ayO;

   public ML(boolean var1, MZ var2) {
      this.empty = var1;
      this.ayM = var2;
   }

   public MZ Ps() {
      return this.ayM;
   }

   public boolean isEmpty() {
      return this.empty;
   }

   public boolean isLoaded() {
      return this.loaded;
   }

   public float Pt() {
      return this.ayN;
   }

   public float Pu() {
      return this.ayO;
   }

   public void setEmpty(boolean var1) {
      this.empty = var1;
   }

   public void dk(boolean var1) {
      this.loaded = var1;
   }

   public void bF(float var1) {
      this.ayN = var1;
   }

   public void bG(float var1) {
      this.ayO = var1;
   }
}
