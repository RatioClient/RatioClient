package net.badlion.a;
import mc.*;

public enum aui {
   VERTICAL(LC.cW("Vertical")),
   HORIZONTAL(LC.cW("Horizontal"));

   private String niceName;

   private aui(String var3) {
      this.niceName = var3;
   }

   @Override
   public String toString() {
      return LC.translate(this.niceName);
   }
}
