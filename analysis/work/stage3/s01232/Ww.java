package net.badlion.a;
import mc.*;

public interface Ww {
   String getPlayerName();

   default String agh() {
      return this.getPlayerName();
   }

   int getValue();

   void setValue(int var1);
}
