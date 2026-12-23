package net.badlion.a;
import mc.*;

public class zg {
   private boolean enabled = false;
   private boolean Vs = false;
   private boolean Vt = false;
   private int x = -1;
   private int y = -1;
   private int width = -1;
   private int height = -1;
   private float radius = 3.0F;
   private zu<?> Vu = null;
   private boolean Vv;

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean isOverlay() {
      return this.Vs;
   }

   public boolean AB() {
      return this.Vt;
   }

   public int getX() {
      return this.Vu != null ? (int)this.Vu.getX() : this.x;
   }

   public int getY() {
      return this.Vu != null ? (int)this.Vu.getY() : this.y;
   }

   public int getWidth() {
      return this.Vu != null ? (int)this.Vu.getWidth() : this.width;
   }

   public int getHeight() {
      return this.Vu != null ? (int)this.Vu.getHeight() : this.height;
   }

   public zg be(boolean var1) {
      this.enabled = var1;
      return this;
   }

   public zg bf(boolean var1) {
      this.Vs = var1;
      return this;
   }

   public zg h(int var1, int var2, int var3, int var4) {
      this.Vt = true;
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
      return this;
   }

   public zg v(zu<?> var1) {
      this.Vt = true;
      this.Vu = var1;
      return this;
   }

   public zg bg(boolean var1) {
      this.Vt = var1;
      return this;
   }

   public zg am(float var1) {
      this.radius = var1;
      return this;
   }

   public float getRadius() {
      return this.radius;
   }

   public boolean AC() {
      return this.Vv;
   }

   public zg bh(boolean var1) {
      this.Vv = var1;
      return this;
   }
}
