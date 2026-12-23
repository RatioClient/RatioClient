package net.badlion.a;
import mc.*;

@aBN
public enum aHX {
   MEMBER(LC.cW("Member")),
   LEADER(LC.cW("Party Leader"));

   private final String name;

   private aHX(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
