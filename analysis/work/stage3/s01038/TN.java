package net.badlion.a;
import mc.*;

public abstract class TN {
   public abstract String Ug();

   public abstract void dC(String var1);

   public abstract String Uh();

   public abstract TN.a Ui();

   public abstract void a(TN.a var1);

   public abstract TN.b Uj();

   public abstract void a(TN.b var1);

   public abstract boolean Uk();

   public abstract void dt(boolean var1);

   public abstract boolean Ul();

   public abstract void du(boolean var1);

   public abstract boolean Um();

   public abstract void dv(boolean var1);

   public abstract String Un();

   public abstract void dD(String var1);

   public abstract String Uo();

   public abstract boolean Up();

   public abstract boolean Uq();

   public abstract void dE(String var1);

   public abstract String[] Ur();

   public abstract void e(Wr var1);

   public abstract void f(Wr var1);

   public abstract void g(Wr var1);

   public abstract void h(Wr var1);

   public abstract void finish();

   public abstract void Us();

   public static enum a {
      PEACEFUL("options.difficulty.peaceful"),
      EASY("options.difficulty.easy"),
      NORMAL("options.difficulty.normal"),
      HARD("options.difficulty.hard");

      private final String translationKey;

      private a(String var3) {
         this.translationKey = var3;
      }

      public String getTranslationKey() {
         return this.translationKey;
      }
   }

   public static enum b {
      SURVIVAL("selectWorld.gameMode.survival"),
      HARDCORE("selectWorld.gameMode.hardcore"),
      CREATIVE("selectWorld.gameMode.creative");

      private final String translationKey;

      private b(String var3) {
         this.translationKey = var3;
      }

      public String getTranslationKey() {
         return this.translationKey;
      }
   }
}
