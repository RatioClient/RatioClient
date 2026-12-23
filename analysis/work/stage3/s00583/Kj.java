package net.badlion.a;
import mc.*;

public abstract class Kj {
   protected boolean initialized = false;

   public boolean isInitialized() {
      return this.initialized;
   }

   public void invalidate() {
      this.initialized = false;
   }

   public abstract float Ky();

   public void a(zu<?> var1, Kj var2, zu<?> var3, Kj.a var4) {
      this.initialized = true;
   }

   public abstract Kl Kz();

   public abstract String KA();

   public float getScaleFactor() {
      return db.getInstance().fu().hy().getScaleFactor();
   }

   public Kj KC() {
      return (Kj)super.clone();
   }

   public static enum a {
      WIDTH,
      HEIGHT;
   }
}
