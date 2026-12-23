package net.badlion.a;
import mc.*;

@aBN
public class asY {
   private int durability;
   private boolean enabled;

   public asY(int var1, boolean var2) {
      this.durability = var1;
      this.enabled = var2;
   }

   public asY() {
      this.durability = 1;
   }

   public int aSk() {
      return this.durability;
   }

   public void gP(int var1) {
      this.durability = var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public boolean bbV() {
      return this.enabled ^= true;
   }

   public static asY gQ(int var0) {
      return new asY(var0, false);
   }

   public static asY gg(boolean var0) {
      return new asY(1, var0);
   }

   public static asY bbW() {
      return gg(false);
   }
}
