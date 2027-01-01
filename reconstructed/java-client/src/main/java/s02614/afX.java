package net.badlion.a;
import mc.*;


import java.util.concurrent.atomic.AtomicBoolean;

public final class afX {
   private static final afX.a bcG = new afX.a();
   private static final afX.a bcH = new afX.a();

   private afX() {
   }

   public static void a(Us var0) {
      boolean var1 = var0.UY() != null && var0.UY().lz() != null;
      bcG.eR(var0.kA() != null);
      bcH.eR(var1);
   }

   public static void ayB() throws InterruptedException {
      bcG.ayD();
   }

   public static void ayC() throws InterruptedException {
      bcH.ayD();
   }

   private static class a {
      private final AtomicBoolean bcI = new AtomicBoolean(false);

      private a() {
      }

      public void eR(boolean var1) {
         boolean var2 = this.bcI.getAndSet(var1);
         if (!var2 && var1) {
            synchronized (this) {
               this.notifyAll();
            }
         }
      }

      public boolean isSet() {
         return this.bcI.get();
      }

      public void eS(boolean var1) throws InterruptedException {
         while (this.bcI.get() != var1) {
            synchronized (this) {
               this.wait();
            }
         }
      }

      public void ayD() throws InterruptedException {
         this.eS(true);
      }
   }
}
