package net.badlion.a;
import mc.*;

public abstract class aNF {
   private static aNF cTo = null;

   public abstract void bHq();

   public abstract void bHr();

   public abstract String bHs();

   public abstract void bHt();

   public abstract void bHu();

   public abstract boolean bHv();

   public static aNF bHw() {
      return !MG.dh("world_host") ? null : cTo;
   }

   public static boolean isAvailable() {
      return cTo != null && MG.dh("world_host");
   }

   static {
      try {
         cTo = (aNF)Class.forName("net.badlion.worldhosting.WorldHostingBootstrapImpl").getConstructor().newInstance();
      } catch (Exception var1) {
      }
   }
}
