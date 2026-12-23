package net.badlion.a;
import mc.*;

public class EX {
   private final EX.a afo;
   private final String afp;
   private final int afq;
   private String afr;
   private int afs;

   public EX(EX.a var1, String var2, int var3) {
      this.afo = var1;
      this.afp = var2;
      this.afq = var3;
   }

   public EX(EX.a var1, String var2, String var3, int var4, int var5) {
      this(var1, var2, var4);
      this.afr = var3;
      this.afs = var5;
   }

   public EX.a El() {
      return this.afo;
   }

   public void cn(String var1) {
      this.afr = var1;
   }

   public void bl(int var1) {
      this.afs = var1;
   }

   public boolean isFinished() {
      return this.afr != null;
   }

   public String Em() {
      return this.afp;
   }

   public String En() {
      return this.afr;
   }

   public int Eo() {
      return this.afq;
   }

   public int Ep() {
      return this.afs;
   }

   public static enum a {
      TYPING,
      DELETING,
      CLIPBOARD;
   }
}
