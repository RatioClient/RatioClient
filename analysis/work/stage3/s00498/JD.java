package net.badlion.a;
import mc.*;

public class JD {
   private int x;
   private int y;
   private int dx;
   private int dy;

   public void setPosition(int var1, int var2) {
      this.dx = var1 - this.x;
      this.dy = var2 - this.y;
      this.x = var1;
      this.y = var2;
   }

   public int getX() {
      return this.x;
   }

   public int getY() {
      return this.y;
   }

   public int getDX() {
      return this.dx;
   }

   public int getDY() {
      return this.dy;
   }
}
